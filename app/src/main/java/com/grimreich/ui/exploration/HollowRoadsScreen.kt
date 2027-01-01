package com.grimreich.ui.exploration

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import com.grimreich.domain.model.PhenomenonType
import com.grimreich.ui.components.GrimCard
import com.grimreich.ui.components.GrimProgressBar
import com.grimreich.ui.effects.calculateGlitchIntensity
import com.grimreich.ui.effects.glitchEffect
import com.grimreich.ui.theme.AbsoluteGold
import com.grimreich.ui.theme.BoneWhite
import com.grimreich.ui.theme.CipherCyan

/**
 * Zwraca czysty zasób graficzny ilustracji krajobrazowej (bez jakichkolwiek wtopionych napisów).
 */
fun getCleanRegionBgDrawable(type: PhenomenonType): Int {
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
 * Atmosferyczny, Klimatyczny Ekran Podróży GrimReich (Mroczne Dark Fantasy Art bez napisów na grafice).
 */
@Composable
fun HollowRoadsScreen(
    state: GameState,
    onDispatch: (GameAction) -> Unit
) {
    val glitchIntensity = calculateGlitchIntensity(state.anchor.stability, state.anchor.metaAwareness)
    val isGlitchActive = glitchIntensity > 0.5f
    val bgIllustrationRes = getCleanRegionBgDrawable(state.world.activePhenomenon.type)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .glitchEffect(active = isGlitchActive, intensity = glitchIntensity)
    ) {
        // --- CZYSTA ILUSTRACJA KRAJOBRAZU DARK FANTASY ---
        Image(
            painter = painterResource(id = bgIllustrationRes),
            contentDescription = "Ilustracja Krajobrazu Fenomenu",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Głęboka winieta i mroczny gradient klimatyczny
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.85f),
                            Color.Black.copy(alpha = 0.45f),
                            Color.Black.copy(alpha = 0.95f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // --- NAGŁÓWEK KOTWICY Z PORTRETEM W RYCERZEM ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .border(1.5.dp, AbsoluteGold, RoundedCornerShape(8.dp))
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.Black)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.port_knight),
                        contentDescription = "Portret Rycerza Kotwicy",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = state.anchor.name.uppercase(),
                        color = AbsoluteGold,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        text = "Warstwa Symulacji: L${state.currentLayer.layerNumber} (${state.currentLayer.layerName})",
                        color = CipherCyan,
                        fontSize = 12.sp
                    )
                }

                // Wskaźniki Artefaktów
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_artifact_core),
                        contentDescription = "Masa Ontologiczna",
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${state.anchor.ontologicalMass}",
                        color = CipherCyan,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Image(
                        painter = painterResource(id = R.drawable.ic_artifact_eye),
                        contentDescription = "Percepcja Echa",
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${state.anchor.echoPerception}",
                        color = AbsoluteGold,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // --- PASEK SPOISTOŚCI KOTWICY ---
            GrimProgressBar(
                label = "Spoistość Kotwicy",
                value = state.anchor.stability
            )

            Spacer(modifier = Modifier.height(10.dp))

            // --- NAWIGATOR 7 FENOMENÓW PUSTYCH DRÓG ---
            HollowRoadsNavigator(
                activeType = state.world.activePhenomenon.type,
                discoveredTypes = state.world.discoveredPhenomena,
                onSelectPhenomenon = { p -> onDispatch(GameAction.SwitchPhenomenon(p)) }
            )

            Spacer(modifier = Modifier.height(10.dp))

            // --- OPIS AKTYWNEGO FENOMENU ---
            GrimCard(title = "AKTYWNY FENOMEN: ${state.world.activePhenomenon.name}") {
                Text(state.world.activePhenomenon.description, color = BoneWhite, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Globalna Niestabilność Szyfru: ${state.world.globalStability.toInt()}%",
                    color = if (state.isCollapsing) Color.Red else Color(0xFF00FFCC),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // --- AKCJE PODRÓŻY Z IKONAMI ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { onDispatch(GameAction.AdvanceOntologicalTick) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF262338)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f).height(44.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_scroll_lightning),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Krok (Tick)", color = BoneWhite, fontSize = 13.sp)
                }

                Button(
                    onClick = { onDispatch(GameAction.AbsorbEcho("ECHO_ROZPADU", 3)) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF006655)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f).height(44.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_artifact_core),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Wchłoń Echo (+3)", color = Color.White, fontSize = 13.sp)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // --- LOG REJESTRU TRYBUNAŁU ---
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(Color.Black.copy(alpha = 0.75f), RoundedCornerShape(6.dp))
                    .border(1.dp, Color(0xFF222233), RoundedCornerShape(6.dp))
                    .padding(8.dp)
            ) {
                items(state.eternalLog.takeLast(6).reversed()) { logLine ->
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
