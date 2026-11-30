package app.sakina

import android.content.Context
import android.graphics.Typeface
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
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

/**
 * محرك المصحف التفاعلي المتجه (QCF4 + الخط العثماني — v86):
 * - يقرأ خطوط QCF4 من assets/qcf4/ تلقائياً إن تم تضمينها عبر GitHub Actions، ويعمل بسلاسة بالخط العثماني المدمج كاحتياطي
 * - يظلّل الآية المختارة بدقة 100% من أول حرف حتى رقمها ﴿X﴾
 * - يلوّن ألفاظ غريب القرآن باللون الزمردي/السماوي وتظهر فقاعة الشرح فوراً عند لمس الكلمة
 * - النقر على رقم الآية ﴿X﴾ يضع أو يلغي علامة التوقف مباشرةً
 */
object SakinaQcf4FontManager {
    private val cache = mutableMapOf<Int, FontFamily?>()

    fun fontFamilyForPage(ctx: Context, pageNum: Int, fallback: FontFamily): FontFamily {
        val bucket = ((pageNum - 1) / 13) + 1 // 47 ملف خط تغطي 604 صفحة
        val cached = cache[bucket]
        if (cached != null) return cached
        val candidates = listOf(
            "qcf4/QCF4_%03d.ttf".format(bucket),
            "qcf4/QCF4_%02d.ttf".format(bucket),
            "qcf4/p%d.ttf".format(pageNum),
            "qcf4/UthmanicHafs.ttf"
        )
        for (assetPath in candidates) {
            try {
                val tf = Typeface.createFromAsset(ctx.assets, assetPath)
                if (tf != null) {
                    val ff = FontFamily(tf)
                    cache[bucket] = ff
                    return ff
                }
            } catch (_: Exception) {}
        }
        return fallback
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
        "الخناس" to "الذي يتأخر ويختفي عند ذكر الله تعالى."
    )

    fun lookup(rawWord: String): String? {
        val norm = normalize(rawWord)
        if (norm.length < 3) return null
        entries[norm]?.let { return it }
        // مطابقة مع إزالة حرف العطف (و / ف / ب / ل) في بداية الكلمة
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
    modifier: Modifier = Modifier
) {
    val ctx = LocalContext.current
    val activeFont = remember(pageNum, fallbackFontFamily) {
        SakinaQcf4FontManager.fontFamilyForPage(ctx, pageNum, fallbackFontFamily)
    }

    val gharibColor = if (isParchment) Color(0xFF0E7C66) else Color(0xFF4DE0A5)
    val ayahNumColor = if (isParchment) Color(0xFF9C762F) else SakinaOrbitalColors.SoftGoldGlow
    val bookmarkedNumBg = Color(0x551EE3A8)
    val highlightBg = Color(0x58D4AF37)

    val annotated = remember(ayahs, isParchment, highlightedAyahIdx, bookmarkedAyahNum) {
        buildAnnotatedString {
            ayahs.forEachIndexed { aIdx, ayah ->
                val isHl = aIdx == highlightedAyahIdx
                val bg = if (isHl) highlightBg else Color.Unspecified
                val rawText = ayah.styledText.text
                val words = rawText.split(" ")

                pushStringAnnotation(tag = "AYAH_IDX", annotation = aIdx.toString())
                words.forEachIndexed { wIdx, word ->
                    val meaning = SakinaGharibDictionary.lookup(word)
                    if (meaning != null) {
                        pushStringAnnotation(tag = "GHARIB", annotation = "$word||$meaning")
                        withStyle(
                            SpanStyle(
                                color = gharibColor,
                                background = bg,
                                fontWeight = FontWeight.Bold,
                                textDecoration = TextDecoration.Underline
                            )
                        ) {
                            append(word)
                        }
                        pop()
                    } else {
                        withStyle(SpanStyle(background = bg)) {
                            append(word)
                        }
                    }
                    if (wIdx < words.lastIndex) {
                        withStyle(SpanStyle(background = bg)) { append(" ") }
                    }
                }
                pop()

                // رقم الآية القابل للنقر المباشر لحفظ أو إلغاء علامة التوقف
                val isBm = bookmarkedAyahNum == ayah.ayahNumber
                pushStringAnnotation(tag = "AYAH_NUM", annotation = ayah.ayahNumber.toString())
                withStyle(
                    SpanStyle(
                        color = ayahNumColor,
                        background = if (isBm) bookmarkedNumBg else bg,
                        fontWeight = FontWeight.Bold
                    )
                ) {
                    append(" ﴿${ayah.ayahNumber}﴾ ")
                }
                pop()
            }
        }
    }

    val charCount = annotated.length
    val autoFontSp = when {
        charCount < 280 -> 25f
        charCount < 480 -> 21f
        charCount < 700 -> 18.5f
        charCount < 950 -> 16.5f
        else -> 15f
    }
    val autoLineSp = when {
        charCount < 280 -> 44f
        charCount < 480 -> 36f
        charCount < 700 -> 31f
        charCount < 950 -> 27f
        else -> 24f
    }

    var layoutResult by remember(pageNum) { mutableStateOf<TextLayoutResult?>(null) }

    Text(
        text = annotated,
        color = pageTextColor,
        fontSize = (autoFontSp * fontScale).sp,
        lineHeight = (autoLineSp * fontScale * lineSpacingScale).sp,
        fontFamily = activeFont,
        textAlign = TextAlign.Center,
        onTextLayout = { layoutResult = it },
        modifier = modifier
            .fillMaxWidth()
            .alpha(if (hideAyahsForTest) 0.06f else 1f)
            .pointerInput(pageNum, ayahs) {
                detectTapGestures(
                    onTap = { pos ->
                        val lr = layoutResult
                        if (lr != null) {
                            val offset = lr.getOffsetForPosition(pos)
                            val numHit = annotated.getStringAnnotations("AYAH_NUM", offset, offset).firstOrNull()
                            if (numHit != null) {
                                numHit.item.toIntOrNull()?.let { onAyahNumberTap(it) }
                                return@detectTapGestures
                            }
                            val gharibHit = annotated.getStringAnnotations("GHARIB", offset, offset).firstOrNull()
                            if (gharibHit != null) {
                                val parts = gharibHit.item.split("||", limit = 2)
                                if (parts.size == 2) {
                                    onGharibWordTap(parts[0], parts[1])
                                    return@detectTapGestures
                                }
                            }
                        }
                        onPlainTap()
                    },
                    onLongPress = { pos ->
                        val lr = layoutResult
                        val fracY = (pos.y / size.height.toFloat().coerceAtLeast(1f)).coerceIn(0.08f, 0.92f)
                        if (lr != null) {
                            val offset = lr.getOffsetForPosition(pos)
                            val ayahHit = annotated.getStringAnnotations("AYAH_IDX", offset, offset).firstOrNull()
                            val idx = ayahHit?.item?.toIntOrNull()
                                ?: (fracY * ayahs.size.coerceAtLeast(1)).toInt().coerceIn(0, (ayahs.lastIndex).coerceAtLeast(0))
                            onAyahLongPress(idx, fracY)
                        } else {
                            val idx = (fracY * ayahs.size.coerceAtLeast(1)).toInt().coerceIn(0, (ayahs.lastIndex).coerceAtLeast(0))
                            onAyahLongPress(idx, fracY)
                        }
                    }
                )
            }
    )
}
