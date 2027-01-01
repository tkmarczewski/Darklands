package com.grimreich.domain.engine

import com.grimreich.domain.model.*
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class DialogueEngineTest {

    private lateinit var engine: DialogueEngine

    @Before
    fun setUp() {
        engine = DialogueEngine()
    }

    @Test
    fun `evaluating options hides options requiring higher echo perception`() {
        val node = DialogueNode(
            nodeId = "N_1",
            text = "Przemawia Cień Aeliona.",
            options = listOf(
                DialogueOption("O_1", "Zwykła odpowiedź", requiredEchoPerception = 0),
                DialogueOption("O_2", "Tajny Szept Szyfru", requiredEchoPerception = 5, isSecretEchoOption = true)
            )
        )

        val lowState = GameState(anchor = AnchorVessel(echoPerception = 1))
        val availableLow = engine.evaluateAvailableOptions(node, lowState)

        assertEquals(1, availableLow.size)
        assertEquals("O_1", availableLow.first().optionId)

        val highState = GameState(anchor = AnchorVessel(echoPerception = 5))
        val availableHigh = engine.evaluateAvailableOptions(node, highState)

        assertEquals(2, availableHigh.size)
        assertTrue(availableHigh.any { it.isSecretEchoOption })
    }

    @Test
    fun `navigating dialogue tree advances to correct next node`() {
        val n1 = DialogueNode("N_1", text = "Start", options = listOf(DialogueOption("O_1", "Dalej", nextNodeId = "N_2")))
        val n2 = DialogueNode("N_2", text = "Koniec", options = emptyList())
        val tree = DialogueTree("T_1", "Prorok", startNodeId = "N_1", nodes = mapOf("N_1" to n1, "N_2" to n2))

        val nextNode = engine.navigate(tree, "N_1", "O_1")
        assertNotNull(nextNode)
        assertEquals("N_2", nextNode?.nodeId)
        assertEquals("Koniec", nextNode?.text)
    }
}
