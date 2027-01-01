package com.grimreich.domain.engine

import com.grimreich.domain.model.*
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class BestiaryEngineTest {

    private lateinit var bestiaryEngine: BestiaryEngine

    @Before
    fun setUp() {
        bestiaryEngine = BestiaryEngine()
    }

    @Test
    fun `enemy turn drains ontological mass and stability from anchor`() {
        val enemy = HollowEnemy(
            id = "E_HOLLOW_01",
            name = "Cień Odarty z Nazwy",
            rank = EnemyRank.HOLLOW,
            massDrainPerTurn = 3,
            stabilityDecay = 10f
        )

        val initialState = GameState(anchor = AnchorVessel(ontologicalMass = 20, stability = 100f))
        val newState = bestiaryEngine.processEnemyAction(enemy, initialState)

        assertEquals(17, newState.anchor.ontologicalMass)
        assertEquals(90f, newState.anchor.stability, 0.01f)
        assertTrue(newState.eternalLog.last().contains("pobrał 3 Masy"))
    }

    @Test
    fun `enemy applying trauma adds mark and further reduces stability`() {
        val trauma = TraumaMark("T_GHOST", "Widmowe Pęknięcie", "Ból przeszłych pętli")
        val enemy = HollowEnemy(
            id = "E_SPLINTER_01",
            name = "Żywy Paradoks",
            rank = EnemyRank.SPLINTER,
            massDrainPerTurn = 1,
            stabilityDecay = 5f,
            traumaToApply = trauma
        )

        val initialState = GameState(anchor = AnchorVessel(ontologicalMass = 20, stability = 100f))
        val newState = bestiaryEngine.processEnemyAction(enemy, initialState)

        assertEquals(1, newState.anchor.traumaMarks.size)
        assertEquals("T_GHOST", newState.anchor.traumaMarks.first().id)
        assertEquals(80f, newState.anchor.stability, 0.01f)
    }

    @Test
    fun `defeating enemy returns correct AbsorbEcho action`() {
        val enemy = HollowEnemy("E_01", "Prorok Aelion", rewardEchoGain = 12)
        val rewardAction = bestiaryEngine.calculateDefeatReward(enemy)

        assertEquals("ECHO_E_01", rewardAction.echoId)
        assertEquals(12, rewardAction.massGain)
    }
}
