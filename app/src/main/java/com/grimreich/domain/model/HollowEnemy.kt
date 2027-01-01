package com.grimreich.domain.model

import kotlinx.serialization.Serializable

/**
 * Ranga przeciwnika w ontologii GrimReich.
 */
@Serializable
enum class EnemyRank {
    HOLLOW,            // Odrzut / Błąd Garbage Collectora
    SPLINTER,          // Dziecko Pęknięcia (Żywy Paradoks)
    AWAKE_PROPHET,     // Przebudzony Prorok
    SYSTEMIC_ORGANISM, // Organizm Systemowy (Trybunał / Echo)
    COSMIC_COLOSSUS    // Kolos Kosmiczny
}

/**
 * Główny model przeciwnika rozpadu rzeczywistości.
 */
@Serializable
data class HollowEnemy(
    val id: String,
    val name: String,
    val rank: EnemyRank = EnemyRank.HOLLOW,
    val ontologicalMass: Int = 10,
    val massDrainPerTurn: Int = 2,
    val stabilityDecay: Float = 5.0f,
    val traumaToApply: TraumaMark? = null,
    val rewardEchoGain: Int = 3
)
