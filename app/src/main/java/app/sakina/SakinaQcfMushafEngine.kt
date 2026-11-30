package app.sakina

import android.content.Context
import android.graphics.Typeface
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.InlineTextContent
import androidx.compose.foundation.text.appendInlineContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.PlaceholderVerticalAlign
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
 * محرك المصحف التفاعلي المتجه (v90):
 * - يزيل الدائرة المنقطة نهائياً في جميع الحالات بتنظيف الألف الخنجرية وعلامات التشكيل المتعارضة دائماً
 * - يعرض سطور الصفحة بمحاذاة كاملة (Justify) متناسقة ملء الشاشة
 * - يزخرف أرقام الآيات داخل أوسمة دائرية زمردية-ذهبية (InlineTextContent) بأرقام عربية مشرقية
 * - يلوّن ألفاظ غريب القرآن وتنبثق بطاقة الشرح فور لمس الكلمة
 */
object SakinaQcf4FontManager {
    private val cache = mutableMapOf<Int, FontFamily?>()

    fun fontFamilyForPage(ctx: Context, pageNum: Int, fallback: FontFamily): FontFamily {
        val bucket = ((pageNum - 1) / 13) + 1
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

    /** v90: تنظيف دائم وشامل يمنع ظهور الدائرة المنقطة ◌ بنسبة 100% بغض النظر عن الخط المحمّل */
    fun sanitizeUthmaniForRendering(raw: String): String {
        return raw
            .replace("\u064E\u0670", "\u0627")
            .replace("\u0670\u064E", "\u0627")
            .replace("\u0653\u0670", "\u0627")
            .replace("\u0670\u0653", "\u0627")
            .replace("\u0670", "\u0627")
            .replace("\u0671", "\u0627")
            .replace("\u06DF", "")
            .replace("\u06E0", "")
            .replace("\u06E1", "")
            .replace("\u06E2", "")
            .replace("\u06E3", "")
            .replace("\u06E4", "")
            .replace("\u06E5", "")
            .replace("\u06E6", "")
            .replace("\u06E7", "")
            .replace("\u06E8", "")
            .replace("\u06EA", "")
            .replace("\u06EB", "")
            .replace("\u06EC", "")
            .replace("\u06ED", "")
    }

    fun toArabicIndicDigits(num: Int): String {
        val arabicDigits = charArrayOf('٠', '١', '٢', '٣', '٤', '٥', '٦', '٧', '٨', '٩')
        return num.toString().map { ch ->
            if (ch in '0'..'9') arabicDigits[ch - '0'] else ch
        }.joinToString("")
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
    val activeFont = remember(pageNum, fallbackFontFamily) {
        SakinaQcf4FontManager.fontFamilyForPage(ctx, pageNum, fallbackFontFamily)
    }

    val gharibColor = if (isParchment) Color(0xFF0E7C66) else Color(0xFF4DE0A5)
    val highlightBg = if (isParchment) Color(0x360E7C66) else Color(0x55D4AF37)

    val annotated = remember(ayahs, isParchment, highlightedAyahIdx) {
        buildAnnotatedString {
            ayahs.forEachIndexed { aIdx, ayah ->
                val isHl = aIdx == highlightedAyahIdx
                val bg = if (isHl) highlightBg else Color.Unspecified
                val rawText = SakinaQcf4FontManager.sanitizeUthmaniForRendering(ayah.styledText.text)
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

                // وسام رقم الآية المزخرف المدمج داخل السطر
                withStyle(SpanStyle(background = bg)) { append(" ") }
                appendInlineContent("ayah_${ayah.ayahNumber}", "﴿${ayah.ayahNumber}﴾")
                withStyle(SpanStyle(background = bg)) { append(" ") }
            }
        }
    }

    val charCount = annotated.length
    val autoFontSp = when {
        charCount < 260 -> 26.5f
        charCount < 460 -> 22.5f
        charCount < 680 -> 20.0f
        charCount < 920 -> 18.0f
        else -> 16.5f
    }
    val autoLineSp = when {
        charCount < 260 -> 48f
        charCount < 460 -> 40f
        charCount < 680 -> 35f
        charCount < 920 -> 31f
        else -> 28f
    }
    val badgeSizeSp = (autoFontSp * 1.18f * fontScale).coerceIn(20f, 34f)

    val latestOnNumTap by rememberUpdatedState(onAyahNumberTap)
    val inlineContentMap = remember(ayahs, bookmarkedAyahNum, isParchment, badgeSizeSp) {
        ayahs.associate { ayah ->
            val aNum = ayah.ayahNumber
            val isBm = bookmarkedAyahNum == aNum
            "ayah_$aNum" to InlineTextContent(
                placeholder = Placeholder(
                    width = badgeSizeSp.sp,
                    height = badgeSizeSp.sp,
                    placeholderVerticalAlign = PlaceholderVerticalAlign.TextCenter
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                        .background(
                            if (isBm) Brush.radialGradient(listOf(Color(0xFF147A5E), Color(0xFF0A3D2F)))
                            else Brush.radialGradient(
                                if (isParchment) listOf(Color(0xFFE6F3EE), Color(0xFFC5E3D8))
                                else listOf(Color(0xFF114738), Color(0xFF06211A))
                            )
                        )
                        .border(
                            width = if (isBm) 1.4.dp else 1.0.dp,
                            color = if (isBm) SakinaLuxuryColors.SoftGoldGlow else Color(0xFF0E7C66),
                            shape = CircleShape
                        )
                        .clickable { latestOnNumTap(aNum) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = SakinaQcf4FontManager.toArabicIndicDigits(aNum),
                        color = if (isBm) SakinaLuxuryColors.SoftGoldGlow else if (isParchment) Color(0xFF0A4737) else SakinaLuxuryColors.SoftGoldGlow,
                        fontSize = (badgeSizeSp * 0.44f).sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                }
            }
        }
    }

    var layoutResult by remember(pageNum) { mutableStateOf<TextLayoutResult?>(null) }

    val latestAnnotated by rememberUpdatedState(annotated)
    val latestLayout by rememberUpdatedState(layoutResult)
    val latestAyahCount by rememberUpdatedState(ayahs.size)
    val latestOnLongPress by rememberUpdatedState(onAyahLongPress)
    val latestOnGharibTap by rememberUpdatedState(onGharibWordTap)
    val latestOnPlainTap by rememberUpdatedState(onPlainTap)

    Text(
        text = annotated,
        inlineContent = inlineContentMap,
        color = pageTextColor,
        fontSize = (autoFontSp * fontScale).sp,
        lineHeight = (autoLineSp * fontScale * lineSpacingScale).sp,
        fontFamily = activeFont,
        textAlign = if (pageNum <= 2) TextAlign.Center else TextAlign.Justify,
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
