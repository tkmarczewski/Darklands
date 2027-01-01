package com.grimreich.ui.combat

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.grimreich.R
import com.grimreich.domain.model.EnemyRank
import com.grimreich.domain.model.GameAction
import com.grimreich.domain.model.GameState
import com.grimreich.domain.model.PhenomenonType
import com.grimreich.domain.model.TraumaMark
import com.grimreich.ui.components.GrimProgressBar
import com.grimreich.ui.graphics.HollowEnemyCanvasArt
import com.grimreich.ui.graphics.PhenomenonCanvasArt
import com.grimreich.ui.theme.AbsoluteGold
import com.grimreich.ui.theme.BloodRed
import com.grimreich.ui.theme.BoneWhite
import com.grimreich.ui.theme.CipherCyan

/**
 * Nowoczesny, Czysty Ekran Walki Wymazania z Proceduralnym Canvas Vector Art dla Przeciwnika i Areny.
 * Całkowicie wolny od dawnych starych napisów i spuścizny dawnego interfejsu.
 */
@Composable
fun ErasureCombatScreen(
    state: GameState,
    onDispatch: (GameAction) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // --- 100% PROCEDURALNY CANVAS ARENY KRWI/ANOMALII ---
        PhenomenonCanvasArt(
            type = PhenomenonType.BLOOD,
            modifier = Modifier.fillMaxSize()
        )

        // Gradient przyciemniający dla czytelności
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.85f),
                            Color.Black.copy(alpha = 0.50f),
                            Color.Black.copy(alpha = 0.95f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "STARCIE ONTOLOGICZNE WYMAZANIA",
                color = BloodRed,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
            )

            Spacer(modifier = Modifier.height(10.dp))

            // --- PROCEDURALNA SCENA PRZECIWNIKA (CANVAS VECTOR ART) ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF2E1018).copy(alpha = 0.85f), RoundedCornerShape(10.dp))
                    .border(1.5.dp, BloodRed, RoundedCornerShape(10.dp))
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Proceduralny Render Cienia Przeciwnika w Canvas
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .border(1.5.dp, BloodRed, RoundedCornerShape(8.dp))
                        .background(Color.Black)
                ) {
                    HollowEnemyCanvasArt(
                        rank = EnemyRank.HOLLOW,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "CIEŃ ODARTY Z TOŻSAMOŚCI",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Ranga: Odrzut Garbage Collectora",
                        color = Color.LightGray,
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_artifact_heart),
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Kradnie 2 Masy Ontologicznej / Turę",
                            color = BloodRed,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // --- WSKAŹNIKI KOTWIC W WALCE ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Masa Ontologiczna Gracza
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(Color(0xFF1E1C24).copy(alpha = 0.9f), RoundedCornerShape(8.dp))
                        .border(1.dp, CipherCyan, RoundedCornerShape(8.dp))
                        .padding(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_artifact_core),
                            contentDescription = "Masa Ontologiczna",
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text("Masa Ontologiczna", color = Color.Gray, fontSize = 10.sp)
                            Text("${state.anchor.ontologicalMass}", color = CipherCyan, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // Spoistość Kotwicy
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(Color(0xFF1E1C24).copy(alpha = 0.9f), RoundedCornerShape(8.dp))
                        .border(1.dp, AbsoluteGold, RoundedCornerShape(8.dp))
                        .padding(10.dp)
                ) {
                    GrimProgressBar(
                        label = "Spoistość Kotwicy",
                        value = state.anchor.stability
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // --- KAFELKI ZDOLNOŚCI ONTOLOGICZNYCH ---
            Text("ZDOLNOŚCI ONTOLOGICZNE KOTWICY:", color = BoneWhite, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { onDispatch(GameAction.AbsorbEcho("HOLLOW_DRAIN", massGain = 4)) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF006655)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f).height(46.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_scroll_fire),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Wyciągnij Masę (+4)", color = Color.White, fontSize = 13.sp)
                }

                Button(
                    onClick = {
                        val mark = TraumaMark("T_ERASURE_NEAR", "Uraz Wymazania", "Spoistość osłabiona przy starciu")
                        onDispatch(GameAction.SufferTrauma(mark))
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8B0000)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f).height(46.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_status_bleed),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Zablokuj Wymazanie", color = Color.White, fontSize = 13.sp)
                }
            }
        }
    }
}
