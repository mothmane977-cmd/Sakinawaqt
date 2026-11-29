package app.sakina
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.fadeOut
import androidx.compose.animation.fadeIn
import androidx.compose.ui.draw.rotate
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.expandVertically
import androidx.compose.animation.AnimatedVisibility

import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.geometry.Size
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.Spring
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

object SakinaLuxuryColors {
    val DeepSpaceNavy = Color(0xFF06101F)
    val MidnightNavy = Color(0xFF0A192F)
    val DeepEmerald = Color(0xFF0D3B2E)
    val EmeraldGlow = Color(0xFF1EE3A8)
    val ChampagneGold = Color(0xFFD4AF37)
    val SoftGoldGlow = Color(0xFFF3DFA2)
    val WarmCream = Color(0xFFFAF6EC)
    val InkNavy = Color(0xFF0F1E36)
    val MutedGoldText = Color(0xFF7A6320)
    val GlassNavy = Color(0xB8102442)
}

/**
 * Clean unboxed header with floating gold title and circular glass back button.
 */
@Composable
fun SakinaUnboxedHeader(
    title: String,
    @DrawableRes backIconRes: Int,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    leadingAction: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(SakinaLuxuryColors.MidnightNavy.copy(alpha = 0.78f))
                .border(0.9.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.45f), CircleShape)
                .clickable(onClick = onBack),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = backIconRes),
                contentDescription = null,
                tint = SakinaLuxuryColors.SoftGoldGlow,
                modifier = Modifier.size(20.dp)
            )
        }
        Text(
            text = title,
            color = SakinaLuxuryColors.SoftGoldGlow,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f).padding(horizontal = 12.dp)
        )
        if (leadingAction != null) {
            leadingAction()
        } else {
            Spacer(modifier = Modifier.size(40.dp))
        }
    }
}

/**
 * Razor-thin luxury glass card with crisp 1dp gold border and tiny pinpoint diamond
 * corner accents (eliminates blurry horizontal white-green streaks between stacked cards).
 */
@Composable
fun SakinaGlowingGlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 18.dp,
    emeraldIntensity: Float = 0.34f,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    val cardMod = modifier
        .clip(shape)
        .background(
            Brush.linearGradient(
                colors = listOf(
                    SakinaLuxuryColors.DeepEmerald.copy(alpha = emeraldIntensity),
                    SakinaLuxuryColors.MidnightNavy.copy(alpha = 0.88f),
                    SakinaLuxuryColors.DeepSpaceNavy.copy(alpha = 0.94f)
                )
            )
        )
        .drawBehind {
            val r = cornerRadius.toPx()
            drawRoundRect(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        SakinaLuxuryColors.SoftGoldGlow.copy(alpha = 0.62f),
                        SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.22f),
                        SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.42f)
                    )
                ),
                cornerRadius = CornerRadius(r, r),
                style = Stroke(width = 0.95.dp.toPx())
            )
            // Subtle pinpoint specular dot at top-center (10dp radius, not a wide streak)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        SakinaLuxuryColors.SoftGoldGlow.copy(alpha = 0.70f),
                        Color.Transparent
                    ),
                    center = Offset(size.width * 0.5f, 0f),
                    radius = 12.dp.toPx()
                ),
                radius = 12.dp.toPx(),
                center = Offset(size.width * 0.5f, 0f)
            )
        }
        .let { if (onClick != null) it.clickable(onClick = onClick) else it }

    Box(modifier = cardMod) {
        Image(
            painter = painterResource(id = R.drawable.bg_glass_gold_card),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.matchParentSize()
        )
        content()
    }
}

/**
 * Jewel-like metallic gold/emerald toggle switch.
 */
@Composable
fun SakinaJewelSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .width(66.dp)
            .height(31.dp)
            .clip(RoundedCornerShape(50))
            .clickable { onCheckedChange(!checked) },
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(
                id = if (checked) R.drawable.switch_gold_on_bg else R.drawable.switch_gold_off_bg
            ),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxSize()
        )
    }
}

/**
 * Frosted glass segmented tabs with glowing emerald-gold active rim (replaces heavy flat yellow blocks).
 */
@Composable
fun SakinaLuxuryTabs(
    tabs: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(50),
        color = SakinaLuxuryColors.MidnightNavy.copy(alpha = 0.78f),
        border = BorderStroke(0.8.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.28f))
    ) {
        Row(
            modifier = Modifier.padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            tabs.forEachIndexed { index, title ->
                val selected = index == selectedIndex
                val bgColor by animateColorAsState(
                    targetValue = if (selected) SakinaLuxuryColors.DeepEmerald.copy(alpha = 0.88f) else Color.Transparent,
                    label = "tabBg"
                )
                val borderColor by animateColorAsState(
                    targetValue = if (selected) SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.85f) else Color.Transparent,
                    label = "tabBorder"
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(50))
                        .background(bgColor)
                        .border(1.dp, borderColor, RoundedCornerShape(50))
                        .clickable { onSelect(index) }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = title,
                        color = if (selected) SakinaLuxuryColors.SoftGoldGlow else Color.White.copy(alpha = 0.65f),
                        fontSize = 13.sp,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

/**
 * Ornate 8-pointed Islamic star gold number medallion backed by ic_star_medallion_gold.webp.
 */
@Composable
fun SakinaStarMedallionBadge(
    numberText: String,
    @DrawableRes starBgRes: Int,
    modifier: Modifier = Modifier,
    size: Dp = 44.dp
) {
    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Image(
            painter = painterResource(id = starBgRes),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize()
        )
        val scaledSp = when {
            numberText.length <= 1 -> 13.sp
            numberText.length == 2 -> 10.5.sp
            else -> 8.5.sp
        }
        Text(
            text = numberText,
            color = SakinaLuxuryColors.SoftGoldGlow,
            fontSize = scaledSp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            softWrap = false,
            style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
        )
    }
}

/**
 * Luminous emerald-gold circular progress ring (for 0/12 worship tracker & Dhikr cards).
 */
@Composable
fun SakinaCircularProgressRing(
    progress: Float,
    centerLabel: String,
    modifier: Modifier = Modifier,
    size: Dp = 46.dp,
    strokeWidth: Dp = 3.5.dp
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(450),
        label = "ringProgress"
    )
    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)
            drawArc(
                color = Color.White.copy(alpha = 0.12f),
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = stroke
            )
            if (animatedProgress > 0f) {
                drawArc(
                    brush = Brush.sweepGradient(
                        listOf(
                            SakinaLuxuryColors.ChampagneGold,
                            SakinaLuxuryColors.EmeraldGlow,
                            SakinaLuxuryColors.SoftGoldGlow
                        )
                    ),
                    startAngle = -90f,
                    sweepAngle = 360f * animatedProgress,
                    useCenter = false,
                    style = stroke
                )
            }
        }
        Text(
            text = centerLabel,
            color = SakinaLuxuryColors.SoftGoldGlow,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

/**
 * 3D brushed gold CTA pill button backed by btn_gold_cta_pill.webp.
 */
@Composable
fun SakinaBrushedGoldButton(
    text: String,
    @DrawableRes pillBgRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    height: Dp = 58.dp
) {
    val safeHeight = if (height < 54.dp) 54.dp else height
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(safeHeight)
            .clip(RoundedCornerShape(50))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = pillBgRes),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxSize()
        )
        Text(
            text = text,
            color = SakinaLuxuryColors.InkNavy,
            fontSize = 14.5.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(start = 18.dp, end = 18.dp, bottom = 11.dp)
        )
    }
}

/**
 * Beveled 3D gold medallion play/check button backed by ic_gold_medallion_btn.webp.
 */
@Composable
fun SakinaGoldMedallionButton(
    @DrawableRes medallionBgRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 54.dp,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = medallionBgRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        content()
    }
}

data class SakinaDockTab(
    val route: String,
    val label: String,
    @DrawableRes val iconRes: Int
)

/**
 * Floating luxury glass bottom navigation dock with animated golden spotlight arc.
 */
@Composable
fun SakinaLuxuryFloatingDock(
    tabs: List<SakinaDockTab>,
    selectedRoute: String,
    onTabSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(116.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.bg_luxury_floating_dock),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.matchParentSize()
        )
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 16.dp, end = 16.dp, top = 26.dp, bottom = 10.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            tabs.forEach { tab ->
                val selected = tab.route == selectedRoute
                val medSize by animateDpAsState(
                    targetValue = if (selected) 42.dp else 39.dp,
                    label = "dockMedSize"
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { onTabSelected(tab.route) },
                    contentAlignment = Alignment.Center
                ) {
                    if (selected) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .background(
                                    Brush.radialGradient(
                                        listOf(
                                            SakinaLuxuryColors.SoftGoldGlow.copy(alpha = 0.28f),
                                            SakinaLuxuryColors.EmeraldGlow.copy(alpha = 0.14f),
                                            Color.Transparent
                                        )
                                    ),
                                    shape = CircleShape
                                )
                        )
                    }
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Image(
                            painter = painterResource(id = tab.iconRes),
                            contentDescription = tab.label,
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.size(medSize)
                        )
                        Text(
                            text = tab.label,
                            style = TextStyle(
                                brush = SakinaLuxuryPalette.MetallicGoldTextBrush,
                                shadow = SakinaLuxuryPalette.GoldEngravedShadow,
                                fontSize = 11.5.sp,
                                lineHeight = 15.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = SakinaHeadingFont,
                                platformStyle = PlatformTextStyle(includeFontPadding = false)
                            ),
                            maxLines = 1,
                            softWrap = false,
                            modifier = Modifier.offset(y = (-2).dp)
                        )
                    }
                }
            }
        }
    }
}

/**
 * Sakina v51 — Universal Curved Mihrab Sanctuary Ribbon (مشكاة الأشرطة المقوّسة)
 * Uses clean bg_mihrab_ribbon_pill + dedicated ic_gold_medallion_btn semantic icon + zero text clipping.
 */
@Composable
fun SakinaMihrabRibbonItem(
    title: String,
    @DrawableRes iconRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    trailingSymbol: String = "‹"
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
            .clip(RoundedCornerShape(30.dp))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.bg_mihrab_ribbon_pill),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.matchParentSize()
        )
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // v54-2: الميدالية الذهبية ثلاثية الأبعاد الحقيقية الخاصة بكل وظيفة
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .border(1.0.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.72f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 12.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = title,
                    color = SakinaLuxuryColors.SoftGoldGlow,
                    fontSize = 15.sp,
                    lineHeight = 22.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = SakinaBodyFont,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = true))
                )
                if (!subtitle.isNullOrBlank()) {
                    Text(
                        text = subtitle,
                        color = SakinaLuxuryColors.WarmCream.copy(alpha = 0.72f),
                        fontSize = 11.sp,
                        fontFamily = SakinaBodyFont,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = true))
                    )
                }
            }

            Text(
                text = trailingSymbol,
                color = SakinaLuxuryColors.SoftGoldGlow.copy(alpha = 0.88f),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 6.dp)
            )
        }
    }
}


/**
 * زر ذهبي معدني دائري بارز حقيقي (v69):
 * ينخفض فعلياً إلى الداخل عند الضغط ثم يعود بنابض ناعم — موحّد لأزرار الرجوع والإعدادات واللغة في كامل التطبيق.
 */
@Composable
fun SakinaTactileGoldCoinButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 38.dp,
    drawableRes: Int? = R.drawable.ic_quran_back_gold_3d,
    contentDescription: String? = null,
    content: (@Composable () -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.87f else 1.0f,
        animationSpec = spring(stiffness = Spring.StiffnessMedium, dampingRatio = 0.55f),
        label = "goldCoinScale"
    )
    val pressOffsetY by animateFloatAsState(
        targetValue = if (isPressed) 2.2f else 0f,
        animationSpec = spring(stiffness = Spring.StiffnessMedium),
        label = "goldCoinOffset"
    )
    Box(
        modifier = modifier
            .size(size)
            .drawBehind {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0x55F2DAA4), Color(0x00F2DAA4)),
                        center = Offset(this.size.width / 2f, this.size.height / 2f),
                        radius = this.size.minDimension * 0.68f
                    ),
                    radius = this.size.minDimension * 0.68f
                )
            }
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                translationY = pressOffsetY * density
            }
            .clip(CircleShape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        if (drawableRes != null) {
            Image(
                painter = painterResource(id = drawableRes),
                contentDescription = contentDescription,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize()
            )
        }
        if (content != null) {
            content()
        }
    }
}

/**
 * شريط تمرير/تقدم ذهبي معدني لامع ثلاثي الأبعاد (v69 — مطابق للقطة 22686.jpg):
 * مسار زجاجي غائر + خط تقدم ذهبي متوهج + كرة ذهبية معدنية ثلاثية الأبعاد بلمعة مضيئة.
 */
@Composable
fun SakinaGold3DSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    val clamped = value.coerceIn(0f, 1f)
    Canvas(
        modifier = modifier
            .height(30.dp)
            .pointerInput(Unit) {
                detectTapGestures { offset ->
                    val frac = (offset.x / size.width.toFloat()).coerceIn(0f, 1f)
                    onValueChange(frac)
                }
            }
            .pointerInput(Unit) {
                detectHorizontalDragGestures { change, _ ->
                    change.consume()
                    val frac = (change.position.x / size.width.toFloat()).coerceIn(0f, 1f)
                    onValueChange(frac)
                }
            }
    ) {
        val cy = size.height / 2f
        val thumbR = 12.dp.toPx()
        val trackH = 7.5.dp.toPx()
        val startX = thumbR
        val endX = (size.width - thumbR).coerceAtLeast(startX + 1f)
        val trackW = (endX - startX).coerceAtLeast(1f)
        val thumbX = startX + trackW * clamped

        // 1. Recessed translucent obsidian-glass pill track (22684.jpg)
        drawRoundRect(
            color = Color(0x881D2F36),
            topLeft = Offset(startX, cy - trackH / 2f),
            size = Size(trackW, trackH),
            cornerRadius = CornerRadius(trackH / 2f, trackH / 2f)
        )
        drawRoundRect(
            color = Color(0x55FFFFFF),
            topLeft = Offset(startX, cy - trackH / 2f),
            size = Size(trackW, trackH),
            cornerRadius = CornerRadius(trackH / 2f, trackH / 2f),
            style = Stroke(width = 0.8.dp.toPx())
        )

        // 2. Double-layered radiant golden bloom + sculpted 3D gold bar
        val fillW = (thumbX - startX).coerceAtLeast(0f)
        if (fillW > 1f) {
            drawRoundRect(
                color = Color(0x48FFE184),
                topLeft = Offset(startX - 3.dp.toPx(), cy - trackH * 1.15f),
                size = Size(fillW + 6.dp.toPx(), trackH * 2.3f),
                cornerRadius = CornerRadius(trackH * 1.15f, trackH * 1.15f)
            )
            drawRoundRect(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFFFF8D6), Color(0xFFF6CE69), Color(0xFFD69A2D), Color(0xFF9C6916)),
                    startY = cy - trackH / 2f,
                    endY = cy + trackH / 2f
                ),
                topLeft = Offset(startX, cy - trackH / 2f),
                size = Size(fillW, trackH),
                cornerRadius = CornerRadius(trackH / 2f, trackH / 2f)
            )
            // Specular gold top ridge
            drawLine(
                color = Color(0xCCFFFFFF),
                start = Offset(startX + trackH / 2f, cy - trackH * 0.28f),
                end = Offset((startX + fillW - trackH / 3f).coerceAtLeast(startX + trackH / 2f), cy - trackH * 0.28f),
                strokeWidth = 1.dp.toPx(),
                cap = StrokeCap.Round
            )
        }

        // 3. Radiant golden halo + sculpted 3D metallic gold jewel sphere thumb
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0x88FFEB9C), Color(0x28F2C75C), Color(0x00F2C75C)),
                center = Offset(thumbX, cy),
                radius = thumbR * 2.1f
            ),
            radius = thumbR * 2.1f,
            center = Offset(thumbX, cy)
        )
        drawCircle(
            brush = Brush.linearGradient(
                colors = listOf(Color(0xFFFFFBE0), Color(0xFFE0AB42), Color(0xFF754D0E)),
                start = Offset(thumbX - thumbR, cy - thumbR),
                end = Offset(thumbX + thumbR, cy + thumbR)
            ),
            radius = thumbR,
            center = Offset(thumbX, cy)
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFFFFFFF), Color(0xFFFFF0B8), Color(0xFFDDA843), Color(0xFF8C5E14)),
                center = Offset(thumbX - thumbR * 0.30f, cy - thumbR * 0.30f),
                radius = thumbR * 1.15f
            ),
            radius = thumbR * 0.84f,
            center = Offset(thumbX, cy)
        )
        drawCircle(
            color = Color(0xF5FFFFFF),
            radius = thumbR * 0.25f,
            center = Offset(thumbX - thumbR * 0.28f, cy - thumbR * 0.30f)
        )
    }
}

enum class ExpandDirection { DOWN, UP, START, END }

/**
 * أيقونة ميدالية زمردية-ذهبية منحوتة صغيرة للاستخدام داخل التبويبات والقوائم (22827.jpg).
 */
@Composable
fun SakinaEmeraldGoldMedallion(
    @androidx.annotation.DrawableRes drawableRes: Int,
    size: Dp = 28.dp,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .border(0.85.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.65f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = drawableRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}

/**
 * قسم قابل للتوسع والانبثاق السلس بـ 4 اتجاهات حركة (أسفل / أعلى / يمين / يسار) — v76.
 */
@Composable
fun SakinaExpandableLuxurySection(
    title: String,
    subtitle: String = "",
    @androidx.annotation.DrawableRes iconRes: Int? = null,
    expanded: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
    direction: ExpandDirection = ExpandDirection.DOWN,
    trailingBadge: (@Composable () -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val chevronAngle by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "expandChevron"
    )
    val enterAnim = when (direction) {
        ExpandDirection.DOWN -> expandVertically(spring(stiffness = Spring.StiffnessMediumLow)) + fadeIn()
        ExpandDirection.UP -> slideInVertically(spring(stiffness = Spring.StiffnessMediumLow)) { it / 2 } + fadeIn()
        ExpandDirection.START -> slideInHorizontally(spring(stiffness = Spring.StiffnessMediumLow)) { it / 2 } + fadeIn()
        ExpandDirection.END -> slideInHorizontally(spring(stiffness = Spring.StiffnessMediumLow)) { -it / 2 } + fadeIn()
    }
    val exitAnim = when (direction) {
        ExpandDirection.DOWN -> shrinkVertically(spring(stiffness = Spring.StiffnessMediumLow)) + fadeOut()
        ExpandDirection.UP -> slideOutVertically(spring(stiffness = Spring.StiffnessMediumLow)) { it / 2 } + fadeOut()
        ExpandDirection.START -> slideOutHorizontally(spring(stiffness = Spring.StiffnessMediumLow)) { it / 2 } + fadeOut()
        ExpandDirection.END -> slideOutHorizontally(spring(stiffness = Spring.StiffnessMediumLow)) { -it / 2 } + fadeOut()
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(Color(0xEE06221E), Color(0xEE0B342B), Color(0xEE06221E))
                )
            )
            .border(0.95.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.58f), RoundedCornerShape(18.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onToggle)
                .padding(horizontal = 12.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (iconRes != null) {
                SakinaEmeraldGoldMedallion(drawableRes = iconRes, size = 30.dp)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = SakinaLuxuryColors.SoftGoldGlow,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = SakinaHeadingFont,
                    maxLines = 1,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                )
                if (subtitle.isNotBlank()) {
                    Text(
                        text = subtitle,
                        color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.74f),
                        fontSize = 10.5.sp,
                        fontFamily = SakinaBodyFont,
                        maxLines = 1,
                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                    )
                }
            }
            if (trailingBadge != null) {
                trailingBadge()
            }
            Text(
                text = "▾",
                color = SakinaLuxuryColors.ChampagneGold,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.rotate(chevronAngle)
            )
        }
        AnimatedVisibility(visible = expanded, enter = enterAnim, exit = exitAnim) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 12.dp, end = 12.dp, bottom = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                content = content
            )
        }
    }
}

/**
 * بطاقة قوس المحراب الإسلامي المدبّب (مستوحاة من 22799.jpg):
 * إطار محرابي ذهبي + خلفية زمردية مخملية + ميدالية خضراء-ذهبية علوية + خط ضوئي + زر دائري سفلي.
 */
@Composable
fun SakinaMihrabArchCard(
    title: String,
    subtitle: String,
    statsLine: String,
    @androidx.annotation.DrawableRes iconRes: Int,
    ctaLabel: String,
    onCtaClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onCtaClick)
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val w = size.width
            val h = size.height
            val archTop = 26.dp.toPx()
            val r = 20.dp.toPx()
            val p = androidx.compose.ui.graphics.Path().apply {
                moveTo(w / 2f, 2.dp.toPx())
                quadraticBezierTo(w * 0.72f, archTop * 0.45f, w - r, archTop)
                quadraticBezierTo(w - 2.dp.toPx(), archTop + 4.dp.toPx(), w - 2.dp.toPx(), archTop + r)
                lineTo(w - 2.dp.toPx(), h - r)
                quadraticBezierTo(w - 2.dp.toPx(), h - 2.dp.toPx(), w - r, h - 2.dp.toPx())
                lineTo(r, h - 2.dp.toPx())
                quadraticBezierTo(2.dp.toPx(), h - 2.dp.toPx(), 2.dp.toPx(), h - r)
                lineTo(2.dp.toPx(), archTop + r)
                quadraticBezierTo(2.dp.toPx(), archTop + 4.dp.toPx(), r, archTop)
                quadraticBezierTo(w * 0.28f, archTop * 0.45f, w / 2f, 2.dp.toPx())
                close()
            }
            drawPath(
                path = p,
                brush = Brush.verticalGradient(listOf(Color(0xF00A392E), Color(0xF2041C18)))
            )
            drawPath(
                path = p,
                brush = Brush.verticalGradient(listOf(Color(0xFFF5DE9A), Color(0xFFC4943A), Color(0xFF8D6721))),
                style = Stroke(width = 1.35.dp.toPx())
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp, bottom = 16.dp, start = 18.dp, end = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            SakinaEmeraldGoldMedallion(drawableRes = iconRes, size = 54.dp)
            Text(
                text = title,
                style = TextStyle(
                    brush = SakinaLuxuryPalette.MetallicGoldTextBrush,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = SakinaHeadingFont
                ),
                textAlign = TextAlign.Center
            )
            Text(
                text = subtitle,
                color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.85f),
                fontSize = 12.sp,
                fontFamily = SakinaBodyFont,
                textAlign = TextAlign.Center
            )
            // خط ضوئي زمردي-ذهبي بنقطتي نور في الطرفين (22799.jpg)
            Canvas(modifier = Modifier.fillMaxWidth(0.76f).height(8.dp)) {
                val cy = size.height / 2f
                drawLine(
                    brush = Brush.horizontalGradient(listOf(Color(0xFF4DE0A5), Color(0x99E6C372), Color(0xFF4DE0A5))),
                    start = Offset(4.dp.toPx(), cy),
                    end = Offset(size.width - 4.dp.toPx(), cy),
                    strokeWidth = 1.1.dp.toPx()
                )
                drawCircle(Color(0xFF5CF0B4), radius = 3.dp.toPx(), center = Offset(4.dp.toPx(), cy))
                drawCircle(Color(0xFF5CF0B4), radius = 3.dp.toPx(), center = Offset(size.width - 4.dp.toPx(), cy))
            }
            if (statsLine.isNotBlank()) {
                Text(
                    text = statsLine,
                    color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.78f),
                    fontSize = 11.5.sp,
                    fontFamily = SakinaBodyFont,
                    textAlign = TextAlign.Center
                )
            }
            Box(
                modifier = Modifier
                    .padding(top = 2.dp)
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(Color(0xCC041B17))
                    .border(1.1.dp, SakinaLuxuryColors.SoftGoldGlow.copy(alpha = 0.85f), CircleShape)
                    .clickable(onClick = onCtaClick),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = ctaLabel,
                    color = SakinaLuxuryColors.SoftGoldGlow,
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = SakinaBodyFont,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

/**
 * بطاقة السجل المتناوب يميناً ويساراً بعمود ذهبي مزخرف ونجمة مثمنة (مستوحاة من 22800.jpg).
 */
@Composable
fun SakinaStaggeredTimelineCard(
    indexNumber: Int,
    title: String,
    badgeOne: String,
    badgeTwo: String,
    @androidx.annotation.DrawableRes iconRes: Int,
    alignEnd: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = if (alignEnd) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (!alignEnd) {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(RoundedCornerShape(9.dp))
                    .background(Color(0xFF06231D))
                    .border(1.dp, SakinaLuxuryColors.ChampagneGold, RoundedCornerShape(9.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text("$indexNumber", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 11.5.sp, fontWeight = FontWeight.Bold, fontFamily = SakinaNumeralFont)
            }
            Spacer(modifier = Modifier.width(6.dp))
        }

        Row(
            modifier = Modifier
                .fillMaxWidth(0.82f)
                .clip(RoundedCornerShape(16.dp))
                .background(Brush.horizontalGradient(listOf(Color(0xEE06231D), Color(0xEE093129))))
                .border(0.95.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.65f), RoundedCornerShape(16.dp))
                .clickable(onClick = onClick)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SakinaEmeraldGoldMedallion(drawableRes = iconRes, size = 34.dp)
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = title,
                    color = SakinaLuxuryColors.SoftGoldGlow,
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = SakinaHeadingFont,
                    maxLines = 1,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0x99041815))
                            .border(0.65.dp, SakinaLuxuryColors.ChampagneGold.copy(alpha = 0.45f), RoundedCornerShape(10.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text("✦ $badgeOne", color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.85f), fontSize = 10.sp, fontFamily = SakinaBodyFont)
                    }
                    if (badgeTwo.isNotBlank()) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0x990D3D30))
                                .border(0.65.dp, SakinaLuxuryColors.SoftGoldGlow.copy(alpha = 0.45f), RoundedCornerShape(10.dp))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(badgeTwo, color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 10.sp, fontFamily = SakinaBodyFont)
                        }
                    }
                }
            }
        }

        if (alignEnd) {
            Spacer(modifier = Modifier.width(6.dp))
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(RoundedCornerShape(9.dp))
                    .background(Color(0xFF06231D))
                    .border(1.dp, SakinaLuxuryColors.ChampagneGold, RoundedCornerShape(9.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text("$indexNumber", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 11.5.sp, fontWeight = FontWeight.Bold, fontFamily = SakinaNumeralFont)
            }
        }
    }
}


/**
 * علامة استفهام ذهبية أنيقة (?) بجانب الوظائف المتقدمة لعرض شرح واضح وموجز للمستخدم (v79).
 */
@Composable
fun SakinaHelpBadge(
    title: String,
    explanation: String,
    modifier: Modifier = Modifier
) {
    var open by remember { mutableStateOf(false) }
    Box(
        modifier = modifier
            .size(24.dp)
            .clip(CircleShape)
            .background(
                Brush.radialGradient(
                    listOf(Color(0xFF0E4B3B), Color(0xFF051C18))
                )
            )
            .border(1.25.dp, SakinaLuxuryColors.SoftGoldGlow, CircleShape)
            .clickable { open = true },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "?",
            color = Color(0xFFFFF6D6),
            fontSize = 13.5.sp,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = SakinaNumeralFont
        )
    }
    if (open) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { open = false },
            containerColor = Color(0xFF06231D),
            title = {
                Text(
                    text = "✦ $title",
                    color = SakinaLuxuryColors.SoftGoldGlow,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = SakinaHeadingFont
                )
            },
            text = {
                Text(
                    text = explanation,
                    color = SakinaOrbitalColors.WarmCream.copy(alpha = 0.92f),
                    fontSize = 13.sp,
                    lineHeight = 22.sp,
                    fontFamily = SakinaBodyFont
                )
            },
            confirmButton = {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFF0E4B3B))
                        .border(0.8.dp, SakinaLuxuryColors.SoftGoldGlow, RoundedCornerShape(10.dp))
                        .clickable { open = false }
                        .padding(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text("فهمت", color = SakinaLuxuryColors.SoftGoldGlow, fontSize = 12.sp, fontWeight = FontWeight.Bold, fontFamily = SakinaBodyFont)
                }
            }
        )
    }
}

/**
 * شريط تمرير ذهبي مدبّب الأطراف مع جوهرة ماسية ثلاثية الأبعاد (v81 — مطابق للقطة 22886.webp / 22888.webp).
 * يدعم السحب والنقر المباشر مع إظهار المسار الزمردي الغائر للجزء غير الممتلئ عند تفعيل recessedUnfilled.
 */
@Composable
fun SakinaDiamondGoldSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    recessedUnfilled: Boolean = false
) {
    val clamped = value.coerceIn(0f, 1f)
    // v82: تثبيت الاتجاه LTR داخلياً لمنع انفصال الكرة الماسية أو خروجها عن المسار في الواجهة العربية RTL
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
    BoxWithConstraints(
        modifier = modifier
            .height(32.dp)
            .pointerInput(Unit) {
                detectTapGestures { offset ->
                    val frac = (offset.x / size.width.toFloat()).coerceIn(0f, 1f)
                    onValueChange(frac)
                }
            }
            .pointerInput(Unit) {
                detectHorizontalDragGestures { change, _ ->
                    change.consume()
                    val frac = (change.position.x / size.width.toFloat()).coerceIn(0f, 1f)
                    onValueChange(frac)
                }
            },
        contentAlignment = Alignment.CenterStart
    ) {
        val thumbSize = 28.dp
        val trackHeight = 16.dp
        val usableWidth = (maxWidth - thumbSize).coerceAtLeast(1.dp)
        val thumbOffsetX = usableWidth * clamped

        if (recessedUnfilled) {
            // مسار زمردي غائر للجزء غير الممتلئ (مطابق لشريط الصوت السفلي في 22886.webp)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp)
                    .height(10.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color(0xCC041B17))
                    .border(0.75.dp, Color(0x66D4AF37), RoundedCornerShape(50))
            )
            // الشريط الذهبي المدبّب مقصوصاً بدقة حتى موضع الجوهرة الماسية
            Image(
                painter = painterResource(id = R.drawable.bg_player_slider_track_gold_3d),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(trackHeight)
                    .drawWithContent {
                        val splitX = (thumbOffsetX + thumbSize / 2f).toPx().coerceIn(0f, size.width)
                        clipRect(left = 0f, top = 0f, right = splitX, bottom = size.height) {
                            this@drawWithContent.drawContent()
                        }
                    }
            )
        } else {
            // الشريط الذهبي المدبّب الكامل المتوهّج (مطابق لشريط التقدم العلوي في 22886.webp)
            Image(
                painter = painterResource(id = R.drawable.bg_player_slider_track_gold_3d),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(trackHeight)
            )
        }

        // الجوهرة الماسية بإطارها الذهبي ثلاثي الأبعاد
        Image(
            painter = painterResource(id = R.drawable.ic_player_slider_thumb_diamond_3d),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .absoluteOffset(x = thumbOffsetX, y = 0.dp)
                .size(thumbSize)
        )
    }
    }
}

