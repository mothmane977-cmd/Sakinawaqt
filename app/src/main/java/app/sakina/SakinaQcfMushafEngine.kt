package app.sakina

import android.content.Context
import android.graphics.Typeface
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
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
import androidx.compose.ui.unit.sp

/**
 * محرك المصحف التفاعلي المتجه (QCF4 + الخط العثماني — v87):
 * - يقرأ خط مجمع الملك فهد UthmanicHafs.ttf من assets/qcf4/ تلقائياً
 * - يعالج تسلسل الألف الخنجرية (ٰ) لمنع ظهور الدائرة المنقطة ◌ نهائياً على أي جهاز أو خط
 * - يستخدم rememberUpdatedState داخل pointerInput لضمان دقة 100% في تظليل الآية المختارة وشرح غريب القرآن
 */
object SakinaQcf4FontManager {
    private val cache = mutableMapOf<Int, FontFamily?>()
    private val loadedFlag = mutableMapOf<Int, Boolean>()

    fun fontFamilyForPage(ctx: Context, pageNum: Int, fallback: FontFamily): Pair<FontFamily, Boolean> {
        val bucket = ((pageNum - 1) / 13) + 1
        val cached = cache[bucket]
        if (cached != null) return cached to (loadedFlag[bucket] ?: false)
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
                    loadedFlag[bucket] = true
                    return ff to true
                }
            } catch (_: Exception) {}
        }
        loadedFlag[bucket] = false
        return fallback to false
    }

    /** v89: منع ظهور الدائرة المنقطة نهائياً؛ إذا لم يكن الخط العثماني محمّلاً نُبدّل الألف الخنجرية بألف صافية */
    fun sanitizeUthmaniForRendering(raw: String, hasUthmanicFont: Boolean): String {
        var s = raw
            .replace("\u064E\u0670", "\u0670")
            .replace("\u0670\u064E", "\u0670")
            .replace("\u0653\u0670", "\u0670")
            .replace("\u0670\u0653", "\u0670")
            .replace("\u06DF", "")
            .replace("\u06E0", "")
            .replace("\u06E1", "")
        if (!hasUthmanicFont) {
            s = s
                .replace("\u0670", "\u0627")
                .replace("\u0671", "\u0627")
        }
        return s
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
    val (activeFont, hasUthmanicFont) = remember(pageNum, fallbackFontFamily) {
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
                val rawText = SakinaQcf4FontManager.sanitizeUthmaniForRendering(ayah.styledText.text, hasUthmanicFont)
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

    // v87: استخدام rememberUpdatedState لضمان قراءة أحدث نص وأحدث تخطيط عند اللمس أو الضغط المطوّل
    val latestAnnotated by rememberUpdatedState(annotated)
    val latestLayout by rememberUpdatedState(layoutResult)
    val latestAyahCount by rememberUpdatedState(ayahs.size)
    val latestOnLongPress by rememberUpdatedState(onAyahLongPress)
    val latestOnNumTap by rememberUpdatedState(onAyahNumberTap)
    val latestOnGharibTap by rememberUpdatedState(onGharibWordTap)
    val latestOnPlainTap by rememberUpdatedState(onPlainTap)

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
            .pointerInput(pageNum) {
                detectTapGestures(
                    onTap = { pos ->
                        val lr = latestLayout
                        val ann = latestAnnotated
                        if (lr != null) {
                            val offset = lr.getOffsetForPosition(pos).coerceIn(0, ann.length)
                            val numHit = ann.getStringAnnotations("AYAH_NUM", offset, offset).firstOrNull()
                            if (numHit != null) {
                                numHit.item.toIntOrNull()?.let { latestOnNumTap(it) }
                                return@detectTapGestures
                            }
                            val gharibHit = ann.getStringAnnotations("GHARIB", offset, offset).firstOrNull()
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
                        val lr = latestLayout
                        val ann = latestAnnotated
                        val fracY = (pos.y / size.height.toFloat().coerceAtLeast(1f)).coerceIn(0.08f, 0.92f)
                        if (lr != null) {
                            val offset = lr.getOffsetForPosition(pos).coerceIn(0, ann.length)
                            val ayahHit = ann.getStringAnnotations("AYAH_IDX", offset, offset).firstOrNull()
                            val idx = ayahHit?.item?.toIntOrNull()
                                ?: (fracY * latestAyahCount.coerceAtLeast(1)).toInt().coerceIn(0, (latestAyahCount - 1).coerceAtLeast(0))
                            latestOnLongPress(idx, fracY)
                        } else {
                            val idx = (fracY * latestAyahCount.coerceAtLeast(1)).toInt().coerceIn(0, (latestAyahCount - 1).coerceAtLeast(0))
                            latestOnLongPress(idx, fracY)
                        }
                    }
                )
            }
    )
}
