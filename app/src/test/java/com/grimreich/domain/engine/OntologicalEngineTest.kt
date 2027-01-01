package com.grimreich.domain.engine

import com.grimreich.domain.model.*
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class OntologicalEngineTest {

    private lateinit var engine: OntologicalEngine
    private lateinit var initialState: GameState

    @Before
    fun setUp() {
        engine = OntologicalEngine()
        initialState = GameState()
    }

    @Test
    fun `absorbing echo increases ontological mass and echo perception`() {
        val action = GameAction.AbsorbEcho(echoId = "ECHO_LOST_SOLE", massGain = 5)
        val newState = engine.reduce(initialState, action)

        assertEquals(15, newState.anchor.ontologicalMass)
        assertEquals(2, newState.anchor.echoPerception)
        assertTrue(newState.eternalLog.last().contains("Wchłonięto Echo"))
    }

    @Test
    fun `suffering trauma decreases anchor stability`() {
        val mark = TraumaMark("T_FRACTURE", "Pęknięta Pamięć", "Spoistość rozpada się przy Echu")
        val action = GameAction.SufferTrauma(mark)
        val newState = engine.reduce(initialState, action)

        assertEquals(85f, newState.anchor.stability, 0.01f)
        assertEquals(1, newState.anchor.traumaMarks.size)
        assertEquals("T_FRACTURE", newState.anchor.traumaMarks.first().id)
    }

    @Test
    fun `unifying all 7 selves triggers transition to The Breath layer`() {
        var state = initialState
        SelfAspect.entries.forEach { aspect ->
            state = engine.reduce(state, GameAction.UnifySelfAspect(aspect))
        }

        assertEquals(7, state.anchor.unitedSelves.size)
        assertEquals(SimulationLayer.L5_THE_BREATH, state.currentLayer)
        assertTrue(state.anchor.isBreathing)
        assertTrue(state.isVictorious)
    }

    @Test
    fun `recording verdict updates ledger and total count`() {
        val action = GameAction.RecordVerdict(
            questId = "Q_VERDICT_01",
            title = "Gabinet bez Śladów",
            verdict = VerdictDecision.TRANSGRESSED
        )
        val newState = engine.reduce(initialState, action)

        assertEquals(1, newState.ledger.entries.size)
        assertEquals(1, newState.ledger.totalVerdictsCount)
        assertTrue(newState.ledger.completedQuestIds.contains("Q_VERDICT_01"))
        assertEquals(VerdictDecision.TRANSGRESSED, newState.ledger.entries.first().verdict)
    }

    @Test
    fun `advancing ontological tick decreases world stability`() {
        val newState = engine.reduce(initialState, GameAction.AdvanceOntologicalTick)
        assertEquals(99.5f, newState.world.globalStability, 0.01f)
    }
}
