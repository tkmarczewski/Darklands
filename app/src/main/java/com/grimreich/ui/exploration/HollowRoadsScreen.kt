package com.grimreich.ui.exploration

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.grimreich.domain.model.GameAction
import com.grimreich.domain.model.GameState
import com.grimreich.ui.components.GrimCard
import com.grimreich.ui.components.GrimProgressBar
import com.grimreich.ui.effects.calculateGlitchIntensity
import com.grimreich.ui.effects.glitchEffect
import com.grimreich.ui.theme.AbsoluteGold
import com.grimreich.ui.theme.BoneWhite
import com.grimreich.ui.theme.CipherCyan

/**
 * Ekran Podróży po Pustych Drogach (Hollow Roads Screen).
 * Prezentuje eksplorację 7 Fenomenów Pęknięcia oraz wskaźniki ontologiczne Kotwicy.
 */
@Composable
fun HollowRoadsScreen(
    state: GameState,
    onDispatch: (GameAction) -> Unit
) {
    val glitchIntensity = calculateGlitchIntensity(state.anchor.stability, state.anchor.metaAwareness)
    val isGlitchActive = glitchIntensity > 0.5f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F0E13))
            .glitchEffect(active = isGlitchActive, intensity = glitchIntensity)
            .padding(16.dp)
    ) {
        // --- NAGŁÓWEK KOTWICY ---
        Text(
            text = "KOTWICA: ${state.anchor.name.uppercase()}",
            color = AbsoluteGold,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace
        )
        Text(
            text = "Warstwa Symulacji: L${state.currentLayer.layerNumber} (${state.currentLayer.layerName})",
            color = Color(0xFFAAAABB),
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        // --- PASKI STATYSTYK ONTOLOGICZNYCH ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            GrimCard(title = "MASA ONTOLOGICZNA", modifier = Modifier.weight(1f)) {
                Text("${state.anchor.ontologicalMass}", color = CipherCyan, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }

            GrimCard(title = "SPOISTOŚĆ KOTWICY", modifier = Modifier.weight(1f)) {
                GrimProgressBar(
                    label = "Spoistość",
                    value = state.anchor.stability
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // --- NAWIGATOR 7 FENOMENÓW ---
        HollowRoadsNavigator(
            activeType = state.world.activePhenomenon.type,
            discoveredTypes = state.world.discoveredPhenomena,
            onSelectPhenomenon = { p -> onDispatch(GameAction.SwitchPhenomenon(p)) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        // --- AKTYWNY REGION ---
        GrimCard(title = "AKTYWNY FENOMEN: ${state.world.activePhenomenon.name}") {
            Text(state.world.activePhenomenon.description, color = BoneWhite, fontSize = 13.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Globalna Stabilność: ${state.world.globalStability.toInt()}%",
                color = if (state.isCollapsing) Color.Red else Color.Green,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // --- AKCJE PODRÓŻY ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { onDispatch(GameAction.AdvanceOntologicalTick) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3F51B5)),
                modifier = Modifier.weight(1f)
            ) {
                Text("Krok (Tick)")
            }

            Button(
                onClick = { onDispatch(GameAction.AbsorbEcho("ECHO_ROZPADU", 3)) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF009688)),
                modifier = Modifier.weight(1f)
            ) {
                Text("Wchłoń Echo (+3)")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // --- LOG REJESTRU ---
        Text("LOG REJESTRU TRYBUNAŁU:", color = Color.Gray, fontSize = 12.sp)
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color(0xFF050508))
                .padding(8.dp)
        ) {
            items(state.eternalLog.takeLast(10).reversed()) { logLine ->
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
