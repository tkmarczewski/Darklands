package com.grimreich.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.grimreich.R

// --- CANON GOTHIC PALETTE ---
val BoneWhite = Color(0xFFF0EAD6)
val AbsoluteGold = Color(0xFFD4AF37)
val BloodRed = Color(0xFFFF3333)
val CipherCyan = Color(0xFF00FFCC)
val AbyssalBlack = Color(0xFF0F0E13)
val VoidSurface = Color(0xFF1E1C24)

/**
 * Paleta diegetyczna GrimReich.
 */
object GrimColors {
    val BgVoid = Color(0xFF0D0E10)
    val BgSlate = Color(0xFF16181C)
    val BgPanel = Color(0xFF1D1F24)
    val ParchmentDark = Color(0xFF23201C)
    val ParchmentPage = Color(0xFFC8B899)

    val IronDark = Color(0xFF25272C)
    val IronMid = Color(0xFF3E424A)
    val IronLight = Color(0xFF616670)

    val BrassDark = Color(0xFF5E4A2B)
    val BrassMid = Color(0xFF9E7E49)
    val BrassBright = Color(0xFFD4B373)
    val AmberGlow = Color(0xFFE0A13B)

    val CrimsonDark = Color(0xFF571619)
    val CrimsonMid = Color(0xFF8F2429)
    val CrimsonBright = Color(0xFFC93E43)

    val VioletDark = Color(0xFF3E2357)
    val VioletMid = Color(0xFF754C9C)
    val VioletBright = Color(0xFFB082DE)

    val TextPrimary = Color(0xFFE6DEC8)
    val TextSecondary = Color(0xFFA8A08F)
    val TextMuted = Color(0xFF6D685E)
    val TextInkDark = Color(0xFF1E1A16)
}

/**
 * Typografia Diegetyczna z podpiętymi czcionkami Google Fonts (Cinzel, Crimson Pro, IBM Plex Mono).
 */
object GrimFonts {
    val Display: FontFamily = FontFamily(
        Font(R.font.grim_display_bold, FontWeight.Bold),
        Font(R.font.grim_display_semibold, FontWeight.SemiBold)
    )
    val Body: FontFamily = FontFamily(
        Font(R.font.grim_body_regular, FontWeight.Normal),
        Font(R.font.grim_body_bold, FontWeight.Bold),
        Font(R.font.grim_body_italic, FontWeight.Normal)
    )
    val Mono: FontFamily = FontFamily(
        Font(R.font.grim_mono_bold, FontWeight.Bold),
        Font(R.font.grim_mono_regular, FontWeight.Normal)
    )
}

/**
 * Zwraca akcent kolorystyczny dla danej Warstwy Symulacji.
 */
fun getSimulationLayerColor(layerNumber: Int): Color {
    return when (layerNumber) {
        1 -> BoneWhite
        2 -> BloodRed
        3 -> CipherCyan
        4 -> Color(0xFF3F51B5)
        5 -> AbsoluteGold
        else -> BoneWhite
    }
}

private val DarkColorScheme = darkColorScheme(
    primary = AbsoluteGold,
    secondary = BloodRed,
    background = AbyssalBlack,
    surface = VoidSurface,
    onPrimary = Color.Black,
    onSecondary = Color.White,
    onBackground = BoneWhite,
    onSurface = BoneWhite
)

@Composable
fun GrimTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography(
            headlineMedium = TextStyle(
                fontFamily = GrimFonts.Display,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                letterSpacing = 1.6.sp,
                color = GrimColors.BrassBright
            ),
            titleMedium = TextStyle(
                fontFamily = GrimFonts.Display,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                letterSpacing = 0.8.sp,
                color = GrimColors.TextPrimary
            ),
            bodyMedium = TextStyle(
                fontFamily = GrimFonts.Body,
                fontWeight = FontWeight.Normal,
                fontSize = 13.sp,
                lineHeight = 18.sp,
                color = GrimColors.TextPrimary
            ),
            labelMedium = TextStyle(
                fontFamily = GrimFonts.Mono,
                fontWeight = FontWeight.Medium,
                fontSize = 11.sp,
                letterSpacing = 0.6.sp,
                color = GrimColors.TextSecondary
            )
        ),
        content = content
    )
}
