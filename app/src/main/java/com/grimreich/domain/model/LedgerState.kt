package com.grimreich.domain.model

import kotlinx.serialization.Serializable

/**
 * Binarny Wyrok Trybunału (Zgodny z paradygmatem vs Niezgodny).
 */
@Serializable
enum class VerdictDecision {
    ALIGNED,      // Zgodny z zapisem Logu
    TRANSGRESSED, // Błąd ontologiczny
    ERASED,       // Wymazany z pamięci Szyfru
    ABSORBED      // Wchłonięty do Echa
}

/**
 * Pojedynczy wpis w Rejestrze Prawdy (The Eternal Ledger).
 */
@Serializable
data class LedgerEntry(
    val id: String,
    val title: String,
    val content: String,
    val layer: Int = 1,
    val timestamp: Long = System.currentTimeMillis(),
    val verdict: VerdictDecision = VerdictDecision.ALIGNED
)

/**
 * Rejestr Prawdy - stan wszystkich wpisów, wyroków i ukończonych questów kronikarskich.
 */
@Serializable
data class LedgerState(
    val entries: List<LedgerEntry> = emptyList(),
    val activeQuestIds: Set<String> = emptySet(),
    val completedQuestIds: Set<String> = emptySet(),
    val unlockedTruthIds: Set<String> = emptySet(),
    val totalVerdictsCount: Int = 0
)
