package com.grimreich.domain.engine

import com.grimreich.domain.model.*

/**
 * Silnik Kampanii Kronikarskiej (ContentCampaignEngine).
 * Rozstrzyga wybory questowe, przyznaje Wyroki Trybunału oraz nagrody ontologiczne.
 */
class ContentCampaignEngine {

    private val mainEngine = OntologicalEngine()

    /**
     * Rozstrzyga wybór gracza w quest kronikarskim.
     */
    fun resolveQuestChoice(
        state: GameState,
        quest: LedgerQuest,
        choice: QuestChoice
    ): GameState {
        // Weryfikacja wymagania percepcji Echa
        if (state.anchor.echoPerception < choice.requiredEchoPerception) {
            return state.copy(
                eternalLog = state.eternalLog + "BŁĄD SZYFRU: Brak dostatecznego Słuchu Echa (Wymagane: ${choice.requiredEchoPerception})."
            )
        }

        // 1. Zapisanie Wyroku Trybunału
        var newState = mainEngine.reduce(
            state,
            GameAction.RecordVerdict(
                questId = quest.id,
                title = quest.title,
                verdict = choice.resultingVerdict
            )
        )

        // 2. Przyznanie Masy Ontologicznej za ukończenie questa
        if (quest.rewardOntologicalMass > 0) {
            newState = mainEngine.reduce(
                newState,
                GameAction.AbsorbEcho(
                    echoId = "REWARD_${quest.id}",
                    massGain = quest.rewardOntologicalMass
                )
            )
        }

        return newState
    }
}
