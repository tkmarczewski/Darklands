package com.grimreich.ui.exploration

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.grimreich.domain.model.GameAction
import com.grimreich.domain.model.GameState
import com.grimreich.domain.model.Phenomenon
import com.grimreich.domain.model.PhenomenonType

/**
 * Ekran Podróży po Pustych Drogach (Hollow Roads Screen).
 * Prezentuje eksplorację 7 Fenomenów Pęknięcia oraz wskaźniki ontologiczne Kotwicy.
 */
@Composable
fun HollowRoadsScreen(
    state: GameState,
    onDispatch: (GameAction) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F0E13))
            .padding(16.dp)
    ) {
        // --- NAGŁÓWEK KOTWICY ---
        Text(
            text = "KOTWICA: ${state.anchor.name.uppercase()}",
            color = Color(0xFFD4AF37),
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
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1C24)),
                modifier = Modifier.weight(1f).padding(end = 4.dp)
            ) {
                Column(modifier = Modifier.padding(8.dp)) {
                    Text("Masa Ontologiczna", color = Color.Gray, fontSize = 12.sp)
                    Text("${state.anchor.ontologicalMass}", color = Color(0xFF4CAF50), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1C24)),
                modifier = Modifier.weight(1f).padding(start = 4.dp)
            ) {
                Column(modifier = Modifier.padding(8.dp)) {
                    Text("Spoistość Kotwicy", color = Color.Gray, fontSize = 12.sp)
                    Text("${state.anchor.stability.toInt()}%", color = Color(0xFF03A9F4), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- REGION / FENOMEN ---
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF262330)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "AKTYWNY FENOMEN: ${state.world.activePhenomenon.name.uppercase()}",
                    color = Color(0xFFFF5252),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = state.world.activePhenomenon.description,
                    color = Color(0xFFCCCCCC),
                    fontSize = 13.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Globalna Stabilność: ${state.world.globalStability.toInt()}%",
                    color = if (state.isCollapsing) Color.Red else Color.Green,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- AKCJE ONTOLOGICZNE ---
        Text("AKCJE PODRÓŻY POMIĘDZY WERSJAMI:", color = Color.Gray, fontSize = 12.sp)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = { onDispatch(GameAction.AdvanceOntologicalTick) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3F51B5)),
                modifier = Modifier.weight(1f).padding(end = 4.dp)
            ) {
                Text("Krok (Tick)")
            }

            Button(
                onClick = { onDispatch(GameAction.AbsorbEcho("ECHO_ROZPADU", 3)) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF009688)),
                modifier = Modifier.weight(1f).padding(start = 4.dp)
            ) {
                Text("Wchłoń Echo (+3)")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val nextPhenomenon = Phenomenon(
                    id = "P_BLOOD",
                    name = "Krew Cierpienia",
                    type = PhenomenonType.BLOOD,
                    decayRate = 1.0f,
                    description = "Wojna i cierpienie materii jako jedyny sposób na poczucie ciężaru bytu."
                )
                onDispatch(GameAction.SwitchPhenomenon(nextPhenomenon))
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8B0000)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Przejdź do Równin Koronnych (Krew)")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- LOG ETERNAL ---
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
                    color = Color(0xFF00FFCC),
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace
                )
            }
        }
    }
}
