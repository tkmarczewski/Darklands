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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.grimreich.R
import com.grimreich.domain.model.GameAction
import com.grimreich.domain.model.GameState
import com.grimreich.domain.model.TraumaMark
import com.grimreich.ui.components.GrimProgressBar
import com.grimreich.ui.theme.AbsoluteGold
import com.grimreich.ui.theme.BloodRed
import com.grimreich.ui.theme.BoneWhite
import com.grimreich.ui.theme.CipherCyan

/**
 * Graficzny Ekran Walki Wymazania (Visual Combat Screen with Enemy Portraits & Battle Backgrounds).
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
        // --- GRAFICZNE TŁO BITEWNE ---
        Image(
            painter = painterResource(id = R.drawable.bg_corrupted_graveyard),
            contentDescription = "Tło Areny Starcia",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Gradient przyciemniający
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.8f),
                            Color.Black.copy(alpha = 0.5f),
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
                text = "STARCIE ONTOLOGICZNE Wymazania",
                color = BloodRed,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
            )

            Spacer(modifier = Modifier.height(12.dp))

            // --- WIZUALNA SCENA PRZECIWNIKA Z PORTRETEM ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF2E1018).copy(alpha = 0.85f), RoundedCornerShape(10.dp))
                    .border(1.5.dp, BloodRed, RoundedCornerShape(10.dp))
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Graficzny Portret Przeciwnika (Cień / Widmo)
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .border(2.dp, BloodRed, RoundedCornerShape(8.dp))
                        .background(Color.Black)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.port_wraith),
                        contentDescription = "Portret Odrzutu",
                        contentScale = ContentScale.Crop,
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

            Spacer(modifier = Modifier.height(16.dp))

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
                        .padding(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_artifact_core),
                            contentDescription = "Masa Ontologiczna",
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text("Masa Ontologiczna", color = Color.Gray, fontSize = 10.sp)
                            Text("${state.anchor.ontologicalMass}", color = CipherCyan, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // Spoistość Kotwicy
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(Color(0xFF1E1C24).copy(alpha = 0.9f), RoundedCornerShape(8.dp))
                        .border(1.dp, AbsoluteGold, RoundedCornerShape(8.dp))
                        .padding(12.dp)
                ) {
                    GrimProgressBar(
                        label = "Spoistość Kotwicy",
                        value = state.anchor.stability
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- KAFELKI ZDOLNOŚCI ONTOLOGICZNYCH Z IKONAMI ---
            Text("ZDOLNOŚCI ONTOLOGICZNE KOTWICY:", color = BoneWhite, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { onDispatch(GameAction.AbsorbEcho("HOLLOW_DRAIN", massGain = 4)) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF006655)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f).height(50.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_scroll_fire),
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Wyciągnij Masę (+4)", color = Color.White)
                }

                Button(
                    onClick = {
                        val mark = TraumaMark("T_ERASURE_NEAR", "Uraz Wymazania", "Spoistość osłabiona przy starciu")
                        onDispatch(GameAction.SufferTrauma(mark))
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8B0000)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f).height(50.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_status_bleed),
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Zablokuj Wymazanie", color = Color.White)
                }
            }
        }
    }
}
