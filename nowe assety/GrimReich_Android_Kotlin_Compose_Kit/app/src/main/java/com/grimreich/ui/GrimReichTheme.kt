package com.grimreich.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Paleta diegetyczna GrimReich: czernione żeliwo, patynowany mosiądz,
 * lak Trybunału, fiolet pamięci Liry Voss i papier rejestrowy.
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
 * Domyślnie używa wbudowanych fontów Serif/Monospace (kompiluje się od razu bez brakujących zasobów).
 * Aby podpiąć Google Fonts (Cinzel, Crimson Pro, IBM Plex Mono), wrzuć pliki .ttf do res/font/
 * i zamień FontFamily.Serif -> FontFamily(Font(R.font.cinzel_bold, FontWeight.Bold)).
 */
object GrimFonts {
    val Display: FontFamily = FontFamily.Serif
    val Body: FontFamily = FontFamily.Serif
    val Mono: FontFamily = FontFamily.Monospace
}

private val GrimDarkColorScheme = darkColorScheme(
    primary = GrimColors.BrassBright,
    onPrimary = GrimColors.BgVoid,
    secondary = GrimColors.VioletMid,
    onSecondary = GrimColors.TextPrimary,
    tertiary = GrimColors.CrimsonMid,
    background = GrimColors.BgVoid,
    onBackground = GrimColors.TextPrimary,
    surface = GrimColors.BgPanel,
    onSurface = GrimColors.TextPrimary,
    error = GrimColors.CrimsonBright
)

val GrimTypography = Typography(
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
)

@Composable
fun GrimReichTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = GrimDarkColorScheme,
        typography = GrimTypography,
        content = content
    )
}
