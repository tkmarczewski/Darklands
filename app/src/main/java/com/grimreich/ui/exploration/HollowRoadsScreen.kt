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
import com.grimreich.ui.components.GrimCard
import com.grimreich.ui.components.GrimProgressBar
import com.grimreich.ui.effects.calculateGlitchIntensity
import com.grimreich.ui.effects.glitchEffect
import com.grimreich.ui.graphics.PhenomenonCanvasArt
import com.grimreich.ui.theme.AbsoluteGold
import com.grimreich.ui.theme.BoneWhite
import com.grimreich.ui.theme.CipherCyan

/**
 * Nowoczesny, Graficzny Ekran Podróży po Pustych Drogach z Proceduralnym Renderowaniem Canvas Art.
 * Wolny od dawnych starych napisów i spuścizny dawnego interfejsu.
 */
@Composable
fun HollowRoadsScreen(
    state: GameState,
    onDispatch: (GameAction) -> Unit
) {
    val glitchIntensity = calculateGlitchIntensity(state.anchor.stability, state.anchor.metaAwareness)
    val isGlitchActive = glitchIntensity > 0.5f

    Box(
        modifier = Modifier
            .fillMaxSize()
            .glitchEffect(active = isGlitchActive, intensity = glitchIntensity)
    ) {
        // --- 100% CZYSTY PROCEDURALNY CANVAS ART TŁA ---
        PhenomenonCanvasArt(
            type = state.world.activePhenomenon.type,
            modifier = Modifier.fillMaxSize()
        )

        // Przezroczysty gradient nakładkowy
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.70f),
                            Color.Black.copy(alpha = 0.35f),
                            Color.Black.copy(alpha = 0.85f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // --- NAGŁÓWEK KOTWICY Z PORTRETEM ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Portret Kotwicy w ramce
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .border(1.5.dp, AbsoluteGold, RoundedCornerShape(8.dp))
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

                // Wskaźniki Wektorowe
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

            // --- NAWIGATOR 7 FENOMENÓW ---
            HollowRoadsNavigator(
                activeType = state.world.activePhenomenon.type,
                discoveredTypes = state.world.discoveredPhenomena,
                onSelectPhenomenon = { p -> onDispatch(GameAction.SwitchPhenomenon(p)) }
            )

            Spacer(modifier = Modifier.height(10.dp))

            // --- AKTYWNA STREFA FENOMENU ---
            GrimCard(title = "AKTYWNY FENOMEN: ${state.world.activePhenomenon.name}") {
                Text(state.world.activePhenomenon.description, color = BoneWhite, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Globalna Stabilność: ${state.world.globalStability.toInt()}%",
                    color = if (state.isCollapsing) Color.Red else Color.Green,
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
                    .background(Color.Black.copy(alpha = 0.7f), RoundedCornerShape(6.dp))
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
