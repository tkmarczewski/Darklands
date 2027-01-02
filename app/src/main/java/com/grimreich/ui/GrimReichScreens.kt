package com.grimreich.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.grimreich.R
import com.grimreich.ui.components.AnalogGaugeMeter
import com.grimreich.ui.components.GlassPipeGaugeBar
import com.grimreich.ui.components.GrimBottomNavBar
import com.grimreich.ui.components.GrimButtonStyle
import com.grimreich.ui.components.GrimPortraitFrame
import com.grimreich.ui.components.GrimResourceBadge
import com.grimreich.ui.components.GrimTactileButton
import com.grimreich.ui.components.NineSlicePanel
import com.grimreich.ui.components.PenaltyPaperStamp
import com.grimreich.ui.components.TribunalHeaderPlaque
import com.grimreich.ui.exploration.ActiveQuestModal
import com.grimreich.ui.theme.GrimColors
import com.grimreich.ui.theme.GrimFonts

/**
 * Główny kontener gry w orientacji poziomej z pełną obsługą safe-area oraz dedykowanymi tłam malarskimi z makiet.
 */
@Composable
fun GrimReichRoot(viewModel: GrimReichViewModel = viewModel()) {
    val state by viewModel.state.collectAsState()

    val bgDrawableRes = when (state.activeTab) {
        GrimTab.PUSTE_DROGI -> R.drawable.bg_northern_gate
        GrimTab.STARCIE_WYMAZANIA -> R.drawable.bg_tribunal_hall
        GrimTab.REJESTR_PRAWDY -> R.drawable.bg_rejestr_prawdy_book
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Główna podstawa tła
        Image(
            painter = painterResource(id = bgDrawableRes),
            contentDescription = "Tło Lokacji",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.70f),
                            Color.Black.copy(alpha = 0.40f),
                            Color.Black.copy(alpha = 0.85f)
                        )
                    )
                )
        )

        // Główny stos interfejsu
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                when (state.activeTab) {
                    GrimTab.PUSTE_DROGI -> PusteDrogiScreen(
                        state = state,
                        onSelectZone = { idx ->
                            viewModel.selectZone(idx)
                            viewModel.openActiveQuestForZone(state.zones[idx])
                        }
                    )
                    GrimTab.STARCIE_WYMAZANIA -> StarcieWymazaniaScreen(
                        state = state,
                        onExtractMass = viewModel::extractMass,
                        onBlockErasure = viewModel::blockErasure
                    )
                    GrimTab.REJESTR_PRAWDY -> RejestrPrawdyScreen(
                        state = state,
                        onUnifyNext = viewModel::unifyNextAspect
                    )
                }
            }

            GrimBottomNavBar(
                activeTab = state.activeTab,
                onSelectTab = viewModel::selectTab
            )
        }

        // Nakładka Modala - Pętla Questowa (jeśli jakikolwiek quest jest aktywny)
        if (state.activeQuest != null) {
            ActiveQuestModal(
                questState = state.activeQuest!!,
                currentEchoPerception = state.echoPerception,
                onChoiceSelected = viewModel::resolveQuestChoice
            )
        }
    }
}

// ==============================================================================
// EKRAN 1: PUSTE DROGI (HUD + 7 Fenomenów Pęknięcia + Aktywne Dossier)
// ==============================================================================
@Composable
fun PusteDrogiScreen(
    state: GrimGameState,
    onSelectZone: (Int) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // 1. Górny pasek postaci i zasobów
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                GrimPortraitFrame(
                    portraitRes = R.drawable.portrait_wanderer,
                    contentDescription = state.characterName,
                    size = 56.dp
                )
                Column {
                    Text(
                        text = state.characterName,
                        fontFamily = GrimFonts.Display,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        letterSpacing = 1.5.sp,
                        color = GrimColors.BrassBright
                    )
                    Text(
                        text = state.layerSubtitle,
                        fontFamily = GrimFonts.Body,
                        fontSize = 11.sp,
                        color = GrimColors.TextSecondary
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                GrimResourceBadge(
                    iconRes = R.drawable.hud_masa_gear,
                    value = state.ontologicalMass,
                    contentDescription = "Masa Ontologiczna"
                )
                GrimResourceBadge(
                    iconRes = R.drawable.hud_echo_ink_drop,
                    value = state.echoCount,
                    contentDescription = "Echo"
                )
            }
        }

        // 2. Mosiężna Rura Spoistości Kotwicy z zaworem
        GlassPipeGaugeBar(
            label = "Spoistość Kotwicy",
            valueText = "${state.anchorCohesion}/${state.anchorMax}",
            progress = state.anchorCohesion.toFloat() / state.anchorMax.coerceAtLeast(1)
        )

        // 3. Nawigator 7 Fenomenów Pęknięcia
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            state.zones.forEachIndexed { idx, zone ->
                val isSelected = idx == state.activeZoneIndex
                PhenomenonZoneCard(
                    zone = zone,
                    selected = isSelected,
                    onClick = { onSelectZone(idx) },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                )
            }
        }

        // 4. Dolna karta aktywnego Fenomenu + Manometr Niestabilności Szyfru
        NineSlicePanel(
            panelRes = R.drawable.panel_archival_brass_9slice,
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(modifier = Modifier.weight(1.8f)) {
                    Text(
                        text = "AKTYWNY FENOMEN: ${state.activeZone.fullTitle}",
                        fontFamily = GrimFonts.Display,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        letterSpacing = 0.8.sp,
                        color = GrimColors.BrassBright,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = state.activeZone.description,
                        fontFamily = GrimFonts.Body,
                        fontSize = 12.sp,
                        color = GrimColors.TextPrimary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // Manometr Niestabilności Szyfru z obracaną igłą (punkt obrotu: pivotX = 0.499, pivotY = 0.69)
                Row(
                    modifier = Modifier.weight(1.2f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End
                ) {
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "Niestabilność Szyfru: ${state.globalInstabilityPct}%",
                            fontFamily = GrimFonts.Mono,
                            fontSize = 10.sp,
                            color = GrimColors.CrimsonBright
                        )
                    }
                    Spacer(Modifier.width(6.dp))
                    AnalogGaugeMeter(
                        instabilityPct = state.globalInstabilityPct.toFloat(),
                        modifier = Modifier.size(90.dp, 60.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun PhenomenonZoneCard(
    zone: PhenomenonZone,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cardBg = if (selected) R.drawable.card_zone_active_painterly else R.drawable.card_zone_locked_painterly
    Box(
        modifier = modifier
            .clickable(enabled = zone.unlocked, onClick = onClick)
    ) {
        Image(
            painter = painterResource(cardBg),
            contentDescription = zone.fullTitle,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier
                .fillMaxSize()
                .alpha(if (zone.unlocked) 1f else 0.85f)
        )

        // MARGINESY WEWNĘTRZNE (24.dp w pionie): Napis trafia dokładnie w jasne pole pergaminu zamiast na metalową ramkę!
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 4.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = zone.shortTitle,
                fontFamily = GrimFonts.Display,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                letterSpacing = 0.5.sp,
                color = if (selected) GrimColors.BrassBright else GrimColors.CrimsonDark,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
            )

            Box(contentAlignment = Alignment.Center, modifier = Modifier.weight(1f)) {
                Image(
                    painter = painterResource(zone.iconRes),
                    contentDescription = null,
                    modifier = Modifier
                        .size(36.dp)
                        .alpha(if (zone.unlocked) 1f else 0.35f)
                )
                if (!zone.unlocked) {
                    Image(
                        painter = painterResource(R.drawable.wax_seal_locked),
                        contentDescription = "Zapieczętowane",
                        modifier = Modifier.size(32.dp)
                    )
                }
            }

            Text(
                text = if (zone.unlocked) zone.prophet else "ZAPIEĆ.",
                fontFamily = GrimFonts.Mono,
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp,
                color = if (selected) GrimColors.BrassMid else GrimColors.IronDark,
                maxLines = 1,
                textAlign = TextAlign.Center
            )
        }
    }
}

// ==============================================================================
// EKRAN 2: STARCIE WYMAZANIA (Walka przed Trybunałem)
// ==============================================================================
@Composable
fun StarcieWymazaniaScreen(
    state: GrimGameState,
    onExtractMass: () -> Unit,
    onBlockErasure: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Skrzydlata Tablica Nagłówkowa z wyśrodkowanym napisem
        TribunalHeaderPlaque(title = "STARCIE WYMAZANIA")

        // Karta Przeciwnika (kontrolowane rozmiary czcionek bez przepełnienia)
        NineSlicePanel(
            panelRes = R.drawable.panel_tribunal_crimson_9slice,
            contentPadding = PaddingValues(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Panoramiczny Baner Cienia
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(6.dp))
                        .border(1.dp, GrimColors.CrimsonMid, RoundedCornerShape(6.dp))
                ) {
                    Image(
                        painter = painterResource(R.drawable.banner_enemy_shadow),
                        contentDescription = state.enemy.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Column(
                    modifier = Modifier.weight(1.3f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = state.enemy.name,
                        fontFamily = GrimFonts.Display,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        letterSpacing = 0.8.sp,
                        color = GrimColors.TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = state.enemy.subtitle,
                        fontFamily = GrimFonts.Body,
                        fontStyle = FontStyle.Italic,
                        fontSize = 11.sp,
                        color = GrimColors.TextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PenaltyPaperStamp(text = "Kradnie ${state.enemy.drainPerTurn} Masy / Turę")
                        Text(
                            text = "${state.enemy.integrityCurrent}/${state.enemy.integrityMax}",
                            fontFamily = GrimFonts.Mono,
                            fontSize = 10.sp,
                            color = GrimColors.TextSecondary
                        )
                    }
                    Text(
                        text = state.lastCombatNote,
                        fontFamily = GrimFonts.Body,
                        fontSize = 10.sp,
                        color = GrimColors.BrassBright,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // Środkowy wiersz: 2 równe panele statystyk
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            NineSlicePanel(
                panelRes = R.drawable.panel_archival_brass_9slice,
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Image(
                            painter = painterResource(R.drawable.hud_masa_gear),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                        Text(
                            text = "Masa Ontologiczna",
                            fontFamily = GrimFonts.Display,
                            fontSize = 12.sp,
                            color = GrimColors.TextSecondary
                        )
                    }
                    Text(
                        text = state.ontologicalMass.toString(),
                        fontFamily = GrimFonts.Mono,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = GrimColors.BrassBright
                    )
                }
            }

            NineSlicePanel(
                panelRes = R.drawable.panel_archival_brass_9slice,
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                modifier = Modifier.weight(1f)
            ) {
                GlassPipeGaugeBar(
                    label = "Spoistość Kotwicy",
                    valueText = "${state.anchorCohesion}/${state.anchorMax}",
                    progress = state.anchorCohesion.toFloat() / state.anchorMax.coerceAtLeast(1)
                )
            }
        }

        // Dolny wiersz: 2 malarskie przyciski akcji bojowych
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            GrimTactileButton(
                text = "Wyciągnij Masę (+4)",
                onClick = onExtractMass,
                style = GrimButtonStyle.GEARS,
                iconRes = R.drawable.hud_masa_gear,
                modifier = Modifier.weight(1f)
            )
            GrimTactileButton(
                text = "Zablokuj Wymazanie (-3)",
                onClick = onBlockErasure,
                style = GrimButtonStyle.WAX,
                iconRes = R.drawable.hud_kotwica_anchor,
                enabled = state.ontologicalMass >= 3,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

// ==============================================================================
// EKRAN 3: REJESTR PRAWDY (THE ETERNAL LEDGER + RELIKWIARZ SIEDMIU JA)
// ==============================================================================
@Composable
fun RejestrPrawdyScreen(
    state: GrimGameState,
    onUnifyNext: () -> Unit
) {
    NineSlicePanel(
        panelRes = R.drawable.panel_ledger_dark_9slice,
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Nagłówek księgi
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "REJESTR PRAWDY — THE ETERNAL LEDGER",
                        fontFamily = GrimFonts.Display,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        letterSpacing = 1.2.sp,
                        color = GrimColors.BrassBright
                    )
                    Text(
                        text = "Wyroki: ${state.verdicts.size} | Zjednoczone Ja: ${state.unifiedCount}/7",
                        fontFamily = GrimFonts.Mono,
                        fontSize = 11.sp,
                        color = GrimColors.TextSecondary
                    )
                }

                GrimResourceBadge(
                    iconRes = R.drawable.hud_echo_ink_drop,
                    value = state.echoCount,
                    contentDescription = "Dostępne Echo"
                )
            }

            // Relikwiarz Siedmiu Wersji Ja
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(GrimColors.BgSlate.copy(alpha = 0.8f), RoundedCornerShape(4.dp))
                    .border(1.dp, GrimColors.BrassDark, RoundedCornerShape(4.dp))
                    .padding(horizontal = 10.dp, vertical = 8.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "RELIKWIARZ SIEDMIU WERSJI JA",
                        fontFamily = GrimFonts.Display,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 11.sp,
                        letterSpacing = 1.2.sp,
                        color = GrimColors.BrassMid
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        state.aspects.forEach { aspect ->
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(3.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Image(
                                    painter = painterResource(
                                        if (aspect.unified) aspect.unifiedIconRes else aspect.lockedIconRes
                                    ),
                                    contentDescription = aspect.name,
                                    modifier = Modifier.size(44.dp)
                                )
                                Text(
                                    text = aspect.name,
                                    fontFamily = GrimFonts.Display,
                                    fontSize = 10.sp,
                                    color = if (aspect.unified) GrimColors.BrassBright else GrimColors.TextMuted,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }

            // Przycisk Zjednoczenia
            val canUnify = state.echoCount > 0 && state.unifiedCount < state.aspects.size
            GrimTactileButton(
                text = if (state.unifiedCount >= 7) {
                    "Wszystkie Aspekty Zjednoczone"
                } else {
                    "Połącz Kolejny Aspekt Ja (Koszt: 1 Echo)"
                },
                onClick = onUnifyNext,
                style = GrimButtonStyle.VIOLET,
                iconRes = R.drawable.hud_echo_ink_drop,
                enabled = canUnify,
                modifier = Modifier.fillMaxWidth()
            )

            // Zapisane Wyroki Trybunału (przewijalna księga)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "ZAPISANE WYROKI TRYBUNAŁU",
                    fontFamily = GrimFonts.Mono,
                    fontSize = 10.sp,
                    letterSpacing = 1.5.sp,
                    color = GrimColors.TextMuted
                )
                Spacer(Modifier.height(4.dp))
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(state.verdicts, key = { it.id }) { verdict ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "[${verdict.seriesCode}] ${verdict.subject}",
                                fontFamily = GrimFonts.Body,
                                fontSize = 12.sp,
                                color = GrimColors.TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = verdict.status,
                                fontFamily = GrimFonts.Mono,
                                fontSize = 10.sp,
                                color = GrimColors.CrimsonBright
                            )
                        }
                        HorizontalDivider(color = GrimColors.IronDark, thickness = 0.7.dp)
                    }
                }
            }
        }
    }
}
