package com.grimreich.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.ImageShader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.grimreich.R
import com.grimreich.ui.GrimTab
import com.grimreich.ui.theme.AbsoluteGold
import com.grimreich.ui.theme.BloodRed
import com.grimreich.ui.theme.CipherCyan
import com.grimreich.ui.theme.GrimColors
import com.grimreich.ui.theme.GrimFonts

enum class GrimButtonStyle { BRASS, CRIMSON, VIOLET }

/**
 * Prawdziwy 9-slice w Jetpack Compose bez potrzeby kompilacji plików .9.png.
 */
@Composable
fun NineSlicePanel(
    @DrawableRes panelRes: Int,
    modifier: Modifier = Modifier,
    slicePx: Int = 32,
    contentPadding: PaddingValues = PaddingValues(14.dp),
    content: @Composable BoxScope.() -> Unit
) {
    val bmp: ImageBitmap = ImageBitmap.imageResource(id = panelRes)

    Box(
        modifier = modifier
            .drawBehind {
                val sw = bmp.width
                val sh = bmp.height
                val dw = size.width.toInt().coerceAtLeast(1)
                val dh = size.height.toInt().coerceAtLeast(1)

                val s = slicePx.coerceAtMost(minOf(sw, sh) / 3)
                val d = (s * 0.65f).toInt().coerceAtMost(minOf(dw, dh) / 3).coerceAtLeast(1)

                val srcX = intArrayOf(0, s, sw - s, sw)
                val srcY = intArrayOf(0, s, sh - s, sh)
                val dstX = intArrayOf(0, d, dw - d, dw)
                val dstY = intArrayOf(0, d, dh - d, dh)

                for (row in 0..2) {
                    for (col in 0..2) {
                        val sW = srcX[col + 1] - srcX[col]
                        val sH = srcY[row + 1] - srcY[row]
                        val dW = dstX[col + 1] - dstX[col]
                        val dH = dstY[row + 1] - dstY[row]
                        if (sW > 0 && sH > 0 && dW > 0 && dH > 0) {
                            drawImage(
                                image = bmp,
                                srcOffset = IntOffset(srcX[col], srcY[row]),
                                srcSize = IntSize(sW, sH),
                                dstOffset = IntOffset(dstX[col], dstY[row]),
                                dstSize = IntSize(dW, dH)
                            )
                        }
                    }
                }
            }
            .padding(contentPadding),
        content = content
    )
}

/**
 * Tło z bezszwowo kafelkowanej tekstury (512x512) + ciemna winieta archiwalna.
 */
@Composable
fun TiledGrimBackground(
    @DrawableRes textureRes: Int = R.drawable.tex_dark_slate_512,
    tintOverlay: Color = Color(0x990D0E10),
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val tileBitmap = ImageBitmap.imageResource(id = textureRes)
    val tileBrush = remember(tileBitmap) {
        ShaderBrush(ImageShader(tileBitmap, TileMode.Repeated, TileMode.Repeated))
    }

    Box(
        modifier = modifier
            .background(tileBrush)
            .background(tintOverlay)
            .background(
                Brush.radialGradient(
                    colors = listOf(Color.Transparent, Color(0xCC07080A))
                )
            ),
        content = content
    )
}

/**
 * Oblicza kolor paska postępu w zależności od wartości procentowej (0..100).
 */
fun calculateProgressBarColor(percentage: Float): Color {
    return when {
        percentage < 30f -> BloodRed
        percentage < 70f -> AbsoluteGold
        else -> CipherCyan
    }
}

/**
 * Gotycki Pasek Postępu (GrimProgressBar).
 */
@Composable
fun GrimProgressBar(
    label: String,
    value: Float,
    modifier: Modifier = Modifier,
    maxValue: Float = 100f
) {
    val progressRatio = (value / maxValue).coerceIn(0f, 1f)
    val barColor = calculateProgressBarColor(value)

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label, color = Color.Gray, fontSize = 12.sp)
            Text("${value.toInt()}/${maxValue.toInt()}", color = barColor, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(14.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Image(
                painter = painterResource(R.drawable.bar_track_brass_512x44),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            if (progressRatio > 0.005f) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progressRatio)
                        .fillMaxHeight()
                        .padding(horizontal = 3.dp, vertical = 3.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.bar_fill_anchor_amber),
                        contentDescription = null,
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

/**
 * Mosiężny wskaźnik z podziałką rejestrową (GrimGaugeBar).
 */
@Composable
fun GrimGaugeBar(
    label: String,
    valueText: String,
    progress: Float,
    @DrawableRes fillRes: Int,
    modifier: Modifier = Modifier,
    barHeight: Dp = 20.dp
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 320),
        label = "gaugeProgress"
    )

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                fontFamily = GrimFonts.Display,
                fontSize = 12.sp,
                letterSpacing = 0.6.sp,
                color = GrimColors.TextSecondary
            )
            Text(
                text = valueText,
                fontFamily = GrimFonts.Mono,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = GrimColors.BrassBright
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(barHeight),
            contentAlignment = Alignment.CenterStart
        ) {
            Image(
                painter = painterResource(R.drawable.bar_track_brass_512x44),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            if (animatedProgress > 0.005f) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(animatedProgress)
                        .fillMaxHeight()
                        .padding(horizontal = 4.dp, vertical = 4.dp)
                ) {
                    Image(
                        painter = painterResource(fillRes),
                        contentDescription = null,
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

/**
 * Ciężki, nitowany przycisk akcji ze stanem wciśnięcia (GrimTactileButton).
 */
@Composable
fun GrimTactileButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: GrimButtonStyle = GrimButtonStyle.BRASS,
    @DrawableRes iconRes: Int? = null,
    enabled: Boolean = true
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val bgRes = when {
        !enabled -> R.drawable.btn_iron_disabled
        style == GrimButtonStyle.BRASS -> if (isPressed) R.drawable.btn_brass_pressed else R.drawable.btn_brass_normal
        style == GrimButtonStyle.CRIMSON -> if (isPressed) R.drawable.btn_crimson_pressed else R.drawable.btn_crimson_normal
        else -> R.drawable.btn_violet_seal_normal
    }

    Box(
        modifier = modifier
            .heightIn(min = 50.dp)
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(bgRes),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.matchParentSize()
        )
        Row(
            modifier = Modifier
                .padding(horizontal = 18.dp, vertical = 10.dp)
                .alpha(if (enabled) 1f else 0.45f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (iconRes != null) {
                Image(
                    painter = painterResource(iconRes),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            }
            Text(
                text = text,
                fontFamily = GrimFonts.Display,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                letterSpacing = 0.7.sp,
                color = GrimColors.TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * Kompaktowa plakietka zasobu w górnym HUD (GrimResourceBadge).
 */
@Composable
fun GrimResourceBadge(
    @DrawableRes iconRes: Int,
    value: Int,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    NineSlicePanel(
        panelRes = R.drawable.panel_archival_brass_9slice,
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Image(
                painter = painterResource(iconRes),
                contentDescription = contentDescription,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = value.toString(),
                fontFamily = GrimFonts.Mono,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = GrimColors.TextPrimary
            )
        }
    }
}

/**
 * Portret w mosiężnej ramce (GrimPortraitFrame).
 */
@Composable
fun GrimPortraitFrame(
    @DrawableRes portraitRes: Int,
    contentDescription: String,
    size: Dp = 64.dp,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.size(size)) {
        Image(
            painter = painterResource(portraitRes),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .padding(5.dp)
                .clip(RoundedCornerShape(3.dp))
        )
        Image(
            painter = painterResource(R.drawable.frame_portrait_brass_256),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxSize()
        )
    }
}

/**
 * Stempel Trybunału (TribunalStampBadge).
 */
@Composable
fun TribunalStampBadge(
    text: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(GrimColors.CrimsonDark.copy(alpha = 0.55f), RoundedCornerShape(3.dp))
            .border(1.5.dp, GrimColors.CrimsonMid, RoundedCornerShape(3.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = text.uppercase(),
            fontFamily = GrimFonts.Mono,
            fontWeight = FontWeight.Bold,
            fontSize = 11.sp,
            letterSpacing = 0.8.sp,
            color = GrimColors.CrimsonBright
        )
    }
}

/**
 * Dolny pasek nitowanych zakładek (GrimBottomNavBar).
 */
@Composable
fun GrimBottomNavBar(
    activeTab: GrimTab,
    onSelectTab: (GrimTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        GrimTab.entries.forEach { tab ->
            val selected = tab == activeTab
            val (label, iconRes) = when (tab) {
                GrimTab.PUSTE_DROGI -> "Puste Drogi" to R.drawable.nav_puste_drogi
                GrimTab.STARCIE_WYMAZANIA -> "Starcie Wymazania" to R.drawable.nav_starcie_wymazania
                GrimTab.REJESTR_PRAWDY -> "Rejestr Prawdy" to R.drawable.nav_rejestr_prawdy
            }
            val bgRes = when {
                !selected -> R.drawable.tab_nav_inactive
                tab == GrimTab.STARCIE_WYMAZANIA -> R.drawable.tab_nav_active_crimson
                else -> R.drawable.tab_nav_active_brass
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clickable { onSelectTab(tab) },
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(bgRes),
                    contentDescription = null,
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier.fillMaxSize()
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(7.dp),
                    modifier = Modifier.padding(horizontal = 8.dp)
                ) {
                    Image(
                        painter = painterResource(iconRes),
                        contentDescription = null,
                        modifier = Modifier
                            .size(18.dp)
                            .alpha(if (selected) 1f else 0.55f)
                    )
                    Text(
                        text = label,
                        fontFamily = GrimFonts.Display,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        fontSize = 12.sp,
                        letterSpacing = 0.5.sp,
                        color = if (selected) GrimColors.BrassBright else GrimColors.TextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

/**
 * Gotycka Karta Interfejsu (GrimCard).
 */
@Composable
fun GrimCard(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    NineSlicePanel(
        panelRes = R.drawable.panel_archival_brass_9slice,
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(2.dp)) {
            if (title.isNotBlank()) {
                Text(title.uppercase(), color = AbsoluteGold, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
            }
            content()
        }
    }
}
