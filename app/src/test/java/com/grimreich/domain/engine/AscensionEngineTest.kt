package com.grimreich.domain.engine

import com.grimreich.domain.model.AnchorVessel
import com.grimreich.domain.model.GameState
import com.grimreich.domain.model.SelfAspect
import com.grimreich.domain.model.SimulationLayer
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class AscensionEngineTest {

    private lateinit var ascensionEngine: AscensionEngine

    @Before
    fun setUp() {
        ascensionEngine = AscensionEngine()
    }

    @Test
    fun `canAscendToBreath returns false when less than 7 selves are unified`() {
        val state = GameState(
            anchor = AnchorVessel(
                ontologicalMass = 15,
                stability = 100f,
                unitedSelves = setOf(SelfAspect.WRATH, SelfAspect.FEAR)
            )
        )
        assertFalse(ascensionEngine.canAscendToBreath(state))
    }

    @Test
    fun `canAscendToBreath returns true when 7 selves, mass 12 and 100 stability are met`() {
        val state = GameState(
            anchor = AnchorVessel(
                ontologicalMass = 12,
                stability = 100f,
                unitedSelves = SelfAspect.entries.toSet()
            )
        )
        assertTrue(ascensionEngine.canAscendToBreath(state))
    }

    @Test
    fun `unifying final 7th aspect automatically ascends to Layer 5 The Breath`() {
        var state = GameState(
            anchor = AnchorVessel(
                ontologicalMass = 15,
                stability = 100f,
                unitedSelves = setOf(
                    SelfAspect.WRATH, SelfAspect.FEAR, SelfAspect.HOPE,
                    SelfAspect.VOID, SelfAspect.LIGHT, SelfAspect.SHADOW
                )
            )
        )

        state = ascensionEngine.processAspectUnification(state, SelfAspect.PEACE)

        assertEquals(7, state.anchor.unitedSelves.size)
        assertEquals(SimulationLayer.L5_THE_BREATH, state.currentLayer)
        assertTrue(state.isVictorious)
        assertTrue(state.eternalLog.last().contains("Świat oddycha sam"))
    }
}
