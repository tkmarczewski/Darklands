package com.grimreich.ui.graphics

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import com.grimreich.domain.model.EnemyRank
import com.grimreich.ui.theme.BloodRed
import com.grimreich.ui.theme.CipherCyan

/**
 * Proceduralny Render Artu Przeciwnika (100% Czysty Canvas Vector Art dla Odrzutów i Organizmów Systemowych).
 */
@Composable
fun HollowEnemyCanvasArt(
    rank: EnemyRank,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val width = size.width
        val height = size.height
        val centerX = width * 0.5f
        val centerY = height * 0.5f

        // Otchłanne Tło Kaptura/Sylwetki
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    if (rank == EnemyRank.HOLLOW) BloodRed.copy(alpha = 0.4f) else CipherCyan.copy(alpha = 0.4f),
                    Color.Transparent
                ),
                center = Offset(centerX, centerY),
                radius = width * 0.45f
            )
        )

        // Sylwetka Kaptura Cienia
        val hoodPath = Path().apply {
            moveTo(centerX, height * 0.15f)
            cubicTo(width * 0.2f, height * 0.35f, width * 0.15f, height * 0.85f, width * 0.1f, height)
            lineTo(width * 0.9f, height)
            cubicTo(width * 0.85f, height * 0.85f, width * 0.8f, height * 0.35f, centerX, height * 0.15f)
        }
        drawPath(path = hoodPath, color = Color(0xFF0F0810))
        drawPath(path = hoodPath, color = BloodRed.copy(alpha = 0.6f), style = Stroke(width = 3f))

        // Świecące Oczy Szyfru (Złudzenie Błędu)
        val eyeColor = if (rank == EnemyRank.HOLLOW) BloodRed else CipherCyan

        drawCircle(color = eyeColor, radius = 6f, center = Offset(centerX - width * 0.1f, height * 0.42f))
        drawCircle(color = eyeColor, radius = 6f, center = Offset(centerX + width * 0.1f, height * 0.42f))

        // Tętniące Wąsy Czasoprzestrzeni (Tendrils)
        for (i in 0..4) {
            val startX = centerX + (i - 2) * (width * 0.15f)
            drawLine(
                color = eyeColor.copy(alpha = 0.3f),
                start = Offset(startX, height * 0.7f),
                end = Offset(startX + (i % 2 * 30 - 15), height),
                strokeWidth = 2f
            )
        }
    }
}
