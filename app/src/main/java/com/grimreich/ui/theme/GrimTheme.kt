package com.grimreich.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// --- CANON GOTHIC PALETTE ---
val BoneWhite = Color(0xFFF0EAD6)
val AbsoluteGold = Color(0xFFD4AF37)
val BloodRed = Color(0xFFFF3333)
val CipherCyan = Color(0xFF00FFCC)
val AbyssalBlack = Color(0xFF0F0E13)
val VoidSurface = Color(0xFF1E1C24)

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
        content = content
    )
}
