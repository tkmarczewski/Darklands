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
import com.grimreich.ui.components.GrimBottomNavBar
import com.grimreich.ui.components.GrimButtonStyle
import com.grimreich.ui.components.GrimGaugeBar
import com.grimreich.ui.components.GrimPortraitFrame
import com.grimreich.ui.components.GrimResourceBadge
import com.grimreich.ui.components.GrimTactileButton
import com.grimreich.ui.components.NineSlicePanel
import com.grimreich.ui.components.TribunalStampBadge
import com.grimreich.ui.theme.GrimColors
import com.grimreich.ui.theme.GrimFonts

/**
 * Główny kontener gry w orientacji poziomej z pełną obsługą safe-area oraz dedykowanymi tłam malarskimi z makiet.
 */
@Composable
fun GrimReichRoot(viewModel: GrimReichViewModel = viewModel()) {
    val state by viewModel.state.collectAsState()

    val bgDrawableRes = when (state.activeTab) {
        GrimTab.PUSTE_DROGI -> R.drawable.bg_hollow_roads_city
        GrimTab.STARCIE_WYMAZANIA -> R.drawable.bg_tribunal_court
        GrimTab.REJESTR_PRAWDY -> R.drawable.bg_archivist_office
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // --- PEŁNOEKRANIOWE TŁO KRAJOBRAZOWE Z MAKIET ---
        Image(
            painter = painterResource(id = bgDrawableRes),
            contentDescription = "Tło Sceny",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Gradient przyciemniający dla czytelności ram i paneli 9-slice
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
                        onSelectZone = viewModel::selectZone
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
                        fontSize = 20.sp,
                        letterSpacing = 1.8.sp,
                        color = GrimColors.BrassBright
                    )
                    Text(
                        text = state.layerSubtitle,
                        fontFamily = GrimFonts.Body,
                        fontSize = 12.sp,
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

        // 2. Spoistość Kotwicy
        GrimGaugeBar(
            label = "Spoistość Kotwicy",
            valueText = "${state.anchorCohesion}/${state.anchorMax}",
            progress = state.anchorCohesion.toFloat() / state.anchorMax.coerceAtLeast(1),
            fillRes = R.drawable.bar_fill_anchor_amber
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

        // 4. Dolna karta aktywnego Fenomenu + Niestabilność Szyfru
        NineSlicePanel(
            panelRes = R.drawable.panel_archival_brass_9slice,
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(modifier = Modifier.weight(1.7f)) {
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

                Box(modifier = Modifier.weight(1f)) {
                    GrimGaugeBar(
                        label = "Niestabilność Szyfru",
                        valueText = "${state.globalInstabilityPct}%",
                        progress = state.globalInstabilityPct / 100f,
                        fillRes = R.drawable.bar_fill_instability_crimson,
                        barHeight = 16.dp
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
    val cardBg = if (selected) R.drawable.card_zone_active_240x320 else R.drawable.card_zone_locked_240x320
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
                .alpha(if (zone.unlocked) 1f else 0.72f)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 4.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = zone.shortTitle,
                fontFamily = GrimFonts.Display,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                color = if (selected) GrimColors.BrassBright else GrimColors.TextInkDark,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
            )

            Box(contentAlignment = Alignment.Center, modifier = Modifier.weight(1f)) {
                Image(
                    painter = painterResource(zone.iconRes),
                    contentDescription = null,
                    modifier = Modifier
                        .size(40.dp)
                        .alpha(if (zone.unlocked) 1f else 0.28f)
                )
                if (!zone.unlocked) {
                    Image(
                        painter = painterResource(R.drawable.wax_seal_locked),
                        contentDescription = "Zapieczętowane",
                        modifier = Modifier.size(34.dp)
                    )
                }
            }

            Text(
                text = if (zone.unlocked) zone.prophet else "ZAPIEĆ.",
                fontFamily = GrimFonts.Mono,
                fontSize = 9.sp,
                color = if (selected) GrimColors.TextSecondary else GrimColors.TextInkDark.copy(alpha = 0.7f),
                maxLines = 1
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
        // Nagłówek
        Text(
            text = "STARCIE WYMAZANIA",
            fontFamily = GrimFonts.Display,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            letterSpacing = 2.4.sp,
            color = GrimColors.BrassBright
        )

        // Karta Przeciwnika (2 kolumny: portret + dane i stempel kary)
        NineSlicePanel(
            panelRes = R.drawable.panel_tribunal_crimson_9slice,
            contentPadding = PaddingValues(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                GrimPortraitFrame(
                    portraitRes = R.drawable.portrait_shadow_enemy,
                    contentDescription = state.enemy.name,
                    size = 96.dp
                )

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = state.enemy.name,
                        fontFamily = GrimFonts.Display,
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp,
                        letterSpacing = 1.sp,
                        color = GrimColors.TextPrimary
                    )
                    Text(
                        text = state.enemy.subtitle,
                        fontFamily = GrimFonts.Body,
                        fontStyle = FontStyle.Italic,
                        fontSize = 12.sp,
                        color = GrimColors.TextSecondary
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        TribunalStampBadge(text = "Kradnie ${state.enemy.drainPerTurn} Masy / Turę")
                        Text(
                            text = "Opór Korekty: ${state.enemy.integrityCurrent}/${state.enemy.integrityMax}",
                            fontFamily = GrimFonts.Mono,
                            fontSize = 11.sp,
                            color = GrimColors.TextSecondary
                        )
                    }
                    Text(
                        text = state.lastCombatNote,
                        fontFamily = GrimFonts.Body,
                        fontSize = 12.sp,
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
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Image(
                            painter = painterResource(R.drawable.hud_masa_gear),
                            contentDescription = null,
                            modifier = Modifier.size(28.dp)
                        )
                        Text(
                            text = "Masa Ontologiczna",
                            fontFamily = GrimFonts.Display,
                            fontSize = 13.sp,
                            color = GrimColors.TextSecondary
                        )
                    }
                    Text(
                        text = state.ontologicalMass.toString(),
                        fontFamily = GrimFonts.Mono,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = GrimColors.BrassBright
                    )
                }
            }

            NineSlicePanel(
                panelRes = R.drawable.panel_archival_brass_9slice,
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                modifier = Modifier.weight(1f)
            ) {
                GrimGaugeBar(
                    label = "Spoistość Kotwicy",
                    valueText = "${state.anchorCohesion}/${state.anchorMax}",
                    progress = state.anchorCohesion.toFloat() / state.anchorMax.coerceAtLeast(1),
                    fillRes = R.drawable.bar_fill_anchor_amber,
                    barHeight = 18.dp
                )
            }
        }

        // Dolny wiersz: 2 ciężkie przyciski akcji bojowych
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            GrimTactileButton(
                text = "Wyciągnij Masę (+4)",
                onClick = onExtractMass,
                style = GrimButtonStyle.BRASS,
                iconRes = R.drawable.hud_masa_gear,
                modifier = Modifier.weight(1f)
            )
            GrimTactileButton(
                text = "Zablokuj Wymazanie (-3)",
                onClick = onBlockErasure,
                style = GrimButtonStyle.CRIMSON,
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
