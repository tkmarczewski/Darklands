package com.grimreich.domain.engine

import com.grimreich.domain.model.*
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class ContentCampaignEngineTest {

    private lateinit var campaignEngine: ContentCampaignEngine
    private lateinit var sampleQuest: LedgerQuest

    @Before
    fun setUp() {
        campaignEngine = ContentCampaignEngine()
        sampleQuest = LedgerQuest(
            id = "Q_VERDICT_01",
            title = "Gabinet bez Śladów",
            description = "Zaginione wpisy.",
            rewardOntologicalMass = 3
        )
    }

    @Test
    fun `resolving valid choice records verdict and grants ontological mass`() {
        val choice = QuestChoice("C_1", "Zapisz Zgodnie", requiredEchoPerception = 0, resultingVerdict = VerdictDecision.ALIGNED)
        val initialState = GameState(anchor = AnchorVessel(ontologicalMass = 10, echoPerception = 1))

        val newState = campaignEngine.resolveQuestChoice(initialState, sampleQuest, choice)

        assertEquals(1, newState.ledger.entries.size)
        assertEquals("Q_VERDICT_01", newState.ledger.entries.first().id)
        assertEquals(VerdictDecision.ALIGNED, newState.ledger.entries.first().verdict)
        assertEquals(13, newState.anchor.ontologicalMass)
    }

    @Test
    fun `resolving choice with insufficient echo perception fails gracefully`() {
        val choice = QuestChoice("C_SECRET", "Szept Szyfru", requiredEchoPerception = 5, resultingVerdict = VerdictDecision.ERASED)
        val initialState = GameState(anchor = AnchorVessel(echoPerception = 1))

        val newState = campaignEngine.resolveQuestChoice(initialState, sampleQuest, choice)

        assertEquals(0, newState.ledger.entries.size)
        assertTrue(newState.eternalLog.last().contains("Brak dostatecznego Słuchu Echa"))
    }
}
