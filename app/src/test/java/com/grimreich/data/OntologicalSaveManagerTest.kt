package com.grimreich.data

import com.grimreich.domain.model.*
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class OntologicalSaveManagerTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    private lateinit var saveManager: OntologicalSaveManager

    @Before
    fun setUp() {
        saveManager = OntologicalSaveManager()
    }

    @Test
    fun `serializing and deserializing GameState preserves all ontological fields`() {
        val originalState = GameState(
            anchor = AnchorVessel(
                name = "Kotwica Testowa",
                ontologicalMass = 42,
                stability = 88.5f,
                echoPerception = 5,
                unitedSelves = setOf(SelfAspect.WRATH, SelfAspect.HOPE)
            ),
            currentLayer = SimulationLayer.L3_ECHO,
            ledger = LedgerState(
                entries = listOf(
                    LedgerEntry(id = "Q_01", title = "Tytuł 1", content = "Wyrok 1", verdict = VerdictDecision.ALIGNED)
                )
            )
        )

        val jsonText = saveManager.serializeState(originalState)
        assertTrue(jsonText.contains("Kotwica Testowa"))
        assertTrue(jsonText.contains("WRATH"))

        val restoredState = saveManager.deserializeState(jsonText)

        assertEquals("Kotwica Testowa", restoredState.anchor.name)
        assertEquals(42, restoredState.anchor.ontologicalMass)
        assertEquals(88.5f, restoredState.anchor.stability, 0.01f)
        assertEquals(5, restoredState.anchor.echoPerception)
        assertEquals(SimulationLayer.L3_ECHO, restoredState.currentLayer)
        assertEquals(1, restoredState.ledger.entries.size)
        assertEquals(VerdictDecision.ALIGNED, restoredState.ledger.entries.first().verdict)
    }

    @Test
    fun `saving to file and loading from file restores state accurately`() {
        val file = tempFolder.newFile("test_save.json")
        val state = GameState(
            anchor = AnchorVessel(name = "Zapisany Wędrowiec", ontologicalMass = 99)
        )

        val saveResult = saveManager.saveToFile(state, file)
        assertTrue(saveResult)
        assertTrue(file.length() > 0)

        val loadedState = saveManager.loadFromFile(file)
        assertEquals("Zapisany Wędrowiec", loadedState.anchor.name)
        assertEquals(99, loadedState.anchor.ontologicalMass)
    }

    @Test
    fun `loading corrupted file gracefully falls back to default GameState`() {
        val file = tempFolder.newFile("corrupted_save.json")
        file.writeText("{ corrupted_invalid_json: [[[ ")

        val fallbackState = saveManager.loadFromFile(file)
        assertNotNull(fallbackState)
        assertEquals("Wędrowiec", fallbackState.anchor.name)
        assertTrue(fallbackState.eternalLog.any { it.contains("Uszkodzony zapis") })
    }

    @Test
    fun `loading non existent file returns clean GameState`() {
        val file = File(tempFolder.root, "non_existent.json")
        val loadedState = saveManager.loadFromFile(file)

        assertNotNull(loadedState)
        assertEquals(10, loadedState.anchor.ontologicalMass)
    }
}
