package com.grimreich.ui.exploration

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.grimreich.domain.model.Phenomenon
import com.grimreich.domain.model.PhenomenonType
import com.grimreich.ui.graphics.PhenomenonCanvasArt

/**
 * Główna lista 7 Fenomenów Pęknięcia w Kanonie GrimReich.
 */
val CanonicalPhenomenaList = listOf(
    Phenomenon("P_MIST", "Mgła Zapomnienia", PhenomenonType.MST, 0.5f, "Zapomnienie jako ochrona przed bólem istnienia."),
    Phenomenon("P_BLOOD", "Krew Cierpienia", PhenomenonType.BLOOD, 1.0f, "Istnienie potwierdzane przez ból materii i krew."),
    Phenomenon("P_REFLECTION", "Odbicie Prawdy", PhenomenonType.REFLECTION, 0.8f, "Myśli i wyroki materializują się natychmiast."),
    Phenomenon("P_FULLNESS", "Pełnia Nadświadomości", PhenomenonType.FULLNESS, 1.2f, "Światło księżyca, które nie pozwala na sen."),
    Phenomenon("P_DEPTH", "Głębia Ciężaru", PhenomenonType.DEPTH, 0.6f, "Próba wykucia świata tak twardego, by Absolut go nie wymazał."),
    Phenomenon("P_FRACTURE", "Pęknięcie Nicości", PhenomenonType.FRACTURE, 1.5f, "Cień Noctyrosa pożerający kolory i dźwięki."),
    Phenomenon("P_ANOMALY", "Anomalia Chaosu", PhenomenonType.ANOMALY, 2.0f, "Czas płynie w poprzek, a idee są materią.")
)

/**
 * Oblicza niestabilność strefy na podstawie typu fenomenu i poziomu dekadencji.
 */
fun calculatePhenomenonInstability(phenomenon: Phenomenon, globalStability: Float): Float {
    val baseMultiplier = when (phenomenon.type) {
        PhenomenonType.MST -> 1.0f
        PhenomenonType.BLOOD -> 1.2f
        PhenomenonType.REFLECTION -> 1.4f
        PhenomenonType.FULLNESS -> 1.6f
        PhenomenonType.DEPTH -> 1.1f
        PhenomenonType.FRACTURE -> 2.0f
        PhenomenonType.ANOMALY -> 2.5f
    }
    return (globalStability * baseMultiplier).coerceIn(0f, 100f)
}

/**
 * Interaktywny Nawigator Pustych Dróg z Wektorowym Artu Canvas (HollowRoadsNavigator).
 * 100% Czyste kafelki bez starych napisów czy spuścizny dawnego interfejsu.
 */
@Composable
fun HollowRoadsNavigator(
    activeType: PhenomenonType,
    discoveredTypes: Set<PhenomenonType>,
    onSelectPhenomenon: (Phenomenon) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text("7 FENOMENÓW PĘKNIĘCIA (NAWIGATOR STREF):", color = Color.Gray, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(4.dp))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(CanonicalPhenomenaList) { phenomenon ->
                val isActive = phenomenon.type == activeType
                val isDiscovered = discoveredTypes.contains(phenomenon.type)

                val borderColor = when {
                    isActive -> Color(0xFFFF5252)
                    isDiscovered -> Color(0xFF00FFCC)
                    else -> Color.DarkGray
                }

                Box(
                    modifier = Modifier
                        .width(125.dp)
                        .height(68.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .border(
                            width = if (isActive) 2.dp else 1.dp,
                            color = borderColor,
                            shape = RoundedCornerShape(6.dp)
                        )
                        .clickable(enabled = isDiscovered) { onSelectPhenomenon(phenomenon) }
                ) {
                    // Wektorowy Canvas Art Strefy (100% czysty, zero tekstu)
                    PhenomenonCanvasArt(
                        type = phenomenon.type,
                        modifier = Modifier.fillMaxSize()
                    )

                    // Nakładka przyciemniająca
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(if (isActive) Color.Red.copy(alpha = 0.25f) else Color.Black.copy(alpha = 0.55f))
                    )

                    // Czysty tekst dynamiczny wygenerowany przez Compose
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(6.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = phenomenon.name,
                            color = if (isDiscovered) Color.White else Color.Gray,
                            fontSize = 11.sp,
                            fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal
                        )
                        Text(
                            text = if (isDiscovered) "ODBLOKOWANA" else "ZABLOKOWANA",
                            color = if (isActive) Color(0xFFFF5252) else Color.DarkGray,
                            fontSize = 9.sp
                        )
                    }
                }
            }
        }
    }
}
