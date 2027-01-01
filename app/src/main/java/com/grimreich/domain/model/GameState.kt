package com.grimreich.domain.model

import kotlinx.serialization.Serializable

/**
 * Warstwy Symulacji w Kanonie GrimReich.
 */
@Serializable
enum class SimulationLayer(val layerNumber: Int, val layerName: String) {
    L1_MATERIAL(1, "Warstwa Materialna"),
    L2_PHENOMENA(2, "Warstwa Fenomenów"),
    L3_ECHO(3, "Warstwa Echa"),
    L4_TRIBUNAL_LOGS(4, "Warstwa Logów Trybunału"),
    L5_THE_BREATH(5, "Warstwa 5: Oddech")
}

/**
 * Stan Główny Gry (Pure Immutable GameState).
 * Zastępuje dawny, mutowalny `GameState` nowoczesną, bezpieczną wątkowo strukturą.
 */
@Serializable
data class GameState(
    val anchor: AnchorVessel = AnchorVessel(),
    val party: List<CompanionShadow> = emptyList(),
    val world: WorldOntology = WorldOntology(),
    val ledger: LedgerState = LedgerState(),
    val currentLayer: SimulationLayer = SimulationLayer.L1_MATERIAL,
    val isCollapsing: Boolean = false,
    val eternalLog: List<String> = listOf("SZYFR: Inicjalizacja Kotwicy w Warstwie 1...")
) {
    val isGameOver: Boolean get() = anchor.isErased
    val isVictorious: Boolean get() = anchor.isBreathing || currentLayer == SimulationLayer.L5_THE_BREATH
}
