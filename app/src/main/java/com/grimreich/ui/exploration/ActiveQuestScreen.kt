package com.grimreich.ui.exploration

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.grimreich.R
import com.grimreich.ui.ActiveQuestUiState
import com.grimreich.ui.QuestChoiceUi
import com.grimreich.ui.components.GrimButtonStyle
import com.grimreich.ui.components.GrimTactileButton
import com.grimreich.ui.components.NineSlicePanel
import com.grimreich.ui.theme.GrimColors
import com.grimreich.ui.theme.GrimFonts

/**
 * Modalne Okno Śledztwa (Wyśrodkowane na 80% szerokości ekranu, na przyciemnionym tle).
 */
@Composable
fun ActiveQuestModal(
    questState: ActiveQuestUiState,
    currentEchoPerception: Int,
    onChoiceSelected: (QuestChoiceUi) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.75f)), // Ciemna, gęsta winieta pod modalem
        contentAlignment = Alignment.Center
    ) {
        NineSlicePanel(
            panelRes = R.drawable.panel_ledger_parchment_9slice, // Jasny pergamin dla questów
            contentPadding = PaddingValues(24.dp),
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .fillMaxHeight(0.85f)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Sekcja fabularna (Górna część pergaminu)
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = questState.title.uppercase(),
                        fontFamily = GrimFonts.Display,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        letterSpacing = 1.2.sp,
                        color = GrimColors.TextInkDark // Ciemny, wyblakły atrament
                    )

                    Text(
                        text = questState.description,
                        fontFamily = GrimFonts.Body,
                        fontSize = 13.sp,
                        lineHeight = 20.sp,
                        color = GrimColors.TextInkDark.copy(alpha = 0.9f)
                    )
                }

                // Opcje decyzyjne (Dolna część modala)
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    questState.choices.forEach { choice ->
                        val canAfford = currentEchoPerception >= choice.requiredEchoPerception

                        GrimTactileButton(
                            text = if (canAfford) choice.text else "Szept Szyfru nierozpoznany (Wymagane Echo: ${choice.requiredEchoPerception})",
                            onClick = { onChoiceSelected(choice) },
                            style = if (choice.requiredEchoPerception > 0) GrimButtonStyle.VIOLET else GrimButtonStyle.BRASS,
                            enabled = canAfford,
                            iconRes = if (choice.requiredEchoPerception > 0) R.drawable.hud_echo_ink_drop else null,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}
