package com.grimreich.domain.model

import kotlinx.serialization.Serializable

/**
 * Kategoria questa w Kanonie GrimReich.
 */
@Serializable
enum class QuestCategory {
    VERDICT,   // 📊 Łańcuch Wyroków Trybunału
    BLOOD,     // 🩸 Łańcuch Krwi i Cierpienia
    META,      // 👁️ Objawienia na marginesie symulacji
    INTRIGUE,  // 🗝️ Szepty Zakonów i Maski
    ANOMALY,   // 🌀 Anomalie Czasoprzestrzenne
    BEAST,     // 🐺 Starcia z Bestiami Echa
    DRAMA      // 🎭 Tragedie ludzkich Naczyń
}

/**
 * Wybór wewnątrz questa z wymaganiami percepcji Echa i skutkującym Wyrokiem Trybunału.
 */
@Serializable
data class QuestChoice(
    val choiceId: String,
    val text: String,
    val requiredEchoPerception: Int = 0,
    val resultingVerdict: VerdictDecision = VerdictDecision.ALIGNED,
    val targetStateMessage: String = ""
)

/**
 * Główna struktura Questa Kronikarskiego w Rejestrze Prawdy.
 */
@Serializable
data class LedgerQuest(
    val id: String,
    val title: String,
    val description: String,
    val category: QuestCategory = QuestCategory.VERDICT,
    val phenomenonType: PhenomenonType = PhenomenonType.MST,
    val requiredLayer: Int = 1,
    val choices: List<QuestChoice> = emptyList(),
    val rewardOntologicalMass: Int = 2
)
