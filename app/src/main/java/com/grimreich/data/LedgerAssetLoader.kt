package com.grimreich.data

import com.grimreich.domain.model.LedgerEntry
import com.grimreich.domain.model.LedgerState
import com.grimreich.domain.model.VerdictDecision
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Serializable
data class RawQuestItem(
    val id: String,
    val title: String = "",
    val description: String = "",
    val region: String = "",
    val minLevel: Int = 1
)

/**
 * Ładowarka i Parser Assetów Rejestru Prawdy (LedgerAssetLoader).
 * Przekształca surowe pliki JSON z questami i dialogami w struktury Rejestru Prawdy.
 */
@Singleton
class LedgerAssetLoader @Inject constructor() {

    private val json = Json { ignoreUnknownKeys = true }

    /**
     * Parsuje podany ciąg znaków JSON z zawartością questów.
     */
    fun parseQuestsJson(jsonText: String): List<RawQuestItem> {
        if (jsonText.isBlank()) return emptyList()
        return try {
            json.decodeFromString<List<RawQuestItem>>(jsonText)
        } catch (e: Exception) {
            emptyList()
        }
    }

    /**
     * Tworzy wstępny stan [LedgerState] z wczytanych questów.
     */
    fun buildInitialLedgerState(rawQuests: List<RawQuestItem>): LedgerState {
        val initialEntries = rawQuests.map { raw ->
            LedgerEntry(
                id = raw.id,
                title = raw.title.ifBlank { raw.id },
                content = raw.description,
                layer = 1,
                verdict = VerdictDecision.ALIGNED
            )
        }
        val activeIds = rawQuests.take(3).map { it.id }.toSet()
        return LedgerState(
            entries = initialEntries,
            activeQuestIds = activeIds,
            completedQuestIds = emptySet(),
            unlockedTruthIds = emptySet(),
            totalVerdictsCount = 0
        )
    }
}
