package com.grimreich.ui.codex

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.grimreich.R
import com.grimreich.domain.model.*
import com.grimreich.ui.components.GrimCard
import com.grimreich.ui.theme.AbsoluteGold
import com.grimreich.ui.theme.BoneWhite
import com.grimreich.ui.theme.CipherCyan

/**
 * Zwraca zasób graficzny artefaktu dla danego Aspektu Ja.
 */
fun getSelfAspectArtifactRes(aspect: SelfAspect): Int {
    return when (aspect) {
        SelfAspect.WRATH -> R.drawable.ic_artifact_blood
        SelfAspect.FEAR -> R.drawable.ic_artifact_bone
        SelfAspect.HOPE -> R.drawable.ic_artifact_crown
        SelfAspect.VOID -> R.drawable.ic_artifact_stone
        SelfAspect.LIGHT -> R.drawable.ic_artifact_eye
        SelfAspect.SHADOW -> R.drawable.ic_artifact_mask
        SelfAspect.PEACE -> R.drawable.ic_artifact_core
    }
}

/**
 * Graficzny Ekran Kodeksu Rejestru Prawdy (Visual Reliquary & Codex Screen).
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
            color = AbsoluteGold,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace
        )
        Text(
            text = "Zapisanych Wyroków: ${state.ledger.totalVerdictsCount} | Zjednoczonych Wersji Ja: ${state.anchor.unitedSelves.size}/7",
            color = Color(0xFFAAAABB),
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(14.dp))

        // --- VISUAL RELIQUARY: SIEDEM WERSJI JA Z IKONAMI ARTEFAKTÓW ---
        GrimCard(title = "RELIKWIARZ SIEDMIU WERSJI JA (UNITY OF SEVEN)") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SelfAspect.entries.forEach { aspect ->
                    val isUnified = state.anchor.unitedSelves.contains(aspect)
                    val artifactRes = getSelfAspectArtifactRes(aspect)

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(if (isUnified) CipherCyan.copy(alpha = 0.2f) else Color.Black)
                                .border(
                                    width = if (isUnified) 2.dp else 1.dp,
                                    color = if (isUnified) CipherCyan else Color.DarkGray,
                                    shape = CircleShape
                                )
                                .padding(6.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = artifactRes),
                                contentDescription = aspect.name,
                                modifier = Modifier.fillMaxSize(),
                                alpha = if (isUnified) 1.0f else 0.3f
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = aspect.name.take(3),
                            color = if (isUnified) CipherCyan else Color.DarkGray,
                            fontSize = 10.sp,
                            fontWeight = if (isUnified) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // --- AKCJA ZJEDNOCZENIA Z GRAFIKĄ ---
        Button(
            onClick = {
                val nextAspect = SelfAspect.entries.firstOrNull { !state.anchor.unitedSelves.contains(it) }
                if (nextAspect != null) {
                    onDispatch(GameAction.UnifySelfAspect(nextAspect))
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF006655)),
            shape = RoundedCornerShape(8.dp),
            enabled = state.anchor.unitedSelves.size < 7,
            modifier = Modifier.fillMaxWidth().height(48.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_artifact_heart),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(if (state.anchor.unitedSelves.size < 7) "Połącz Kolejny Aspekt Ja" else "Siedem Ja Zjednoczone (Warstwa 5: Oddech)", color = Color.White)
        }

        Spacer(modifier = Modifier.height(14.dp))

        // --- LISTA WYROKÓW TRYBUNAŁU ---
        Text("ZAPISANE WYROKI TRYBUNAŁU W SZYFRZE:", color = BoneWhite, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(top = 4.dp)
        ) {
            items(state.ledger.entries) { entry ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF161622)),
                    shape = RoundedCornerShape(6.dp),
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).border(1.dp, Color(0xFF222233), RoundedCornerShape(6.dp))
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(entry.title, color = AbsoluteGold, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(entry.content, color = BoneWhite, fontSize = 12.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Wyrok Trybunału: ${entry.verdict.name} (L${entry.layer})", color = CipherCyan, fontSize = 11.sp, fontFamily = FontFamily.Monospace)
                    }
                }
            }
        }
    }
}
