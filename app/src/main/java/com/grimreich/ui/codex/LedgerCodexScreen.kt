package com.grimreich.ui.codex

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
import com.grimreich.domain.model.*

/**
 * Ekran Kodeksu Rejestru Prawdy (Ledger Codex Screen).
 * Wyświetla Wyroki Trybunału, Odblokowane Prawdy oraz postęp Zjednoczenia 7 Wersji Ja (Unity of Seven).
 */
@Composable
fun LedgerCodexScreen(
    state: GameState,
    onDispatch: (GameAction) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0C0C12))
            .padding(16.dp)
    ) {
        Text(
            text = "REJESTR PRAWDY (THE ETERNAL LEDGER)",
            color = Color(0xFFD4AF37),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace
        )
        Text(
            text = "Zapisanych Wyroków: ${state.ledger.totalVerdictsCount} | Zjednoczonych Wersji Ja: ${state.anchor.unitedSelves.size}/7",
            color = Color(0xFFAAAABB),
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // --- POSTĘP ZJEDNOCZENIA 7 JA ---
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1B1B26)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("SIEDEM WERSJI JA (UNITY OF SEVEN):", color = Color(0xFFE0E0E0), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    SelfAspect.entries.forEach { aspect ->
                        val isUnified = state.anchor.unitedSelves.contains(aspect)
                        Text(
                            text = aspect.name.take(3),
                            color = if (isUnified) Color(0xFF00FFCC) else Color.DarkGray,
                            fontWeight = if (isUnified) FontWeight.Bold else FontWeight.Normal,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // --- AKCJA ZJEDNOCZENIA ---
        Button(
            onClick = {
                val nextAspect = SelfAspect.entries.firstOrNull { !state.anchor.unitedSelves.contains(it) }
                if (nextAspect != null) {
                    onDispatch(GameAction.UnifySelfAspect(nextAspect))
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF009688)),
            enabled = state.anchor.unitedSelves.size < 7,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (state.anchor.unitedSelves.size < 7) "Połącz Kolejny Aspekt Ja" else "Siedem Ja Zjednoczone (Warstwa 5)")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- LISTA WYROKÓW ---
        Text("ZAPISANE WYROKI TRYBUNAŁU:", color = Color.Gray, fontSize = 12.sp)
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(top = 4.dp)
        ) {
            items(state.ledger.entries) { entry ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF161622)),
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(entry.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text("Wyrok: ${entry.verdict.name} (L${entry.layer})", color = Color(0xFF00FFCC), fontSize = 11.sp)
                    }
                }
            }
        }
    }
}
