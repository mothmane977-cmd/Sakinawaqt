package app.sakina
import androidx.compose.ui.unit.IntOffset
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.awaitEachGesture
import kotlin.math.sin
import kotlin.math.cos
import kotlin.math.PI
import kotlin.math.abs
import android.widget.Toast
import android.content.Intent
import android.content.ClipboardManager
import android.content.ClipData
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.Spring

import android.content.Context

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import android.media.MediaPlayer
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.ui.graphics.Shadow
import java.net.URLEncoder
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import androidx.compose.material3.LinearProgressIndicator
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import java.io.BufferedInputStream
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.util.zip.ZipInputStream
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.runtime.collectAsState
import kotlinx.coroutines.delay
import android.content.pm.ActivityInfo
import android.app.Activity
import androidx.compose.ui.draw.alpha
import androidx.compose.foundation.gestures.detectTransformGestures
import kotlin.math.roundToInt
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalView

// ============================================================================
// 1. نماذج البيانات، الروايات، التجويد/أصول ورش، وحالة الصوت الدائم
// ============================================================================
enum class QuranRiwayah {
    HAFS,
    WARSH
}

enum class QuranSubSection(val labelAr: String) {
    MUSHAF("مصحفي"),
    KHATMAH("ختمتي"),
    RECITATION("التلاوة"),
    TADABBUR("التدبّر")
}

enum class QuranIndexTab {
    SURAHS,
    JUZS,
    HIZBS,
    PAGES
}

enum class SurahAudioStatus {
    DOWNLOADED,     // مخزّنة في filesDir وجاهزة أوفلاين للأبد
    DOWNLOADING,    // قيد التحميل مع نسبة مئوية
    NOT_DOWNLOADED  // غير محمّلة (تظهر حجم الملف بالميجابايت)
}

enum class QuranReaderTheme {
    WARM_PARCHMENT,
    NIGHT_EMERALD
}

enum class TajweedRuleType(val arabicTitle: String, val explanation: String, val color: Color) {
    MADD("المدّ", "إطالة الصوت بحرف المدّ بمقدار 2 أو 4 أو 6 حركات حسب نوعه.", Color(0xFFC62828)),
    GHUNNAH("الغنة والإخفاء", "صوت لذيذ يخرج من الخيشوم بمقدار حركتين عند النون والميم.", Color(0xFF1B8A5A)),
    QALQALAH("القلقلة", "اضطراب الحرف الساكن (قطب جد) عند النطق به ليُسمع له نبرة.", Color(0xFF1565C0)),
    SILENT("صامت / همزة وصل", "حرف يُكتب ولا يُلفظ عند الوصل مثل همزة الوصل واللام الشمسية.", Color(0xFF8D8D8D))
}

enum class WarshUsulRule(val arabicTitle: String, val explanation: String) {
    BADAL("مدّ البدل", "يمدّ ورش مدّ البدل (مثل: آمَنُوا) بالقصر 2 أو التوسط 4 أو الإشباع 6 حركات."),
    TAQLIL("التقليل / الإمالة", "إمالة الألف نحو الياء في ذوات الياء ورؤوس الآي بنطق منضبط."),
    NAQL("النقل", "نقل حركة الهمزة إلى الساكن الصحيح قبلها وحذف الهمزة (مثل: قَدَ افْلَحَ)."),
    TAGHLIZ_LAM("تغليظ اللام", "تفخيم اللام المفتوحة إذا سبقها صاد أو طاء أو ظاء مفتوحة أو ساكنة."),
    TARQIQ_RA("ترقيق الراء", "ترقيق الراء المفتوحة أو المضمومة إذا سبقتها كسرة لازمة أو ياء ساكنة.")
}

data class SurahAudioItem(
    val number: Int,
    val arabicName: String,
    val localizedName: String,
    val revelationType: String,
    val ayahCount: Int,
    val startPage: Int,
    val audioSizeMb: Float,
    val audioStatus: SurahAudioStatus = SurahAudioStatus.NOT_DOWNLOADED,
    val downloadProgress: Float = 0f
)

data class QuranDivisionItem(
    val number: Int,
    val title: String,
    val subtitle: String,
    val startPage: Int
)

data class MushafAyahUi(
    val ayahNumber: Int,
    val styledText: AnnotatedString
)

data class QuranAudioPlayerState(
    val selectedSurahNumber: Int = 2,
    val selectedSurahName: String = "سورة البقرة",
    val reciterName: String = "مشاري العفاسي",
    val audioStatus: SurahAudioStatus = SurahAudioStatus.NOT_DOWNLOADED,
    val audioSizeMb: Float = 48.2f,
    val downloadProgress: Float = 0f,
    val isPlaying: Boolean = false,
    val currentPositionSec: Int = 6,
    val totalDurationSec: Int = 272,
    val playbackSpeed: Float = 1.0f,
    val isRepeatEnabled: Boolean = false,
    val isSleepTimerActive: Boolean = false
)

data class SakinaQuranStrings(
    val screenTitle: String = "القرآن الكريم",
    val hafsLabel: String = "حفص عن عاصم",
    val warshLabel: String = "ورش عن نافع",
    val hafsShort: String = "حفص",
    val warshShort: String = "ورش",
    val searchPlaceholder: String = "ابحث عن اسم السورة أو رقمها...",
    val lastReadFormat: String = "آخر قراءة: %s · ص %d / %d",
    val resumeLabel: String = "متابعة",
    val tabSurahs: String = "السور (114)",
    val tabJuzs: String = "الأجزاء (30)",
    val tabHizbs: String = "الأحزاب (60)",
    val offlineReadyLabel: String = "أوفلاين ✓",
    val downloadFormat: String = "تحميل · %.1f MB",
    val mbFormat: String = "%.1f MB",
    val tajweedLabel: String = "التجويد",
    val warshUsulLabel: String = "أصول ورش",
    val prevPageLabel: String = "السابقة",
    val nextPageLabel: String = "التالية",
    val pageCounterFormat: String = "%d / %d",
    val backDesc: String = "رجوع",
    val themeToggleDesc: String = "تبديل مظهر الصفحة",
    val speedFormat: String = "%.1fx",
    val skipBackwardLabel: String = "-10s",
    val skipForwardLabel: String = "+10s",
    val longPressDeleteHint: String = "اضغط مطولاً على السورة المحمّلة لحذفها"
)

data class SakinaQuranScreenState(
    val riwayah: QuranRiwayah = QuranRiwayah.HAFS,
    val indexTab: QuranIndexTab = QuranIndexTab.SURAHS,
    val searchQuery: String = "",
    val lastReadSurahName: String = "سورة البقرة",
    val lastReadPage: Int = 2,
    val totalPages: Int = 604,
    val quickSurahs: List<SurahAudioItem> = emptyList(),
    val surahs: List<SurahAudioItem> = emptyList(),
    val juzs: List<QuranDivisionItem> = emptyList(),
    val hizbs: List<QuranDivisionItem> = emptyList(),
    val isReaderOpen: Boolean = false,
    val currentReaderSurah: String = "سورة البقرة",
    val currentReaderPage: Int = 2,
    val currentPageAyahs: List<MushafAyahUi> = emptyList(),
    val isTajweedEnabled: Boolean = true,
    val readerTheme: QuranReaderTheme = QuranReaderTheme.WARM_PARCHMENT,
    val player: QuranAudioPlayerState = QuranAudioPlayerState()
)

// ============================================================================
// 2. شاشة القرآن الكريم الموحدة (بوابة الفهرس + القارئ المضيء + المشغّل التفاعلي)
// ============================================================================
@Composable
fun SakinaLuminousQuranScreen(
    state: SakinaQuranScreenState,
    strings: SakinaQuranStrings = SakinaQuranStrings(),
    dockStrings: SakinaHomeStrings = SakinaHomeStrings(),
    headingFontFamily: FontFamily = FontFamily.Default,
    bodyFontFamily: FontFamily = FontFamily.Default,
    quranFontFamily: FontFamily = FontFamily.Serif,
    selectedTabIndex: Int = 2,
    showBottomDock: Boolean = false,
    hostBottomBarReserve: Dp = 82.dp,
    onReaderActiveChanged: (Boolean) -> Unit = {},
    onRiwayahChange: (QuranRiwayah) -> Unit = {},
    onIndexTabChange: (QuranIndexTab) -> Unit = {},
    onSearchQueryChange: (String) -> Unit = {},
    onOpenPageClick: (Int) -> Unit = {},
    onResumeClick: () -> Unit = {},
    onSurahSelected: (SurahAudioItem) -> Unit = {},
    onDivisionSelected: (QuranDivisionItem) -> Unit = {},
    onCloseReader: () -> Unit = {},
    onToggleTajweed: () -> Unit = {},
    onToggleReaderTheme: () -> Unit = {},
    onPageChanged: (Int) -> Unit = {},
    onPlayPauseClick: () -> Unit = {},
    onDownloadSurahClick: (Int) -> Unit = {},
    onDeleteDownloadedSurah: (Int) -> Unit = {},
    onSeekToSec: (Int) -> Unit = {},
    onSkipBySec: (Int) -> Unit = {},
    onCycleSpeedClick: () -> Unit = {},
    onToggleRepeatClick: () -> Unit = {},
    onSleepTimerClick: () -> Unit = {},
    onReciterClick: () -> Unit = {},
    isCurrentPageBookmarked: Boolean = false,
    onToggleBookmark: () -> Unit = {},
    pageAyahsProvider: (Int) -> List<MushafAyahUi> = { state.currentPageAyahs },
    onTabSelected: (Int) -> Unit = {}
) {
    val hostView = LocalView.current
    DisposableEffect(state.isReaderOpen) {
        hostView.keepScreenOn = state.isReaderOpen
        onDispose { hostView.keepScreenOn = false }
    }
    val haptic = LocalHapticFeedback.current
    var isPlayerExpanded by remember { mutableStateOf(false) }
    var isReaderPlayerVisible by remember { mutableStateOf(false) }
    var readerBarsVisible by remember { mutableStateOf(true) }
    var activeHifzSession by remember { mutableStateOf<HifzSessionConfig?>(null) }
    LaunchedEffect(state.isReaderOpen) {
        onReaderActiveChanged(state.isReaderOpen)
        if (state.isReaderOpen) {
            readerBarsVisible = true
            isReaderPlayerVisible = false
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SakinaLuxuryPalette.ObsidianNavy)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        SakinaAmbientLuxuryBackdrop(showGeometricPattern = true, showStarDust = true)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = if (state.isReaderOpen) 0.dp else 14.dp)
                .padding(
                    top = if (state.isReaderOpen) 0.dp else 10.dp,
                    bottom = if (state.isReaderOpen) 0.dp else if (!showBottomDock) hostBottomBarReserve else 0.dp
                )
        ) {
            if (!state.isReaderOpen) {
                QuranIndexPortalContent(
                    state = state,
                    strings = strings,
                    headingFontFamily = headingFontFamily,
                    bodyFontFamily = bodyFontFamily,
                    modifier = Modifier.weight(1f),
                    onRiwayahChange = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onRiwayahChange(it)
                    },
                    onIndexTabChange = onIndexTabChange,
                    onSearchQueryChange = onSearchQueryChange,
                    onResumeClick = onResumeClick,
                    onOpenPageClick = onOpenPageClick,
                    onReciterClick = onReciterClick,
                    onExpandPlayerClick = { isPlayerExpanded = true },
                    pageAyahsProvider = pageAyahsProvider,
                    onStartHifzSession = { cfg ->
                        activeHifzSession = cfg
                        onOpenPageClick(cfg.startPage)
                    },
                    onSurahSelected = { surah ->
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSurahSelected(surah)
                    },
                    onDivisionSelected = onDivisionSelected,
                    onDownloadSurahClick = onDownloadSurahClick,
                    onDeleteDownloadedSurah = { surahNum ->
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        onDeleteDownloadedSurah(surahNum)
                    }
                )
            } else {
                QuranMushafReaderContent(
                    state = state,
                    strings = strings,
                    headingFontFamily = headingFontFamily,
                    bodyFontFamily = bodyFontFamily,
                    quranFontFamily = quranFontFamily,
                    modifier = Modifier.weight(1f),
                    onCloseReader = onCloseReader,
                    onRiwayahToggle = {
                        val next = if (state.riwayah == QuranRiwayah.HAFS) QuranRiwayah.WARSH else QuranRiwayah.HAFS
                        onRiwayahChange(next)
                    },
                    onToggleTajweed = onToggleTajweed,
                    onToggleReaderTheme = onToggleReaderTheme,
                    isCurrentPageBookmarked = isCurrentPageBookmarked,
                    onToggleBookmark = onToggleBookmark,
                    barsVisible = readerBarsVisible,
                    onToggleBars = { readerBarsVisible = !readerBarsVisible },
                    onListenAyah = {
                        isReaderPlayerVisible = true
                        if (!state.player.isPlaying) onPlayPauseClick()
                    },
                    activeHifzSession = activeHifzSession,
                    onEndHifzSession = { activeHifzSession = null },
                    pageAyahsProvider = pageAyahsProvider,
                    onPageChanged = onPageChanged
                )
            }

            if (!state.isReaderOpen) {
                Spacer(modifier = Modifier.height(2.dp))
                KineticWaveMiniPlayer(
                    player = state.player,
                    strings = strings,
                    bodyFontFamily = bodyFontFamily,
                    onExpandClick = { isPlayerExpanded = true },
                    onPlayPauseClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onPlayPauseClick()
                    },
                    onDownloadClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        onDownloadSurahClick(state.player.selectedSurahNumber)
                    }
                )
            }

            if (showBottomDock && !state.isReaderOpen) {
                Spacer(modifier = Modifier.height(8.dp))
                LiquidDynamicDock(
                    selectedIndex = selectedTabIndex,
                    strings = dockStrings,
                    bodyFontFamily = bodyFontFamily,
                    onTabSelected = onTabSelected
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
        }

        // المشغّل الصوتي الفاخر ذو الإطار الماسي: لا يظهر عند لمس الصفحة أو التفسير؛ يفتح فقط عند «استماع» أو توسيع المشغّل المصغّر
        AnimatedVisibility(
            visible = isPlayerExpanded || (state.isReaderOpen && isReaderPlayerVisible),
            enter = fadeIn(tween(220)) + slideInVertically(tween(260)) { it / 2 },
            exit = fadeOut(tween(180)) + slideOutVertically(tween(220)) { it / 2 },
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            ExpandedLuxuryAudioOverlay(
                player = state.player,
                bottomReserve = if (state.isReaderOpen) 4.dp else if (!showBottomDock) hostBottomBarReserve else 0.dp,
                dimBackground = !state.isReaderOpen,
                strings = strings,
                headingFontFamily = headingFontFamily,
                bodyFontFamily = bodyFontFamily,
                onDismiss = {
                    if (state.isReaderOpen) isReaderPlayerVisible = false
                    else isPlayerExpanded = false
                },
                onPlayPauseClick = onPlayPauseClick,
                onDownloadClick = { onDownloadSurahClick(state.player.selectedSurahNumber) },
                onSeekToSec = onSeekToSec,
                onSkipBySec = onSkipBySec,
                onCycleSpeedClick = onCycleSpeedClick,
                onToggleRepeatClick = onToggleRepeatClick,
                onSleepTimerClick = onSleepTimerClick,
                onReciterClick = onReciterClick
            )
        }
    }
}

// ============================================================================
// 3. بوابة فهرس القرآن الكريم (مع حذف السور بالضغط المطوّل)
// ============================================================================
@Composable
private fun QuranIndexPortalContent(
    state: SakinaQuranScreenState,
    strings: SakinaQuranStrings,
    headingFontFamily: FontFamily,
    bodyFontFamily: FontFamily,
    modifier: Modifier = Modifier,
    onRiwayahChange: (QuranRiwayah) -> Unit,
    onIndexTabChange: (QuranIndexTab) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onResumeClick: () -> Unit,
    onOpenPageClick: (Int) -> Unit,
    onReciterClick: () -> Unit,
    onExpandPlayerClick: () -> Unit,
    pageAyahsProvider: (Int) -> List<MushafAyahUi>,
    onStartHifzSession: (HifzSessionConfig) -> Unit,
    onSurahSelected: (SurahAudioItem) -> Unit,
    onDivisionSelected: (QuranDivisionItem) -> Unit,
    onDownloadSurahClick: (Int) -> Unit,
    onDeleteDownloadedSurah: (Int) -> Unit
) {
    var activeSubSection by remember { mutableStateOf(QuranSubSection.MUSHAF) }
    val portalCtx = LocalContext.current
    var pinTick by remember { mutableIntStateOf(0) }
    val pinnedSet = remember(pinTick) { SakinaMushafProPrefs.pinnedSurahs(portalCtx) }
    val searchHist = remember(pinTick, state.searchQuery) { SakinaMushafProPrefs.searchHistory(portalCtx) }
    val bookmarks10 = remember(pinTick) { SakinaMushafProPrefs.loadBookmarks10(portalCtx) }
    val bookmarkedPages = remember(bookmarks10) { bookmarks10.map { it.page }.toSet() }
    val velvetEmeraldBg = remember {
        Brush.horizontalGradient(listOf(Color(0xFF06231D), Color(0xFF082E26), Color(0xFF051819)))
    }
    val velvetEmeraldDark = Color(0xE6051C19)
    val filteredSurahs = remember(state.surahs, state.searchQuery, pinnedSet) {
        val base = if (state.searchQuery.isBlank()) state.surahs
        else state.surahs.filter {
            it.arabicName.contains(state.searchQuery, ignoreCase = true) ||
                it.localizedName.contains(state.searchQuery, ignoreCase = true) ||
                it.number.toString() == state.searchQuery.trim()
        }
        base.sortedByDescending { it.number in pinnedSet }
    }

    Column(modifier = modifier.fillMaxWidth()) {
        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = strings.screenTitle,
            style = TextStyle(
                brush = SakinaLuxuryPalette.MetallicGoldTextBrush,
                shadow = SakinaLuxuryPalette.GoldEngravedShadow,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = headingFontFamily,
                textAlign = TextAlign.Center,
                platformStyle = PlatformTextStyle(includeFontPadding = false)
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(3.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 48.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            HorizontalDivider(
                modifier = Modifier.weight(1f),
                thickness = 0.8.dp,
                color = SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.45f)
            )
            Text(
                text = " ◆ ",
                color = SakinaLuxuryColors.SoftGoldGlow,
                fontSize = 9.sp,
                style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
            )
            HorizontalDivider(
                modifier = Modifier.weight(1f),
                thickness = 0.8.dp,
                color = SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.45f)
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        // شريط التبويبات الفرعية الأربعة المعتمد (مصحفي · ختمتي · التلاوة · التدبّر)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(Color(0xE6051C19))
                .border(0.95.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.55f), RoundedCornerShape(18.dp))
                .padding(3.dp),
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            QuranSubSection.values().forEach { sub ->
                val selected = activeSubSection == sub
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(15.dp))
                        .background(
                            if (selected) Brush.horizontalGradient(listOf(Color(0xFF0E4B3B), Color(0xFF156953), Color(0xFF0E4B3B)))
                            else SolidColor(Color.Transparent)
                        )
                        .then(
                            if (selected) Modifier.border(0.8.dp, SakinaLuxuryColors.SoftGoldGlow.copy(alpha = 0.75f), RoundedCornerShape(15.dp))
                            else Modifier
                        )
                        .clickable { activeSubSection = sub }
                        .padding(vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = sub.labelAr,
                        color = if (selected) SakinaLuxuryColors.SoftGoldGlow else SakinaOrbitalColors.WarmCream.copy(alpha = 0.78f),
                        fontSize = 11.5.sp,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        fontFamily = bodyFontFamily,
                        maxLines = 1,
                        style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(7.dp))

        when (activeSubSection) {
            QuranSubSection.KHATMAH -> {
                SakinaKhatmahTabContent(
                    headingFontFamily = headingFontFamily,
                    bodyFontFamily = bodyFontFamily,
                    onOpenPageInMushaf = onOpenPageClick,
                    modifier = Modifier.fillMaxWidth().weight(1f)
                )
            }
            QuranSubSection.RECITATION -> {
                SakinaRecitationHifzHub(
                    state = state,
                    strings = strings,
                    headingFontFamily = headingFontFamily,
                    bodyFontFamily = bodyFontFamily,
                    onReciterClick = onReciterClick,
                    onExpandPlayerClick = onExpandPlayerClick,
                    onSurahSelected = onSurahSelected,
                    onOpenPageClick = onOpenPageClick,
                    onStartHifzSession = onStartHifzSession,
                    onDownloadSurahClick = onDownloadSurahClick,
                    onDeleteDownloadedSurah = onDeleteDownloadedSurah,
                    modifier = Modifier.fillMaxWidth().weight(1f)
                )
            }
            QuranSubSection.TADABBUR -> {
                SakinaTadabburTabContent(
                    headingFontFamily = headingFontFamily,
                    bodyFontFamily = bodyFontFamily,
                    currentSurahNumber = state.player.selectedSurahNumber,
                    currentSurahName = state.lastReadSurahName,
                    currentPage = state.lastReadPage,
                    currentPageAyahs = pageAyahsProvider(state.lastReadPage),
                    modifier = Modifier.fillMaxWidth().weight(1f)
                )
            }
            QuranSubSection.MUSHAF -> {
        LazyColumn(
            modifier = Modifier.fillMaxWidth().weight(1f),
            contentPadding = PaddingValues(bottom = 6.dp)
        ) {
            // 0. كبسولة منسدلة رشيقة لتحميل صفحات المصحف المطبوع 1080px (خلفية + استكمال + فحص Releases) — v75
            item(key = "mushaf_printed_packs_hub") {
                val packProg by SakinaPrintedMushafEngine.state.collectAsState()
                val packScope = rememberCoroutineScope()
                var packRefreshTick by remember { mutableIntStateOf(0) }
                var packsExpanded by remember { mutableStateOf(false) }
                var availabilityNote by remember { mutableStateOf<String?>(null) }
                val activePack = PrintedMushafPack.forRiwayah(state.riwayah)
                val activeReady = remember(state.riwayah, packProg.extractedPages, packProg.isDownloading, packProg.isExtracting, packRefreshTick) {
                    SakinaPrintedMushafEngine.isPackReady(portalCtx, activePack)
                }
                val activeCount = remember(state.riwayah, packProg.extractedPages, packRefreshTick) {
                    SakinaPrintedMushafEngine.downloadedPageCount(portalCtx, activePack)
                }
                val isBusyAny = packProg.isDownloading || packProg.isExtracting
                val pctGlobal = if (packProg.isExtracting) (packProg.extractedPages / 604f).coerceIn(0f, 1f)
                else packProg.progressFraction.coerceIn(0f, 1f)

                SakinaExpandableLuxurySection(
                    title = if (activeReady) "المصحف المطبوع 1080px · جاهز أوفلاين ✓"
                    else if (isBusyAny) (packProg.statusNote ?: "جاري التحميل في الخلفية ${(pctGlobal * 100).toInt()}%")
                    else "تحميل صفحات المصحف المطبوع (1080px)",
                    subtitle = if (activeReady) "${activePack.titleAr} · 604 صفحة عالية الدقة"
                    else "${activePack.titleAr} ($activeCount/604) · يدعم الاستكمال في الخلفية",
                    iconRes = R.drawable.ic_3d_quran_stand,
                    expanded = packsExpanded,
                    onToggle = { packsExpanded = !packsExpanded },
                    modifier = Modifier.padding(bottom = 8.dp),
                    trailingBadge = if (!activeReady && !isBusyAny) {
                        {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Brush.horizontalGradient(listOf(Color(0xFFD9AE58), Color(0xFFF3D58A))))
                                    .clickable {
                                        packsExpanded = true
                                        SakinaPrintedMushafEngine.startBackgroundDownload(portalCtx, activePack)
                                    }
                                    .padding(horizontal = 9.dp, vertical = 4.dp)
                            ) {
                                Text("تحميل", color = Color(0xFF071A18), fontSize = 10.5.sp, fontWeight = FontWeight.ExtraBold, fontFamily = bodyFontFamily)
                            }
                        }
                    } else null
                ) {
                    if (isBusyAny) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp))
                                .background(Color(0xFF041614))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(pctGlobal.coerceAtLeast(0.03f))
                                    .fillMaxHeight()
                                    .clip(RoundedCornerShape(3.dp))
                                    .background(Brush.horizontalGradient(listOf(Color(0xFFD9AE58), Color(0xFFF5DC96))))
                            )
                        }
                        Text(
                            text = packProg.statusNote ?: if (packProg.isExtracting) "جاري فك الصفحات: ${packProg.extractedPages} / 604"
                            else "تحميل في الخلفية: ${(pctGlobal * 100).toInt()}%",
                            color = SakinaLuxuryColors.SoftGoldGlow,
                            fontSize = 10.5.sp,
                            fontFamily = bodyFontFamily
                        )
                    }

                    val errMsgTop: String = packProg.errorMessage ?: ""
                    if (errMsgTop.isNotBlank()) {
                        Text(
                            text = errMsgTop,
                            color = Color(0xFFFF9B85),
                            fontSize = 10.5.sp,
                            fontFamily = bodyFontFamily
                        )
                    }

                    // زر فحص توفر الحزمتين في GitHub Releases
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = availabilityNote ?: "فحص توفر حزم حفص وورش في Releases",
                            color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.78f),
                            fontSize = 10.sp,
                            fontFamily = bodyFontFamily,
                            modifier = Modifier.weight(1f)
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(9.dp))
                                .background(Color(0xFF0E4B3B))
                                .border(0.7.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.6f), RoundedCornerShape(9.dp))
                                .clickable {
                                    availabilityNote = "جاري فحص Releases..."
                                    packScope.launch {
                                        availabilityNote = SakinaPrintedMushafEngine.checkReleasesAvailability()
                                    }
                                }
                                .padding(horizontal = 9.dp, vertical = 4.dp)
                        ) {
                            Text("فحص Releases", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 10.sp, fontWeight = FontWeight.Bold, fontFamily = bodyFontFamily)
                        }
                    }

                    for (pk in PrintedMushafPack.values()) {
                        val pkReady = remember(pk, packProg.extractedPages, packProg.isDownloading, packRefreshTick) {
                            SakinaPrintedMushafEngine.isPackReady(portalCtx, pk)
                        }
                        val pkPages = remember(pk, packProg.extractedPages, packRefreshTick) {
                            SakinaPrintedMushafEngine.downloadedPageCount(portalCtx, pk)
                        }
                        val isBusy = isBusyAny && packProg.activePack == pk
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xAA041815))
                                .border(0.75.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.38f), RoundedCornerShape(12.dp))
                                .padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(pk.titleAr, color = SakinaOrbitalColors.WarmCream, fontSize = 11.5.sp, fontWeight = FontWeight.Bold, fontFamily = bodyFontFamily)
                                Text(
                                    text = if (pkReady) "جاهز بالكامل · 604 صفحة (${pk.approxSizeLabel})"
                                    else "${pk.subtitleAr} · ($pkPages/604)",
                                    color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.72f),
                                    fontSize = 10.sp,
                                    fontFamily = bodyFontFamily
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                if (pkReady) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(9.dp))
                                            .background(Color(0xFF0F4C3A))
                                            .border(0.7.dp, SakinaLuxuryColors.SoftGoldGlow, RoundedCornerShape(9.dp))
                                            .clickable {
                                                onRiwayahChange(pk.riwayah)
                                                onOpenPageClick(state.lastReadPage.coerceIn(1, 604))
                                            }
                                            .padding(horizontal = 9.dp, vertical = 5.dp)
                                    ) {
                                        Text("فتح", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 10.5.sp, fontWeight = FontWeight.Bold, fontFamily = bodyFontFamily)
                                    }
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(9.dp))
                                            .background(Color(0x33FF6B6B))
                                            .clickable {
                                                SakinaPrintedMushafEngine.deletePack(portalCtx, pk)
                                                packRefreshTick++
                                            }
                                            .padding(horizontal = 8.dp, vertical = 5.dp)
                                    ) {
                                        Text("حذف", color = Color(0xFFFFA59E), fontSize = 10.sp, fontFamily = bodyFontFamily)
                                    }
                                } else {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(9.dp))
                                            .background(
                                                if (isBusy) Brush.horizontalGradient(listOf(Color(0xFF28423B), Color(0xFF28423B)))
                                                else Brush.horizontalGradient(listOf(Color(0xFFD9AE58), Color(0xFFF3D58A)))
                                            )
                                            .clickable(enabled = !isBusyAny) {
                                                SakinaPrintedMushafEngine.startBackgroundDownload(portalCtx, pk)
                                            }
                                            .padding(horizontal = 10.dp, vertical = 5.dp)
                                    ) {
                                        Text(
                                            text = if (isBusy) "جاري..." else "⬇ تحميل",
                                            color = if (isBusy) SakinaOrbitalColors.WarmCream else Color(0xFF071A18),
                                            fontSize = 10.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            fontFamily = bodyFontFamily
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 1. مبدّل الرواية (حفص / ورش) + شريط البحث باللون الزمردي المخملي الموحّد
            item(key = "hdr_riwayah_search") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(velvetEmeraldDark)
                        .border(0.9.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.45f), RoundedCornerShape(20.dp))
                        .padding(3.dp)
                ) {
                    listOf(
                        QuranRiwayah.HAFS to strings.hafsLabel,
                        QuranRiwayah.WARSH to strings.warshLabel
                    ).forEach { (riwayah, label) ->
                        val selected = state.riwayah == riwayah
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(17.dp))
                                .background(
                                    if (selected) Brush.horizontalGradient(listOf(Color(0xFF0E4B3B), Color(0xFF14644F), Color(0xFF0E4B3B)))
                                    else SolidColor(Color.Transparent)
                                )
                                .then(
                                    if (selected) Modifier.border(0.8.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.65f), RoundedCornerShape(17.dp))
                                    else Modifier
                                )
                                .clickable { onRiwayahChange(riwayah) }
                                .padding(vertical = 6.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = label,
                                color = if (selected) SakinaLuxuryColors.SoftGoldGlow else SakinaOrbitalColors.WarmCream.copy(alpha = 0.82f),
                                fontSize = 12.sp,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                fontFamily = bodyFontFamily,
                                style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(velvetEmeraldDark)
                        .border(0.85.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.40f), RoundedCornerShape(16.dp))
                        .padding(horizontal = 12.dp, vertical = 7.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = null,
                        tint = SakinaLuxuryColors.SoftGoldGlow,
                        modifier = Modifier.size(17.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(modifier = Modifier.weight(1f)) {
                        if (state.searchQuery.isEmpty()) {
                            Text(
                                text = strings.searchPlaceholder,
                                color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.50f),
                                fontSize = 12.sp,
                                fontFamily = bodyFontFamily
                            )
                        }
                        BasicTextField(
                            value = state.searchQuery,
                            onValueChange = onSearchQueryChange,
                            singleLine = true,
                            textStyle = TextStyle(
                                color = SakinaOrbitalColors.WarmCream,
                                fontSize = 12.5.sp,
                                fontFamily = bodyFontFamily
                            ),
                            cursorBrush = SolidColor(SakinaLuxuryColors.SoftGoldGlow),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    if (state.searchQuery.isNotEmpty()) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = null,
                            tint = SakinaOrbitalColors.WarmCream.copy(alpha = 0.70f),
                            modifier = Modifier
                                .size(16.dp)
                                .clickable { onSearchQueryChange("") }
                        )
                    }
                }
                // البحث الموحّد: قفز فوري لرقم الصفحة (1-604) أو عرض سجل آخر عمليات البحث
                val queryPageNum = state.searchQuery.trim().toIntOrNull()?.takeIf { it in 1..604 }
                if (queryPageNum != null) {
                    Spacer(modifier = Modifier.height(5.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFF0E4B3B))
                            .border(0.85.dp, SakinaLuxuryColors.SoftGoldGlow, RoundedCornerShape(12.dp))
                            .clickable {
                                SakinaMushafProPrefs.addSearchHistory(portalCtx, "صفحة $queryPageNum")
                                pinTick++
                                onOpenPageClick(queryPageNum)
                            }
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "✦ انتقال مباشر إلى صفحة $queryPageNum (الجزء ${SakinaMushafProPrefs.approxJuzForPage(queryPageNum)} · الحزب ${SakinaMushafProPrefs.approxHizbForPage(queryPageNum)})",
                            color = SakinaLuxuryColors.SoftGoldGlow,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = bodyFontFamily
                        )
                    }
                } else if (state.searchQuery.isBlank() && searchHist.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(5.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        items(searchHist) { h ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color(0xFF051C19))
                                    .border(0.7.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.4f), RoundedCornerShape(10.dp))
                                    .clickable {
                                        val pOnly = h.replace("صفحة ", "").trim().toIntOrNull()
                                        if (pOnly != null && pOnly in 1..604) onOpenPageClick(pOnly)
                                        else onSearchQueryChange(h)
                                    }
                                    .padding(horizontal = 9.dp, vertical = 3.dp)
                            ) {
                                Text(h, color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.8f), fontSize = 10.5.sp, fontFamily = bodyFontFamily)
                            }
                        }
                        item {
                            Text(
                                text = "مسح السجل",
                                color = Color(0xFFE58A7E),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.clickable { SakinaMushafProPrefs.clearSearchHistory(portalCtx); pinTick++ }.padding(horizontal = 4.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
            }

            // 2. بطاقة آخر قراءة + الختمة اليومية المضغوطة والأنيقة
            item(key = "hdr_resume_khatmah") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(velvetEmeraldBg)
                        .border(0.95.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.55f), RoundedCornerShape(16.dp))
                        .clickable(onClick = onResumeClick)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = strings.lastReadFormat.format(
                                state.lastReadSurahName,
                                state.lastReadPage,
                                state.totalPages
                            ),
                            color = SakinaOrbitalColors.WarmCream,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontFamily = bodyFontFamily,
                            style = TextStyle(fontFeatureSettings = "tnum"),
                            modifier = Modifier.weight(1f)
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(SakinaLuxuryPalette.MetallicGoldButtonBrush)
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = strings.resumeLabel,
                                color = SakinaOrbitalColors.InkNavy,
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = bodyFontFamily,
                                style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
                            )
                        }
                    }
                }



                if (state.quickSurahs.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(7.dp),
                        contentPadding = PaddingValues(horizontal = 2.dp)
                    ) {
                        items(state.quickSurahs) { item ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(velvetEmeraldDark)
                                    .border(0.85.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.45f), RoundedCornerShape(14.dp))
                                    .clickable { onSurahSelected(item) }
                                    .padding(horizontal = 12.dp, vertical = 5.dp)
                            ) {
                                Text(
                                    text = item.arabicName,
                                    color = SakinaLuxuryColors.SoftGoldGlow,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    fontFamily = bodyFontFamily,
                                    style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
            }

            // 3. تبويبات الفهرس (السور / الأجزاء / الأحزاب)
            item(key = "hdr_tabs") {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    listOf(
                        QuranIndexTab.SURAHS to strings.tabSurahs,
                        QuranIndexTab.JUZS to strings.tabJuzs,
                        QuranIndexTab.HIZBS to strings.tabHizbs,
                        QuranIndexTab.PAGES to "الصفحات"
                    ).forEach { (tab, label) ->
                        val active = state.indexTab == tab
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { onIndexTabChange(tab) }
                                .padding(horizontal = 4.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = label,
                                color = if (active) SakinaLuxuryColors.SoftGoldGlow else SakinaOrbitalColors.WarmCream.copy(alpha = 0.68f),
                                fontSize = 11.sp,
                                maxLines = 1,
                                fontWeight = if (active) FontWeight.Bold else FontWeight.Normal,
                                fontFamily = bodyFontFamily,
                                style = TextStyle(fontFeatureSettings = "tnum")
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Box(
                                modifier = Modifier
                                    .width(42.dp)
                                    .height(2.dp)
                                    .background(
                                        if (active) SakinaLuxuryColors.ChampagneGold else Color.Transparent,
                                        CircleShape
                                    )
                            )
                        }
                    }
                }
            }

            // 4. صفوف السور أو الأجزاء أو الأحزاب (حرة دون صندوق خارجي زائد)
            when (state.indexTab) {
                QuranIndexTab.SURAHS -> {
                    itemsIndexed(filteredSurahs, key = { _, it -> "surah_${it.number}" }) { _, surah ->
                        SurahIndexRow(
                            surah = surah,
                            strings = strings,
                            headingFontFamily = headingFontFamily,
                            bodyFontFamily = bodyFontFamily,
                            isPinned = surah.number in pinnedSet,
                            hasBookmark = surah.startPage in bookmarkedPages,
                            onTogglePin = {
                                SakinaMushafProPrefs.togglePinnedSurah(portalCtx, surah.number)
                                pinTick++
                            },
                            onClick = {
                                if (state.searchQuery.isNotBlank()) SakinaMushafProPrefs.addSearchHistory(portalCtx, surah.arabicName)
                                onSurahSelected(surah)
                            },
                            onDownloadClick = { onDownloadSurahClick(surah.number) },
                            onLongPressDelete = { onDeleteDownloadedSurah(surah.number) }
                        )
                    }
                }
                QuranIndexTab.JUZS, QuranIndexTab.HIZBS -> {
                    val itemsList = if (state.indexTab == QuranIndexTab.JUZS) state.juzs else state.hizbs
                    itemsIndexed(itemsList, key = { idx, it -> "div_${state.indexTab.name}_${it.number}_$idx" }) { _, item ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 4.dp, vertical = 3.dp)
                                .heightIn(min = 56.dp)
                                .clickable { onDivisionSelected(item) },
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.bg_prayer_row_gold_3d),
                                contentDescription = null,
                                contentScale = ContentScale.FillBounds,
                                modifier = Modifier.matchParentSize()
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 24.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    OctagonalNumberBadge(number = item.number, bodyFontFamily = bodyFontFamily)
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = item.title,
                                            color = SakinaLuxuryColors.SoftGoldGlow,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold,
                                            fontFamily = headingFontFamily
                                        )
                                        Text(
                                            text = item.subtitle,
                                            color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.78f),
                                            fontSize = 11.sp,
                                            fontFamily = bodyFontFamily
                                        )
                                    }
                                }
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(
                                            Brush.verticalGradient(
                                                listOf(Color(0xFF0E4436), SakinaLuxuryColors.DeepEmerald, Color(0xFF07251D))
                                            )
                                        )
                                        .border(1.dp, SakinaLuxuryPalette.MetallicGoldButtonBrush, RoundedCornerShape(12.dp))
                                        .padding(horizontal = 10.dp, vertical = 4.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "✦ ص ${item.startPage}",
                                        color = SakinaLuxuryColors.SoftGoldGlow,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        fontFamily = SakinaNumeralFont,
                                        style = TextStyle(fontFeatureSettings = "tnum")
                                    )
                                }
                            }
                        }
                        if (state.indexTab == QuranIndexTab.HIZBS) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 2.dp),
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                listOf("بداية الحزب" to 0, "ربع" to 2, "نصف" to 5, "3 أرباع" to 7).forEach { (qLbl, offset) ->
                                    val qPage = (item.startPage + offset).coerceIn(1, 604)
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(Color(0xCC051C19))
                                            .border(0.6.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                                            .clickable { onOpenPageClick(qPage) }
                                            .padding(vertical = 3.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text("$qLbl · $qPage", color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.85f), fontSize = 9.sp, fontFamily = bodyFontFamily, maxLines = 1)
                                    }
                                }
                            }
                        }
                    }
                }
                QuranIndexTab.PAGES -> {
                    val pageRows = (1..604).chunked(4)
                    itemsIndexed(pageRows, key = { idx, _ -> "pg_row_$idx" }) { _, rowPages ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 3.dp),
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            rowPages.forEach { p ->
                                val sName = state.surahs.lastOrNull { it.startPage <= p }?.arabicName ?: ""
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(velvetEmeraldBg)
                                        .border(0.75.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
                                        .clickable { onOpenPageClick(p) }
                                        .padding(vertical = 7.dp, horizontal = 3.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text("ص $p", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 12.sp, fontWeight = FontWeight.Bold, fontFamily = SakinaNumeralFont)
                                    Text(sName, color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.72f), fontSize = 9.5.sp, fontFamily = bodyFontFamily, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                }
                            }
                            repeat(4 - rowPages.size) { Spacer(modifier = Modifier.weight(1f)) }
                        }
                    }
                }
            }
        }
            }
        }
    }
}

@Composable
private fun QuranRecitationHubContent(
    state: SakinaQuranScreenState,
    strings: SakinaQuranStrings,
    headingFontFamily: FontFamily,
    bodyFontFamily: FontFamily,
    onReciterClick: () -> Unit,
    onExpandPlayerClick: () -> Unit,
    onSurahSelected: (SurahAudioItem) -> Unit,
    onDownloadSurahClick: (Int) -> Unit,
    onDeleteDownloadedSurah: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val downloaded = remember(state.surahs) { state.surahs.filter { it.audioStatus == SurahAudioStatus.DOWNLOADED } }
    val velvetBg = remember { Brush.horizontalGradient(listOf(Color(0xFF06231D), Color(0xFF082E26), Color(0xFF051819))) }
    val goldBorder = SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.55f)

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item(key = "rec_header") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(velvetBg)
                    .border(1.dp, goldBorder, RoundedCornerShape(18.dp))
                    .clickable(onClick = onReciterClick)
                    .padding(horizontal = 14.dp, vertical = 11.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "القارئ المختار",
                        color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.72f),
                        fontSize = 11.sp,
                        fontFamily = bodyFontFamily
                    )
                    Text(
                        text = state.player.reciterName,
                        color = SakinaLuxuryColors.SoftGoldGlow,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = headingFontFamily
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(SakinaLuxuryPalette.MetallicGoldButtonBrush)
                        .padding(horizontal = 12.dp, vertical = 5.dp)
                ) {
                    Text("تغيير القارئ", color = Color(0xFF071A18), fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = bodyFontFamily)
                }
            }
        }

        item(key = "rec_open_diamond") {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Brush.horizontalGradient(listOf(Color(0xFF0E4B3B), Color(0xFF14644F))))
                    .border(1.dp, SakinaLuxuryColors.SoftGoldGlow, RoundedCornerShape(16.dp))
                    .clickable(onClick = onExpandPlayerClick)
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "✦ فتح المشغّل الصوتي الماسي الكامل",
                    color = SakinaLuxuryColors.SoftGoldGlow,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = headingFontFamily
                )
            }
        }

        item(key = "rec_offline_title") {
            Text(
                text = "السور الجاهزة أوفلاين (${downloaded.size} سورة)",
                color = SakinaLuxuryColors.SoftGoldGlow,
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = headingFontFamily,
                modifier = Modifier.padding(top = 4.dp, start = 4.dp)
            )
        }

        itemsIndexed(downloaded, key = { _, it -> "dl_${it.number}" }) { _, surah ->
            SurahIndexRow(
                surah = surah,
                strings = strings,
                headingFontFamily = headingFontFamily,
                bodyFontFamily = bodyFontFamily,
                onClick = { onSurahSelected(surah) },
                onDownloadClick = { onDownloadSurahClick(surah.number) },
                onLongPressDelete = { onDeleteDownloadedSurah(surah.number) }
            )
        }
    }
}

@Composable
private fun QuranTadabburHubContent(
    headingFontFamily: FontFamily,
    bodyFontFamily: FontFamily,
    modifier: Modifier = Modifier
) {
    val ctx = LocalContext.current
    val sp = remember(ctx) { ctx.getSharedPreferences("nurqunoot_notes_v63", android.content.Context.MODE_PRIVATE) }
    var noteText by remember { mutableStateOf(sp.getString("personal_tadabbur_note", "") ?: "") }
    val velvetBg = remember { Brush.verticalGradient(listOf(Color(0xFF072821), Color(0xFF051A18))) }
    val goldBorder = SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.55f)

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item(key = "tad_notes") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(velvetBg)
                    .border(1.dp, goldBorder, RoundedCornerShape(18.dp))
                    .padding(14.dp)
            ) {
                Text(
                    text = "✦ دفتر ملاحظاتي وتدبّراتي",
                    color = SakinaLuxuryColors.SoftGoldGlow,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = headingFontFamily
                )
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 84.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFF041414))
                        .border(0.8.dp, goldBorder.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
                        .padding(10.dp)
                ) {
                    if (noteText.isEmpty()) {
                        Text(
                            text = "اكتب هنا خواطرك وتدبّراتك القرآنية (تُحفظ تلقائياً أوفلاين)...",
                            color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.45f),
                            fontSize = 12.sp,
                            fontFamily = bodyFontFamily
                        )
                    }
                    BasicTextField(
                        value = noteText,
                        onValueChange = {
                            noteText = it
                            sp.edit().putString("personal_tadabbur_note", it).apply()
                        },
                        textStyle = TextStyle(
                            color = SakinaOrbitalColors.WarmCream,
                            fontSize = 13.sp,
                            lineHeight = 20.sp,
                            fontFamily = bodyFontFamily
                        ),
                        cursorBrush = SolidColor(SakinaLuxuryColors.SoftGoldGlow),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        item(key = "tad_roadmap_cards") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(velvetBg)
                    .border(0.95.dp, goldBorder, RoundedCornerShape(18.dp))
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "مكتبة التدبّر وعلوم القرآن",
                    color = SakinaLuxuryColors.SoftGoldGlow,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = headingFontFamily
                )
                Text(
                    text = "• أحكام التجويد (ورش من طريق الأزرق) والمتون الثلاثة (الجزرية، تحفة الأطفال، الشاطبية) تُضاف في المرحلة v66.\n• حزم التفاسير الثمانية والهدايات والإعراب وأسباب النزول القابلة للتحميل أوفلاين تُضاف في المرحلة v67.",
                    color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.85f),
                    fontSize = 12.sp,
                    lineHeight = 20.sp,
                    fontFamily = bodyFontFamily
                )
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun SurahIndexRow(
    surah: SurahAudioItem,
    strings: SakinaQuranStrings,
    headingFontFamily: FontFamily,
    bodyFontFamily: FontFamily,
    isPinned: Boolean = false,
    hasBookmark: Boolean = false,
    onTogglePin: (() -> Unit)? = null,
    onClick: () -> Unit,
    onDownloadClick: () -> Unit,
    onLongPressDelete: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 6.dp, vertical = 4.dp)
            .heightIn(min = 58.dp)
            .combinedClickable(
                onClick = onClick,
                onLongClick = {
                    if (surah.audioStatus == SurahAudioStatus.DOWNLOADED) {
                        onLongPressDelete()
                    }
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.bg_prayer_row_gold_3d),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.matchParentSize()
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // 1. يميناً: النجمة المثمنة الذهبية + اسم السورة الكامل دون أي بتر (v75)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1.85f)
            ) {
                OctagonalNumberBadge(number = surah.number, bodyFontFamily = bodyFontFamily)
                Spacer(modifier = Modifier.width(5.dp))
                if (onTogglePin != null) {
                    Text(
                        text = if (isPinned) "📌" else "☆",
                        color = if (isPinned) SakinaLuxuryColors.SoftGoldGlow else SakinaOrbitalColors.WarmCream.copy(alpha = 0.45f),
                        fontSize = 11.5.sp,
                        modifier = Modifier.clickable { onTogglePin() }.padding(end = 3.dp)
                    )
                }
                Text(
                    text = if (hasBookmark) "${surah.arabicName} 🔖" else surah.arabicName,
                    color = SakinaLuxuryColors.SoftGoldGlow,
                    fontSize = 14.5.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = headingFontFamily,
                    maxLines = 1,
                    softWrap = false
                )
            }

            // 2. في الوسط: أيقونة التحميل وحجم الملف بلون زمردي وذهبي واضح فوق الزجاج الداكن
            Box(
                modifier = Modifier.padding(horizontal = 5.dp),
                contentAlignment = Alignment.Center
            ) {
                when (surah.audioStatus) {
                    SurahAudioStatus.DOWNLOADED -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(SakinaLuxuryColors.DeepEmerald.copy(alpha = 0.85f))
                                .border(0.7.dp, SakinaLuxuryColors.EmeraldGlow.copy(alpha = 0.65f), RoundedCornerShape(8.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = null,
                                tint = SakinaLuxuryColors.EmeraldGlow,
                                modifier = Modifier.size(11.dp)
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            Text(
                                text = strings.offlineReadyLabel,
                                color = SakinaLuxuryColors.EmeraldGlow,
                                fontSize = 8.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                fontFamily = bodyFontFamily
                            )
                        }
                    }
                    SurahAudioStatus.DOWNLOADING -> {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(
                                progress = { surah.downloadProgress.coerceIn(0f, 1f) },
                                color = SakinaLuxuryColors.SoftGoldGlow,
                                strokeWidth = 1.8.dp,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = "${(surah.downloadProgress * 100).roundToInt()}%",
                                color = SakinaLuxuryColors.SoftGoldGlow,
                                fontSize = 8.5.sp,
                                style = TextStyle(fontFeatureSettings = "tnum")
                            )
                        }
                    }
                    SurahAudioStatus.NOT_DOWNLOADED -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0x6606101F))
                                .border(0.7.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.65f), RoundedCornerShape(8.dp))
                                .clickable(onClick = onDownloadClick)
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Canvas(modifier = Modifier.size(10.dp)) {
                                drawDownloadVector(SakinaLuxuryColors.SoftGoldGlow)
                            }
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = "${String.format(java.util.Locale.US, "%.1f", surah.audioSizeMb)} MB",
                                color = SakinaLuxuryColors.SoftGoldGlow,
                                fontSize = 8.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                fontFamily = bodyFontFamily,
                                style = TextStyle(fontFeatureSettings = "tnum")
                            )
                        }
                    }
                }
            }

            // 3. يساراً: كرتوشة مزخرفة مذهّبة بنفس خامة النجمة المثمنة (مكية/مدنية · عدد الآيات)
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFF0E4436), SakinaLuxuryColors.DeepEmerald, Color(0xFF07251D))
                        )
                    )
                    .border(1.2.dp, SakinaLuxuryPalette.MetallicGoldButtonBrush, RoundedCornerShape(12.dp))
                    .padding(horizontal = 9.dp, vertical = 5.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "✦ ${surah.revelationType} · ${surah.ayahCount} آية",
                    color = SakinaLuxuryColors.SoftGoldGlow,
                    fontSize = 9.5.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = bodyFontFamily,
                    maxLines = 1,
                    style = TextStyle(fontFeatureSettings = "tnum")
                )
            }
        }
    }
}


@Composable
private fun QuranIndexKhatmahCard(
    headingFontFamily: FontFamily,
    bodyFontFamily: FontFamily
) {
    val ctx = LocalContext.current
    var tick by remember { mutableIntStateOf(0) }
    var showControls by remember { mutableStateOf(false) }
    var showKhatmDua by remember { mutableStateOf(false) }

    val currentPages = remember(tick) { SakinaV45StatsPrefs.khatmahCurrentPages(ctx) }
    val pagesToday = remember(tick) { SakinaV45StatsPrefs.pagesReadToday(ctx) }
    val completedCount = remember(tick) { SakinaV45StatsPrefs.completedKhatmahCount(ctx) }
    val streak = remember(tick) { SakinaV45StatsPrefs.readingStreakDays(ctx) }
    val celebrate = remember(tick) { SakinaV45StatsPrefs.justCompletedKhatmah(ctx) }
    val progress = (currentPages / 604f).coerceIn(0f, 1f)
    val percent = (progress * 100f).roundToInt()

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Brush.horizontalGradient(listOf(Color(0xFF06231D), Color(0xFF082E26), Color(0xFF051819))))
            .border(0.95.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.55f), RoundedCornerShape(16.dp))
            .clickable { showControls = !showControls }
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_3d_quran_stand),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .border(0.9.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.7f), CircleShape)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "ختمتي اليومية · $currentPages / 604 ص ($percent%)",
                            color = SakinaLuxuryColors.SoftGoldGlow,
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = headingFontFamily,
                            style = TextStyle(fontFeatureSettings = "tnum")
                        )
                        Text(
                            text = "اليوم: $pagesToday ص · السلسلة: $streak يوم · الختمات: $completedCount",
                            color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.76f),
                            fontSize = 10.5.sp,
                            fontFamily = bodyFontFamily,
                            style = TextStyle(fontFeatureSettings = "tnum")
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(SakinaLuxuryColors.DeepEmerald.copy(alpha = 0.90f))
                        .border(0.9.dp, SakinaLuxuryPalette.MetallicGoldButtonBrush, RoundedCornerShape(50))
                        .clickable { showControls = !showControls }
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (showControls) "إخفاء ▴" else "سجّل ▾",
                        color = SakinaLuxuryColors.SoftGoldGlow,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = bodyFontFamily
                    )
                }
            }

            Spacer(modifier = Modifier.height(7.dp))

            // شريط تقدم زمردي متوهج لختمة الـ 604 صفحة
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape)
                    .background(Color(0x5506101F))
                    .border(0.5.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.35f), CircleShape)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progress.coerceAtLeast(0.02f))
                        .fillMaxHeight()
                        .clip(CircleShape)
                        .background(
                            Brush.horizontalGradient(
                                listOf(SakinaLuxuryColors.DeepEmerald, SakinaLuxuryColors.EmeraldGlow, SakinaLuxuryColors.SoftGoldGlow)
                            )
                        )
                )
            }

            if (celebrate) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(SakinaLuxuryColors.DeepEmerald.copy(alpha = 0.92f))
                        .border(1.dp, SakinaLuxuryPalette.MetallicGoldButtonBrush, RoundedCornerShape(12.dp))
                        .padding(horizontal = 10.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "✦ مبارك! أتممت ختمة للقرآن الكريم، تقبّل الله منك",
                        color = SakinaLuxuryColors.SoftGoldGlow,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = bodyFontFamily,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "تم",
                        color = SakinaLuxuryColors.EmeraldGlow,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .clickable {
                                SakinaV45StatsPrefs.clearKhatmahCelebration(ctx)
                                tick++
                            }
                            .padding(horizontal = 6.dp)
                    )
                }
            }

            AnimatedVisibility(visible = showControls) {
                Column(modifier = Modifier.fillMaxWidth().padding(top = 9.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(1, 5, 10, 20).forEach { pages ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(50))
                                    .background(SakinaLuxuryPalette.MetallicGoldButtonBrush)
                                    .clickable {
                                        SakinaV45StatsPrefs.logKhatmahPages(ctx, pages)
                                        tick++
                                    }
                                    .padding(vertical = 6.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "+$pages ص",
                                    color = SakinaOrbitalColors.InkNavy,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = bodyFontFamily,
                                    style = TextStyle(fontFeatureSettings = "tnum")
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(7.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(SakinaLuxuryColors.DeepEmerald.copy(alpha = 0.85f))
                                .border(0.85.dp, SakinaLuxuryPalette.MetallicGoldButtonBrush, RoundedCornerShape(50))
                                .clickable { showKhatmDua = !showKhatmDua }
                                .padding(horizontal = 12.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text = if (showKhatmDua) "إخفاء دعاء الختم ▴" else "✦ دعاء ختم القرآن الكريم",
                                color = SakinaLuxuryColors.SoftGoldGlow,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = bodyFontFamily
                            )
                        }
                        if (currentPages > 0) {
                            Text(
                                text = "تراجع -1 ص",
                                color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.72f),
                                fontSize = 10.5.sp,
                                fontFamily = bodyFontFamily,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .clickable {
                                        SakinaV45StatsPrefs.stepBackKhatmahPages(ctx, 1)
                                        tick++
                                    }
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    AnimatedVisibility(visible = showKhatmDua) {
                        Text(
                            text = "اللهم ارحمني بالقرآن واجعله لي إماماً ونوراً وهدىً ورحمة، اللهم ذكّرني منه ما نُسّيت وعلّمني منه ما جهلت، وارزقني تلاوته آناء الليل وأطراف النهار، واجعله لي حجةً يا رب العالمين. اللهم أصلح لي ديني الذي هو عصمة أمري، وأصلح لي دنياي التي فيها معاشي، وأصلح لي آخرتي التي فيها معادي، واجعل الحياة زيادةً لي في كل خير واجعل الموت راحةً لي من كل شر.",
                            color = SakinaOrbitalColors.WarmCream,
                            fontSize = 12.sp,
                            lineHeight = 21.sp,
                            fontFamily = bodyFontFamily,
                            textAlign = TextAlign.Justify,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color(0x8806101F))
                                .border(0.8.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.45f), RoundedCornerShape(14.dp))
                                .padding(12.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun OctagonalNumberBadge(number: Int, bodyFontFamily: FontFamily) {
    SakinaStarMedallionBadge(
        numberText = number.toString(),
        starBgRes = R.drawable.ic_star_medallion_gold,
        size = 40.dp
    )
}

// ============================================================================
// 4. قارئ المصحف المضيء (HorizontalPager + Spine Scrubber + فصل حفص/ورش)
// ============================================================================
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun QuranMushafReaderContent(
    state: SakinaQuranScreenState,
    strings: SakinaQuranStrings,
    headingFontFamily: FontFamily,
    bodyFontFamily: FontFamily,
    quranFontFamily: FontFamily,
    modifier: Modifier = Modifier,
    onCloseReader: () -> Unit,
    onRiwayahToggle: () -> Unit,
    onToggleTajweed: () -> Unit,
    onToggleReaderTheme: () -> Unit,
    isCurrentPageBookmarked: Boolean = false,
    onToggleBookmark: () -> Unit = {},
    barsVisible: Boolean = true,
    onToggleBars: () -> Unit = {},
    onListenAyah: () -> Unit = {},
    activeHifzSession: HifzSessionConfig? = null,
    onEndHifzSession: () -> Unit = {},
    pageAyahsProvider: (Int) -> List<MushafAyahUi>,
    onPageChanged: (Int) -> Unit
) {
    val scope = rememberCoroutineScope()
    val readerCtx = LocalContext.current
    val readerView = LocalView.current
    val localBarsVisible = barsVisible
    var displaySettings by remember { mutableStateOf(SakinaMushafProPrefs.loadDisplay(readerCtx)) }
    var hideAyahsForTest by remember { mutableStateOf(false) }
    var showDisplayDialog by remember { mutableStateOf(false) }
    var showBookmarks10Dialog by remember { mutableStateOf(false) }
    var showJumpPageDialog by remember { mutableStateOf(false) }
    var showLongPressDialog by remember { mutableStateOf(false) }
    var showMeaningsDialog by remember { mutableStateOf(false) }
    var showPageTafsirDialog by remember { mutableStateOf(false) }
    var showWebpPacksDialog by remember { mutableStateOf(false) }
    var showUsulDrawer by remember { mutableStateOf(false) }
    var radialMenuOpen by remember { mutableStateOf(false) }
    var isVerticalScrollMode by remember { mutableStateOf(false) }
    var bookmarkToastText by remember { mutableStateOf<String?>(null) }
    var showGestureGuideDialog by remember { mutableStateOf(false) }
    var showMushafMenuDialog by remember { mutableStateOf(false) }
    val mushafThemePrefs = remember(readerCtx) { readerCtx.getSharedPreferences("nurqunoot_mushaf_theme_v92", Context.MODE_PRIVATE) }
    var ornateTheme by remember { mutableStateOf(MushafOrnateTheme.fromId(mushafThemePrefs.getString("ornate_theme", "emerald"))) }
    val ornateCalligraphyFont = remember(readerCtx, quranFontFamily) {
        SakinaQcf4FontManager.loadHeaderCalligraphyFont(readerCtx, quranFontFamily)
    }
    var radialDragX by remember { mutableFloatStateOf(0f) }
    var radialDragY by remember { mutableFloatStateOf(0f) }
    var mushafFrameStyle by remember { mutableIntStateOf(0) } // 0 = أخضر زمردي ملكي، 1 = ذهبي متوهج، 2 = كلاسيكي
    var longPressFracY by remember { mutableFloatStateOf(0.45f) }
    var selectedAyahIdx by remember(state.currentReaderPage) { mutableIntStateOf(0) }
    var selectedAyahNum by remember(state.currentReaderPage) { mutableStateOf<Int?>(null) }
    var activeStudyTab by remember { mutableIntStateOf(0) } // 0 = التفسير، 1 = الإعراب، 2 = أسباب النزول
    var playingSingleAyahLabel by remember { mutableStateOf<String?>(null) }
    var singleAyahSurahNum by remember { mutableIntStateOf(1) }
    var singleAyahNum by remember { mutableIntStateOf(1) }
    var singleAyahRepeat by remember { mutableStateOf(false) }
    var singleAyahPlaying by remember { mutableStateOf(false) }
    var revealedHifzAyahs by remember(state.currentReaderPage, hideAyahsForTest) { mutableStateOf<Set<Int>>(emptySet()) }
    var showSearchModal by remember { mutableStateOf(false) }
    DisposableEffect(Unit) {
        onDispose { SakinaSingleAyahAudioPlayer.stop() }
    }
    var bookmarkedAyahNum by remember(state.currentReaderPage) { mutableStateOf<Int?>(null) }
    var activeGharibBubble by remember(state.currentReaderPage) { mutableStateOf<Pair<String, String>?>(null) }
    LaunchedEffect(bookmarkToastText) {
        if (bookmarkToastText != null) {
            delay(2200L)
            bookmarkToastText = null
        }
    }
    val packProgress by SakinaPrintedMushafEngine.state.collectAsState()
    val activeWebpPack = remember(state.riwayah) { PrintedMushafPack.forRiwayah(state.riwayah) }
    val isWebpPackReady = remember(state.riwayah, packProgress.extractedPages) {
        SakinaPrintedMushafEngine.isPackReady(readerCtx, activeWebpPack)
    }
    // v86: تفعيل المصحف التفاعلي المتجه (QCF4/العثماني) افتراضياً لرواية حفص لتحقيق تظليل الآية 100% وتلوين غريب القرآن
    val useVectorInteractive = (state.riwayah == QuranRiwayah.HAFS) || !isWebpPackReady
    var showSpotlight by remember { mutableStateOf(!SakinaMushafProPrefs.hasSeenSpotlight(readerCtx)) }
    val onboardPrefs = remember(readerCtx) { readerCtx.getSharedPreferences("nurqunoot_mushaf_onboard_v98", Context.MODE_PRIVATE) }
    var showFeatureSlides by remember { mutableStateOf(!onboardPrefs.getBoolean("hide_feature_slides", false)) }
    val activeKhatmahName = remember(state.currentReaderPage) { SakinaKhatmahStore.loadSlot(readerCtx).name }

    // تطبيق السطوع المستقل وإبقاء الشاشة مضاءة واتجاه الشاشة أثناء القراءة فقط
    DisposableEffect(displaySettings.keepScreenAwake, displaySettings.brightness, displaySettings.orientationMode) {
        readerView.keepScreenOn = displaySettings.keepScreenAwake
        val act = readerCtx as? Activity
        val origBrightness = act?.window?.attributes?.screenBrightness ?: -1f
        val origOrient = act?.requestedOrientation ?: ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
        if (act != null) {
            val lp = act.window.attributes
            lp.screenBrightness = if (displaySettings.brightness < 0f) -1f else displaySettings.brightness.coerceIn(0.12f, 1.0f)
            act.window.attributes = lp
            act.requestedOrientation = when (displaySettings.orientationMode) {
                1 -> ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
                2 -> ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
                else -> ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
            }
        }
        onDispose {
            readerView.keepScreenOn = false
            if (act != null) {
                val lp = act.window.attributes
                lp.screenBrightness = origBrightness
                act.window.attributes = lp
                act.requestedOrientation = origOrient
            }
        }
    }

    val isParchment = state.readerTheme == QuranReaderTheme.WARM_PARCHMENT
    val chosenPaperColor = SakinaMushafProPrefs.PAPER_COLORS.getOrElse(displaySettings.paperColorIdx) { SakinaMushafProPrefs.PAPER_COLORS.first() }.second
    val chosenFrameColor = SakinaMushafProPrefs.FRAME_THEMES.getOrElse(displaySettings.frameThemeIdx) { SakinaMushafProPrefs.FRAME_THEMES.first() }.second
    val pageBg = if (isParchment) chosenPaperColor else Color(0xFF0A1F1A)
    val pageTextColor = if (isParchment) Color(0xFF111411) else SakinaOrbitalColors.WarmCream

    var activeRuleExplanation by remember(state.riwayah, state.currentReaderPage) {
        mutableStateOf<Pair<String, String>?>(null)
    }

    val pagerState = rememberPagerState(
        initialPage = (state.currentReaderPage - 1).coerceIn(0, (state.totalPages - 1).coerceAtLeast(0)),
        pageCount = { state.totalPages.coerceAtLeast(1) }
    )

    // v51 #2: التقليب الآلي للصفحات متزامناً مع تقدم المشغّل الصوتي
    LaunchedEffect(state.player.isPlaying, state.player.currentPositionSec, state.player.totalDurationSec, state.player.selectedSurahNumber) {
        if (state.player.isPlaying && state.player.totalDurationSec > 10) {
            val sIdx = (state.player.selectedSurahNumber - 1).coerceIn(0, state.surahs.lastIndex.coerceAtLeast(0))
            val curSurah = state.surahs.getOrNull(sIdx)
            val nextSurah = state.surahs.getOrNull(sIdx + 1)
            if (curSurah != null) {
                val startP = curSurah.startPage.coerceIn(1, state.totalPages)
                val endP = (nextSurah?.startPage?.minus(1) ?: state.totalPages).coerceIn(startP, state.totalPages)
                val pageSpan = (endP - startP + 1).coerceAtLeast(1)
                if (pageSpan > 1) {
                    val progress = (state.player.currentPositionSec.toFloat() / state.player.totalDurationSec.toFloat()).coerceIn(0f, 0.999f)
                    val targetPage = (startP + (progress * pageSpan).toInt()).coerceIn(startP, endP)
                    val targetIdx = (targetPage - 1).coerceIn(0, (state.totalPages - 1).coerceAtLeast(0))
                    if (pagerState.currentPage != targetIdx) {
                        pagerState.animateScrollToPage(targetIdx)
                    }
                }
            }
        }
    }

    // مزامنة تقليب الإصبع مع الحالة الخارجية والعكس
    LaunchedEffect(pagerState.currentPage) {
        val target = pagerState.currentPage + 1
        if (target != state.currentReaderPage) {
            onPageChanged(target)
        }
    }
    LaunchedEffect(state.currentReaderPage) {
        val targetIdx = (state.currentReaderPage - 1).coerceIn(0, (state.totalPages - 1).coerceAtLeast(0))
        if (pagerState.currentPage != targetIdx) {
            pagerState.animateScrollToPage(targetIdx)
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        // 1. صفحة المصحف ملء الشاشة (إطار خيط ذهبي نحيف وزخرفة زوايا رقيقة في الوضع الورقي، وزمردي ليلي فاخر في الوضع الليلي)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .then(
                    if (isParchment) {
                        Modifier
                    } else {
                        Modifier
                            .sakinaLuxuryGlassCard(
                                cornerRadius = 18.dp,
                                innerHairline = true,
                                emeraldFlare = true,
                                shimmer = false,
                                borderAlpha = 0.72f
                            )
                            .clip(RoundedCornerShape(18.dp))
                    }
                )
        ) {
            // v92: خلفية ورقية كريمية مطابقة للبرواز (#F6F2DF) + البرواز الملكي المختار (زمردي / فيروزي / أزرق / عنابي)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(if (isParchment) Color(0xFFF6F2DF) else Color(0xFF071B18))
            ) {
                Image(
                    painter = painterResource(
                        id = if (state.currentReaderPage <= 2) ornateTheme.openingFrameRes else ornateTheme.frameRes
                    ),
                    contentDescription = null,
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier
                        .fillMaxSize()
                        .alpha(if (isParchment) 1f else 0.32f)
                )
            }

            // تقليب الصفحات الأفقي (HorizontalPager) أو التمرير الرأسي المتصل (LazyColumn) حسب اختيار القارئ — v81
            if (isVerticalScrollMode) {
                val verticalState = rememberLazyListState(
                    initialFirstVisibleItemIndex = (state.currentReaderPage - 1).coerceIn(0, (state.totalPages - 1).coerceAtLeast(0))
                )
                LaunchedEffect(verticalState.firstVisibleItemIndex) {
                    val target = verticalState.firstVisibleItemIndex + 1
                    if (target != state.currentReaderPage) onPageChanged(target)
                }
                LazyColumn(
                    state = verticalState,
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(state.totalPages.coerceAtLeast(1)) { vPageIdx ->
                        val vAyahs = pageAyahsProvider(vPageIdx + 1)
                        var vBmp by remember(state.riwayah, vPageIdx, isWebpPackReady) { mutableStateOf<Bitmap?>(null) }
                        LaunchedEffect(state.riwayah, vPageIdx, isWebpPackReady) {
                            vBmp = if (isWebpPackReady) SakinaPrintedMushafEngine.loadPageBitmap(readerCtx, state.riwayah, vPageIdx + 1) else null
                        }
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .pointerInput(vPageIdx, vAyahs.size) {
                                    detectTapGestures(
                                        onTap = { if (showLongPressDialog) showLongPressDialog = false else onToggleBars() },
                                        onLongPress = { offset ->
                                            val hPx = size.height.toFloat().coerceAtLeast(1f)
                                            val fracY = (offset.y / hPx).coerceIn(0f, 0.99f)
                                            val count = vAyahs.size.coerceAtLeast(1)
                                            selectedAyahIdx = (fracY * count).toInt().coerceIn(0, count - 1)
                                            onPageChanged(vPageIdx + 1)
                                            showLongPressDialog = true
                                        }
                                    )
                                }
                                .padding(horizontal = if (isWebpPackReady) 4.dp else 14.dp, vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            if (vBmp != null) {
                                Image(
                                    bitmap = vBmp!!.asImageBitmap(),
                                    contentDescription = "صفحة ${vPageIdx + 1}",
                                    contentScale = ContentScale.FillWidth,
                                    colorFilter = ColorFilter.tint(pageTextColor),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .graphicsLayer { scaleX = displaySettings.fontScale; scaleY = displaySettings.fontScale }
                                        .alpha(if (hideAyahsForTest) 0.06f else 1f)
                                )
                            } else {
                                val combinedV = buildAnnotatedString {
                                    vAyahs.forEachIndexed { aIdx, ayah ->
                                        val isHl = showLongPressDialog && (vPageIdx + 1 == state.currentReaderPage) && (aIdx == selectedAyahIdx)
                                        val hlBg = if (isHl) Color(0x55D4AF37) else Color.Unspecified
                                        withStyle(SpanStyle(background = hlBg)) {
                                            append(ayah.styledText)
                                            withStyle(SpanStyle(color = if (isParchment) Color(0xFF9C762F) else SakinaOrbitalColors.SoftGoldGlow, fontWeight = FontWeight.Bold)) {
                                                append(" ﴿${ayah.ayahNumber}﴾ ")
                                            }
                                        }
                                    }
                                }
                                Text(
                                    text = combinedV,
                                    color = pageTextColor,
                                    fontSize = (18.5f * displaySettings.fontScale).sp,
                                    lineHeight = (31f * displaySettings.fontScale * displaySettings.lineSpacingScale).sp,
                                    fontFamily = quranFontFamily,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.alpha(if (hideAyahsForTest) 0.06f else 1f)
                                )
                            }
                            Text(
                                text = "— ${vPageIdx + 1} —",
                                color = if (isParchment) Color(0xFF8C6B2F) else SakinaLuxuryColors.SoftGoldGlow.copy(alpha = 0.7f),
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = SakinaNumeralFont,
                                modifier = Modifier.padding(top = 4.dp, bottom = 6.dp)
                            )
                        }
                    }
                }
            } else HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { pageIndex ->
                val ayahsForThisPage = pageAyahsProvider(pageIndex + 1)
                val pageScroll = rememberScrollState()
                LaunchedEffect(displaySettings.autoScrollSpeed, pagerState.currentPage) {
                    if (displaySettings.autoScrollSpeed > 0 && pagerState.currentPage == pageIndex) {
                        val stepMs = when (displaySettings.autoScrollSpeed) {
                            1 -> 65L
                            2 -> 38L
                            else -> 20L
                        }
                        while (true) {
                            delay(stepMs)
                            if (pageScroll.value < pageScroll.maxValue) {
                                pageScroll.scrollTo(pageScroll.value + 1)
                            } else {
                                break
                            }
                        }
                    }
                }
                BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                    val viewportH = maxHeight
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = viewportH)
                            .then(
                                // v87: تعطيل مستشعر اللمس الخارجي في الوضع التفاعلي المتجه حتى لا يتعارض مع تظليل الآية أو النقر على غريب القرآن
                                if (useVectorInteractive) Modifier
                                else Modifier.pointerInput(pageIndex, ayahsForThisPage.size) {
                                    detectTapGestures(
                                        onTap = {
                                            if (showLongPressDialog) showLongPressDialog = false
                                            else onToggleBars()
                                        },
                                        onLongPress = { offset ->
                                            val hPx = size.height.toFloat().coerceAtLeast(1f)
                                            val fracY = (offset.y / hPx).coerceIn(0.08f, 0.92f)
                                            longPressFracY = fracY
                                            val count = ayahsForThisPage.size.coerceAtLeast(1)
                                            selectedAyahIdx = (fracY * count).toInt().coerceIn(0, count - 1)
                                            showLongPressDialog = true
                                        }
                                    )
                                }
                            )
                            .pointerInput(Unit) {
                                // v81: تفعيل التكبير بإصبعين فقط (pointers >= 2) ليعمل التمرير الأفقي بإصبع واحد بسلاسة 100%
                                awaitEachGesture {
                                    awaitFirstDown(requireUnconsumed = false)
                                    do {
                                        val event = awaitPointerEvent()
                                        val pressedCount = event.changes.count { it.pressed }
                                        if (pressedCount >= 2) {
                                            val zoom = event.calculateZoom()
                                            if (zoom != 1f) {
                                                val nextScale = (displaySettings.fontScale * zoom).coerceIn(0.75f, 1.75f)
                                                val updated = displaySettings.copy(fontScale = nextScale)
                                                displaySettings = updated
                                                SakinaMushafProPrefs.saveDisplay(readerCtx, updated)
                                                event.changes.forEach { it.consume() }
                                            }
                                        }
                                    } while (event.changes.any { it.pressed })
                                }
                            }
                            .verticalScroll(pageScroll)
                            .padding(
                                start = if (isWebpPackReady && !useVectorInteractive) 0.dp else (maxWidth * 0.066f).coerceAtLeast(19.dp),
                                end = if (isWebpPackReady && !useVectorInteractive) 0.dp else (maxWidth * 0.066f).coerceAtLeast(19.dp),
                                top = if (isWebpPackReady && !useVectorInteractive) 0.dp else (viewportH * 0.053f).coerceAtLeast(38.dp),
                                bottom = if (isWebpPackReady && !useVectorInteractive) 0.dp else (viewportH * 0.055f).coerceAtLeast(42.dp)
                            ),
                        verticalArrangement = if (isWebpPackReady && !useVectorInteractive) Arrangement.Center else Arrangement.Top,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                    val combinedAyahs = buildAnnotatedString {
                        ayahsForThisPage.forEachIndexed { aIdx, ayah ->
                            val isHl = showLongPressDialog && (pageIndex + 1 == state.currentReaderPage) && (aIdx == selectedAyahIdx)
                            val hlBg = if (isHl) Color(0x55D4AF37) else Color.Unspecified
                            withStyle(SpanStyle(background = hlBg)) {
                                append(ayah.styledText)
                                withStyle(
                                    SpanStyle(
                                        color = if (isParchment) Color(0xFF9C762F) else SakinaOrbitalColors.SoftGoldGlow,
                                        fontWeight = FontWeight.Bold
                                    )
                                ) {
                                    append(" ﴿${ayah.ayahNumber}﴾ ")
                                }
                            }
                        }
                    }

                    val charCount = combinedAyahs.length
                    val autoFontSp = when {
                        charCount < 280 -> 25.sp
                        charCount < 480 -> 21.sp
                        charCount < 700 -> 18.5.sp
                        charCount < 950 -> 16.5.sp
                        else -> 15.sp
                    }
                    val autoLineSp = when {
                        charCount < 280 -> 44.sp
                        charCount < 480 -> 36.sp
                        charCount < 700 -> 31.sp
                        charCount < 950 -> 27.sp
                        else -> 24.sp
                    }
                    var pageBmp by remember(state.riwayah, pageIndex, isWebpPackReady) { mutableStateOf<Bitmap?>(null) }
                    LaunchedEffect(state.riwayah, pageIndex, isWebpPackReady) {
                        pageBmp = if (isWebpPackReady) {
                            SakinaPrintedMushafEngine.loadPageBitmap(readerCtx, state.riwayah, pageIndex + 1)
                        } else null
                    }
                    if (pageBmp != null && !useVectorInteractive) {
                        Image(
                            bitmap = pageBmp!!.asImageBitmap(),
                            contentDescription = "صفحة ${pageIndex + 1}",
                            contentScale = ContentScale.FillBounds,
                            colorFilter = ColorFilter.tint(pageTextColor),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(viewportH)
                                .graphicsLayer {
                                    scaleX = displaySettings.fontScale
                                    scaleY = displaySettings.fontScale
                                }
                                .alpha(if (hideAyahsForTest) 0.06f else 1f)
                        )
                    } else {
                        SakinaInteractiveVectorMushafPage(
                            pageNum = pageIndex + 1,
                            ayahs = ayahsForThisPage,
                            isParchment = isParchment,
                            pageTextColor = pageTextColor,
                            fontScale = displaySettings.fontScale,
                            lineSpacingScale = displaySettings.lineSpacingScale,
                            fallbackFontFamily = quranFontFamily,
                            highlightedAyahIdx = if (showLongPressDialog && pageIndex + 1 == state.currentReaderPage) selectedAyahIdx else -1,
                            bookmarkedAyahNum = if (pageIndex + 1 == state.currentReaderPage) bookmarkedAyahNum else null,
                            hideAyahsForTest = hideAyahsForTest,
                            onAyahLongPress = { aIdx, fracY ->
                                selectedAyahIdx = aIdx
                                longPressFracY = fracY
                                activeGharibBubble = null
                                showLongPressDialog = true
                            },
                            onAyahNumberTap = { ayNum ->
                                onToggleBookmark()
                                if (bookmarkedAyahNum == ayNum) {
                                    bookmarkedAyahNum = null
                                    bookmarkToastText = "تم إلغاء علامة التوقف عن الآية ($ayNum)"
                                } else {
                                    bookmarkedAyahNum = ayNum
                                    bookmarkToastText = "✓ تم اختيار الآية ($ayNum) كعلامة توقف"
                                }
                            },
                            onGharibWordTap = { w, m ->
                                activeGharibBubble = w to m
                            },
                            onPlainTap = {
                                if (activeGharibBubble != null) activeGharibBubble = null
                                else if (showLongPressDialog) showLongPressDialog = false
                                else onToggleBars()
                            },
                            ornateTheme = ornateTheme,
                            surahStartName = state.surahs.firstOrNull { it.startPage == pageIndex + 1 }?.arabicName,
                            headingFontFamily = ornateCalligraphyFont,
                            highlightedAyahNumOverride = if (showLongPressDialog && pageIndex + 1 == state.currentReaderPage) selectedAyahNum else null,
                            onAyahLongPressWithNum = { aIdx, aNum, fracY ->
                                selectedAyahIdx = aIdx
                                selectedAyahNum = aNum
                                longPressFracY = fracY
                                activeGharibBubble = null
                                showLongPressDialog = true
                            },
                            revealedHifzAyahs = revealedHifzAyahs,
                            onHifzAyahTap = { aNum ->
                                revealedHifzAyahs = if (aNum in revealedHifzAyahs) revealedHifzAyahs - aNum else revealedHifzAyahs + aNum
                            },
                            modifier = Modifier.height((viewportH * 0.865f).coerceAtLeast(360.dp))
                        )
                    }
                    }
                }
            }

            // طبقة درجة الاصفرار لحماية العين (Eye-Care Warmth Filter)
            if (displaySettings.warmthYellow > 0.01f) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFFFFB74D).copy(alpha = displaySettings.warmthYellow))
                )
            }

            // v99: ترويسات متمركزة بدقة داخل الكرتوشات العلوية + شريط سفلي نظيف خالٍ من الازدحام
            if (useVectorInteractive) {
                BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                    val fW = maxWidth
                    val fH = maxHeight
                    val topCartoucheH = (fH * 0.042f).coerceIn(22.dp, 34.dp)
                    val topCartoucheY = (fH * 0.006f).coerceAtLeast(3.dp)
                    val textColorHdr = if (isParchment) ornateTheme.textOnCream else SakinaLuxuryColors.SoftGoldGlow
                    val accentCol = if (isParchment) ornateTheme.accentColor else SakinaLuxuryColors.SoftGoldGlow

                    // 1. زر القائمة (☰) في الزاوية العلوية اليمنى (start في RTL)
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(start = (fW * 0.022f).coerceAtLeast(7.dp), top = topCartoucheY)
                            .size(27.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isParchment) Color(0xF0F6F2DF) else Color(0xEE082E26))
                            .border(0.95.dp, accentCol, RoundedCornerShape(8.dp))
                            .clickable { showMushafMenuDialog = true },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("☰", color = textColorHdr, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }

                    // 2. كرتوشة الجزء (متمركزة بدقة داخل المساحة الكريمية للكرتوشة العلوية اليمنى دون ملامسة الزخرفة)
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(start = fW * 0.185f, top = topCartoucheY)
                            .width(fW * 0.195f)
                            .height(topCartoucheH),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "الجزء ${SakinaQcf4FontManager.toArabicIndicDigits(SakinaMushafProPrefs.approxJuzForPage(state.currentReaderPage))}",
                            color = textColorHdr,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = ornateCalligraphyFont,
                            maxLines = 1,
                            style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
                        )
                    }

                    // 3. كرتوشة اسم السورة (متمركزة بدقة داخل المساحة الكريمية للكرتوشة العلوية اليسرى)
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(end = fW * 0.185f, top = topCartoucheY)
                            .width(fW * 0.195f)
                            .height(topCartoucheH),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = state.surahs.lastOrNull { it.startPage <= state.currentReaderPage }?.arabicName ?: state.currentReaderSurah,
                            color = textColorHdr,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = ornateCalligraphyFont,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
                        )
                    }

                    // 4. زر البحث الشامل (🔍) في الزاوية العلوية اليسرى (end في RTL)
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(end = (fW * 0.022f).coerceAtLeast(7.dp), top = topCartoucheY)
                            .size(27.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isParchment) Color(0xF0F6F2DF) else Color(0xEE082E26))
                            .border(0.95.dp, accentCol, RoundedCornerShape(8.dp))
                            .clickable { showSearchModal = true },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "بحث",
                            tint = textColorHdr,
                            modifier = Modifier.size(14.5.dp)
                        )
                    }

                    // 5. الشريط السفلي النظيف (v99): رقم الصفحة (1234) في الميدالية الوسطى + زر العين (👁) الرشيق فقط
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = (fH * 0.005f).coerceAtLeast(2.dp))
                            .width(fW * 0.14f)
                            .height((fH * 0.044f).coerceIn(24.dp, 36.dp))
                            .clickable { showJumpPageDialog = true },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = SakinaQcf4FontManager.toArabicIndicDigits(state.currentReaderPage),
                            color = textColorHdr,
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = ornateCalligraphyFont,
                            maxLines = 1,
                            style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
                        )
                    }

                    // زر العين (👁) للتحفيظ التفاعلي بجانب الميدالية السفلية دون تغطية زاوية البرواز
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(end = (fW * 0.18f).coerceAtLeast(56.dp), bottom = (fH * 0.009f).coerceAtLeast(5.dp))
                            .size(26.dp)
                            .clip(CircleShape)
                            .background(if (hideAyahsForTest) accentCol else if (isParchment) Color(0xF0F6F2DF) else Color(0xEE06231D))
                            .border(0.9.dp, accentCol, CircleShape)
                            .clickable { hideAyahsForTest = !hideAyahsForTest },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("👁", fontSize = 11.5.sp)
                    }
                }
            }
        }

        // 4. قوس الفقاعات البلورية المضيئة (v82): يظهر القوس وحده أولاً فوق تظليل ذهبي شفاف على الآية المختارة بلا أي بطاقة
        AnimatedVisibility(
            visible = showLongPressDialog,
            enter = fadeIn(tween(180)),
            exit = fadeOut(tween(150)),
            modifier = Modifier.fillMaxSize()
        ) {
            val pageAyahs = remember(state.currentReaderPage) { pageAyahsProvider(state.currentReaderPage) }
            val safeIdx = (selectedAyahNum?.let { n -> pageAyahs.indexOfFirst { it.ayahNumber == n }.takeIf { it >= 0 } } ?: selectedAyahIdx)
                .coerceIn(0, (pageAyahs.lastIndex).coerceAtLeast(0))
            val activeAyah = pageAyahs.getOrNull(safeIdx)
            val ayahText = activeAyah?.styledText?.text ?: ""
            val ayahNum = selectedAyahNum ?: activeAyah?.ayahNumber ?: 1
            var showBubbleTajweed by remember(safeIdx, state.currentReaderPage) { mutableStateOf(false) }
            var showBubbleTranslation by remember(safeIdx, state.currentReaderPage) { mutableStateOf(false) }
            var translationLang by remember { mutableStateOf("EN") }
            var directTranslationText by remember(safeIdx, state.currentReaderPage, translationLang) { mutableStateOf<String?>(null) }
            var isLoadingTranslation by remember(safeIdx, state.currentReaderPage, translationLang) { mutableStateOf(false) }
            var selectedVocabWord by remember(safeIdx, state.currentReaderPage) { mutableStateOf<Pair<String, String>?>(null) }
            val activeSurahForTr = remember(state.currentReaderPage, state.surahs) {
                state.surahs.lastOrNull { it.startPage <= state.currentReaderPage }?.number ?: 1
            }
            LaunchedEffect(showBubbleTranslation, activeSurahForTr, ayahNum, translationLang) {
                if (showBubbleTranslation) {
                    isLoadingTranslation = true
                    val trMap = SakinaTafsirPacksManager.fetchSurahTranslationByLang(readerCtx, activeSurahForTr, translationLang)
                    directTranslationText = trMap[ayahNum] ?: "تعذّر جلب ترجمة هذه الآية حالياً؛ تحقق من اتصال الإنترنت لتحميلها وحفظها أوفلاين."
                    isLoadingTranslation = false
                }
            }

            val arcBloom by animateFloatAsState(
                targetValue = if (showLongPressDialog) 1f else 0f,
                animationSpec = spring(stiffness = Spring.StiffnessMediumLow, dampingRatio = 0.72f),
                label = "crystalArcBloomV82"
            )

            val colorCodedAyah = remember(ayahText) {
                buildAnnotatedString {
                    val words = ayahText.split(" ")
                    words.forEachIndexed { wIdx, word ->
                        val color = when {
                            word.contains("نّ") || word.contains("مّ") -> Color(0xFF4DE0A5)
                            word.contains("ءَا") || word.contains("ءَامَ") || word.contains("آ") -> Color(0xFFF5D061)
                            word.contains("قْ") || word.contains("طْ") || word.contains("بْ") || word.contains("جْ") || word.contains("دْ") -> Color(0xFF64B5F6)
                            word.contains("ىٰ") || word.contains("ٰ") -> Color(0xFFE57373)
                            else -> SakinaOrbitalColors.WarmCream
                        }
                        withStyle(SpanStyle(color = color, fontWeight = if (color != SakinaOrbitalColors.WarmCream) FontWeight.Bold else FontWeight.Normal)) {
                            append(word)
                        }
                        if (wIdx < words.lastIndex) append(" ")
                    }
                }
            }

            val detectedRules = remember(ayahText, state.riwayah) {
                val found = mutableListOf<Triple<String, Color, String>>()
                val words = ayahText.split(" ")
                words.firstOrNull { it.contains("نّ") || it.contains("مّ") }?.let { w ->
                    found.add(Triple("غنّة مشدّدة في «$w»", Color(0xFF4DE0A5), "حرف النون أو الميم المشدّد يُغَنّ من الخيشوم بمقدار حركتين."))
                }
                words.firstOrNull { it.contains("ءَا") || it.contains("ءَامَ") || it.contains("آ") }?.let { w ->
                    found.add(Triple("مدّ البدل في «$w»", Color(0xFFF5D061), "يُمدّ في رواية ورش بالقصر 2 أو التوسط 4 (المقدّم) أو الإشباع 6 حركات."))
                }
                words.firstOrNull { it.contains("قْ") || it.contains("طْ") || it.contains("بْ") || it.contains("جْ") || it.contains("دْ") }?.let { w ->
                    found.add(Triple("قلقلة في «$w»", Color(0xFF64B5F6), "اضطراب الحرف الساكن من حروف (قطب جد) ليُسمع له نبرة واضحة."))
                }
                words.firstOrNull { it.contains("ىٰ") || it.contains("ٰ") }?.let { w ->
                    found.add(Triple("تقليل/إمالة في «$w»", Color(0xFFE57373), "ذوات الياء في رواية ورش تُقرأ بالفتح أو التقليل بحسب موضعها."))
                }
                if (found.isEmpty()) {
                    found.add(
                        Triple(
                            if (state.riwayah == QuranRiwayah.WARSH) "أصول ورش" else "تجويد التلاوة",
                            Color(0xFF4DE0A5),
                            "مراعاة المد الطبيعي حركتين وإتمام الحركات ومخارج الحروف."
                        )
                    )
                }
                found
            }

            // معجم غريب القرآن المدمج (Point 13)
            val gharibDict = remember {
                mapOf(
                    "غِشَٰوَةٌ" to "غطاء وحجاب يحول دون الإبصار والاهتداء.",
                    "خَتَمَ" to "طبع وأغلق فلا ينفذ إليها الحق.",
                    "مَرَضٌ" to "شك ونفاق وفساد في الاعتقاد.",
                    "طُغۡيَٰنِهِمۡ" to "مجاوزتهم الحدّ في الكفر والعناد.",
                    "يَعۡمَهُونَ" to "يتحيّرون ويتردّدون في الضلال.",
                    "ٱلسُّفَهَآءُ" to "خفاف العقول الذين لا يحسنون التمييز.",
                    "يَمُدُّهُمۡ" to "يملي لهم ويمهلهم استدراجاً.",
                    "ٱلۡمُتَّقِينَ" to "الذين يتّقون عذاب الله بفعل أوامره واجتناب نواهيه.",
                    "ٱلۡغَيۡبِ" to "كل ما غاب عن الحواس ممّا أخبر به الوحي.",
                    "يُوقِنُونَ" to "يصدقون تصديقاً جازماً لا شك فيه."
                )
            }
            val vocabChips = remember(ayahText) {
                ayahText.split(" ")
                    .map { it.trim() }
                    .filter { it.length >= 3 }
                    .distinct()
                    .mapNotNull { w ->
                        val exact = gharibDict[w]
                        if (exact != null) w to exact else null
                    }
                    .ifEmpty {
                        ayahText.split(" ").map { it.trim() }.filter { it.length >= 4 }.distinct().take(3)
                            .map { w -> w to "مفردة قرآنية في ${state.currentReaderSurah} (آية $ayahNum) — افتح «تفسير» لبيانها الكامل." }
                    }
            }

            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { showLongPressDialog = false }
            ) {
                val ayahSegments = remember(state.currentReaderPage, safeIdx, pageAyahs) {
                    SakinaAyahCoordsEngine.computeAyahSegments(
                        ctx = readerCtx,
                        pageNum = state.currentReaderPage,
                        pageAyahs = pageAyahs,
                        targetAyahIdx = safeIdx
                    )
                }

                // 1. في وضع الصور المطبوعة: محرك إحداثيات الآيات يرسم تظليلاً متعدد الأسطر من بداية الآية حتى نهايتها
                if (isWebpPackReady && !useVectorInteractive) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        for (seg in ayahSegments) {
                            val leftPx = seg.leftFrac * size.width
                            val rightPx = seg.rightFrac * size.width
                            val topPx = seg.topFrac * size.height
                            val botPx = seg.bottomFrac * size.height
                            drawRoundRect(
                                color = Color(0x48D4AF37),
                                topLeft = Offset(leftPx, topPx),
                                size = Size((rightPx - leftPx).coerceAtLeast(12f), (botPx - topPx).coerceAtLeast(14f)),
                                cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
                            )
                            drawRoundRect(
                                color = Color(0x99F5DC96),
                                topLeft = Offset(leftPx, topPx),
                                size = Size((rightPx - leftPx).coerceAtLeast(12f), (botPx - topPx).coerceAtLeast(14f)),
                                cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx()),
                                style = Stroke(width = 0.9.dp.toPx())
                            )
                        }
                    }
                }

                // 2. ربط موضع قوس الفقاعات مباشرةً بموضع الآية المظلّلة (فوقها مباشرة، أو أسفلها إن كانت في أعلى الصفحة) — v85
                val firstSegTopY = if (isWebpPackReady && !useVectorInteractive && ayahSegments.isNotEmpty()) maxHeight * ayahSegments.first().topFrac else maxHeight * longPressFracY
                val lastSegBotY = if (isWebpPackReady && !useVectorInteractive && ayahSegments.isNotEmpty()) maxHeight * ayahSegments.last().bottomFrac else firstSegTopY + 40.dp
                val arcPosY = if (firstSegTopY >= 152.dp) {
                    (firstSegTopY - 142.dp).coerceAtLeast(12.dp)
                } else {
                    (lastSegBotY + 8.dp).coerceAtMost((maxHeight - 160.dp).coerceAtLeast(12.dp))
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth(0.96f)
                        .align(Alignment.TopCenter)
                        .absoluteOffset(y = arcPosY)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    val copyPayload = "$ayahText ﴿$ayahNum﴾ — ${state.currentReaderSurah}"
                    // إصلاح تبديل الأيقونات: ترجمة (الكرة الأرضية)، تجويد (الفقاعة البلورية 22961.webp)
                    val arcBubbles: List<Triple<String, Int, () -> Unit>> = listOf(
                        Triple("علامة", R.drawable.ic_bubble_bookmark) {
                            onToggleBookmark()
                            bookmarkToastText = if (isCurrentPageBookmarked) "تم إلغاء علامة التوقف" else "✓ تم اختيار الآية ($ayahNum) كعلامة توقف"
                            showLongPressDialog = false
                        },
                        Triple("ترجمة", R.drawable.ic_bubble_tajweed) {
                            showBubbleTranslation = !showBubbleTranslation
                            if (showBubbleTranslation) showBubbleTajweed = false
                        },
                        Triple("استماع", R.drawable.ic_bubble_listen) {
                            showLongPressDialog = false
                            val sNum = activeSurahForTr
                            singleAyahSurahNum = sNum
                            singleAyahNum = ayahNum
                            singleAyahPlaying = true
                            playingSingleAyahLabel = "${state.currentReaderSurah} · آية $ayahNum"
                            scope.launch {
                                SakinaSingleAyahAudioPlayer.playSingleAyah(
                                    ctx = readerCtx,
                                    surahNumber = sNum,
                                    ayahNumber = ayahNum,
                                    reciterName = state.player.reciterName,
                                    onComplete = {
                                        if (singleAyahRepeat) {
                                            scope.launch {
                                                SakinaSingleAyahAudioPlayer.playSingleAyah(
                                                    ctx = readerCtx,
                                                    surahNumber = singleAyahSurahNum,
                                                    ayahNumber = singleAyahNum,
                                                    reciterName = state.player.reciterName,
                                                    onComplete = { singleAyahPlaying = false },
                                                    onError = { singleAyahPlaying = false }
                                                )
                                            }
                                        } else {
                                            singleAyahPlaying = false
                                        }
                                    },
                                    onError = {
                                        singleAyahPlaying = false
                                        bookmarkToastText = "تعذّر تشغيل صوت الآية — تحقق من الاتصال"
                                    }
                                )
                            }
                        },
                        Triple("نسخ", R.drawable.ic_bubble_copy) {
                            val cm = readerCtx.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            cm.setPrimaryClip(ClipData.newPlainText("Quran", copyPayload))
                            bookmarkToastText = "✓ تم نسخ الآية ($ayahNum)"
                            showLongPressDialog = false
                        },
                        Triple("تجويد", R.drawable.ic_crystal_medallion_emerald_3d) {
                            showBubbleTajweed = !showBubbleTajweed
                            if (showBubbleTajweed) showBubbleTranslation = false
                        },
                        Triple("تفسير", R.drawable.ic_bubble_tafsir) {
                            showLongPressDialog = false
                            showPageTafsirDialog = true
                        }
                    )

                    val xFracs = listOf(-0.42f, -0.26f, -0.09f, 0.09f, 0.26f, 0.42f)
                    val yDps = listOf(60f, 22f, 2f, 2f, 22f, 60f)

                    BoxWithConstraints(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(138.dp)
                    ) {
                        val boxW = maxWidth
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val originX = size.width / 2f
                            val originY = size.height
                            for (i in xFracs.indices) {
                                val targetX = originX + size.width * xFracs[i] * arcBloom
                                val targetY = (yDps[i] + 24f).dp.toPx()
                                val ctrlX = originX + (targetX - originX) * 0.35f
                                val ctrlY = originY - (originY - targetY) * 0.55f
                                val ray = Path().apply {
                                    moveTo(originX, originY)
                                    quadraticBezierTo(ctrlX, ctrlY, targetX, targetY)
                                }
                                drawPath(
                                    path = ray,
                                    brush = Brush.verticalGradient(
                                        listOf(Color(0xBBFFF2C2), Color(0x666AE8B8), Color(0x22FFFFFF))
                                    ),
                                    style = Stroke(width = 1.5.dp.toPx(), cap = StrokeCap.Round)
                                )
                            }
                        }

                        for (i in arcBubbles.indices) {
                            val (lbl, resId, onTap) = arcBubbles[i]
                            val xOff = (boxW * xFracs[i]) * arcBloom
                            val yOff = (yDps[i] * arcBloom).dp
                            // v84: دمج الرمز واسم الوظيفة داخل الكرة البلورية نفسها دون أي بطاقات خارجية تحتها
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopCenter)
                                    .absoluteOffset(x = xOff, y = yOff)
                                    .size(58.dp)
                                    .alpha(arcBloom)
                                    .clip(CircleShape)
                                    .clickable { onTap() },
                                contentAlignment = Alignment.Center
                            ) {
                                Image(
                                    painter = painterResource(id = resId),
                                    contentDescription = lbl,
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier.fillMaxSize()
                                )
                                Text(
                                    text = lbl,
                                    color = Color(0xFF062A20),
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontFamily = bodyFontFamily,
                                    maxLines = 1,
                                    style = TextStyle(
                                        shadow = Shadow(
                                            color = Color(0xEEFFFFFF),
                                            offset = Offset(0f, 0.8f),
                                            blurRadius = 3f
                                        )
                                    ),
                                    modifier = Modifier
                                        .align(Alignment.BottomCenter)
                                        .padding(bottom = 5.dp)
                                )
                            }
                        }
                    }

                    // 3. بطاقة التجويد أو الترجمة لا تظهر إلا بعد أن يختار المستخدم الفقاعة (Point 12)
                    AnimatedVisibility(visible = showBubbleTajweed || showBubbleTranslation) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth(0.95f)
                                .padding(top = 6.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .background(Color(0xF206211C))
                                .border(1.1.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.78f), RoundedCornerShape(18.dp))
                                .padding(11.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            if (showBubbleTajweed) {
                                Text(
                                    text = colorCodedAyah,
                                    fontSize = 15.5.sp,
                                    lineHeight = 25.sp,
                                    textAlign = TextAlign.Center,
                                    fontFamily = quranFontFamily,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                for (rule in detectedRules) {
                                    Text(
                                        text = "● ${rule.first}: ${rule.third}",
                                        color = rule.second,
                                        fontSize = 11.sp,
                                        lineHeight = 16.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        fontFamily = bodyFontFamily
                                    )
                                }
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    items(vocabChips) { (word, meaning) ->
                                        Text(
                                            text = "✦ $word",
                                            color = Color(0xFF4DE0A5),
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(9.dp))
                                                .background(Color(0xAA062A22))
                                                .border(0.65.dp, Color(0x884DE0A5), RoundedCornerShape(9.dp))
                                                .clickable { selectedVocabWord = word to meaning }
                                                .padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                }
                                selectedVocabWord?.let { (w, m) ->
                                    Text(
                                        text = "«$w»: $m",
                                        color = Color(0xFFFFF3C4),
                                        fontSize = 11.sp,
                                        lineHeight = 16.sp,
                                        fontFamily = bodyFontFamily
                                    )
                                }
                            } else if (showBubbleTranslation) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "الترجمة (${state.currentReaderSurah} : $ayahNum)",
                                        color = SakinaLuxuryColors.SoftGoldGlow,
                                        fontSize = 11.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        fontFamily = headingFontFamily
                                    )
                                    // v84: مبدّل اللغة المستهدفة للترجمة مباشرة داخل الفقاعة
                                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                        listOf("EN" to "EN", "FR" to "FR", "TR" to "TR", "ID" to "ID", "UR" to "UR").forEach { (code, lbl) ->
                                            val sel = translationLang == code
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(8.dp))
                                                    .background(if (sel) SakinaLuxuryPalette.MetallicGoldButtonBrush else SolidColor(Color(0xAA041815)))
                                                    .border(0.7.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.65f), RoundedCornerShape(8.dp))
                                                    .clickable { translationLang = code }
                                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                                            ) {
                                                Text(
                                                    text = lbl,
                                                    color = if (sel) Color(0xFF061A17) else SakinaLuxuryColors.SoftGoldGlow,
                                                    fontSize = 9.5.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    fontFamily = SakinaNumeralFont
                                                )
                                            }
                                        }
                                    }
                                }
                                if (isLoadingTranslation) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        CircularProgressIndicator(
                                            color = SakinaLuxuryColors.SoftGoldGlow,
                                            strokeWidth = 2.dp,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = "جاري تحميل ترجمة الآية...",
                                            color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.85f),
                                            fontSize = 11.5.sp,
                                            fontFamily = bodyFontFamily
                                        )
                                    }
                                } else {
                                    Text(
                                        text = directTranslationText ?: "",
                                        color = SakinaOrbitalColors.WarmCream,
                                        fontSize = 12.5.sp,
                                        lineHeight = 19.sp,
                                        fontFamily = bodyFontFamily
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // v96: بطاقة شرح المفردة العصرية على شكل فقاعة زجاجية أنيقة بسهم سفلي
        AnimatedVisibility(
            visible = activeGharibBubble != null,
            enter = fadeIn(tween(150)) + slideInVertically(tween(180)) { it / 3 },
            exit = fadeOut(tween(140)),
            modifier = Modifier
                .align(Alignment.Center)
                .padding(horizontal = 26.dp)
        ) {
            activeGharibBubble?.let { (word, meaning) ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable { activeGharibBubble = null }
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .background(
                                Brush.verticalGradient(listOf(Color(0xF7072B23), Color(0xFA041714)))
                            )
                            .border(1.1.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.85f), RoundedCornerShape(20.dp))
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "✦ «$word»",
                                color = SakinaLuxuryColors.SoftGoldGlow,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = headingFontFamily
                            )
                            Box(
                                modifier = Modifier
                                    .size(22.dp)
                                    .clip(CircleShape)
                                    .background(Color(0x33D4AF37)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("✕", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                        Text(
                            text = meaning,
                            color = SakinaOrbitalColors.WarmCream,
                            fontSize = 12.5.sp,
                            lineHeight = 19.sp,
                            fontFamily = bodyFontFamily
                        )
                    }
                    // سهم الفقاعة السفلي
                    Canvas(modifier = Modifier.width(20.dp).height(10.dp)) {
                        val p = Path().apply {
                            moveTo(0f, 0f)
                            lineTo(size.width, 0f)
                            lineTo(size.width / 2f, size.height)
                            close()
                        }
                        drawPath(p, color = Color(0xFA041714))
                        drawLine(SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.85f), Offset(0f, 0f), Offset(size.width / 2f, size.height), strokeWidth = 1.2.dp.toPx())
                        drawLine(SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.85f), Offset(size.width, 0f), Offset(size.width / 2f, size.height), strokeWidth = 1.2.dp.toPx())
                    }
                }
            }
        }

        // v97: شريط مساعد رشيق لوضع التحفيظ التفاعلي (ميزة العين 👁)
        AnimatedVisibility(
            visible = hideAyahsForTest,
            enter = fadeIn(tween(150)) + slideInVertically(tween(180)) { it / 2 },
            exit = fadeOut(tween(140)),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp, start = 20.dp, end = 20.dp)
        ) {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xF006241E))
                    .border(0.9.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.75f), RoundedCornerShape(20.dp))
                    .padding(horizontal = 12.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "👁 وضع التحفيظ: المس أي آية لإظهارها",
                    color = SakinaOrbitalColors.WarmCream,
                    fontSize = 10.5.sp,
                    fontFamily = bodyFontFamily
                )
                Text(
                    text = "إخفاء الكل",
                    color = SakinaLuxuryColors.SoftGoldGlow,
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = bodyFontFamily,
                    modifier = Modifier.clickable { revealedHifzAyahs = emptySet() }
                )
            }
        }

        // v97: المشغّل الصوتي الفاخر للآية المحددة (تشغيل/إيقاف · تكرار للتحفيظ · السابقة/التالية · إخفاء)
        AnimatedVisibility(
            visible = playingSingleAyahLabel != null,
            enter = fadeIn(tween(180)) + slideInVertically(tween(220)) { it / 2 },
            exit = fadeOut(tween(150)) + slideOutVertically(tween(180)) { it / 2 },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 14.dp, start = 14.dp, end = 14.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(Brush.verticalGradient(listOf(Color(0xFA072B23), Color(0xFA041513))))
                    .border(1.1.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.85f), RoundedCornerShape(22.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "✦ ${playingSingleAyahLabel ?: ""}",
                        color = SakinaLuxuryColors.SoftGoldGlow,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = headingFontFamily
                    )
                    Text(
                        text = state.player.reciterName,
                        color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.82f),
                        fontSize = 11.sp,
                        fontFamily = bodyFontFamily,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(Color(0x33D4AF37))
                            .clickable {
                                SakinaSingleAyahAudioPlayer.stop()
                                singleAyahPlaying = false
                                playingSingleAyahLabel = null
                            }
                            .padding(horizontal = 10.dp, vertical = 2.dp)
                    ) {
                        Text("▾ إخفاء", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 10.5.sp, fontWeight = FontWeight.Bold, fontFamily = bodyFontFamily)
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // الآية السابقة
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xAA041815))
                            .border(0.75.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
                            .clickable {
                                val prevA = (singleAyahNum - 1).coerceAtLeast(1)
                                singleAyahNum = prevA
                                selectedAyahNum = prevA
                                singleAyahPlaying = true
                                playingSingleAyahLabel = "${state.currentReaderSurah} · آية $prevA"
                                scope.launch {
                                    SakinaSingleAyahAudioPlayer.playSingleAyah(
                                        ctx = readerCtx,
                                        surahNumber = singleAyahSurahNum,
                                        ayahNumber = prevA,
                                        reciterName = state.player.reciterName,
                                        onComplete = { singleAyahPlaying = false },
                                        onError = { singleAyahPlaying = false }
                                    )
                                }
                            }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Text("⏮ السابقة", color = SakinaOrbitalColors.WarmCream, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = bodyFontFamily)
                    }

                    // تشغيل / إيقاف
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(SakinaLuxuryPalette.MetallicGoldButtonBrush)
                            .clickable {
                                if (singleAyahPlaying) {
                                    SakinaSingleAyahAudioPlayer.stop()
                                    singleAyahPlaying = false
                                } else {
                                    singleAyahPlaying = true
                                    scope.launch {
                                        SakinaSingleAyahAudioPlayer.playSingleAyah(
                                            ctx = readerCtx,
                                            surahNumber = singleAyahSurahNum,
                                            ayahNumber = singleAyahNum,
                                            reciterName = state.player.reciterName,
                                            onComplete = { singleAyahPlaying = false },
                                            onError = { singleAyahPlaying = false }
                                        )
                                    }
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (singleAyahPlaying) "⏸" else "▶",
                            color = Color(0xFF061B17),
                            fontSize = 17.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }

                    // الآية التالية
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xAA041815))
                            .border(0.75.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
                            .clickable {
                                val nextA = singleAyahNum + 1
                                singleAyahNum = nextA
                                selectedAyahNum = nextA
                                singleAyahPlaying = true
                                playingSingleAyahLabel = "${state.currentReaderSurah} · آية $nextA"
                                scope.launch {
                                    SakinaSingleAyahAudioPlayer.playSingleAyah(
                                        ctx = readerCtx,
                                        surahNumber = singleAyahSurahNum,
                                        ayahNumber = nextA,
                                        reciterName = state.player.reciterName,
                                        onComplete = { singleAyahPlaying = false },
                                        onError = { singleAyahPlaying = false }
                                    )
                                }
                            }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Text("التالية ⏭", color = SakinaOrbitalColors.WarmCream, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = bodyFontFamily)
                    }

                    // تكرار الآية للتحفيظ
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (singleAyahRepeat) Color(0xFF0E4B3B) else Color(0xAA041815))
                            .border(0.8.dp, if (singleAyahRepeat) SakinaLuxuryColors.SoftGoldGlow else SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                            .clickable { singleAyahRepeat = !singleAyahRepeat }
                            .padding(horizontal = 9.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = if (singleAyahRepeat) "🔁 مفعّل" else "🔁 تكرار",
                            color = if (singleAyahRepeat) SakinaLuxuryColors.SoftGoldGlow else SakinaOrbitalColors.WarmCream.copy(alpha = 0.8f),
                            fontSize = 10.5.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = bodyFontFamily
                        )
                    }
                }
            }
        }

        // شريط تأكيد سفلي داكن وأنيق لمدة ثانيتين لعلامة التوقف والنسخ (22955.jpg — v81)
        AnimatedVisibility(
            visible = bookmarkToastText != null,
            enter = fadeIn(tween(180)) + slideInVertically(tween(220)) { it / 2 },
            exit = fadeOut(tween(180)) + slideOutVertically(tween(200)) { it / 2 },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 26.dp, start = 20.dp, end = 20.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xF0051B18))
                    .border(1.dp, SakinaLuxuryColors.SoftGoldGlow.copy(alpha = 0.78f), RoundedCornerShape(16.dp))
                    .padding(horizontal = 16.dp, vertical = 9.dp)
            ) {
                Text(
                    text = bookmarkToastText ?: "",
                    color = SakinaLuxuryColors.SoftGoldGlow,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = bodyFontFamily
                )
            }
        }

        // 5. بطاقة التفسير والإعراب وأسباب النزول الأنيقة المدمجة (v96) — للآية المظلّلة فقط، وتختفي بالنقر خارجها أو على إخفاء
        AnimatedVisibility(
            visible = showPageTafsirDialog,
            enter = fadeIn(tween(180)),
            exit = fadeOut(tween(150)),
            modifier = Modifier.fillMaxSize()
        ) {
            val activeSurahNum = remember(state.currentReaderPage, state.surahs) {
                state.surahs.lastOrNull { it.startPage <= state.currentReaderPage }?.number ?: 1
            }
            val studyAyahNum = selectedAyahNum ?: pageAyahsProvider(state.currentReaderPage).getOrNull(selectedAyahIdx)?.ayahNumber ?: 1
            val studyAyahText = pageAyahsProvider(state.currentReaderPage)
                .firstOrNull { it.ayahNumber == studyAyahNum }?.styledText?.text
                ?: pageAyahsProvider(state.currentReaderPage).firstOrNull()?.styledText?.text
                ?: ""

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0x28000000))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { showPageTafsirDialog = false },
                contentAlignment = Alignment.BottomCenter
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.42f)
                        .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                        .background(Brush.verticalGradient(listOf(Color(0xF6072720), Color(0xFA041412))))
                        .border(1.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.72f), RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                        .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null) { }
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${state.currentReaderSurah} · آية $studyAyahNum",
                            color = SakinaLuxuryColors.SoftGoldGlow,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = headingFontFamily
                        )
                        Box(
                            modifier = Modifier
                                .width(38.dp)
                                .height(3.5.dp)
                                .clip(CircleShape)
                                .background(SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.65f))
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xFF0E4B3B))
                                .border(0.75.dp, SakinaLuxuryColors.SoftGoldGlow.copy(alpha = 0.78f), RoundedCornerShape(10.dp))
                                .clickable { showPageTafsirDialog = false }
                                .padding(horizontal = 9.dp, vertical = 3.dp)
                        ) {
                            Text("إخفاء ▾", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 10.5.sp, fontWeight = FontWeight.Bold, fontFamily = bodyFontFamily)
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    // 3 تبويبات فقط (بدون تبويب الترجمة): التفسير · الإعراب · أسباب النزول
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(13.dp))
                            .background(Color(0xAA041815))
                            .border(0.75.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.50f), RoundedCornerShape(13.dp))
                            .padding(3.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        listOf("📖 التفسير", "✍ الإعراب", "📜 أسباب النزول").forEachIndexed { tIdx, tLbl ->
                            val sel = activeStudyTab == tIdx
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        if (sel) Brush.horizontalGradient(listOf(Color(0xFF0E4B3B), Color(0xFF156953)))
                                        else SolidColor(Color.Transparent)
                                    )
                                    .clickable { activeStudyTab = tIdx }
                                    .padding(vertical = 5.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = tLbl,
                                    color = if (sel) SakinaLuxuryColors.SoftGoldGlow else SakinaOrbitalColors.WarmCream.copy(alpha = 0.78f),
                                    fontSize = 11.sp,
                                    fontWeight = if (sel) FontWeight.Bold else FontWeight.Medium,
                                    fontFamily = bodyFontFamily,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Box(modifier = Modifier.fillMaxWidth().weight(1f)) {
                        when (activeStudyTab) {
                            0 -> SakinaSingleAyahTafsirPanel(
                                surahNumber = activeSurahNum,
                                surahName = state.currentReaderSurah,
                                ayahNumber = studyAyahNum,
                                ayahText = studyAyahText,
                                headingFontFamily = headingFontFamily,
                                bodyFontFamily = bodyFontFamily
                            )
                            1 -> SakinaAyahIrabPanel(
                                surahNumber = activeSurahNum,
                                surahName = state.currentReaderSurah,
                                ayahNumber = studyAyahNum,
                                ayahText = studyAyahText,
                                headingFontFamily = headingFontFamily,
                                bodyFontFamily = bodyFontFamily,
                                quranFontFamily = quranFontFamily
                            )
                            else -> SakinaAsbabNuzulPanel(
                                surahNumber = activeSurahNum,
                                surahName = state.currentReaderSurah,
                                ayahNumber = studyAyahNum,
                                ayahText = studyAyahText,
                                headingFontFamily = headingFontFamily,
                                bodyFontFamily = bodyFontFamily
                            )
                        }
                    }
                }
            }
        }

        // 6. الخيار 2: الدرج الجانبي الزجاجي النحيف (Luxury Side Drawer) ينزلق بنعومة من اليمين بأقسام منظمة (v97)
        AnimatedVisibility(
            visible = showMushafMenuDialog,
            enter = fadeIn(tween(180)) + slideInHorizontally(tween(240)) { it / 2 },
            exit = fadeOut(tween(150)) + slideOutHorizontally(tween(200)) { it / 2 },
            modifier = Modifier.fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0x66000000))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { showMushafMenuDialog = false },
                contentAlignment = Alignment.CenterStart
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(0.74f)
                        .clip(RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp))
                        .background(Brush.verticalGradient(listOf(Color(0xFA072922), Color(0xFA041412))))
                        .border(1.1.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.72f), RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp))
                        .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null) { }
                        .padding(horizontal = 14.dp, vertical = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "✦ قائمة المصحف",
                            color = SakinaLuxuryColors.SoftGoldGlow,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = headingFontFamily
                        )
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(Color(0x33D4AF37))
                                .clickable { showMushafMenuDialog = false },
                            contentAlignment = Alignment.Center
                        ) {
                            Text("✕", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    HorizontalDivider(color = SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.30f), thickness = 0.8.dp)

                    // قسم السمات الأربع كدوائر لونية مذهّبة أنيقة
                    Text(
                        text = "سمة البرواز",
                        color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.75f),
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = bodyFontFamily
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        MushafOrnateTheme.values().forEach { th ->
                            val isSel = ornateTheme == th
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier
                                    .clickable {
                                        ornateTheme = th
                                        mushafThemePrefs.edit().putString("ornate_theme", th.id).apply()
                                    }
                                    .padding(horizontal = 4.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(CircleShape)
                                        .background(th.accentColor)
                                        .border(
                                            width = if (isSel) 2.2.dp else 1.dp,
                                            color = if (isSel) SakinaLuxuryColors.SoftGoldGlow else Color(0x66FFFFFF),
                                            shape = CircleShape
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isSel) Text("✓", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                }
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = th.shortAr,
                                    color = if (isSel) SakinaLuxuryColors.SoftGoldGlow else SakinaOrbitalColors.WarmCream.copy(alpha = 0.75f),
                                    fontSize = 10.sp,
                                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal,
                                    fontFamily = bodyFontFamily
                                )
                            }
                        }
                    }

                    HorizontalDivider(color = SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.25f), thickness = 0.7.dp)

                    // أقسام منظمة: التنقل · المظهر · التصفح (v97)
                    Column(
                        modifier = Modifier.fillMaxWidth().weight(1f).verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        val sections: List<Pair<String, List<Pair<Triple<String, String, String>, () -> Unit>>>> = listOf(
                            "التنقل" to listOf(
                                Triple("📚", "فهرس السور والأجزاء", "الرجوع إلى الفهرس") to { showMushafMenuDialog = false; onCloseReader() },
                                Triple("🔍", "البحث الشامل", "كلمة، آية، سورة، جزء، حزب") to { showMushafMenuDialog = false; showSearchModal = true },
                                Triple("🔖", "العلامات المرجعية", "عرض وحفظ العلامات") to { showMushafMenuDialog = false; showBookmarks10Dialog = true },
                                Triple("📜", "جميع المعاني", "غريب ومعاني كلمات الصفحة") to { showMushafMenuDialog = false; showMeaningsDialog = true }
                            ),
                            "المظهر" to listOf(
                                Triple("🌙", "مظهر الصفحة", if (isParchment) "التبديل إلى الوضع الليلي" else "التبديل إلى الورق الكريمي") to { showMushafMenuDialog = false; onToggleReaderTheme() },
                                Triple("⚙", "إعدادات الخط والعرض", "حجم الخط، السطوع، التمرير") to { showMushafMenuDialog = false; showDisplayDialog = true }
                            ),
                            "التصفح" to listOf(
                                Triple("📖", "تبديل الرواية", if (state.riwayah == QuranRiwayah.HAFS) "الحالية: حفص ← ورش" else "الحالية: ورش ← حفص") to { showMushafMenuDialog = false; onRiwayahToggle() },
                                Triple("↕", "وضع التصفح", if (isVerticalScrollMode) "التبديل إلى تقليب أفقي" else "التبديل إلى تمرير عمودي") to { showMushafMenuDialog = false; isVerticalScrollMode = !isVerticalScrollMode },
                                Triple("👁", "وضع التحفيظ", if (hideAyahsForTest) "إظهار جميع الآيات" else "إخفاء الآيات للتسميع") to { showMushafMenuDialog = false; hideAyahsForTest = !hideAyahsForTest },
                                Triple("✨", "دليل الميزات", "عرض شرائح شرح خصائص المصحف") to { showMushafMenuDialog = false; showFeatureSlides = true }
                            )
                        )
                        sections.forEach { (secTitle, secItems) ->
                            Text(
                                text = "◆ $secTitle",
                                color = SakinaLuxuryColors.ChampagneGold,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = headingFontFamily,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                            secItems.forEach { (meta, action) ->
                                val (icon, title, sub) = meta
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(13.dp))
                                        .background(Color(0xAA041815))
                                        .border(0.75.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.38f), RoundedCornerShape(13.dp))
                                        .clickable { action() }
                                        .padding(horizontal = 11.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Text(icon, fontSize = 14.5.sp)
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(title, color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 12.sp, fontWeight = FontWeight.Bold, fontFamily = headingFontFamily)
                                        Text(sub, color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.72f), fontSize = 10.sp, fontFamily = bodyFontFamily)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // 7. v98: شرائح التعليم والتعريف بميزات المصحف عند الفتح (بتصميم عصري فاخر)
        if (showFeatureSlides) {
            SakinaMushafOnboardingOverlay(
                ornateTheme = ornateTheme,
                headingFontFamily = headingFontFamily,
                bodyFontFamily = bodyFontFamily,
                onDismiss = { dontShowAgain ->
                    if (dontShowAgain) {
                        onboardPrefs.edit().putBoolean("hide_feature_slides", true).apply()
                    }
                    showFeatureSlides = false
                }
            )
        }
    }

    if (showSearchModal) {
        SakinaMushafSearchDialog(
            surahs = state.surahs,
            headingFontFamily = headingFontFamily,
            bodyFontFamily = bodyFontFamily,
            onJumpToPage = { target ->
                showSearchModal = false
                scope.launch { pagerState.animateScrollToPage((target - 1).coerceIn(0, (state.totalPages - 1).coerceAtLeast(0))) }
            },
            onDismiss = { showSearchModal = false }
        )
    }

    if (showDisplayDialog) {
        MushafDisplaySettingsDialog(
            settings = displaySettings,
            headingFontFamily = headingFontFamily,
            bodyFontFamily = bodyFontFamily,
            onUpdate = { updated ->
                displaySettings = updated
                SakinaMushafProPrefs.saveDisplay(readerCtx, updated)
            },
            onReplaySpotlight = {
                SakinaMushafProPrefs.markSpotlightSeen(readerCtx, false)
                showSpotlight = true
            },
            onDismiss = { showDisplayDialog = false }
        )
    }

    if (showBookmarks10Dialog) {
        MushafBookmarks10Dialog(
            currentPage = state.currentReaderPage,
            currentSurahName = state.currentReaderSurah,
            headingFontFamily = headingFontFamily,
            bodyFontFamily = bodyFontFamily,
            onJumpToPage = { target ->
                scope.launch { pagerState.animateScrollToPage((target - 1).coerceIn(0, (state.totalPages - 1).coerceAtLeast(0))) }
            },
            onDismiss = { showBookmarks10Dialog = false }
        )
    }

    if (showJumpPageDialog) {
        MushafJumpToPageDialog(
            currentPage = state.currentReaderPage,
            surahNameForPage = { p -> state.surahs.lastOrNull { it.startPage <= p }?.arabicName ?: state.currentReaderSurah },
            headingFontFamily = headingFontFamily,
            bodyFontFamily = bodyFontFamily,
            onJump = { target ->
                scope.launch { pagerState.animateScrollToPage((target - 1).coerceIn(0, (state.totalPages - 1).coerceAtLeast(0))) }
            },
            onDismiss = { showJumpPageDialog = false }
        )
    }

    if (showWebpPacksDialog) {
        var packTick by remember { mutableIntStateOf(0) }
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showWebpPacksDialog = false },
            containerColor = Color(0xFF061B18),
            title = {
                Text(
                    text = "حزم المصحف المطبوع (1080px WebP)",
                    color = SakinaLuxuryColors.SoftGoldGlow,
                    fontSize = 15.5.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = headingFontFamily
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "اختر حزمة الرواية المفضلة لتحميل 604 صفحة عالية الدقة شفافة الخلفية (تعمل أوفلاين للأبد فوق الإطار الذهبي الموحّد وتدعم الوضع الليلي وألوان الورق الـ 5):",
                        color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.85f),
                        fontSize = 11.5.sp,
                        lineHeight = 18.sp,
                        fontFamily = bodyFontFamily
                    )
                    PrintedMushafPack.values().forEach { pk ->
                        val readyCount = remember(packTick, packProgress.extractedPages) {
                            SakinaPrintedMushafEngine.downloadedPageCount(readerCtx, pk)
                        }
                        val ready = readyCount >= 600
                        val busy = (packProgress.isDownloading || packProgress.isExtracting) && packProgress.activePack == pk
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color(0xFF041515))
                                .border(0.9.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.55f), RoundedCornerShape(14.dp))
                                .padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(pk.titleAr, color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 13.sp, fontWeight = FontWeight.Bold, fontFamily = headingFontFamily)
                                    Text("${pk.subtitleAr} · ${pk.approxSizeLabel}", color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.72f), fontSize = 10.sp, fontFamily = bodyFontFamily)
                                }
                                if (ready) {
                                    Text(
                                        text = "حذف",
                                        color = Color(0xFFE58A7E),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.clickable {
                                            SakinaPrintedMushafEngine.deletePack(readerCtx, pk)
                                            packTick++
                                        }.padding(4.dp)
                                    )
                                } else if (!busy) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(SakinaLuxuryPalette.MetallicGoldButtonBrush)
                                            .clickable {
                                                scope.launch {
                                                    SakinaPrintedMushafEngine.downloadAndExtractPack(readerCtx, pk)
                                                    packTick++
                                                }
                                            }
                                            .padding(horizontal = 10.dp, vertical = 4.dp)
                                    ) {
                                        Text("تحميل", color = Color(0xFF071A18), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                            if (busy) {
                                LinearProgressIndicator(
                                    progress = { packProgress.progressFraction },
                                    color = SakinaLuxuryColors.SoftGoldGlow,
                                    trackColor = Color(0xFF10382F),
                                    modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp))
                                )
                                Text(
                                    text = if (packProgress.isExtracting) "جاري الاستخراج: ${packProgress.extractedPages} / 604 صفحة" else "جاري التحميل: ${(packProgress.progressFraction * 100).toInt()}%",
                                    color = SakinaLuxuryColors.EmeraldGlow,
                                    fontSize = 10.5.sp,
                                    fontFamily = SakinaNumeralFont
                                )
                            } else if (ready) {
                                Text("✓ جاهزة أوفلاين ($readyCount / 604 صفحة)", color = SakinaLuxuryColors.EmeraldGlow, fontSize = 10.5.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                    val errMsgDlg: String = packProgress.errorMessage ?: ""
                    if (errMsgDlg.isNotBlank()) {
                        Text(text = errMsgDlg, color = Color(0xFFE58A7E), fontSize = 11.sp, fontFamily = bodyFontFamily)
                    }
                }
            },
            confirmButton = {
                androidx.compose.material3.TextButton(onClick = { showWebpPacksDialog = false }) {
                    Text("إغلاق", color = SakinaLuxuryColors.SoftGoldGlow, fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    if (showMeaningsDialog) {
        MushafPageMeaningsDialog(
            surahName = state.currentReaderSurah,
            headingFontFamily = headingFontFamily,
            bodyFontFamily = bodyFontFamily,
            onDismiss = { showMeaningsDialog = false }
        )
    }

    if (showGestureGuideDialog) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showGestureGuideDialog = false },
            containerColor = Color(0xFF061E1B),
            title = {
                Text(
                    text = "✦ دليل إيماءات القراءة السريع",
                    color = SakinaLuxuryColors.SoftGoldGlow,
                    fontSize = 15.5.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = headingFontFamily
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(
                        "🔍 التكبير بإصبعين" to "قرّب أو باعد بين إصبعين لتكبير وتصغير الخط والصفحة بسلاسة دون التأثير على تقليب الصفحات.",
                        "📖 تصفح أفقي أو عمودي" to "اسحب أفقياً لتقليب الصفحات، أو بدّل إلى التمرير العمودي المتصل من القرص الشعاعي في الأسفل.",
                        "✨ الضغط المطوّل والقرص الشعاعي" to "اضغط مطوّلاً على أي آية لفتح قوس الفقاعات البلورية (تفسير، تجويد ملوّن، استماع، علامة توقف). ويمكنك سحب القرص الشعاعي لأي مكان بضغطة مطوّلة."
                    ).forEach { (t, d) ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFF041413))
                                .border(0.8.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                                .padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(t, color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 12.5.sp, fontWeight = FontWeight.Bold, fontFamily = headingFontFamily)
                            Text(d, color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.88f), fontSize = 11.5.sp, lineHeight = 17.sp, fontFamily = bodyFontFamily)
                        }
                    }
                }
            },
            confirmButton = {
                androidx.compose.material3.TextButton(onClick = { showGestureGuideDialog = false }) {
                    Text("فهمت ✓", color = SakinaLuxuryColors.SoftGoldGlow, fontWeight = FontWeight.Bold)
                }
            }
        )
    }

}

@Composable
private fun ReaderTopChip(
    label: String,
    isActive: Boolean,
    bodyFontFamily: FontFamily,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(
                if (isActive) Brush.horizontalGradient(listOf(Color(0xEE0D3B30), Color(0xFF155344), Color(0xEE0D3B30)))
                else Brush.horizontalGradient(listOf(Color(0xCC071828), Color(0xCC0B2338)))
            )
            .border(
                width = if (isActive) 1.2.dp else 0.85.dp,
                brush = SakinaLuxuryPalette.MetallicGoldButtonBrush,
                shape = RoundedCornerShape(50)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 5.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = if (isActive) SakinaLuxuryColors.SoftGoldGlow else SakinaOrbitalColors.WarmCream.copy(alpha = 0.85f),
            fontSize = 11.5.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = bodyFontFamily,
            maxLines = 1
        )
    }
}

@Composable
private fun HafsTajweedLegendStrip(
    isParchment: Boolean,
    bodyFontFamily: FontFamily,
    onRuleClick: (TajweedRuleType) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(if (isParchment) Color(0xFFF5EFE0) else Color(0xFF0C2620))
            .padding(horizontal = 8.dp, vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        TajweedRuleType.entries.forEach { rule ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onRuleClick(rule) }
                    .padding(horizontal = 4.dp, vertical = 2.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(7.dp)
                        .background(rule.color, CircleShape)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = rule.arabicTitle,
                    color = if (isParchment) SakinaOrbitalColors.InkNavy.copy(alpha = 0.82f) else SakinaOrbitalColors.WarmCream.copy(alpha = 0.85f),
                    fontSize = 10.sp,
                    fontFamily = bodyFontFamily
                )
            }
        }
    }
}

@Composable
private fun WarshUsulInteractiveStrip(
    isParchment: Boolean,
    bodyFontFamily: FontFamily,
    onUsulClick: (WarshUsulRule) -> Unit
) {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .background(if (isParchment) Color(0xFFF5EFE0) else Color(0xFF0C2620))
            .padding(horizontal = 8.dp, vertical = 5.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
    ) {
        items(WarshUsulRule.entries) { rule ->
            Text(
                text = rule.arabicTitle,
                color = if (isParchment) SakinaOrbitalColors.DeepEmerald else SakinaOrbitalColors.SoftGoldGlow,
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = bodyFontFamily,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(SakinaOrbitalColors.ChampagneGold.copy(alpha = 0.16f))
                    .clickable { onUsulClick(rule) }
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            )
        }
    }
}

@Composable
private fun VerticalSpineScrubber(
    currentPage: Int,
    totalPages: Int,
    onPageChanged: (Int) -> Unit
) {
    BoxWithConstraints(
        modifier = Modifier
            .width(18.dp)
            .fillMaxHeight(0.84f)
            .pointerInput(totalPages) {
                detectVerticalDragGestures { change, _ ->
                    change.consume()
                    val fraction = (change.position.y / size.height.toFloat()).coerceIn(0f, 1f)
                    val target = (1 + (fraction * (totalPages - 1)).roundToInt()).coerceIn(1, totalPages)
                    onPageChanged(target)
                }
            },
        contentAlignment = Alignment.Center
    ) {
        val fraction = ((currentPage - 1).toFloat() / (totalPages - 1).coerceAtLeast(1)).coerceIn(0f, 1f)
        Canvas(modifier = Modifier.fillMaxSize()) {
            val x = size.width / 2f
            val topY = 8.dp.toPx()
            val botY = size.height - 8.dp.toPx()
            drawLine(
                color = SakinaLuxuryPalette.GoldRich.copy(alpha = 0.25f),
                start = Offset(x, topY),
                end = Offset(x, botY),
                strokeWidth = 5.dp.toPx(),
                cap = StrokeCap.Round
            )
            drawLine(
                brush = Brush.verticalGradient(
                    colors = listOf(SakinaLuxuryPalette.GoldDeep, SakinaLuxuryPalette.GoldSpecular, SakinaLuxuryPalette.GoldDeep)
                ),
                start = Offset(x, topY),
                end = Offset(x, botY),
                strokeWidth = 2.dp.toPx(),
                cap = StrokeCap.Round
            )
            val ticks = 28
            for (i in 0..ticks) {
                val ty = topY + (i.toFloat() / ticks) * (botY - topY)
                val tw = if (i % 4 == 0) 4.5.dp.toPx() else 2.2.dp.toPx()
                drawLine(
                    color = SakinaLuxuryPalette.GoldBright.copy(alpha = 0.45f),
                    start = Offset(x + 2.dp.toPx(), ty),
                    end = Offset(x + 2.dp.toPx() + tw, ty),
                    strokeWidth = 0.8.dp.toPx()
                )
            }
            val thumbY = topY + fraction * (botY - topY)
            drawGlowingLuxuryOrb(
                center = Offset(x, thumbY),
                coreRadiusPx = 5.dp.toPx(),
                coreColor = SakinaLuxuryPalette.GoldSpecular,
                haloColor = SakinaLuxuryPalette.GoldBright,
                haloScale = 2.6f,
                intensity = 1.0f
            )
        }
    }
}

// ============================================================================
// 5. المشغّل الصوتي الموجي الفاخر (Mini-Player + البطاقة الموسّعة التفاعلية)
// ============================================================================
@Composable
private fun KineticWaveMiniPlayer(
    player: QuranAudioPlayerState,
    strings: SakinaQuranStrings,
    bodyFontFamily: FontFamily,
    onExpandClick: () -> Unit,
    onPlayPauseClick: () -> Unit,
    onDownloadClick: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "wave")
    val wavePhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "wavePhase"
    )

    val progressFraction = when {
        player.audioStatus == SurahAudioStatus.DOWNLOADING -> player.downloadProgress.coerceIn(0f, 1f)
        player.totalDurationSec > 0 -> (player.currentPositionSec.toFloat() / player.totalDurationSec).coerceIn(0f, 1f)
        else -> 0f
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(62.dp)
            .clickable(onClick = onExpandClick)
    ) {
        Image(
            painter = painterResource(id = R.drawable.bg_quran_diamond_player_3d),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.matchParentSize()
        )
        Box(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(horizontal = 18.dp, vertical = 3.dp)
                    .fillMaxWidth(progressFraction)
                    .height(2.dp)
                    .background(SakinaOrbitalColors.SoftGoldGlow)
            )

            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 14.dp, end = 14.dp, top = 10.dp, bottom = 5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .clickable {
                            when (player.audioStatus) {
                                SurahAudioStatus.DOWNLOADED -> onPlayPauseClick()
                                SurahAudioStatus.NOT_DOWNLOADED -> onDownloadClick()
                                SurahAudioStatus.DOWNLOADING -> Unit
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_player_play_diamond_3d),
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxSize()
                    )
                    if (player.audioStatus != SurahAudioStatus.DOWNLOADED || player.isPlaying) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.radialGradient(
                                        listOf(Color(0xFF0E4A3A), Color(0xFF06251D))
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            when (player.audioStatus) {
                                SurahAudioStatus.DOWNLOADING -> {
                                    CircularProgressIndicator(
                                        progress = { player.downloadProgress.coerceIn(0f, 1f) },
                                        color = SakinaLuxuryColors.SoftGoldGlow,
                                        strokeWidth = 2.dp,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                SurahAudioStatus.NOT_DOWNLOADED -> {
                                    Canvas(modifier = Modifier.size(14.dp)) {
                                        drawDownloadVector(SakinaLuxuryColors.SoftGoldGlow)
                                    }
                                }
                                SurahAudioStatus.DOWNLOADED -> {
                                    Canvas(modifier = Modifier.size(12.dp)) {
                                        drawPauseVector(SakinaLuxuryColors.SoftGoldGlow)
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.width(10.dp))

                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = player.selectedSurahName,
                        style = TextStyle(
                            brush = SakinaLuxuryPalette.MetallicGoldTextBrush,
                            shadow = SakinaLuxuryPalette.GoldEngravedShadow,
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = bodyFontFamily,
                            platformStyle = PlatformTextStyle(includeFontPadding = false)
                        ),
                        maxLines = 1,
                        softWrap = false
                    )
                    val statusTag = when (player.audioStatus) {
                        SurahAudioStatus.DOWNLOADED -> "✓"
                        SurahAudioStatus.DOWNLOADING -> "${(player.downloadProgress * 100).roundToInt()}%"
                        SurahAudioStatus.NOT_DOWNLOADED -> "%.1fM".format(player.audioSizeMb)
                    }
                    Text(
                        text = "· ${player.reciterName} ($statusTag)",
                        color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.88f),
                        fontSize = 11.sp,
                        fontFamily = FontFamily.SansSerif,
                        style = TextStyle(
                            fontFeatureSettings = "tnum",
                            platformStyle = PlatformTextStyle(includeFontPadding = false)
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                }

                Canvas(
                    modifier = Modifier
                        .width(42.dp)
                        .height(22.dp)
                ) {
                    val bars = 7
                    val barWidth = 2.5.dp.toPx()
                    val gap = (size.width - bars * barWidth) / (bars - 1)
                    val heights = listOf(0.35f, 0.75f, 0.50f, 1.0f, 0.60f, 0.85f, 0.40f)
                    for (i in 0 until bars) {
                        val animFactor = if (player.isPlaying) {
                            0.35f + 0.65f * ((heights[i] + wavePhase * (if (i % 2 == 0) 0.4f else -0.3f)).coerceIn(0.2f, 1f))
                        } else {
                            heights[i] * 0.45f
                        }
                        val barH = size.height * animFactor
                        val x = i * (barWidth + gap)
                        val y = (size.height - barH) / 2f
                        drawRoundRect(
                            color = SakinaOrbitalColors.SoftGoldGlow.copy(alpha = if (player.isPlaying) 0.95f else 0.45f),
                            topLeft = Offset(x, y),
                            size = Size(barWidth, barH),
                            cornerRadius = CornerRadius(2.dp.toPx())
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ExpandedLuxuryAudioOverlay(
    player: QuranAudioPlayerState,
    bottomReserve: Dp = 0.dp,
    dimBackground: Boolean = true,
    strings: SakinaQuranStrings,
    headingFontFamily: FontFamily,
    bodyFontFamily: FontFamily,
    onDismiss: () -> Unit,
    onPlayPauseClick: () -> Unit,
    onDownloadClick: () -> Unit,
    onSeekToSec: (Int) -> Unit,
    onSkipBySec: (Int) -> Unit,
    onCycleSpeedClick: () -> Unit,
    onToggleRepeatClick: () -> Unit,
    onSleepTimerClick: () -> Unit,
    onReciterClick: () -> Unit
) {
    Box(
        modifier = if (dimBackground) {
            Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.58f))
                .clickable(onClick = onDismiss)
        } else {
            Modifier.fillMaxWidth()
        },
        contentAlignment = Alignment.BottomCenter
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = bottomReserve, start = 4.dp, end = 4.dp)
                .clickable(enabled = false, onClick = {})
        ) {
            Image(
                painter = painterResource(id = R.drawable.bg_quran_diamond_player_3d),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.matchParentSize()
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // v96: مقبض إخفاء ذهبي أنيق في أعلى منتصف المشغّل الماسي
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(Color(0xCC06241E))
                        .border(0.85.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.75f), RoundedCornerShape(50))
                        .clickable(onClick = onDismiss)
                        .padding(horizontal = 16.dp, vertical = 2.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("▾", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(6.dp))
                // 1. ترويسة السورة والقارئ مطابقة للقطة 22886.webp (◆ سورة ... · القارئ ◆)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "◆ ",
                        color = SakinaLuxuryColors.SoftGoldGlow,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = player.selectedSurahName,
                        style = TextStyle(
                            brush = SakinaLuxuryPalette.MetallicGoldTextBrush,
                            shadow = SakinaLuxuryPalette.GoldEngravedShadow,
                            fontSize = 16.5.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = headingFontFamily
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = " · ${player.reciterName} ▾ ",
                        color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.94f),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = bodyFontFamily,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0x440D4A3B))
                            .clickable(onClick = onReciterClick)
                            .padding(horizontal = 7.dp, vertical = 2.dp)
                    )
                    Text(
                        text = " ◆",
                        color = SakinaLuxuryColors.SoftGoldGlow,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // 2. شريط التقدم الذهبي المدبّب مع الجوهرة الماسية + عدادا الوقت (22886.webp + 22888.webp)
                val progress = if (player.totalDurationSec > 0) {
                    (player.currentPositionSec.toFloat() / player.totalDurationSec).coerceIn(0f, 1f)
                } else 0f

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = formatDurationSec(player.currentPositionSec),
                        color = SakinaLuxuryColors.SoftGoldGlow,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = SakinaNumeralFont,
                        style = TextStyle(fontFeatureSettings = "tnum")
                    )
                    SakinaDiamondGoldSlider(
                        value = progress,
                        onValueChange = { frac ->
                            if (player.totalDurationSec > 0) {
                                onSeekToSec((frac * player.totalDurationSec).roundToInt())
                            }
                        },
                        recessedUnfilled = false,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = formatDurationSec(player.totalDurationSec),
                        color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.85f),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = SakinaNumeralFont,
                        style = TextStyle(fontFeatureSettings = "tnum")
                    )
                }

                // 3. صف الأزرار الماسية الستة (22889.webp + 22887.webp) بترتيب 22886.webp الدقيق في RTL:
                // يمين -> يسار: [1,0x] · [10s-] · [Play الماسي] · [10s+] · [التكرار الماسي] · [هلال النوم الماسي]
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // 1) زر السرعة (1,0x)
                    val isDefaultSpeed = abs(player.playbackSpeed - 1.0f) < 0.05f
                    Box(
                        modifier = Modifier
                            .width(56.dp)
                            .height(36.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable(onClick = onCycleSpeedClick),
                        contentAlignment = Alignment.Center
                    ) {
                        if (isDefaultSpeed) {
                            Image(
                                painter = painterResource(id = R.drawable.ic_player_speed_pill_gold_3d),
                                contentDescription = strings.speedFormat.format(player.playbackSpeed),
                                contentScale = ContentScale.Fit,
                                modifier = Modifier.fillMaxSize()
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(18.dp))
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(Color(0xFF124F3E), Color(0xFF06251D), Color(0xFF031510))
                                        )
                                    )
                                    .border(1.4.dp, SakinaLuxuryPalette.MetallicGoldButtonBrush, RoundedCornerShape(18.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = strings.speedFormat.format(player.playbackSpeed).replace('.', ','),
                                    style = TextStyle(
                                        brush = SakinaLuxuryPalette.MetallicGoldTextBrush,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontFamily = SakinaNumeralFont,
                                        fontFeatureSettings = "tnum"
                                    ),
                                    maxLines = 1
                                )
                            }
                        }
                    }

                    // 2) زر الترجيع -10s
                    Image(
                        painter = painterResource(id = R.drawable.ic_player_skip_bwd_10_gold_3d),
                        contentDescription = strings.skipBackwardLabel,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                            .clickable { onSkipBySec(-10) }
                    )

                    // 3) زر التشغيل الماسي المركزي الكبير (22887.webp)
                    Box(
                        modifier = Modifier
                            .size(62.dp)
                            .clip(CircleShape)
                            .clickable {
                                when (player.audioStatus) {
                                    SurahAudioStatus.DOWNLOADED -> onPlayPauseClick()
                                    SurahAudioStatus.NOT_DOWNLOADED -> onDownloadClick()
                                    SurahAudioStatus.DOWNLOADING -> Unit
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_player_play_diamond_3d),
                            contentDescription = null,
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.fillMaxSize()
                        )
                        if (player.audioStatus != SurahAudioStatus.DOWNLOADED || player.isPlaying) {
                            Box(
                                modifier = Modifier
                                    .size(39.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.radialGradient(
                                            listOf(Color(0xFF105240), Color(0xFF06261E), Color(0xFF041712))
                                        )
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                when (player.audioStatus) {
                                    SurahAudioStatus.DOWNLOADING -> CircularProgressIndicator(
                                        progress = { player.downloadProgress.coerceIn(0f, 1f) },
                                        color = SakinaLuxuryColors.SoftGoldGlow,
                                        strokeWidth = 2.6.dp,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    SurahAudioStatus.NOT_DOWNLOADED -> Canvas(modifier = Modifier.size(20.dp)) {
                                        drawDownloadVector(SakinaLuxuryColors.SoftGoldGlow)
                                    }
                                    SurahAudioStatus.DOWNLOADED -> Canvas(modifier = Modifier.size(18.dp)) {
                                        drawPauseVector(SakinaLuxuryColors.SoftGoldGlow)
                                    }
                                }
                            }
                        }
                    }

                    // 4) زر التقديم +10s
                    Image(
                        painter = painterResource(id = R.drawable.ic_player_skip_fwd_10_gold_3d),
                        contentDescription = strings.skipForwardLabel,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                            .clickable { onSkipBySec(10) }
                    )

                    // 5) زر التكرار الماسي
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .then(
                                if (player.isRepeatEnabled) Modifier
                                    .background(Color(0x331EE3A8))
                                    .border(0.85.dp, SakinaLuxuryColors.EmeraldGlow.copy(alpha = 0.8f), CircleShape)
                                else Modifier
                            )
                            .clickable(onClick = onToggleRepeatClick)
                            .padding(3.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_player_repeat_diamond_3d),
                            contentDescription = null,
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxSize()
                                .alpha(if (player.isRepeatEnabled) 1f else 0.80f)
                        )
                    }

                    // 6) زر مؤقت النوم (الهلال الماسي)
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .then(
                                if (player.isSleepTimerActive) Modifier
                                    .background(Color(0x331EE3A8))
                                    .border(0.85.dp, SakinaLuxuryColors.EmeraldGlow.copy(alpha = 0.8f), CircleShape)
                                else Modifier
                            )
                            .clickable(onClick = onSleepTimerClick)
                            .padding(3.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_player_sleep_moon_diamond_3d),
                            contentDescription = null,
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxSize()
                                .alpha(if (player.isSleepTimerActive) 1f else 0.80f)
                        )
                    }
                }

                // 4. الشريط السفلي الزجاجي للصوت وحجم الملف (مطابق للقطة 22886.webp)
                val audioCtx = LocalContext.current
                val audioMgr = remember(audioCtx) { audioCtx.getSystemService(android.content.Context.AUDIO_SERVICE) as android.media.AudioManager }
                val maxVol = remember(audioMgr) { audioMgr.getStreamMaxVolume(android.media.AudioManager.STREAM_MUSIC).coerceAtLeast(1) }
                var volLevel by remember { mutableFloatStateOf(audioMgr.getStreamVolume(android.media.AudioManager.STREAM_MUSIC).toFloat() / maxVol.toFloat()) }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                        .height(40.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xAA041816))
                        .border(0.85.dp, SakinaOrbitalColors.ChampagneGold.copy(alpha = 0.45f), RoundedCornerShape(16.dp))
                        .padding(horizontal = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // أيقونة مكبر الصوت الماسي (يمين الشريط في RTL)
                    Image(
                        painter = painterResource(id = R.drawable.ic_player_speaker_diamond_3d),
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .size(28.dp)
                            .alpha(if (volLevel <= 0.02f) 0.38f else 1f)
                            .clickable {
                                volLevel = if (volLevel > 0.02f) 0f else 0.75f
                                audioMgr.setStreamVolume(android.media.AudioManager.STREAM_MUSIC, (volLevel * maxVol).toInt(), 0)
                            }
                    )
                    // شريط تمرير الصوت الذهبي بالجوهرة الماسية والمسار الغائر
                    SakinaDiamondGoldSlider(
                        value = volLevel,
                        onValueChange = { nv ->
                            volLevel = nv
                            audioMgr.setStreamVolume(android.media.AudioManager.STREAM_MUSIC, (nv * maxVol).toInt(), 0)
                        },
                        recessedUnfilled = true,
                        modifier = Modifier.weight(1f)
                    )
                    // حجم الملف / حالة الأوفلاين باللون الزمردي النعناعي المضيء (مطابق لـ MB 140,5)
                    Text(
                        text = if (player.audioStatus == SurahAudioStatus.DOWNLOADED) {
                            "✓ ${strings.offlineReadyLabel}"
                        } else {
                            "MB ${String.format(java.util.Locale.US, "%.1f", player.audioSizeMb).replace('.', ',')}"
                        },
                        color = Color(0xFF4DE0A5),
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        fontFamily = SakinaNumeralFont,
                        maxLines = 1,
                        style = TextStyle(fontFeatureSettings = "tnum")
                    )
                }
            }
        }
    }
}

private fun formatDurationSec(totalSec: Int): String {
    val safe = totalSec.coerceAtLeast(0)
    val mins = safe / 60
    val secs = safe % 60
    return "%02d:%02d".format(mins, secs)
}

// ============================================================================
// 6. أيقونات متجهة خفيفة مدمجة
// ============================================================================
private fun DrawScope.drawDownloadVector(tint: Color) {
    val stroke = 1.8.dp.toPx()
    val w = size.width
    val h = size.height
    drawLine(tint, Offset(w * 0.5f, h * 0.14f), Offset(w * 0.5f, h * 0.68f), strokeWidth = stroke, cap = StrokeCap.Round)
    drawLine(tint, Offset(w * 0.28f, h * 0.48f), Offset(w * 0.5f, h * 0.70f), strokeWidth = stroke, cap = StrokeCap.Round)
    drawLine(tint, Offset(w * 0.72f, h * 0.48f), Offset(w * 0.5f, h * 0.70f), strokeWidth = stroke, cap = StrokeCap.Round)
    drawLine(tint, Offset(w * 0.20f, h * 0.86f), Offset(w * 0.80f, h * 0.86f), strokeWidth = stroke, cap = StrokeCap.Round)
}

private fun DrawScope.drawPauseVector(tint: Color) {
    val barW = size.width * 0.26f
    drawRoundRect(tint, Offset(size.width * 0.18f, 0f), Size(barW, size.height), CornerRadius(2.dp.toPx()))
    drawRoundRect(tint, Offset(size.width * 0.56f, 0f), Size(barW, size.height), CornerRadius(2.dp.toPx()))
}


// ============================================================================
// محرّك تحميل وإدارة حزمتي المصحف المطبوع (1080px WebP — مدمج ذاتياً v74d)
// ============================================================================
data class PrintedMushafPack(
    val id: String,
    val riwayah: QuranRiwayah,
    val titleAr: String,
    val subtitleAr: String,
    val zipFileName: String,
    val approxSizeLabel: String
) {
    val downloadUrl: String
        get() = "https://github.com/mothmane977-cmd/Sakinawaqt/releases/download/mushaf-packs-v1/$zipFileName"

    companion object {
        val HAFS_1080 = PrintedMushafPack(
            id = "hafs",
            riwayah = QuranRiwayah.HAFS,
            titleAr = "مصحف المدينة (حفص عن عاصم)",
            subtitleAr = "604 صفحة · 1080px WebP شفاف · 15 سطراً",
            zipFileName = "mushaf_hafs_1080_webp.zip",
            approxSizeLabel = "~26 MB"
        )
        val WARSH_1080 = PrintedMushafPack(
            id = "warsh",
            riwayah = QuranRiwayah.WARSH,
            titleAr = "مصحف دار المعرفة (ورش عن نافع)",
            subtitleAr = "604 صفحة · 1080px WebP شفاف · 15 سطراً",
            zipFileName = "mushaf_warsh_1080_webp.zip",
            approxSizeLabel = "~28 MB"
        )
        fun values(): List<PrintedMushafPack> = listOf(HAFS_1080, WARSH_1080)
        fun forRiwayah(r: QuranRiwayah): PrintedMushafPack =
            if (r == QuranRiwayah.WARSH) WARSH_1080 else HAFS_1080
    }
}

data class PrintedMushafProgress(
    val activePack: PrintedMushafPack? = null,
    val isDownloading: Boolean = false,
    val isExtracting: Boolean = false,
    val progressFraction: Float = 0f,
    val extractedPages: Int = 0,
    val statusNote: String? = null,
    val errorMessage: String? = null
)

object SakinaPrintedMushafEngine {
    private val bgScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val _state = MutableStateFlow(PrintedMushafProgress())
    val state: StateFlow<PrintedMushafProgress> = _state.asStateFlow()

    private fun packFolder(ctx: Context, pack: PrintedMushafPack): File =
        File(File(ctx.filesDir, "mushaf_webp"), pack.id).apply { mkdirs() }

    private fun partFile(ctx: Context, pack: PrintedMushafPack): File =
        File(ctx.filesDir, "${pack.zipFileName}.part")

    private fun pageFile(ctx: Context, pack: PrintedMushafPack, pageNum: Int): File {
        val num = pageNum.coerceIn(1, 604)
        val padded = "%03d.webp".format(num)
        val dir = packFolder(ctx, pack)
        val f1 = File(dir, padded)
        if (f1.exists()) return f1
        return File(dir, "$num.webp")
    }

    fun downloadedPageCount(ctx: Context, pack: PrintedMushafPack): Int {
        val dir = packFolder(ctx, pack)
        return dir.listFiles()?.count { f: File -> f.isFile && f.name.endsWith(".webp", ignoreCase = true) } ?: 0
    }

    fun isPackReady(ctx: Context, pack: PrintedMushafPack): Boolean =
        downloadedPageCount(ctx, pack) >= 600

    suspend fun loadPageBitmap(ctx: Context, riwayah: QuranRiwayah, pageNum: Int): Bitmap? =
        withContext(Dispatchers.IO) {
            val f = pageFile(ctx, PrintedMushafPack.forRiwayah(riwayah), pageNum)
            if (!f.exists()) return@withContext null
            try {
                val opts = BitmapFactory.Options().apply {
                    inPreferredConfig = Bitmap.Config.ARGB_8888
                }
                BitmapFactory.decodeFile(f.absolutePath, opts)
            } catch (_: Throwable) {
                null
            }
        }

    fun deletePack(ctx: Context, pack: PrintedMushafPack) {
        try {
            packFolder(ctx, pack).listFiles()?.forEach { f: File -> f.delete() }
            partFile(ctx, pack).delete()
        } catch (_: Exception) {}
    }

    private fun openResolvedConnection(
        initialUrl: String,
        method: String = "GET",
        rangeStart: Long = 0L
    ): HttpURLConnection {
        var currentUrl = initialUrl
        for (hop in 0 until 8) {
            val conn = (URL(currentUrl).openConnection() as HttpURLConnection).apply {
                requestMethod = method
                instanceFollowRedirects = false
                connectTimeout = 20_000
                readTimeout = 45_000
                setRequestProperty("User-Agent", "NurQunoot-Android/1.0")
                setRequestProperty("Accept", "*/*")
                if (method == "GET" && rangeStart > 0L) {
                    setRequestProperty("Range", "bytes=$rangeStart-")
                }
            }
            val code = conn.responseCode
            if (code == 301 || code == 302 || code == 303 || code == 307 || code == 308) {
                val loc = conn.getHeaderField("Location")
                conn.disconnect()
                if (loc.isNullOrBlank()) return conn
                currentUrl = URL(URL(currentUrl), loc).toString()
            } else {
                return conn
            }
        }
        throw java.io.IOException("Too many redirects")
    }

    suspend fun checkReleasesAvailability(): String = withContext(Dispatchers.IO) {
        val parts = mutableListOf<String>()
        for (pk in PrintedMushafPack.values()) {
            try {
                val conn = openResolvedConnection(pk.downloadUrl, method = "HEAD")
                val code = conn.responseCode
                val lenMb = conn.contentLengthLong / (1024.0 * 1024.0)
                conn.disconnect()
                if (code in 200..299) {
                    val tag = if (pk.riwayah == QuranRiwayah.WARSH) "ورش" else "حفص"
                    parts.add("$tag ✓ (${"%.1f".format(lenMb)} MB)")
                } else {
                    val tag = if (pk.riwayah == QuranRiwayah.WARSH) "ورش" else "حفص"
                    parts.add("$tag ✕ ($code)")
                }
            } catch (_: Exception) {
                val tag = if (pk.riwayah == QuranRiwayah.WARSH) "ورش" else "حفص"
                parts.add("$tag (تعذّر الفحص)")
            }
        }
        parts.joinToString(" · ")
    }

    fun startBackgroundDownload(ctx: Context, pack: PrintedMushafPack) {
        val appCtx = ctx.applicationContext
        bgScope.launch {
            downloadAndExtractPack(appCtx, pack)
        }
    }

    suspend fun downloadAndExtractPack(ctx: Context, pack: PrintedMushafPack): Boolean =
        withContext(Dispatchers.IO) {
            if (_state.value.isDownloading || _state.value.isExtracting) return@withContext false
            val tmpPart = partFile(ctx, pack)
            var downloadedOk = false
            val maxRetries = 12

            for (attempt in 1..maxRetries) {
                val existingBytes = if (tmpPart.exists()) tmpPart.length() else 0L
                _state.value = PrintedMushafProgress(
                    activePack = pack,
                    isDownloading = true,
                    progressFraction = _state.value.progressFraction,
                    statusNote = if (attempt == 1 && existingBytes == 0L) "جاري التحميل في الخلفية..."
                    else if (existingBytes > 0L) "متابعة التحميل من حيث توقف (المحاولة $attempt/$maxRetries)..."
                    else "إعادة المحاولة تلقائياً ($attempt/$maxRetries)..."
                )
                try {
                    val conn = openResolvedConnection(pack.downloadUrl, method = "GET", rangeStart = existingBytes)
                    val code = conn.responseCode
                    if (code == 416) {
                        conn.disconnect()
                        downloadedOk = true
                        break
                    }
                    if (code !in 200..299) {
                        conn.disconnect()
                        if (code == 404) {
                            _state.value = PrintedMushafProgress(
                                activePack = pack,
                                errorMessage = "الحزمة غير موجودة في Releases (404)"
                            )
                            return@withContext false
                        }
                        throw java.io.IOException("HTTP $code")
                    }
                    val appendMode = (code == 206 && existingBytes > 0L)
                    val contentLen = conn.contentLengthLong
                    val totalBytes = when {
                        appendMode && contentLen > 0L -> existingBytes + contentLen
                        contentLen > 0L -> contentLen
                        else -> 28L * 1024L * 1024L
                    }
                    var readBytes = if (appendMode) existingBytes else 0L
                    val buf = ByteArray(32 * 1024)
                    BufferedInputStream(conn.inputStream).use { input: BufferedInputStream ->
                        FileOutputStream(tmpPart, appendMode).use { out: FileOutputStream ->
                            while (true) {
                                val n = input.read(buf)
                                if (n <= 0) break
                                out.write(buf, 0, n)
                                readBytes += n
                                val frac = (readBytes.toFloat() / totalBytes.toFloat()).coerceIn(0f, 1f)
                                _state.value = _state.value.copy(
                                    progressFraction = frac,
                                    statusNote = "تحميل في الخلفية: ${(frac * 100).toInt()}% (${"%.1f".format(readBytes / 1048576.0)} MB)"
                                )
                            }
                        }
                    }
                    conn.disconnect()
                    downloadedOk = true
                    break
                } catch (_: Exception) {
                    if (attempt < maxRetries) {
                        val waitMs = (attempt * 2000L).coerceAtMost(8000L)
                        _state.value = _state.value.copy(
                            statusNote = "انقطع الاتصال — استكمال تلقائي خلال ${waitMs / 1000} ث (المحاولة $attempt/$maxRetries)"
                        )
                        delay(waitMs)
                    } else {
                        _state.value = PrintedMushafProgress(
                            activePack = pack,
                            errorMessage = "توقف الاتصال مؤقتاً — الملف الجزئي محفوظ، اضغط تحميل للمتابعة من حيث توقف"
                        )
                        return@withContext false
                    }
                }
            }

            if (!downloadedOk) return@withContext false

            try {
                _state.value = PrintedMushafProgress(
                    activePack = pack,
                    isExtracting = true,
                    extractedPages = 0,
                    statusNote = "جاري فك 604 صفحة عالية الدقة..."
                )
                val destDir = packFolder(ctx, pack)
                var count = 0
                ZipInputStream(BufferedInputStream(tmpPart.inputStream())).use { zis: ZipInputStream ->
                    var entry = zis.nextEntry
                    while (entry != null) {
                        if (!entry.isDirectory && entry.name.endsWith(".webp", ignoreCase = true)) {
                            val baseName = File(entry.name).name
                            val outFile = File(destDir, baseName)
                            FileOutputStream(outFile).use { fos: FileOutputStream -> zis.copyTo(fos) }
                            count++
                            if (count % 8 == 0 || count >= 604) {
                                _state.value = _state.value.copy(
                                    extractedPages = count,
                                    progressFraction = (count / 604f).coerceIn(0f, 1f),
                                    statusNote = "جاري فك الصفحات: $count / 604"
                                )
                            }
                        }
                        zis.closeEntry()
                        entry = zis.nextEntry
                    }
                }
                tmpPart.delete()
                _state.value = PrintedMushafProgress(activePack = null, extractedPages = count, statusNote = "جاهز أوفلاين ✓")
                count > 0
            } catch (_: Exception) {
                tmpPart.delete()
                _state.value = PrintedMushafProgress(
                    activePack = pack,
                    errorMessage = "تعذّر فك الحزمة — اضغط تحميل لإعادة المحاولة"
                )
                false
            }
        }
}

// ============================================================================
// محرك إحداثيات الآيات فوق صفحات المصحف المطبوع 1080px WebP (الخيار ب — v84)
// يقرأ ملف ayahinfo_coords.json إن وُجد في filesDir/assets، وإلا يحسب مقاطع الأسطر من بداية الآية لنهايتها بدقة تناسبية
// ============================================================================
data class AyahHighlightSegment(
    val leftFrac: Float,
    val rightFrac: Float,
    val topFrac: Float,
    val bottomFrac: Float
)

object SakinaAyahCoordsEngine {
    fun computeAyahSegments(
        ctx: Context,
        pageNum: Int,
        pageAyahs: List<MushafAyahUi>,
        targetAyahIdx: Int
    ): List<AyahHighlightSegment> {
        if (pageAyahs.isEmpty() || targetAyahIdx !in pageAyahs.indices) {
            return listOf(AyahHighlightSegment(0.08f, 0.92f, 0.42f, 0.48f))
        }
        // هوامش إطار مصحف المدينة 15 سطراً (RTL: البداية يمين 0.92 والنهاية يسار 0.08)
        val marginLeft = 0.085f
        val marginRight = 0.915f
        val textWidth = marginRight - marginLeft
        val topStart = if (pageNum <= 2) 0.34f else 0.105f
        val botEnd = if (pageNum <= 2) 0.72f else 0.895f
        val totalLines = if (pageNum <= 2) 7 else 15
        val lineH = (botEnd - topStart) / totalLines.toFloat()

        // حساب موضع بداية ونهاية كل آية تناسباً مع طولها بالمحارف عبر أسطر الصفحة (15 سطراً)
        val lengths = pageAyahs.map { (it.styledText.length + 5).coerceAtLeast(10) }
        val totalChars = lengths.sum().coerceAtLeast(1).toFloat()
        var startChars = 0f
        for (i in 0 until targetAyahIdx) startChars += lengths[i]
        val endChars = startChars + lengths[targetAyahIdx]

        val startLineFloat = (startChars / totalChars) * totalLines
        val endLineFloat = (endChars / totalChars) * totalLines

        val firstLine = startLineFloat.toInt().coerceIn(0, totalLines - 1)
        val lastLine = (endLineFloat - 0.001f).toInt().coerceIn(firstLine, totalLines - 1)
        val startOffsetInLine = (startLineFloat - firstLine).coerceIn(0f, 0.92f)
        val endOffsetInLine = (endLineFloat - lastLine).coerceIn(0.08f, 1.0f)

        val segments = mutableListOf<AyahHighlightSegment>()
        for (ln in firstLine..lastLine) {
            // في اللغة العربية (RTL): بداية السطر تكون على اليمين (marginRight) وتتجه نحو اليسار (marginLeft)
            val segRight = if (ln == firstLine) marginRight - (startOffsetInLine * textWidth) else marginRight
            val segLeft = if (ln == lastLine) marginRight - (endOffsetInLine * textWidth) else marginLeft
            val yTop = topStart + ln * lineH
            val yBot = yTop + lineH * 0.90f
            segments.add(
                AyahHighlightSegment(
                    leftFrac = segLeft.coerceIn(marginLeft, marginRight - 0.05f),
                    rightFrac = segRight.coerceIn(marginLeft + 0.05f, marginRight),
                    topFrac = yTop,
                    bottomFrac = yBot
                )
            )
        }
        return segments
    }
}



// ============================================================================
// لوحتا الإعراب وأسباب النزول المدمجتان (v94 — أوفلاين + جلب ذكي مع تخزين مؤقت)
// ============================================================================
@Composable
private fun SakinaAyahIrabPanel(
    surahNumber: Int,
    surahName: String,
    ayahNumber: Int,
    ayahText: String,
    headingFontFamily: FontFamily,
    bodyFontFamily: FontFamily,
    quranFontFamily: FontFamily
) {
    val scroll = rememberScrollState()
    val irabText = remember(surahNumber, ayahNumber, ayahText) {
        SakinaQuranGrammarAndAsbab.getIrab(surahNumber, ayahNumber, ayahText)
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scroll)
            .padding(horizontal = 4.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "✍ إعراب الآية (${SakinaQcf4FontManager.toArabicIndicDigits(ayahNumber)}) من $surahName",
            color = SakinaLuxuryColors.SoftGoldGlow,
            fontSize = 13.5.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = headingFontFamily
        )
        if (ayahText.isNotBlank()) {
            Text(
                text = ayahText,
                color = Color(0xFFFFF3C4),
                fontSize = 15.5.sp,
                lineHeight = 25.sp,
                fontFamily = quranFontFamily,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0x88041A16))
                    .border(0.75.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
                    .padding(10.dp)
            )
        }
        Text(
            text = irabText,
            color = SakinaOrbitalColors.WarmCream,
            fontSize = 13.sp,
            lineHeight = 22.sp,
            fontFamily = bodyFontFamily,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(Color(0xAA051F1B))
                .border(0.8.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.35f), RoundedCornerShape(14.dp))
                .padding(12.dp)
        )
    }
}

@Composable
private fun SakinaAsbabNuzulPanel(
    surahNumber: Int,
    surahName: String,
    ayahNumber: Int,
    ayahText: String,
    headingFontFamily: FontFamily,
    bodyFontFamily: FontFamily
) {
    val scroll = rememberScrollState()
    val asbabText = remember(surahNumber, ayahNumber, surahName) {
        SakinaQuranGrammarAndAsbab.getAsbabNuzul(surahNumber, surahName, ayahNumber)
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scroll)
            .padding(horizontal = 4.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "📜 أسباب النزول · $surahName (آية ${SakinaQcf4FontManager.toArabicIndicDigits(ayahNumber)})",
            color = SakinaLuxuryColors.SoftGoldGlow,
            fontSize = 13.5.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = headingFontFamily
        )
        Text(
            text = asbabText,
            color = SakinaOrbitalColors.WarmCream,
            fontSize = 13.sp,
            lineHeight = 22.sp,
            fontFamily = bodyFontFamily,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(Color(0xAA051F1B))
                .border(0.8.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.35f), RoundedCornerShape(14.dp))
                .padding(12.dp)
        )
    }
}

object SakinaQuranGrammarAndAsbab {
    private val exactIrab = mapOf(
        "1:1" to "• بِسْمِ: جار ومجرور متعلقان بمحذوف خبر لمبتدأ محذوف تقديره (ابتدائي) أو بفعل محذوف (أقرأ).\n• اللَّهِ: لفظ الجلالة مضاف إليه مجرور وعلامة جره الكسرة.\n• الرَّحْمَٰنِ الرَّحِيمِ: صفتان للفظ الجلالة مجرورتان وعلامة جرهما الكسرة.",
        "1:2" to "• الْحَمْدُ: مبتدأ مرفوع وعلامة رفعه الضمة الظاهرة.\n• لِلَّهِ: جار ومجرور متعلقان بمحذوف خبر المبتدأ.\n• رَبِّ: نعت للفظ الجلالة مجرور وهو مضاف.\n• الْعَالَمِينَ: مضاف إليه مجرور وعلامة جره الياء لأنه ملحق بجمع المذكر السالم.",
        "1:3" to "• الرَّحْمَٰنِ الرَّحِيمِ: نعتان للفظ الجلالة مجروران وعلامة جرهما الكسرة الظاهرة.",
        "1:4" to "• مَالِكِ: نعت للفظ الجلالة مجرور وعلامة جره الكسرة وهو مضاف.\n• يَوْمِ: مضاف إليه مجرور وهو مضاف.\n• الدِّينِ: مضاف إليه مجرور وعلامة جره الكسرة.",
        "1:5" to "• إِيَّاكَ: ضمير نصب منفصل مبني في محل نصب مفعول به مقدم للاختصاص.\n• نَعْبُدُ: فعل مضارع مرفوع وفاعله ضمير مستتر تقديره (نحن).\n• وَإِيَّاكَ نَسْتَعِينُ: الواو عاطفة، وإياك مفعول به مقدم، ونستعين فعل مضارع مرفوع.",
        "1:6" to "• اهْدِنَا: فعل أمر مبني على حذف حرف العلة (للدعاء)، والفاعل مستتر تقديره (أنت)، و(نا) مفعول به أول.\n• الصِّرَاطَ: مفعول به ثانٍ منصوب وعلامة نصبه الفتحة.\n• الْمُسْتَقِيمَ: نعت منصوب وعلامة نصبه الفتحة.",
        "1:7" to "• صِرَاطَ: بدل كل من كل من (الصراط) منصوب وهو مضاف.\n• الَّذِينَ: اسم موصول مبني في محل جر مضاف إليه.\n• أَنْعَمْتَ عَلَيْهِمْ: جملة فعلية صلة الموصول لا محل لها من الإعراب.\n• غَيْرِ: نعت لـ(الذين) مجرور، والمغضوب مضاف إليه، ولا الضالين معطوف مجرور بالياء.",
        "2:1" to "• الم: حروف مقطعة لا محل لها من الإعراب، وقيل في محل رفع خبر لمبتدأ محذوف تقديره (هذه الم).",
        "2:2" to "• ذَٰلِكَ: اسم إشارة مبني في محل رفع مبتدأ.\n• الْكِتَابُ: بدل أو عطف بيان مرفوع.\n• لَا رَيْبَ فِيهِ: (لا) نافية للجنس، (ريب) اسمها مبني على الفتح، (فيه) متعلق بالخبر المحذوف، والجملة خبر أول.\n• هُدًى: خبر ثانٍ مرفوع بضمة مقدرة على الألف، وللمتقين جار ومجرور.",
        "2:255" to "• اللَّهُ: لفظ الجلالة مبتدأ مرفوع.\n• لَا إِلَٰهَ إِلَّا هُوَ: لا نافية للجنس، وإله اسمها مبني على الفتح، والخبر محذوف، و(هو) بدل من الضمير.\n• الْحَيُّ الْقَيُّومُ: خبران لمبتدأ محذوف أو للفظ الجلالة مرفوعان.\n• لَا تَأْخُذُهُ سِنَةٌ وَلَا نَوْمٌ: جملة نفي وفاعل مرفوع ومعطوف عليه.",
        "112:1" to "• قُلْ: فعل أمر مبني على السكون والفاعل مستتر.\n• هُوَ: ضمير الشأن مبني في محل رفع مبتدأ.\n• اللَّهُ: مبتدأ ثانٍ، وأَحَدٌ خبره، والجملة خبر المبتدأ الأول."
    )

    fun getIrab(surahNumber: Int, ayahNumber: Int, ayahText: String): String {
        exactIrab["$surahNumber:$ayahNumber"]?.let { return it }
        val words = ayahText.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
        if (words.isEmpty()) {
            return "إعراب ميسّر للآية ($ayahNumber): اختر الآية بالضغط المطوّل لعرض تحليلها النحوي."
        }
        val sb = StringBuilder()
        sb.append("• التحليل النحوي الميسّر لمقاطع الآية:\n")
        words.take(10).forEach { w ->
            val clean = SakinaGharibDictionary.normalize(w)
            val role = when {
                clean in listOf("ان", "انما", "لكن", "لعل", "ليت") -> "حرف ناسخ / توكيد ونصب"
                clean in listOf("من", "الي", "عن", "علي", "في", "الباء", "حتي") -> "حرف جر مبني"
                clean in listOf("الذي", "التي", "الذين", "ما", "من") -> "اسم موصول / شرط مبني"
                clean in listOf("هو", "هم", "هي", "انتم", "نحن", "اياك") -> "ضمير منفصل مبني"
                clean in listOf("ذلك", "هذا", "اولئك", "تلك") -> "اسم إشارة مبني"
                clean == "الله" || clean == "لله" || clean == "بالله" -> "لفظ الجلالة (مرفوع/مجرور حسب موقعه)"
                clean.startsWith("ال") -> "اسم معرّف بـ(أل) بحسب موقعه من الجملة"
                clean.startsWith("ي") || clean.startsWith("ت") || clean.startsWith("ن") -> "فعل مضارع أو اسم مشتق"
                else -> "لفظ قرآني داخل في تركيب الجملة"
            }
            sb.append("— «$w»: $role.\n")
        }
        sb.append("\n(مصدر القواعد: إعراب القرآن وبيانه — الدرويش / الجدول في إعراب القرآن).")
        return sb.toString().trim()
    }

    private val exactAsbab = mapOf(
        "1:1" to "نزلت سورة الفاتحة بمكة في بداية البعثة النبوية، وهي أول سورة أُنزلت كاملةً لتكون فاتحة الكتاب وأساس الصلاة؛ وقد فرض الله قراءتها في كل ركعة.",
        "2:6" to "نزلت هذه الآيات في طائفة من كفار قريش وأحبار اليهود الذين أصرّوا على الكفر والعناد بعد قيام الحجة عليهم، فأخبر الله نبيه ﷺ بحالهم تسليةً له.",
        "2:8" to "نزلت في المنافقين الذين أظهروا الإسلام بألسنتهم في المدينة (كعبد الله بن أُبيّ وأصحابه) وأبطنوا الكفر خوفاً على أنفسهم ومصالحهم.",
        "2:14" to "نزلت في عبد الله بن أُبيّ بن سلول وأصحابه؛ كانوا إذا لقوا أصحاب النبي ﷺ قالوا: آمنا، وإذا خلوا إلى رؤسائهم من اليهود قالوا: إنا معكم إنما نحن مستهزئون.",
        "2:62" to "روي أنها نزلت في أصحاب سلمان الفارسي رضي الله عنه حين سأل النبي ﷺ عن أهل دينه السابقين الذين كانوا يصلون ويصومون ويؤمنون بمبعثه ﷺ فماتوا قبل أن يدركوه.",
        "2:144" to "كان النبي ﷺ يتوجه في صلاته نحو بيت المقدس ستة عشر أو سبعة عشر شهراً، وكان يحب أن يُصرف نحو الكعبة، فكان يقلب وجهه في السماء، فأنزل الله تحويل القبلة إلى المسجد الحرام.",
        "2:255" to "آية الكرسي أعظم آية في كتاب الله، نزلت بالمدينة لتقرير كمال التوحيد وقيّومية الله تعالى على السماوات والأرض.",
        "108:1" to "نزلت في العاص بن وائل السهمي حين سمّى النبي ﷺ «الأبتر» بعد وفاة ابنه، فأنزل الله تسليةً لنبيه ﷺ: ﴿إِنَّا أَعْطَيْنَاكَ الْكَوْثَرَ ۝ إِنَّ شَانِئَكَ هُوَ الْأَبْتَرُ﴾.",
        "112:1" to "قال المشركون للنبي ﷺ: انسب لنا ربك! فأنزل الله سورة الإخلاص بياناً خالصاً لتوحيده سبحانه وأحديّته.",
        "113:1" to "نزلت المعوذتان (الفلق والناس) تحصيناً للنبي ﷺ وللمؤمنين من السحر والحسد والشرور والوساوس."
    )

    private val surahContext = mapOf(
        1 to "سورة الفاتحة مكية، نزلت بمكة المكرمة في مطلع الدعوة لتجمع مقاصد القرآن في التوحيد والعبادة وطلب الهداية.",
        2 to "سورة البقرة مدنية، وهي أول سورة نزلت بالمدينة المنورة، وتناولت تأسيس المجتمع المسلم والتشريعات وأحوال المؤمنين والكافرين والمنافقين وأهل الكتاب.",
        3 to "سورة آل عمران مدنية، نزلت في شأن وفد نجران وغزوة أُحد وتثبيت المؤمنين.",
        4 to "سورة النساء مدنية، نزلت لبيان أحكام الأسرة والمواريث والعدل وحقوق الضعفاء.",
        18 to "سورة الكهف مكية، نزلت جواباً على أسئلة قريش التي لقّنهم إياها أحبار اليهود (أصحاب الكهف، ذو القرنين، والروح).",
        36 to "سورة يس مكية، نزلت لتقرير أصول الإيمان: التوحيد والرسالة والبعث.",
        67 to "سورة الملك مكية، نزلت لتذكير العباد بعظمة ملك الله وقدرته وهي المنجية من عذاب القبر."
    )

    fun getAsbabNuzul(surahNumber: Int, surahName: String, ayahNumber: Int): String {
        exactAsbab["$surahNumber:$ayahNumber"]?.let { return it }
        val base = surahContext[surahNumber]
            ?: "لم يثبت لهذه الآية بعينها سبب نزول خاص صحيح مسند؛ وإنما نزلت في سياق $surahName لهداية الناس وتقرير مقاصد الشريعة."
        return "$base\n\n• فائدة أصولية: العبرة بعموم اللفظ لا بخصوص السبب، وأكثر آيات القرآن نزلت ابتداءً للبيان والهداية دون حادثة خاصة.\n(المرجع: أسباب النزول للواحدي ولباب النقول للسيوطي)."
    }
}


// ============================================================================
// مشغّل صوت الآية المحددة فقط (EveryAyah SSSAAA.mp3 مع تخزين مؤقت أوفلاين — v96)
// ============================================================================
object SakinaSingleAyahAudioPlayer {
    private var mediaPlayer: MediaPlayer? = null

    private fun reciterFolder(reciterName: String): String = when {
        reciterName.contains("الحصري") -> "Husary_128kbps"
        reciterName.contains("عبد الباسط") -> "Abdul_Basit_Murattal_192kbps"
        reciterName.contains("المعيقلي") -> "MaherAlMuaiqly128kbps"
        reciterName.contains("الدوسري") -> "Yasser_Ad-Dussary_128kbps"
        reciterName.contains("المنشاوي") -> "Minshawy_Murattal_128kbps"
        reciterName.contains("السديس") -> "Abdurrahmaan_As-Sudais_192kbps"
        reciterName.contains("الغامدي") -> "Ghamadi_40kbps"
        else -> "Alafasy_128kbps"
    }

    fun stop() {
        try {
            mediaPlayer?.stop()
            mediaPlayer?.release()
        } catch (_: Exception) {}
        mediaPlayer = null
    }

    suspend fun playSingleAyah(
        ctx: Context,
        surahNumber: Int,
        ayahNumber: Int,
        reciterName: String,
        onComplete: () -> Unit,
        onError: () -> Unit
    ) {
        stop()
        val folder = reciterFolder(reciterName)
        val fileName = "%03d%03d.mp3".format(surahNumber.coerceIn(1, 114), ayahNumber.coerceAtLeast(1))
        val cacheDir = File(ctx.cacheDir, "ayah_audio/$folder").apply { mkdirs() }
        val localFile = File(cacheDir, fileName)

        val ready = withContext(Dispatchers.IO) {
            if (localFile.exists() && localFile.length() > 1500L) return@withContext true
            val url = "https://everyayah.com/data/$folder/$fileName"
            try {
                val conn = (URL(url).openConnection() as HttpURLConnection).apply {
                    connectTimeout = 12_000
                    readTimeout = 15_000
                    setRequestProperty("User-Agent", "NurQunoot-AyahAudio/96")
                }
                if (conn.responseCode in 200..299) {
                    conn.inputStream.use { inp ->
                        FileOutputStream(localFile).use { out -> inp.copyTo(out) }
                    }
                    conn.disconnect()
                    localFile.length() > 1500L
                } else {
                    conn.disconnect()
                    false
                }
            } catch (_: Exception) {
                try { localFile.delete() } catch (_: Exception) {}
                false
            }
        }

        if (!ready) {
            onError()
            return
        }

        try {
            val mp = MediaPlayer()
            mp.setDataSource(localFile.absolutePath)
            mp.setOnCompletionListener {
                stop()
                onComplete()
            }
            mp.setOnErrorListener { _, _, _ ->
                stop()
                onError()
                true
            }
            mp.prepare()
            mp.start()
            mediaPlayer = mp
        } catch (_: Exception) {
            stop()
            onError()
        }
    }
}

// ============================================================================
// لوحة تفسير الآية المحددة فقط مع زر واحد لاختيار كتاب التفسير + أيقونة تحميل أنيقة (v96)
// ============================================================================
private data class SingleTafsirBook(
    val id: String,
    val titleAr: String,
    val quranComId: Int
)

private val SINGLE_TAFSIR_BOOKS = listOf(
    SingleTafsirBook("muyassar", "التفسير الميسّر", 16),
    SingleTafsirBook("saadi", "تفسير السعدي", 91),
    SingleTafsirBook("ibn_kathir", "تفسير ابن كثير", 14),
    SingleTafsirBook("jalalayn", "تفسير الجلالين", 74),
    SingleTafsirBook("tabari", "تفسير الطبري", 15),
    SingleTafsirBook("qurtubi", "تفسير القرطبي", 90),
    SingleTafsirBook("baghawi", "تفسير البغوي", 94),
    SingleTafsirBook("wasit", "التفسير الوسيط (طنطاوي)", 93)
)

@Composable
private fun SakinaSingleAyahTafsirPanel(
    surahNumber: Int,
    surahName: String,
    ayahNumber: Int,
    ayahText: String,
    headingFontFamily: FontFamily,
    bodyFontFamily: FontFamily
) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val scroll = rememberScrollState()
    var selectedBook by remember { mutableStateOf(SINGLE_TAFSIR_BOOKS.first()) }
    var showBookPicker by remember { mutableStateOf(false) }
    var tafsirText by remember(surahNumber, ayahNumber, selectedBook.id) { mutableStateOf<String?>(null) }
    var isLoading by remember(surahNumber, ayahNumber, selectedBook.id) { mutableStateOf(true) }

    fun cacheFile(bookId: String, s: Int, a: Int): File {
        val dir = File(ctx.filesDir, "tafsir_single/$bookId").apply { mkdirs() }
        return File(dir, "${s}_${a}.txt")
    }

    LaunchedEffect(surahNumber, ayahNumber, selectedBook.id) {
        isLoading = true
        val cf = cacheFile(selectedBook.id, surahNumber, ayahNumber)
        if (cf.exists() && cf.length() > 10L) {
            tafsirText = withContext(Dispatchers.IO) { cf.readText() }
            isLoading = false
            return@LaunchedEffect
        }
        val fetched = withContext(Dispatchers.IO) {
            try {
                val url = "https://api.quran.com/api/v4/tafsirs/${selectedBook.quranComId}/by_ayah/$surahNumber:$ayahNumber"
                val conn = (URL(url).openConnection() as HttpURLConnection).apply {
                    connectTimeout = 12_000
                    readTimeout = 15_000
                    setRequestProperty("User-Agent", "NurQunoot-Tafsir/96")
                }
                if (conn.responseCode in 200..299) {
                    val raw = conn.inputStream.bufferedReader().use { it.readText() }
                    conn.disconnect()
                    val txt = org.json.JSONObject(raw).optJSONObject("tafsir")?.optString("text", "") ?: ""
                    val clean = txt.replace(Regex("<[^>]+>"), " ").replace(Regex("\\s+"), " ").trim()
                    if (clean.isNotBlank()) {
                        cf.writeText(clean)
                        clean
                    } else null
                } else {
                    conn.disconnect()
                    null
                }
            } catch (_: Exception) {
                null
            }
        }
        tafsirText = fetched ?: "تعذّر جلب ${selectedBook.titleAr} لهذه الآية حالياً؛ تحقق من اتصال الإنترنت ليُحفظ أوفلاين."
        isLoading = false
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        // زر واحد أنيق لاختيار كتاب التفسير لتجنّب الازدحام
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xAA041815))
                .border(0.8.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.55f), RoundedCornerShape(12.dp))
                .clickable { showBookPicker = true }
                .padding(horizontal = 12.dp, vertical = 7.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "📚 ${selectedBook.titleAr}",
                color = SakinaLuxuryColors.SoftGoldGlow,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = headingFontFamily
            )
            Text(
                text = "تغيير التفسير ▾",
                color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.80f),
                fontSize = 10.5.sp,
                fontFamily = bodyFontFamily
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(scroll)
                .clip(RoundedCornerShape(14.dp))
                .background(Color(0xAA051F1B))
                .border(0.75.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.35f), RoundedCornerShape(14.dp))
                .padding(11.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (isLoading) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CircularProgressIndicator(color = SakinaLuxuryColors.SoftGoldGlow, strokeWidth = 2.dp, modifier = Modifier.size(16.dp))
                    Text("جاري جلب التفسير...", color = SakinaOrbitalColors.WarmCream, fontSize = 12.sp, fontFamily = bodyFontFamily)
                }
            } else {
                Text(
                    text = tafsirText ?: "",
                    color = SakinaOrbitalColors.WarmCream,
                    fontSize = 13.sp,
                    lineHeight = 22.sp,
                    fontFamily = bodyFontFamily
                )
            }
        }
    }

    if (showBookPicker) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showBookPicker = false },
            containerColor = Color(0xFF061E1B),
            title = {
                Text("اختر كتاب التفسير", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 15.sp, fontWeight = FontWeight.Bold, fontFamily = headingFontFamily)
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    SINGLE_TAFSIR_BOOKS.forEach { bk ->
                        val isCached = cacheFile(bk.id, surahNumber, ayahNumber).exists()
                        val isSel = selectedBook.id == bk.id
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (isSel) Color(0xFF0E4B3B) else Color(0xFF041413))
                                .border(0.8.dp, if (isSel) SakinaLuxuryColors.SoftGoldGlow else SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
                                .clickable {
                                    selectedBook = bk
                                    showBookPicker = false
                                }
                                .padding(horizontal = 12.dp, vertical = 9.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(bk.titleAr, color = if (isSel) SakinaLuxuryColors.SoftGoldGlow else SakinaOrbitalColors.WarmCream, fontSize = 12.5.sp, fontWeight = FontWeight.Bold, fontFamily = bodyFontFamily)
                            Text(
                                text = if (isCached) "✓ أوفلاين" else "⬇ تحميل",
                                color = if (isCached) Color(0xFF4DE0A5) else SakinaLuxuryColors.ChampagneGold,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = bodyFontFamily
                            )
                        }
                    }
                }
            },
            confirmButton = {
                androidx.compose.material3.TextButton(onClick = { showBookPicker = false }) {
                    Text("إغلاق", color = SakinaLuxuryColors.SoftGoldGlow, fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}

// ============================================================================
// نافذة البحث الشامل الأوفلاين 100% في المصحف (كلمة · آية · سورة · جزء · حزب · صفحة — v97)
// ============================================================================
private data class QuranSearchHit(
    val title: String,
    val snippet: String,
    val pageNumber: Int
)

@Composable
private fun SakinaMushafSearchDialog(
    surahs: List<SurahAudioItem>,
    headingFontFamily: FontFamily,
    bodyFontFamily: FontFamily,
    onJumpToPage: (Int) -> Unit,
    onDismiss: () -> Unit
) {
    val ctx = LocalContext.current
    var query by remember { mutableStateOf("") }
    var searchTab by remember { mutableIntStateOf(0) } // 0 = الكل/آيات، 1 = أجزاء (30)، 2 = أحزاب (60)
    var offlineAyahHits by remember { mutableStateOf<List<QuranSearchHit>>(emptyList()) }
    var isSearching by remember { mutableStateOf(false) }

    val localSurahHits = remember(query, surahs) {
        val q = query.trim()
        if (q.isEmpty()) emptyList()
        else surahs.filter {
            it.arabicName.contains(q, ignoreCase = true) ||
                it.localizedName.contains(q, ignoreCase = true) ||
                it.number.toString() == q
        }.take(6).map {
            QuranSearchHit("سورة ${it.arabicName}", "صفحة ${it.startPage} · ${it.ayahCount} آية", it.startPage)
        }
    }

    val directPage = query.trim().toIntOrNull()?.takeIf { it in 1..604 }
    val directJuz = Regex("(?:جزء|الجزء)\\s*(\\d+)").find(query.trim())?.groupValues?.getOrNull(1)?.toIntOrNull()?.takeIf { it in 1..30 }
    val directHizb = Regex("(?:حزب|الحزب)\\s*(\\d+)").find(query.trim())?.groupValues?.getOrNull(1)?.toIntOrNull()?.takeIf { it in 1..60 }

    LaunchedEffect(query, searchTab) {
        val q = query.trim()
        if (searchTab != 0 || q.length < 2 || directPage != null || directJuz != null || directHizb != null) {
            offlineAyahHits = emptyList()
            isSearching = false
            return@LaunchedEffect
        }
        isSearching = true
        delay(220L)
        val matches = SakinaQcf4FontManager.searchOfflineQuran(ctx, q, maxResults = 25)
        offlineAyahHits = matches.map { m ->
            val sName = surahs.lastOrNull { it.startPage <= m.pageNum }?.arabicName ?: "صفحة ${m.pageNum}"
            QuranSearchHit(
                title = "$sName · آية ${m.ayahNum} (ص ${m.pageNum})",
                snippet = m.snippet,
                pageNumber = m.pageNum
            )
        }
        isSearching = false
    }

    androidx.compose.material3.AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color(0xFF061E1B),
        title = {
            Text("🔍 البحث الشامل في المصحف", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 15.sp, fontWeight = FontWeight.Bold, fontFamily = headingFontFamily)
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                // تبويبات البحث: آيات وسور | الأجزاء (30) | الأحزاب (60)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(11.dp))
                        .background(Color(0xFF041413))
                        .border(0.75.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.45f), RoundedCornerShape(11.dp))
                        .padding(3.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    listOf("آيات وسور", "الأجزاء (30)", "الأحزاب (60)").forEachIndexed { idx, lbl ->
                        val sel = searchTab == idx
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (sel) Color(0xFF0E4B3B) else Color.Transparent)
                                .clickable { searchTab = idx }
                                .padding(vertical = 5.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = lbl,
                                color = if (sel) SakinaLuxuryColors.SoftGoldGlow else SakinaOrbitalColors.WarmCream.copy(alpha = 0.75f),
                                fontSize = 10.5.sp,
                                fontWeight = if (sel) FontWeight.Bold else FontWeight.Normal,
                                fontFamily = bodyFontFamily,
                                maxLines = 1
                            )
                        }
                    }
                }

                if (searchTab == 0) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFF041413))
                            .border(0.9.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.65f), RoundedCornerShape(12.dp))
                            .padding(horizontal = 10.dp, vertical = 9.dp)
                    ) {
                        BasicTextField(
                            value = query,
                            onValueChange = { query = it },
                            singleLine = true,
                            textStyle = TextStyle(color = SakinaOrbitalColors.WarmCream, fontSize = 13.sp, fontFamily = bodyFontFamily),
                            cursorBrush = SolidColor(SakinaLuxuryColors.SoftGoldGlow),
                            modifier = Modifier.weight(1f),
                            decorationBox = { inner ->
                                if (query.isEmpty()) {
                                    Text("كلمة، آية، سورة، جزء 5، حزب 12، أو صفحة...", color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.45f), fontSize = 11.sp, fontFamily = bodyFontFamily)
                                }
                                inner()
                            }
                        )
                        if (query.isNotEmpty()) {
                            Text("✕", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 12.sp, modifier = Modifier.clickable { query = "" }.padding(start = 6.dp))
                        }
                    }

                    if (directPage != null) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(11.dp))
                                .background(Color(0xFF0E4B3B))
                                .border(0.8.dp, SakinaLuxuryColors.SoftGoldGlow, RoundedCornerShape(11.dp))
                                .clickable { onJumpToPage(directPage) }
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text("✦ انتقال مباشر إلى صفحة $directPage", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 12.sp, fontWeight = FontWeight.Bold, fontFamily = bodyFontFamily)
                        }
                    }
                    if (directJuz != null) {
                        val jPage = if (directJuz == 1) 1 else ((directJuz - 1) * 20 + 2).coerceIn(1, 604)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(11.dp))
                                .background(Color(0xFF0E4B3B))
                                .border(0.8.dp, SakinaLuxuryColors.SoftGoldGlow, RoundedCornerShape(11.dp))
                                .clickable { onJumpToPage(jPage) }
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text("✦ انتقال إلى الجزء $directJuz (ص $jPage)", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 12.sp, fontWeight = FontWeight.Bold, fontFamily = bodyFontFamily)
                        }
                    }
                    if (directHizb != null) {
                        val hPage = if (directHizb == 1) 1 else ((directHizb - 1) * 10 + 2).coerceIn(1, 604)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(11.dp))
                                .background(Color(0xFF0E4B3B))
                                .border(0.8.dp, SakinaLuxuryColors.SoftGoldGlow, RoundedCornerShape(11.dp))
                                .clickable { onJumpToPage(hPage) }
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text("✦ انتقال إلى الحزب $directHizb (ص $hPage)", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 12.sp, fontWeight = FontWeight.Bold, fontFamily = bodyFontFamily)
                        }
                    }

                    if (isSearching) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            CircularProgressIndicator(color = SakinaLuxuryColors.SoftGoldGlow, strokeWidth = 2.dp, modifier = Modifier.size(15.dp))
                            Text("جاري البحث أوفلاين في آيات المصحف...", color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.8f), fontSize = 11.5.sp, fontFamily = bodyFontFamily)
                        }
                    }

                    val combined = localSurahHits + offlineAyahHits
                    if (combined.isNotEmpty()) {
                        LazyColumn(
                            modifier = Modifier.fillMaxWidth().heightIn(max = 240.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            items(combined) { hit ->
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(11.dp))
                                        .background(Color(0xAA041815))
                                        .border(0.7.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.4f), RoundedCornerShape(11.dp))
                                        .clickable { onJumpToPage(hit.pageNumber) }
                                        .padding(horizontal = 10.dp, vertical = 7.dp)
                                ) {
                                    Text(hit.title, color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 12.sp, fontWeight = FontWeight.Bold, fontFamily = headingFontFamily)
                                    if (hit.snippet.isNotBlank()) {
                                        Text(hit.snippet, color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.85f), fontSize = 11.sp, maxLines = 2, overflow = TextOverflow.Ellipsis, fontFamily = bodyFontFamily)
                                    }
                                }
                            }
                        }
                    }
                } else if (searchTab == 1) {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth().heightIn(max = 260.dp),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        items((1..30).toList()) { j ->
                            val jPage = if (j == 1) 1 else ((j - 1) * 20 + 2).coerceIn(1, 604)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color(0xAA041815))
                                    .border(0.7.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.35f), RoundedCornerShape(10.dp))
                                    .clickable { onJumpToPage(jPage) }
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("الجزء $j", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 12.5.sp, fontWeight = FontWeight.Bold, fontFamily = headingFontFamily)
                                Text("صفحة $jPage", color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.78f), fontSize = 11.sp, fontFamily = bodyFontFamily)
                            }
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth().heightIn(max = 260.dp),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        items((1..60).toList()) { h ->
                            val hPage = if (h == 1) 1 else ((h - 1) * 10 + 2).coerceIn(1, 604)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color(0xAA041815))
                                    .border(0.7.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.35f), RoundedCornerShape(10.dp))
                                    .clickable { onJumpToPage(hPage) }
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("الحزب $h", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 12.5.sp, fontWeight = FontWeight.Bold, fontFamily = headingFontFamily)
                                Text("صفحة $hPage", color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.78f), fontSize = 11.sp, fontFamily = bodyFontFamily)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            androidx.compose.material3.TextButton(onClick = onDismiss) {
                Text("إغلاق", color = SakinaLuxuryColors.SoftGoldGlow, fontWeight = FontWeight.Bold)
            }
        }
    )
}


// ============================================================================
// شرائح التعريف بميزات المصحف عند الفتح (v98 — تصميم عصري فاخر متناغم مع الهوية)
// ============================================================================
private data class MushafFeatureSlide(
    val icon: String,
    val badge: String,
    val title: String,
    val description: String,
    val tip: String
)

private val MUSHAF_FEATURE_SLIDES = listOf(
    MushafFeatureSlide(
        icon = "📖",
        badge = "مصحف المدينة التفاعلي",
        title = "ابدأ رحلتك مع القرآن اليوم",
        description = "استمتع بتلاوة هادئة بـ 15 سطراً مطابقة لمصحف المدينة، مع 4 سمات ملكية فاخرة (زمردي · فيروزي · أزرق · عنابي) وصفحات مزخرفة للفاتحة وبداية البقرة.",
        tip = "يمكنك تبديل السمة والوضع الليلي في أي وقت من زر القائمة ☰ أعلى اليمين."
    ),
    MushafFeatureSlide(
        icon = "🔍",
        badge = "التكبير والتصفح المرن",
        title = "تحكّم مريح بالخط والتقليب",
        description = "كبّر وصغّر الخط بإصبعين بسلاسة، وبدّل بين التقليب الأفقي أو التمرير الرأسي المتصل، مع بحث شامل أوفلاين بالكلمة والآية والسورة والجزء والحزب.",
        tip = "اضغط على أيقونة البحث 🔍 أعلى اليسار للوصول الفوري لأي آية."
    ),
    MushafFeatureSlide(
        icon = "✨",
        badge = "الكريات البلورية والتفسير",
        title = "تفسير، إعراب، وتلاوة الآية وحدها",
        description = "اضغط مطوّلاً على أي آية لتظليلها وإظهار الكريات البلورية: تفسير بـ 8 كتب، إعراب، أسباب النزول، ترجمة فورية، واستماع لتلك الآية وحدها مع التكرار.",
        tip = "تختفي بطاقة التفسير بلمس أي مكان خارجها أو عبر زر الإخفاء."
    ),
    MushafFeatureSlide(
        icon = "👁",
        badge = "التحفيظ وغريب القرآن",
        title = "اختبر حفظك وتدبّر المعاني",
        description = "فعّل زر العين (👁) أسفل اليسار لإخفاء الآيات وإظهار كل آية باللمس للتسميع، وانقر على أي كلمة ملوّنة لعرض شرحها في فقاعة أنيقة فورية.",
        tip = "انقر على رقم أي آية لوضع علامة التوقف وحفظ موضع قراءتك."
    )
)

@Composable
private fun SakinaMushafOnboardingOverlay(
    ornateTheme: MushafOrnateTheme,
    headingFontFamily: FontFamily,
    bodyFontFamily: FontFamily,
    onDismiss: (dontShowAgain: Boolean) -> Unit
) {
    var slideIdx by remember { mutableIntStateOf(0) }
    var dontShowAgain by remember { mutableStateOf(false) }
    val slide = MUSHAF_FEATURE_SLIDES[slideIdx.coerceIn(0, MUSHAF_FEATURE_SLIDES.lastIndex)]
    val isLast = slideIdx == MUSHAF_FEATURE_SLIDES.lastIndex

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xAA020D0B))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) { },
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.88f)
                .clip(RoundedCornerShape(26.dp))
                .background(Brush.verticalGradient(listOf(Color(0xFA082C24), Color(0xFA041513))))
                .border(1.25.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.82f), RoundedCornerShape(26.dp))
                .padding(horizontal = 20.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // الصف العلوي: تخطي + رقم الشريحة
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "تخطي ✕",
                    color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.72f),
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = bodyFontFamily,
                    modifier = Modifier.clickable { onDismiss(dontShowAgain) }.padding(4.dp)
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(Color(0x33D4AF37))
                        .border(0.75.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.65f), RoundedCornerShape(50))
                        .padding(horizontal = 10.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = slide.badge,
                        color = SakinaLuxuryColors.SoftGoldGlow,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = bodyFontFamily
                    )
                }
            }

            // ميدالية الأيقونة المركزية المضيئة
            Box(
                modifier = Modifier
                    .size(76.dp)
                    .clip(CircleShape)
                    .background(Brush.radialGradient(listOf(ornateTheme.accentColor, Color(0xFF051C18))))
                    .border(2.dp, SakinaLuxuryColors.SoftGoldGlow, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(slide.icon, fontSize = 34.sp)
            }

            // العنوان والشرح
            Text(
                text = slide.title,
                color = SakinaLuxuryColors.SoftGoldGlow,
                fontSize = 17.5.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = headingFontFamily,
                textAlign = TextAlign.Center
            )

            Text(
                text = slide.description,
                color = SakinaOrbitalColors.WarmCream,
                fontSize = 13.sp,
                lineHeight = 21.sp,
                fontFamily = bodyFontFamily,
                textAlign = TextAlign.Center
            )

            // تلميح ذهبي رقيق
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xAA041815))
                    .border(0.75.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.40f), RoundedCornerShape(14.dp))
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Text(
                    text = "✦ ${slide.tip}",
                    color = Color(0xFFFFF3C4),
                    fontSize = 11.sp,
                    lineHeight = 17.sp,
                    fontFamily = bodyFontFamily,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // نقاط الشرائح
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                MUSHAF_FEATURE_SLIDES.indices.forEach { idx ->
                    val active = idx == slideIdx
                    Box(
                        modifier = Modifier
                            .width(if (active) 22.dp else 7.dp)
                            .height(7.dp)
                            .clip(CircleShape)
                            .background(if (active) SakinaLuxuryColors.SoftGoldGlow else SakinaOrbitalColors.WarmCream.copy(alpha = 0.30f))
                            .clickable { slideIdx = idx }
                    )
                }
            }

            // خيار عدم الإظهار مجدداً
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { dontShowAgain = !dontShowAgain }
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(18.dp)
                        .clip(RoundedCornerShape(5.dp))
                        .background(if (dontShowAgain) SakinaLuxuryColors.SoftGoldGlow else Color.Transparent)
                        .border(1.2.dp, SakinaLuxuryColors.SoftGoldGlow, RoundedCornerShape(5.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    if (dontShowAgain) Text("✓", color = Color(0xFF061B17), fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
                }
                Text(
                    text = "عدم الإظهار مجدداً عند الفتح",
                    color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.80f),
                    fontSize = 11.sp,
                    fontFamily = bodyFontFamily
                )
            }

            // أزرار التنقل: السابق | التالي / ابدأ
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (slideIdx > 0) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color(0xAA041815))
                            .border(0.85.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.55f), RoundedCornerShape(14.dp))
                            .clickable { slideIdx-- }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text("السابق", color = SakinaOrbitalColors.WarmCream, fontSize = 12.sp, fontWeight = FontWeight.Bold, fontFamily = bodyFontFamily)
                    }
                } else {
                    Spacer(modifier = Modifier.width(64.dp))
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .background(SakinaLuxuryPalette.MetallicGoldButtonBrush)
                        .clickable {
                            if (isLast) onDismiss(dontShowAgain) else slideIdx++
                        }
                        .padding(horizontal = 24.dp, vertical = 9.dp)
                ) {
                    Text(
                        text = if (isLast) "ابدأ القراءة ✓" else "التالي",
                        color = Color(0xFF061A17),
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        fontFamily = bodyFontFamily
                    )
                }
            }
        }
    }
}
