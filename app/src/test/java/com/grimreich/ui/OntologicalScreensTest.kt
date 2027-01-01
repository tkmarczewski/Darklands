package com.grimreich.ui

import com.grimreich.domain.model.*
import org.junit.Assert.*
import org.junit.Test

class OntologicalScreensTest {

    @Test
    fun `verifying game state initialization for HollowRoadsScreen`() {
        val state = GameState(
            anchor = AnchorVessel(name = "Kotwica UI", ontologicalMass = 25, stability = 75f),
            world = WorldOntology(globalStability = 90f)
        )

        assertEquals("Kotwica UI", state.anchor.name)
        assertEquals(25, state.anchor.ontologicalMass)
        assertEquals(75f, state.anchor.stability, 0.01f)
        assertEquals(90f, state.world.globalStability, 0.01f)
    }

    @Test
    fun `verifying LedgerCodexScreen state with recorded entries`() {
        val state = GameState(
            anchor = AnchorVessel(unitedSelves = setOf(SelfAspect.WRATH, SelfAspect.FEAR)),
            ledger = LedgerState(
                entries = listOf(
                    LedgerEntry("Q_1", "Gabinet bez Śladów", "Zaginione wpisy", verdict = VerdictDecision.ALIGNED)
                ),
                totalVerdictsCount = 1
            )
        )

        assertEquals(2, state.anchor.unitedSelves.size)
        assertEquals(1, state.ledger.entries.size)
        assertEquals("Gabinet bez Śladów", state.ledger.entries.first().title)
    }
}
