package com.grimreich.data

import com.grimreich.domain.model.LedgerQuest
import com.grimreich.domain.model.QuestCategory
import com.grimreich.domain.model.QuestChoice
import com.grimreich.domain.model.VerdictDecision
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Parser i Walidator Questów Kronikarskich (LedgerQuestParser).
 */
@Singleton
class LedgerQuestParser @Inject constructor() {

    private val json = Json { ignoreUnknownKeys = true }

    /**
     * Parsuje ciąg znaków JSON i zwraca listę ustrukturyzowanych obiektów [LedgerQuest].
     */
    fun parseQuests(jsonText: String): List<LedgerQuest> {
        if (jsonText.isBlank()) return emptyList()
        return try {
            json.decodeFromString<List<LedgerQuest>>(jsonText)
        } catch (e: Exception) {
            emptyList()
        }
    }

    /**
     * Waliduje spójność listy questów (czy nie ma pustych ID ani powtórzeń).
     */
    fun validateQuests(quests: List<LedgerQuest>): Boolean {
        if (quests.isEmpty()) return false
        val ids = quests.map { it.id }
        return ids.none { it.isBlank() } && ids.distinct().size == ids.size
    }
}
