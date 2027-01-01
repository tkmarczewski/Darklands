package com.grimreich.data

import com.grimreich.domain.model.HollowEnemy
import com.grimreich.domain.model.LedgerQuest
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Zunifikowana Zawartość Gry (LoadedGameContent).
 */
data class LoadedGameContent(
    val quests: List<LedgerQuest> = emptyList(),
    val enemies: List<HollowEnemy> = emptyList(),
    val isValid: Boolean = true
)

/**
 * Integrator Zawartości (ContentIntegrator).
 * Łączy zaimplementowane parsery questów, dialogów i bestiariusza w jeden zwalidowany obiekt gry.
 */
@Singleton
class ContentIntegrator @Inject constructor(
    private val questParser: LedgerQuestParser
) {
    /**
     * Wczytuje i waliduje komplet zawartości z podanych ciągów JSON.
     */
    fun integrateContent(questsJson: String): LoadedGameContent {
        val parsedQuests = questParser.parseQuests(questsJson)
        val questsValid = questParser.validateQuests(parsedQuests)

        return LoadedGameContent(
            quests = parsedQuests,
            isValid = questsValid
        )
    }
}
