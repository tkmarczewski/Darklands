package com.grimreich.ui.exploration

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.grimreich.R
import com.grimreich.domain.model.GameAction
import com.grimreich.domain.model.GameState
import com.grimreich.domain.model.Phenomenon
import com.grimreich.domain.model.PhenomenonType
import com.grimreich.ui.components.GrimProgressBar
import com.grimreich.ui.effects.calculateGlitchIntensity
import com.grimreich.ui.effects.glitchEffect
import com.grimreich.ui.theme.AbsoluteGold
import com.grimreich.ui.theme.BoneWhite
import com.grimreich.ui.theme.CipherCyan

/**
 * Zwraca zasób graficzny tła krajobrazu dla danego typu Fenomenu.
 */
fun getPhenomenonDrawableRes(type: PhenomenonType): Int {
    return when (type) {
        PhenomenonType.MST -> R.drawable.bg_region_north_coast
        PhenomenonType.BLOOD -> R.drawable.bg_region_crown_plains
        PhenomenonType.REFLECTION -> R.drawable.bg_region_heartland
        PhenomenonType.FULLNESS -> R.drawable.bg_region_south_ruins
        PhenomenonType.DEPTH -> R.drawable.bg_region_south_mountains
        PhenomenonType.FRACTURE -> R.drawable.bg_region_steppe
        PhenomenonType.ANOMALY -> R.drawable.bg_region_wild_lands
    }
}

/**
 * Graficzny Ekran Podróży po Pustych Drogach (Visual Graphic Interface).
 */
@Composable
fun HollowRoadsScreen(
    state: GameState,
    onDispatch: (GameAction) -> Unit
) {
    val glitchIntensity = calculateGlitchIntensity(state.anchor.stability, state.anchor.metaAwareness)
    val isGlitchActive = glitchIntensity > 0.5f
    val currentBgRes = getPhenomenonDrawableRes(state.world.activePhenomenon.type)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .glitchEffect(active = isGlitchActive, intensity = glitchIntensity)
    ) {
        // --- PEŁNOEKRANIOWE TŁO KRAJOBRAZU ---
        Image(
            painter = painterResource(id = currentBgRes),
            contentDescription = "Krajobraz Fenomenu",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Priorytetowy ciemny gradient nakładkowy dla czytelności
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.75f),
                            Color.Black.copy(alpha = 0.40f),
                            Color.Black.copy(alpha = 0.90f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // --- NAGŁÓWEK POSTACI Z PORTRETEM I GRAFIKAMI ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Portret Kotwicy w ramce
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .border(2.dp, AbsoluteGold, RoundedCornerShape(8.dp))
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.Black)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.port_knight),
                        contentDescription = "Portret Kotwicy",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = state.anchor.name.uppercase(),
                        color = AbsoluteGold,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        text = "L${state.currentLayer.layerNumber} (${state.currentLayer.layerName})",
                        color = CipherCyan,
                        fontSize = 13.sp
                    )
                }

                // Graficzne Ikony Wskaźników
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_artifact_core),
                        contentDescription = "Masa Ontologiczna",
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${state.anchor.ontologicalMass}",
                        color = CipherCyan,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Image(
                        painter = painterResource(id = R.drawable.ic_artifact_eye),
                        contentDescription = "Percepcja Echa",
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${state.anchor.echoPerception}",
                        color = AbsoluteGold,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // --- PASEK SPOISTOŚCI ---
            GrimProgressBar(
                label = "Spoistość Kotwicy",
                value = state.anchor.stability
            )

            Spacer(modifier = Modifier.height(12.dp))

            // --- GRAFICZNY CAROUSEL KRAJOBRAZÓW 7 FENOMENÓW ---
            Text("WYBÓR FENOMENÓW (ŚCIEŻKI PUSTYCH DRÓG):", color = BoneWhite, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(6.dp))

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(CanonicalPhenomenaList) { phenomenon ->
                    val isActive = phenomenon.type == state.world.activePhenomenon.type
                    val isDiscovered = state.world.discoveredPhenomena.contains(phenomenon.type)
                    val bgRes = getPhenomenonDrawableRes(phenomenon.type)

                    Box(
                        modifier = Modifier
                            .width(130.dp)
                            .height(75.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .border(
                                width = if (isActive) 2.dp else 1.dp,
                                color = if (isActive) Color(0xFFFF5252) else if (isDiscovered) AbsoluteGold else Color.DarkGray,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .clickable(enabled = isDiscovered) { onDispatch(GameAction.SwitchPhenomenon(phenomenon)) }
                    ) {
                        Image(
                            painter = painterResource(id = bgRes),
                            contentDescription = phenomenon.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(if (isActive) Color.Red.copy(alpha = 0.3f) else Color.Black.copy(alpha = 0.5f))
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(6.dp),
                            verticalArrangement = Arrangement.Bottom
                        ) {
                            Text(
                                text = phenomenon.name,
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // --- KAFELKI AKCJI Z IKONAMI GRAFICZNYMI ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { onDispatch(GameAction.AdvanceOntologicalTick) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF262338)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f).height(48.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_scroll_lightning),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Krok (Tick)", color = BoneWhite)
                }

                Button(
                    onClick = { onDispatch(GameAction.AbsorbEcho("ECHO_ROZPADU", 3)) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF006655)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f).height(48.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_artifact_core),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Wchłoń Echo (+3)", color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // --- LOG REJESTRU TRYBUNAŁU ---
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(Color.Black.copy(alpha = 0.7f), RoundedCornerShape(6.dp))
                    .border(1.dp, Color(0xFF222233), RoundedCornerShape(6.dp))
                    .padding(8.dp)
            ) {
                items(state.eternalLog.takeLast(8).reversed()) { logLine ->
                    Text(
                        text = "> $logLine",
                        color = CipherCyan,
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }
    }
}
