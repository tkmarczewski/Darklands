package com.grimreich.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.grimreich.ui.theme.AbsoluteGold
import com.grimreich.ui.theme.BloodRed
import com.grimreich.ui.theme.CipherCyan

/**
 * Oblicza kolor paska postępu w zależności od wartości procentowej (0..100).
 */
fun calculateProgressBarColor(percentage: Float): Color {
    return when {
        percentage < 30f -> BloodRed
        percentage < 70f -> AbsoluteGold
        else -> CipherCyan
    }
}

/**
 * Gotycki Pasek Postępu (GrimProgressBar).
 */
@Composable
fun GrimProgressBar(
    label: String,
    value: Float,
    modifier: Modifier = Modifier,
    maxValue: Float = 100f
) {
    val progressRatio = (value / maxValue).coerceIn(0f, 1f)
    val barColor = calculateProgressBarColor(value)

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label, color = Color.Gray, fontSize = 12.sp)
            Text("${value.toInt()}/${maxValue.toInt()}", color = barColor, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .background(Color(0xFF14131A), RoundedCornerShape(4.dp))
                .border(1.dp, Color(0xFF262330), RoundedCornerShape(4.dp))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(progressRatio)
                    .background(barColor, RoundedCornerShape(4.dp))
            )
        }
    }
}

/**
 * Gotycka Karta Interfejsu (GrimCard).
 */
@Composable
fun GrimCard(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1C24)),
        shape = RoundedCornerShape(6.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFF2E2B3A), RoundedCornerShape(6.dp))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            if (title.isNotBlank()) {
                Text(title.uppercase(), color = AbsoluteGold, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(6.dp))
            }
            content()
        }
    }
}
