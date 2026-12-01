package app.sakina

import android.content.Context
import android.graphics.Typeface
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import org.json.JSONObject


enum class MushafOrnateTheme(
    val id: String,
    val titleAr: String,
    val shortAr: String,
    val frameRes: Int,
    val openingFrameRes: Int,
    val surahBannerRes: Int,
    val accentColor: Color,
    val highlightBg: Color,
    val textOnCream: Color
) {
    EMERALD(
        id = "emerald",
        titleAr = "الأخضر الزمردي (الافتراضي)",
        shortAr = "زمردي",
        frameRes = R.drawable.bg_mushaf_frame_v92_emerald,
        openingFrameRes = R.drawable.bg_mushaf_opening_v98_emerald,
        surahBannerRes = R.drawable.bg_mushaf_surah_v92_emerald,
        accentColor = Color(0xFF0E6B47),
        highlightBg = Color(0x360E6B47),
        textOnCream = Color(0xFF0A3D29)
    ),
    TURQUOISE(
        id = "turquoise",
        titleAr = "الفيروزي (مصحف المدينة)",
        shortAr = "فيروزي",
        frameRes = R.drawable.bg_mushaf_frame_v92_turquoise,
        openingFrameRes = R.drawable.bg_mushaf_opening_v98_turquoise,
        surahBannerRes = R.drawable.bg_mushaf_surah_v92_turquoise,
        accentColor = Color(0xFF0B7A82),
        highlightBg = Color(0x360B7A82),
        textOnCream = Color(0xFF084B52)
    ),
    ROYAL_BLUE(
        id = "royal_blue",
        titleAr = "الأزرق الملكي",
        shortAr = "أزرق",
        frameRes = R.drawable.bg_mushaf_frame_v92_royal_blue,
        openingFrameRes = R.drawable.bg_mushaf_opening_v98_royal_blue,
        surahBannerRes = R.drawable.bg_mushaf_surah_v92_royal_blue,
        accentColor = Color(0xFF1A3278),
        highlightBg = Color(0x331A3278),
        textOnCream = Color(0xFF132459)
    ),
    BURGUNDY(
        id = "burgundy",
        titleAr = "العنابي الملكي",
        shortAr = "عنابي",
        frameRes = R.drawable.bg_mushaf_frame_v92_burgundy,
        openingFrameRes = R.drawable.bg_mushaf_opening_v98_burgundy,
        surahBannerRes = R.drawable.bg_mushaf_surah_v92_burgundy,
        accentColor = Color(0xFF6B1622),
        highlightBg = Color(0x306B1622),
        textOnCream = Color(0xFF4D0E17)
    );

    companion object {
        fun fromId(id: String?): MushafOrnateTheme = values().firstOrNull { it.id == id } ?: EMERALD
    }
}

data class QcfWordGlyph(
    val codeV2: String,
    val uthmani: String,
    val ayahNum: Int,
    val isEndMarker: Boolean
)

/**
 * محرك مصحف المدينة الحقيقي بـ 15 سطراً (QCF V2 — v91):
 * - يقرأ خط الصفحة الرسمي (assets/qcf2/p{page}.ttf) وتخطيط الأسطر الـ 15 (assets/qcf2/p{page}.json)
 * - صفر دوائر منقطة، خط عثمان طه الأصيل، أرقام آيات مزخرفة داخل الخط، 15 سطراً تملأ الصفحة بالكامل
 * - تظليل دقيق 100% للآية المختارة + تلوين ألفاظ غريب القرآن وشرحها عند اللمس
 */
object SakinaQcf4FontManager {
    private val fontCache = mutableMapOf<Int, FontFamily>()
    private var headerFontCache: FontFamily? = null

    fun loadHeaderCalligraphyFont(ctx: Context, fallback: FontFamily): FontFamily {
        headerFontCache?.let { return it }
        return try {
            val tf = Typeface.createFromAsset(ctx.assets, "qcf2/thuluth_headers.ttf")
            if (tf != null) {
                val ff = FontFamily(tf)
                headerFontCache = ff
                ff
            } else fallback
        } catch (_: Exception) {
            fallback
        }
    }
    private val linesCache = mutableMapOf<Int, List<List<QcfWordGlyph>>>()

    private fun fontDiskFile(ctx: Context, pageNum: Int): File {
        val dir = File(ctx.filesDir, "qcf2_fonts")
        if (!dir.exists()) dir.mkdirs()
        return File(dir, "p$pageNum.ttf")
    }

    fun loadQcf2Font(ctx: Context, pageNum: Int): FontFamily? {
        fontCache[pageNum]?.let { return it }
        // 1. Check permanent offline cache in filesDir/qcf2_fonts/
        val diskFile = fontDiskFile(ctx, pageNum)
        if (diskFile.exists() && diskFile.length() > 5_000L) {
            try {
                val tf = Typeface.createFromFile(diskFile)
                if (tf != null) {
                    val ff = FontFamily(tf)
                    fontCache[pageNum] = ff
                    return ff
                }
            } catch (_: Exception) {}
        }
        // 2. Check bundled APK assets (p1.ttf, p2.ttf, or full bundle)
        return try {
            val tf = Typeface.createFromAsset(ctx.assets, "qcf2/p$pageNum.ttf")
            if (tf != null) {
                val ff = FontFamily(tf)
                fontCache[pageNum] = ff
                ff
            } else null
        } catch (_: Exception) {
            null
        }
    }

    suspend fun ensureQcf2Font(ctx: Context, pageNum: Int): FontFamily? = withContext(Dispatchers.IO) {
        loadQcf2Font(ctx, pageNum)?.let { return@withContext it }
        val diskFile = fontDiskFile(ctx, pageNum)
        val tmpFile = File(diskFile.parentFile, "p$pageNum.ttf.tmp")
        val urls = listOf(
            "https://verses.quran.foundation/fonts/quran/hafs/v2/ttf/p$pageNum.ttf",
            "https://raw.githubusercontent.com/quran/quran.com-frontend-next/master/public/fonts/quran/hafs/v2/ttf/p$pageNum.ttf"
        )
        for (u in urls) {
            try {
                val conn = (URL(u).openConnection() as HttpURLConnection).apply {
                    connectTimeout = 12_000
                    readTimeout = 15_000
                    setRequestProperty("User-Agent", "NurQunoot-QCF2/95")
                }
                if (conn.responseCode in 200..299) {
                    conn.inputStream.use { inp ->
                        FileOutputStream(tmpFile).use { out ->
                            inp.copyTo(out)
                        }
                    }
                    conn.disconnect()
                    if (tmpFile.length() > 5_000L) {
                        tmpFile.renameTo(diskFile)
                        val tf = Typeface.createFromFile(diskFile)
                        if (tf != null) {
                            val ff = FontFamily(tf)
                            fontCache[pageNum] = ff
                            return@withContext ff
                        }
                    }
                } else {
                    conn.disconnect()
                }
            } catch (_: Exception) {
                try { tmpFile.delete() } catch (_: Exception) {}
            }
        }
        null
    }

    fun loadQcf2Lines(ctx: Context, pageNum: Int): List<List<QcfWordGlyph>>? {
        linesCache[pageNum]?.let { return it }
        return try {
            val raw = ctx.assets.open("qcf2/p$pageNum.json").bufferedReader().use { it.readText() }
            val linesArr = JSONObject(raw).optJSONArray("lines") ?: return null
            val result = mutableListOf<List<QcfWordGlyph>>()
            for (i in 0 until linesArr.length()) {
                val wArr = linesArr.getJSONArray(i)
                val lineWords = mutableListOf<QcfWordGlyph>()
                for (j in 0 until wArr.length()) {
                    val o = wArr.getJSONObject(j)
                    val c = o.optString("c", "")
                    if (c.isNotEmpty()) {
                        lineWords.add(
                            QcfWordGlyph(
                                codeV2 = c,
                                uthmani = o.optString("u", ""),
                                ayahNum = o.optInt("a", 1),
                                isEndMarker = o.optInt("e", 0) == 1
                            )
                        )
                    }
                }
                if (lineWords.isNotEmpty()) result.add(lineWords)
            }
            if (result.isNotEmpty()) {
                linesCache[pageNum] = result
                result
            } else null
        } catch (_: Exception) {
            null
        }
    }


    data class OfflineQuranMatch(
        val pageNum: Int,
        val ayahNum: Int,
        val snippet: String
    )

    suspend fun searchOfflineQuran(ctx: Context, query: String, maxResults: Int = 25): List<OfflineQuranMatch> =
        withContext(Dispatchers.IO) {
            val normQ = SakinaGharibDictionary.normalize(query)
            if (normQ.length < 2) return@withContext emptyList()
            val results = mutableListOf<OfflineQuranMatch>()
            for (p in 1..604) {
                if (results.size >= maxResults) break
                val lines = loadQcf2Lines(ctx, p) ?: continue
                // Group words on this page by ayahNum
                val ayahTexts = LinkedHashMap<Int, StringBuilder>()
                for (ln in lines) {
                    for (w in ln) {
                        if (!w.isEndMarker && w.uthmani.isNotBlank()) {
                            val sb = ayahTexts.getOrPut(w.ayahNum) { StringBuilder() }
                            if (sb.isNotEmpty()) sb.append(' ')
                            sb.append(w.uthmani)
                        }
                    }
                }
                for ((aNum, sb) in ayahTexts) {
                    val fullTxt = sb.toString()
                    if (SakinaGharibDictionary.normalize(fullTxt).contains(normQ)) {
                        results.add(OfflineQuranMatch(pageNum = p, ayahNum = aNum, snippet = fullTxt.take(95)))
                        if (results.size >= maxResults) break
                    }
                }
            }
            results
        }

    fun sanitizeFallbackUthmani(raw: String): String {
        // v93: الحفاظ على الرسم العثماني الصحيح دون تحويل الألف الخنجرية إلى ألف عادية لمنع أي خطأ إملائي
        return raw
            .replace("\u064E\u0670", "\u0670")
            .replace("\u0670\u064E", "\u0670")
            .replace("\u06DF", "")
            .replace("\u06E0", "")
    }

    fun toArabicIndicDigits(num: Int): String {
        // v96: توحيد الأرقام إلى 1234 بناءً على رغبة المستخدم
        return num.toString()
    }
}

object SakinaGharibDictionary {
    private val DIACRITICS_REGEX = Regex("[\u064B-\u065F\u0670\u06D6-\u06ED\u0640]")

    fun normalize(word: String): String {
        return word
            .replace(DIACRITICS_REGEX, "")
            .replace('أ', 'ا')
            .replace('إ', 'ا')
            .replace('آ', 'ا')
            .replace('ٱ', 'ا')
            .replace('ى', 'ي')
            .replace('ة', 'ه')
            .trim()
    }

    private val entries: Map<String, String> = mapOf(
        "غشاوه" to "غطاء وحجاب يحول دون الإبصار والاهتداء.",
        "ختم" to "طبع وأغلق فلا ينفذ إليها الحق.",
        "مرض" to "شك ونفاق وفساد في الاعتقاد.",
        "طغيانهم" to "مجاوزتهم الحدّ في الكفر والعناد.",
        "يعمهون" to "يتحيّرون ويتردّدون في الضلال.",
        "السفهاء" to "خفاف العقول الذين لا يحسنون التمييز.",
        "يمدهم" to "يملي لهم ويمهلهم استدراجاً.",
        "المتقين" to "الذين يتّقون عذاب الله بفعل أوامره واجتناب نواهيه.",
        "الغيب" to "كل ما غاب عن الحواس ممّا أخبر به الوحي.",
        "يوقنون" to "يصدقون تصديقاً جازماً لا شك فيه.",
        "صيب" to "مطر شديد نازل من السحاب.",
        "حذر" to "خوفاً وفراراً من الموت.",
        "اندادا" to "نظراء وشركاء يُعبدون من دون الله.",
        "ريب" to "شكّ وارتياب.",
        "المفلحون" to "الفائزون بما طلبوا والناجون مما رهبوا.",
        "يخادعون" to "يُظهرون الإيمان ويُبطنون الكفر.",
        "المفسدون" to "المخرّبون في الأرض بالكفر والمعاصي.",
        "شياطينهم" to "رؤساؤهم وكبراؤهم في الكفر والشر.",
        "استوقد" to "أوقد ناراً ليستضيء بها.",
        "صم" to "لا يسمعون الحق سماع قبول وانتفاع.",
        "بكم" to "خرس لا ينطقون بالحق.",
        "عمي" to "لا يبصرون طريق الهدى.",
        "يكاد" to "يقرب من شدة لمعانه.",
        "ارائك" to "الأسرّة المزيّنة في الحجال.",
        "زمهريرا" to "برداً شديداً مؤذياً.",
        "قطوفها" to "ثمارها التي تُقطف بسهولة.",
        "تذليلا" to "تسهيلاً وتقريباً لمتناولها.",
        "قواريرا" to "أوانٍ من فضة في صفاء الزجاج.",
        "زنجبيلا" to "شراب طيّب الرائحة ممزوج بالزنجبيل.",
        "سلسبيل" to "عين سهلة المساغ عذبة في الجنة.",
        "الكوثر" to "الخير الكثير ونهر في الجنة أُعطيه النبي ﷺ.",
        "الصمد" to "السيد المقصود في الحوائج كلها، الغني عن كل ما سواه.",
        "الفلق" to "الصبح حين ينفلق عنه ظلام الليل.",
        "غاسق" to "الليل إذا أقبل بظلامه الشديد.",
        "النفاثات" to "السواحر اللاتي ينفثن في عقد الخيوط.",
        "الوسواس" to "الشيطان الذي يلقي الوسوسة في الصدور.",
        "الخناس" to "الذي يتأخر ويختفي عند ذكر الله تعالى.",
        "المستقيم" to "الطريق الواضح الذي لا اعوجاج فيه.",
        "المغضوب" to "من علم الحق وتركه عناداً.",
        "الضالين" to "من تاهوا عن طريق الحق بجهل.",
        "خليفه" to "من يخلف غيره في عمارة الأرض وتنفيذ أوامر الله.",
        "يسفك" to "يريق ويسيل الدماء ظلماً.",
        "الاسباط" to "أولاد يعقوب عليه السلام وذريتهم.",
        "بغيا" to "حسداً وظلماً ومجاوزة للحد.",
        "نكالا" to "عقوبة رادعة وعبرة لمن بعدهم.",
        "فارض" to "مسنّة كبيرة في السن.",
        "بكر" to "صغيرة لم تلد بعد.",
        "عوان" to "متوسطة العمر بين الصغيرة والكبيرة.",
        "فاقع" to "شديد الصفرة صافٍ يسرّ الناظرين.",
        "ذلول" to "مذلّلة للعمل والحرث.",
        "مسلمه" to "سليمة من العيوب.",
        "شيه" to "لون يخالف سائر لونها.",
        "تداراتم" to "اختلفتم وتدافعتم التهمة.",
        "اماني" to "أكاذيب وأباطيل يظنونها حقاً.",
        "البر" to "اسم جامع لكل أنواع الخير والطاعات.",
        "الباساء" to "الفقر والشدة في المال.",
        "الضراء" to "المرض والألم في البدن.",
        "الباس" to "شدة القتال والخوف.",
        "القصاص" to "المماثلة في العقوبة عدلاً.",
        "شطر" to "جهة ونحو.",
        "سنه" to "نعاس خفيف يسبق النوم.",
        "القيوم" to "القائم بتدبير شؤون خلقه الدائم الباقي.",
        "يؤوده" to "يثقله ويعجزه.",
        "العروه" to "ما يُتمسّك به؛ أي الإسلام والإيمان.",
        "الطاغوت" to "كل ما عُبد من دون الله وتجاوز به الحد.",
        "تيمموا" to "تقصدوا وتختاروا.",
        "خردل" to "نبات له حبّ صغير جداً يُضرب به المثل في الصغر.",
        "قنطار" to "المال الكثير العظيم.",
        "محكمات" to "آيات واضحات الدلالة لا لبس فيها.",
        "متشابهات" to "آيات تحتمل أكثر من معنى يُردّ فهمها للمحكم.",
        "زيغ" to "ميل عن الحق والهدى.",
        "ابتغاء" to "طلباً وقصداً.",
        "تاويله" to "تفسيره وحقيقة ما يؤول إليه.",
        "القسط" to "العدل التام.",
        "شفعاء" to "وسطاء يشفعون عند الله.",
        "رهبانيه" to "تشدّد في العبادة والانقطاع عن الدنيا.",
        "مهاد" to "فراش ومستقر.",
        "الالباب" to "العقول السليمة الصافية.",
        "مقنطره" to "مجموعة بكثرة ومكدّسة.",
        "المسومه" to "المعلّمة بعلامات الحسن أو الراعية.",
        "كظيم" to "ممتلئ حزناً وغيظاً يكتمه في صدره.",
        "تبتئس" to "تحزن وتغتمّ.",
        "رهط" to "جماعة من الرجال دون العشرة.",
        "اثيم" to "كثير الإثم والذنب.",
        "مقيتا" to "حفيظاً ومقتدراً وممدّاً بالأرزاق.",
        "حصورا" to "ممتنعاً عن الشهوات وعفيفاً.",
        "جبت" to "السحر وكل ما عُبد من دون الله.",
        "فتيلا" to "الخيط الدقيق في شق نواة التمرة.",
        "نقيرا" to "النقطة الصغيرة في ظهر النواة.",
        "قطمير" to "القشرة الرقيقة المحيطة بنواة التمرة.",
        "مراغما" to "مهاجراً ومتسعاً في الأرض.",
        "شح" to "بخل شديد مع حرص.",
        "النشوز" to "التعالي والترفّع عن أداء الحقوق.",
        "كلاله" to "من مات وليس له والد ولا ولد.",
        "بهتان" to "كذب وافتراء عظيم.",
        "الازلام" to "أقداح الاستقسام التي كان الجاهليون يستشيرونها.",
        "المنخنقه" to "البهيمة التي ماتت خنقاً.",
        "الموقوذه" to "التي ضُربت حتى ماتت.",
        "المترديه" to "التي سقطت من علوّ فماتت.",
        "النطيحه" to "التي نطحتها أخرى فماتت.",
        "مخمصه" to "مجاعة شديدة.",
        "سحت" to "المال الحرام كالرشوة.",
        "الجوارح" to "الحيوانات والطيور المعلّمة للصيد.",
        "رجس" to "قذر ونجس معنوي أو حسي.",
        "اثقالهم" to "أوزارهم وذنوبهم.",
        "باسط" to "موسّع ومادّ يده.",
        "تتلى" to "تُقرأ وتُتبع.",
        "فالق" to "شاقّ ومُخرج (الحب والنوى والإصباح).",
        "حسبانا" to "بحساب دقيق منضبط.",
        "مستقر" to "مكان إقامة وثبات.",
        "مستودع" to "مكان إيداع مؤقت.",
        "ينعه" to "نضجه وبلوغه أوانه.",
        "الاعراف" to "سور مرتفع بين الجنة والنار.",
        "شططا" to "قولاً بعيداً عن الحق ومجاوزاً للحد.",
        "موبقا" to "مهلكاً وحاجزاً.",
        "ابابيل" to "جماعات متتابعة متفرقة.",
        "سجيل" to "طين متحجّر مطبوخ.",
        "عصف" to "ورق الزرع اليابس المأكول.",
        "لظى" to "اسم من أسماء النار تتلهب بشدة.",
        "الحطمه" to "النار التي تحطم كل ما يُلقى فيها.",
        "سقر" to "اسم من أسماء جهنم.",
        "الموريات" to "الخيل تخرج الشرر بحوافرها.",
        "قدحا" to "إخراج النار بصك الحجارة.",
        "العاديات" to "الخيل المسرعة في الجري.",
        "ضبحا" to "صوت أنفاس الخيل عند اشتداد العدو.",
        "كنود" to "جحود لنعم ربه.",
        "القارعه" to "يوم القيامة الذي يقرع القلوب بأهواله.",
        "العهن" to "الصوف المصبوغ المنفوش.",
        "الهاويه" to "النار العميقة التي يهوي فيها أهلها.",
        "التكاثر" to "التفاخر بكثرة الأموال والأولاد.",
        "همزه" to "كثير الغيبة والطعن في الناس.",
        "لمزه" to "كثير العيب والإشارة الساخرة.",
        "المسغبه" to "المجاعة الشديدة.",
        "متربه" to "فقر شديد ألصق صاحبه بالتراب.",
        "العلق" to "الدم الجامد أو العلقة في الرحم.",
        "الزبانية" to "ملائكة العذاب الشداد.",
        "الناصيه" to "مقدم الرأس.",
        "سندع" to "سنستدعي.",
        "افلا" to "استفهام للتنبيه والتعجب.",
        "كبد" to "مشقة وتعب ومعاناة.",
        "النجدين" to "طريق الخير وطريق الشر.",
        "العقبه" to "الطريق الصعب في الجبل؛ أي الأعمال الصالحة الشاقة.",
        "ضحاها" to "إشراقها وارتفاعها.",
        "تلاها" to "تبعها في الطلوع.",
        "جلاها" to "كشفها وأظهرها.",
        "يغشاها" to "يغطيها بظلامه.",
        "دساها" to "أخفاها وأذلها بالمعاصي.",
        "دمدم" to "أطبق عليهم العذاب وأهلكهم.",
        "سجى" to "سكن واشتد ظلامه.",
        "عائلا" to "فقيراً ذا عيال.",
        "انقض" to "أثقل حتى كاد يسمع له صوت.",
        "فانصب" to "فاجتهد في العبادة والدعاء.",
        "رغبه" to "توجّه وطلب.",
        "مرقوما" to "مكتوباً مسطوراً لا يُزاد فيه ولا يُنقص.",
        "سجين" to "كتاب جامع لأعمال الفجار في أسفل سافلين.",
        "عليين" to "كتاب أعمال الأبرار في أعلى عليين.",
        "الرحيق" to "الخمر الصافية الطيبة في الجنة.",
        "تسنيم" to "أشرف شراب في الجنة ينزل من علوّ.",
        "الاخدود" to "الشق العظيم المستطيل في الأرض.",
        "الطارق" to "النجم الثاقب الذي يظهر ليلاً.",
        "غثاء" to "هشيماً يابساً متغيراً.",
        "احوى" to "أسود يابساً بعد خضرته.",
        "الغاشيه" to "القيامة التي تغشى الناس بأهوالها.",
        "ضريع" to "نبات شائك مرّ منتن في النار.",
        "نمارق" to "وسائد مصفوفة.",
        "زرابي" to "بسط فاخرة مبثوثة."
    )

    fun lookup(rawWord: String): String? {
        val norm = normalize(rawWord)
        if (norm.length < 3) return null
        entries[norm]?.let { return it }
        if (norm.length >= 4 && norm[0] in listOf('و', 'ف', 'ب', 'ل')) {
            entries[norm.substring(1)]?.let { return it }
        }
        return null
    }
}

@Composable
fun SakinaInteractiveVectorMushafPage(
    pageNum: Int,
    ayahs: List<MushafAyahUi>,
    isParchment: Boolean,
    pageTextColor: Color,
    fontScale: Float,
    lineSpacingScale: Float,
    fallbackFontFamily: FontFamily,
    highlightedAyahIdx: Int,
    bookmarkedAyahNum: Int?,
    hideAyahsForTest: Boolean,
    onAyahLongPress: (ayahIdx: Int, tapFracY: Float) -> Unit,
    onAyahNumberTap: (ayahNum: Int) -> Unit,
    onGharibWordTap: (word: String, meaning: String) -> Unit,
    onPlainTap: () -> Unit,
    ornateTheme: MushafOrnateTheme = MushafOrnateTheme.EMERALD,
    surahStartName: String? = null,
    headingFontFamily: FontFamily = FontFamily.Default,
    highlightedAyahNumOverride: Int? = null,
    onAyahLongPressWithNum: ((ayahIdx: Int, ayahNum: Int, tapFracY: Float) -> Unit)? = null,
    revealedHifzAyahs: Set<Int> = emptySet(),
    onHifzAyahTap: ((ayahNum: Int) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val ctx = LocalContext.current
    var qcfFont by remember(pageNum) { mutableStateOf(SakinaQcf4FontManager.loadQcf2Font(ctx, pageNum)) }
    val qcfLines = remember(pageNum) { SakinaQcf4FontManager.loadQcf2Lines(ctx, pageNum) }
    LaunchedEffect(pageNum) {
        if (qcfFont == null) {
            qcfFont = SakinaQcf4FontManager.ensureQcf2Font(ctx, pageNum)
        }
        // تحميل استباقي للصفحتين التاليتين في الخلفية لتقليب فوري أوفلاين
        if (pageNum + 1 <= 604) SakinaQcf4FontManager.ensureQcf2Font(ctx, pageNum + 1)
        if (pageNum + 2 <= 604) SakinaQcf4FontManager.ensureQcf2Font(ctx, pageNum + 2)
    }

    // v99: حبر مصحفي أسود حالك وحاد (#111411) لوضوح فائق للحروف والتشكيل والنقاط
    val effectiveInkColor = if (isParchment) Color(0xFF111411) else pageTextColor
    val gharibColor = if (isParchment) ornateTheme.accentColor else Color(0xFF4DE0A5)
    val endMarkerColor = if (isParchment) ornateTheme.accentColor else SakinaOrbitalColors.SoftGoldGlow
    val bookmarkedEndColor = Color(0xFFD4AF37)
    val highlightBg = if (isParchment) ornateTheme.highlightBg else Color(0x55D4AF37)

    val highlightedAyahNum = remember(ayahs, highlightedAyahIdx, highlightedAyahNumOverride) {
        highlightedAyahNumOverride ?: if (highlightedAyahIdx in ayahs.indices) ayahs[highlightedAyahIdx].ayahNumber else -1
    }
    val latestOnLongPressWithNum by rememberUpdatedState(onAyahLongPressWithNum)
    val latestOnHifzAyahTap by rememberUpdatedState(onHifzAyahTap)
    val latestHideForTest by rememberUpdatedState(hideAyahsForTest)

    val latestOnLongPress by rememberUpdatedState(onAyahLongPress)
    val latestOnNumTap by rememberUpdatedState(onAyahNumberTap)
    val latestOnGharibTap by rememberUpdatedState(onGharibWordTap)
    val latestOnPlainTap by rememberUpdatedState(onPlainTap)
    val latestAyahs by rememberUpdatedState(ayahs)

    val activeQcfFont = qcfFont
    if (activeQcfFont != null && !qcfLines.isNullOrEmpty()) {
        // الوضع الرسمي: محرك QCF V2 بـ 15 سطراً مطابقة حرفياً لمصحف المدينة المنورة
        BoxWithConstraints(
            modifier = modifier.fillMaxSize()
        ) {
            val totalLinesCount = qcfLines.size.coerceAtLeast(1)
            val hasBanner = !surahStartName.isNullOrBlank()
            val widthBasedSp = (maxWidth.value / 17.4f).coerceIn(15.5f, 25.5f)
            val effectiveSlots = totalLinesCount.toFloat() + (if (hasBanner) 2.4f else 0.28f)
            val heightBasedSp = ((maxHeight.value / effectiveSlots) * 0.635f).coerceIn(15.0f, 25.5f)
            val baseFontSp = minOf(widthBasedSp, heightBasedSp) * fontScale

            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (hasBanner) {
                    if (pageNum <= 2) {
                        // v98: صفحتا الفاتحة وبداية البقرة — اسم السورة داخل الكرتوشة العلوية المزخرفة للبرواز الافتتاحي
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.88f)
                                .height(54.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (pageNum == 1) "سُورَةُ الفَاتِحَةِ" else "سُورَةُ البَقَرَةِ",
                                color = if (isParchment) ornateTheme.textOnCream else SakinaLuxuryColors.SoftGoldGlow,
                                fontSize = 21.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = headingFontFamily,
                                maxLines = 1
                            )
                        }
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(1f)
                                .height(48.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = ornateTheme.surahBannerRes),
                                contentDescription = surahStartName,
                                contentScale = ContentScale.FillBounds,
                                modifier = Modifier.fillMaxSize()
                            )
                            Text(
                                text = if (surahStartName!!.startsWith("سورة") || surahStartName.startsWith("سُورَةُ")) surahStartName else "سُورَةُ $surahStartName",
                                color = ornateTheme.textOnCream,
                                fontSize = 17.5.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = headingFontFamily,
                                maxLines = 1
                            )
                        }
                    }
                    if (pageNum != 1 && pageNum != 187) {
                        Text(
                            text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                            color = effectiveInkColor,
                            fontSize = (baseFontSp * 0.90f).sp,
                            fontWeight = FontWeight.SemiBold,
                            fontFamily = fallbackFontFamily,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth().padding(top = if (pageNum == 2) 34.dp else 4.dp, bottom = 2.dp)
                        )
                    }
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(
                            top = if (pageNum == 1) 42.dp else if (pageNum == 2) 8.dp else 0.dp,
                            bottom = if (pageNum <= 2) 26.dp else 0.dp,
                            start = if (pageNum <= 2) 16.dp else 0.dp,
                            end = if (pageNum <= 2) 16.dp else 0.dp
                        ),
                    verticalArrangement = if (pageNum <= 2) Arrangement.spacedBy(10.dp, Alignment.CenterVertically) else Arrangement.SpaceEvenly,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                qcfLines.forEachIndexed { lineIdx, lineWords ->
                    val lineAnnotated = remember(lineWords, highlightedAyahNum, bookmarkedAyahNum, isParchment, hideAyahsForTest, revealedHifzAyahs) {
                        buildAnnotatedString {
                            lineWords.forEach { w ->
                                val isHl = w.ayahNum == highlightedAyahNum
                                val bg = if (isHl) highlightBg else Color.Unspecified
                                val isWordHidden = hideAyahsForTest && (w.ayahNum !in revealedHifzAyahs)
                                if (w.isEndMarker) {
                                    val isBm = w.ayahNum == bookmarkedAyahNum
                                    pushStringAnnotation(tag = "AYAH_NUM", annotation = w.ayahNum.toString())
                                    withStyle(
                                        SpanStyle(
                                            color = if (isBm) bookmarkedEndColor else endMarkerColor,
                                            background = bg
                                        )
                                    ) {
                                        append(w.codeV2)
                                    }
                                    pop()
                                } else {
                                    val meaning = SakinaGharibDictionary.lookup(w.uthmani)
                                    pushStringAnnotation(tag = "AYAH_N", annotation = w.ayahNum.toString())
                                    if (isWordHidden) {
                                        withStyle(
                                            SpanStyle(
                                                color = Color.Transparent,
                                                background = if (isParchment) Color(0x140E6B47) else Color(0x22FFFFFF)
                                            )
                                        ) {
                                            append(w.codeV2)
                                        }
                                    } else if (meaning != null) {
                                        pushStringAnnotation(tag = "GHARIB", annotation = "${w.uthmani}||$meaning")
                                        withStyle(
                                            SpanStyle(
                                                color = gharibColor,
                                                background = bg,
                                                textDecoration = TextDecoration.Underline
                                            )
                                        ) {
                                            append(w.codeV2)
                                        }
                                        pop()
                                    } else {
                                        withStyle(SpanStyle(background = bg)) {
                                            append(w.codeV2)
                                        }
                                    }
                                    pop()
                                }
                            }
                        }
                    }

                    var lineLayout by remember(pageNum, lineIdx) { mutableStateOf<TextLayoutResult?>(null) }
                    var lineAutoScale by remember(pageNum, lineIdx, baseFontSp) { mutableFloatStateOf(1f) }
                    val latestLineAnn by rememberUpdatedState(lineAnnotated)
                    val latestLineLayout by rememberUpdatedState(lineLayout)
                    val latestLineWords by rememberUpdatedState(lineWords)

                    Text(
                        text = lineAnnotated,
                        color = effectiveInkColor,
                        fontSize = (baseFontSp * lineAutoScale).sp,
                        fontFamily = activeQcfFont,
                        maxLines = 1,
                        softWrap = false,
                        textAlign = TextAlign.Center,
                        onTextLayout = { lr ->
                            lineLayout = lr
                            if (lr.didOverflowWidth && lineAutoScale > 0.72f) {
                                lineAutoScale = (lineAutoScale * 0.93f).coerceAtLeast(0.72f)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .pointerInput(pageNum, lineIdx) {
                                detectTapGestures(
                                    onTap = { pos ->
                                        val lr = latestLineLayout
                                        val ann = latestLineAnn
                                        if (lr != null && ann.isNotEmpty()) {
                                            val rawOff = lr.getOffsetForPosition(pos)
                                            val safeOff = rawOff.coerceIn(0, (ann.length - 1).coerceAtLeast(0))
                                            if (latestHideForTest) {
                                                val hifzAyah = ann.getStringAnnotations("AYAH_N", safeOff, safeOff).firstOrNull()?.item?.toIntOrNull()
                                                    ?: ann.getStringAnnotations("AYAH_NUM", safeOff, safeOff).firstOrNull()?.item?.toIntOrNull()
                                                    ?: latestLineWords.firstOrNull()?.ayahNum
                                                if (hifzAyah != null) {
                                                    latestOnHifzAyahTap?.invoke(hifzAyah)
                                                    return@detectTapGestures
                                                }
                                            }
                                            val numHit = ann.getStringAnnotations("AYAH_NUM", safeOff, safeOff).firstOrNull()
                                            if (numHit != null) {
                                                numHit.item.toIntOrNull()?.let { latestOnNumTap(it) }
                                                return@detectTapGestures
                                            }
                                            val gharibHit = ann.getStringAnnotations("GHARIB", safeOff, safeOff).firstOrNull()
                                                ?: ann.getStringAnnotations("GHARIB", (safeOff - 1).coerceAtLeast(0), safeOff).firstOrNull()
                                            if (gharibHit != null) {
                                                val parts = gharibHit.item.split("||", limit = 2)
                                                if (parts.size == 2) {
                                                    latestOnGharibTap(parts[0], parts[1])
                                                    return@detectTapGestures
                                                }
                                            }
                                        }
                                        latestOnPlainTap()
                                    },
                                    onLongPress = { pos ->
                                        val lr = latestLineLayout
                                        val ann = latestLineAnn
                                        val lw = latestLineWords
                                        val fracY = ((lineIdx + 0.5f) / totalLinesCount.toFloat()).coerceIn(0.08f, 0.92f)
                                        var hitAyahNum: Int? = null
                                        if (lr != null && ann.isNotEmpty()) {
                                            val rawOff = lr.getOffsetForPosition(pos)
                                            val safeOff = rawOff.coerceIn(0, (ann.length - 1).coerceAtLeast(0))
                                            hitAyahNum = ann.getStringAnnotations("AYAH_N", safeOff, safeOff).firstOrNull()?.item?.toIntOrNull()
                                                ?: ann.getStringAnnotations("AYAH_NUM", safeOff, safeOff).firstOrNull()?.item?.toIntOrNull()
                                                ?: ann.getStringAnnotations("AYAH_N", (safeOff - 1).coerceAtLeast(0), (safeOff + 1).coerceAtMost(ann.length)).firstOrNull()?.item?.toIntOrNull()
                                        }
                                        if (hitAyahNum == null && lw.isNotEmpty()) {
                                            val rtlFrac = (1f - (pos.x / size.width.toFloat().coerceAtLeast(1f))).coerceIn(0f, 0.999f)
                                            hitAyahNum = lw[(rtlFrac * lw.size).toInt().coerceIn(0, lw.lastIndex)].ayahNum
                                        }
                                        val finalAyahNum = hitAyahNum ?: lw.firstOrNull()?.ayahNum ?: 1
                                        val idx = latestAyahs.indexOfFirst { it.ayahNumber == finalAyahNum }.takeIf { it >= 0 } ?: 0
                                        latestOnLongPressWithNum?.invoke(idx, finalAyahNum, fracY)
                                            ?: latestOnLongPress(idx, fracY)
                                    }
                                )
                            }
                    )
                }
                }
            }
        }
    } else {
        // احتياطي نظيف في حال عدم تضمين أصول QCF2 بعد
        val fallbackAnn = remember(ayahs, highlightedAyahIdx, isParchment) {
            buildAnnotatedString {
                ayahs.forEachIndexed { aIdx, ayah ->
                    val bg = if (aIdx == highlightedAyahIdx) highlightBg else Color.Unspecified
                    val clean = SakinaQcf4FontManager.sanitizeFallbackUthmani(ayah.styledText.text)
                    pushStringAnnotation(tag = "AYAH_IDX", annotation = aIdx.toString())
                    withStyle(SpanStyle(background = bg)) { append(clean) }
                    withStyle(SpanStyle(color = endMarkerColor, background = bg, fontWeight = FontWeight.Bold)) {
                        append(" ۝${SakinaQcf4FontManager.toArabicIndicDigits(ayah.ayahNumber)} ")
                    }
                    pop()
                }
            }
        }
        Column(
            modifier = modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (!surahStartName.isNullOrBlank()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(1f)
                        .height(54.dp)
                        .padding(bottom = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = ornateTheme.surahBannerRes),
                        contentDescription = surahStartName,
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier.fillMaxSize()
                    )
                    Text(
                        text = if (surahStartName.startsWith("سورة")) surahStartName else "سُورَةُ $surahStartName",
                        color = ornateTheme.textOnCream,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = headingFontFamily,
                        maxLines = 1
                    )
                }
                if (pageNum != 1 && pageNum != 187) {
                    Text(
                        text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                        color = pageTextColor,
                        fontSize = (18.5f * fontScale).sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = fallbackFontFamily,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp)
                    )
                }
            }
            Text(
                text = fallbackAnn,
            color = pageTextColor,
            fontSize = (20f * fontScale).sp,
            lineHeight = (34f * fontScale * lineSpacingScale).sp,
            fontFamily = fallbackFontFamily,
            textAlign = TextAlign.Justify,
            modifier = modifier
                .fillMaxWidth()
                .alpha(if (hideAyahsForTest) 0.06f else 1f)
                .pointerInput(pageNum) {
                    detectTapGestures(onTap = { latestOnPlainTap() })
                }
            )
        }
    }
}
