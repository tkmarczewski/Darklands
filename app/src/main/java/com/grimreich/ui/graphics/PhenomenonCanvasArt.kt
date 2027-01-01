package com.grimreich.ui.graphics

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import com.grimreich.domain.model.PhenomenonType
import com.grimreich.ui.theme.AbsoluteGold
import com.grimreich.ui.theme.AbyssalBlack
import com.grimreich.ui.theme.BloodRed
import com.grimreich.ui.theme.CipherCyan

/**
 * Proceduralny Render Artu 7 Fenomenów Pęknięcia (100% Czysty Canvas Vector Art).
 * Całkowicie wolny od dawnych starych grafik, bez jakichkolwiek wtopionych napisów!
 */
@Composable
fun PhenomenonCanvasArt(
    type: PhenomenonType,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val width = size.width
        val height = size.height

        when (type) {
            PhenomenonType.MST -> {
                // MGŁA: Mroczny niebiesko-cyjanowy gradient, mgławicowe okręgi i uciekające cząstki Szyfru
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFF0F1A24), Color(0xFF050B10), AbyssalBlack),
                        center = Offset(width * 0.5f, height * 0.4f),
                        radius = width * 0.8f
                    )
                )

                // Mgławicowe linie falowe
                val path = Path().apply {
                    moveTo(0f, height * 0.6f)
                    cubicTo(width * 0.25f, height * 0.4f, width * 0.75f, height * 0.8f, width, height * 0.5f)
                }
                drawPath(
                    path = path,
                    color = CipherCyan.copy(alpha = 0.25f),
                    style = Stroke(width = 3f)
                )

                // Cząstki mgły
                for (i in 0..12) {
                    val x = (i * width * 0.08f + width * 0.05f) % width
                    val y = (height * 0.3f + (i * 37) % (height * 0.5f).toInt())
                    drawCircle(
                        color = CipherCyan.copy(alpha = 0.15f),
                        radius = 20f + (i % 5) * 15f,
                        center = Offset(x, y)
                    )
                }
            }

            PhenomenonType.BLOOD -> {
                // KREW: Mroczny krwawy gradient z pulsującymi czerwonymi liniami naczyniowymi
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFF2E050A), Color(0xFF140205), AbyssalBlack),
                        center = Offset(width * 0.5f, height * 0.5f),
                        radius = width * 0.8f
                    )
                )

                // Krwawe monolity i naczynia
                for (i in 0..6) {
                    val startX = width * (0.15f + i * 0.14f)
                    drawLine(
                        color = BloodRed.copy(alpha = 0.3f),
                        start = Offset(startX, height),
                        end = Offset(startX + (i % 2 * 20 - 10), height * 0.2f),
                        strokeWidth = 4f
                    )
                }

                drawCircle(
                    color = BloodRed.copy(alpha = 0.2f),
                    radius = width * 0.25f,
                    center = Offset(width * 0.5f, height * 0.5f)
                )
            }

            PhenomenonType.REFLECTION -> {
                // ODBICIE: Gładka tafli obsydianowa i świecące złote odbicia prawdy
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF14121A), Color(0xFF09080E), AbyssalBlack)
                    )
                )

                // Geometria lustrzana
                drawCircle(
                    color = AbsoluteGold.copy(alpha = 0.25f),
                    radius = height * 0.35f,
                    center = Offset(width * 0.5f, height * 0.5f),
                    style = Stroke(width = 2f)
                )

                drawLine(
                    color = AbsoluteGold.copy(alpha = 0.4f),
                    start = Offset(0f, height * 0.5f),
                    end = Offset(width, height * 0.5f),
                    strokeWidth = 2f
                )
            }

            PhenomenonType.FULLNESS -> {
                // PEŁNIA: Eteryczna złota poświata księżycowa i promienie nadświadomości
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFF26200A), Color(0xFF100E04), AbyssalBlack),
                        center = Offset(width * 0.5f, height * 0.3f),
                        radius = width * 0.7f
                    )
                )

                drawCircle(
                    color = AbsoluteGold.copy(alpha = 0.35f),
                    radius = height * 0.3f,
                    center = Offset(width * 0.5f, height * 0.35f)
                )
            }

            PhenomenonType.DEPTH -> {
                // GŁĘBIA: Ciężkie obsydianowe filary i głęboki brązowo-szary fundament
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF1C1A17), Color(0xFF0C0B0A), AbyssalBlack)
                    )
                )

                for (i in 0..4) {
                    val x = width * (0.1f + i * 0.22f)
                    drawRect(
                        color = Color(0xFF2A2621),
                        topLeft = Offset(x, height * 0.3f),
                        size = androidx.compose.ui.geometry.Size(width * 0.12f, height * 0.7f)
                    )
                }
            }

            PhenomenonType.FRACTURE -> {
                // PĘKNIĘCIE: Szczelina czasoprzestrzenna, czarny horyzont zdarzeń i fioletowo-cyjanowy rozpad
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFF1A0A26), Color(0xFF0A0410), AbyssalBlack),
                        center = Offset(width * 0.5f, height * 0.5f),
                        radius = width * 0.9f
                    )
                )

                // Rozłam Szyfru
                val path = Path().apply {
                    moveTo(width * 0.5f, 0f)
                    lineTo(width * 0.48f, height * 0.4f)
                    lineTo(width * 0.53f, height * 0.7f)
                    lineTo(width * 0.5f, height)
                }
                drawPath(
                    path = path,
                    color = Color(0xFF9C27B0),
                    style = Stroke(width = 6f)
                )
                drawPath(
                    path = path,
                    color = CipherCyan,
                    style = Stroke(width = 2f)
                )
            }

            PhenomenonType.ANOMALY -> {
                // ANOMALIA: Chaos, aberracja chromatyczna i niesymetryczna geometria
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(Color(0xFF2A002A), Color(0xFF002A2A), AbyssalBlack)
                    )
                )

                for (i in 0..8) {
                    val path = Path().apply {
                        moveTo(width * (i * 0.12f), height)
                        lineTo(width * (i * 0.12f + 0.1f), 0f)
                    }
                    drawPath(
                        path = path,
                        color = if (i % 2 == 0) CipherCyan.copy(alpha = 0.2f) else BloodRed.copy(alpha = 0.2f),
                        style = Stroke(width = 3f)
                    )
                }
            }
        }
    }
}
