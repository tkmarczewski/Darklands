package com.grimreich.ui.combat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import com.grimreich.domain.model.TraumaMark

/**
 * Ekran Walki Wymazania (Erasure Combat Screen).
 * Prezentuje starcie ontologiczne z Odrzutami (Hollows) o Masę Ontologiczną i przetrwanie w Logu.
 */
@Composable
fun ErasureCombatScreen(
    state: GameState,
    onDispatch: (GameAction) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF14080E))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "STARCIE ONTOLOGICZNE",
            color = Color(0xFFFF3333),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace
        )
        Text(
            text = "Przeciwnik: ODRZUT GARBAGE COLLECTORA (Błąd Zapisu)",
            color = Color(0xFFAAAABB),
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- PRZECIWNIK ---
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF2E1018)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("CIEŃ ODARTY Z TOŻSAMOŚCI", color = Color.White, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Pociąga Masę Ontologiczną z gracza", color = Color.LightGray, fontSize = 12.sp)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- STATYSTYKI KOTWICY ---
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1C24)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("Twoja Masa Ontologiczna", color = Color.Gray, fontSize = 12.sp)
                    Text("${state.anchor.ontologicalMass}", color = Color(0xFF4CAF50), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
                Column {
                    Text("Spoistość Kotwicy", color = Color.Gray, fontSize = 12.sp)
                    Text("${state.anchor.stability.toInt()}%", color = Color(0xFF03A9F4), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- ZDOLNOŚCI ONTOLOGICZNE ---
        Text("ZDOLNOŚCI ONTOLOGICZNE:", color = Color.Gray, fontSize = 12.sp)
        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { onDispatch(GameAction.AbsorbEcho("HOLLOW_DRAIN", massGain = 4)) },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Wyciągnij Masę Ontologiczną (+4)")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val mark = TraumaMark("T_ERASURE_NEAR", "Uraz Wymazania", "Spoistość osłabiona przy starciu")
                onDispatch(GameAction.SufferTrauma(mark))
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Zablokuj Wymazanie (Przyjmij Traumę)")
        }
    }
}
