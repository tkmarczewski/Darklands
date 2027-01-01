package com.grimreich.ui

import com.grimreich.data.LedgerAssetLoader
import com.grimreich.data.OntologicalSaveManager
import com.grimreich.data.RawQuestItem
import com.grimreich.domain.model.GameAction
import com.grimreich.domain.model.SimulationLayer
import com.grimreich.domain.model.VerdictDecision
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

@OptIn(ExperimentalCoroutinesApi::class)
class OntologicalGameViewModelTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var viewModel: OntologicalGameViewModel
    private lateinit var saveManager: OntologicalSaveManager
    private lateinit var assetLoader: LedgerAssetLoader

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        saveManager = OntologicalSaveManager()
        assetLoader = LedgerAssetLoader()
        viewModel = OntologicalGameViewModel(saveManager, assetLoader)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `dispatching AbsorbEcho updates StateFlow value correctly`() = runTest {
        viewModel.dispatch(GameAction.AbsorbEcho("ECHO_TEST", massGain = 10))
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals(20, state.anchor.ontologicalMass)
        assertEquals(2, state.anchor.echoPerception)
    }

    @Test
    fun `initializing with raw quests populates ledger state in StateFlow`() {
        val rawQuests = listOf(
            RawQuestItem("Q_TEST_01", "Tytuł Testowy", "Opis", "MIST")
        )

        viewModel.initWithQuests(rawQuests)

        val state = viewModel.uiState.value
        assertEquals(1, state.ledger.entries.size)
        assertEquals("Q_TEST_01", state.ledger.entries.first().id)
        assertTrue(state.ledger.activeQuestIds.contains("Q_TEST_01"))
    }

    @Test
    fun `saving and loading game restores StateFlow state`() {
        val saveFile = tempFolder.newFile("vm_save.json")
        viewModel.dispatch(GameAction.AscendLayer(SimulationLayer.L3_ECHO))
        testDispatcher.scheduler.advanceUntilIdle()

        val savedOk = viewModel.saveGame(saveFile)
        assertTrue(savedOk)

        viewModel.resetGame()
        assertEquals(SimulationLayer.L1_MATERIAL, viewModel.uiState.value.currentLayer)

        viewModel.loadGame(saveFile)
        assertEquals(SimulationLayer.L3_ECHO, viewModel.uiState.value.currentLayer)
    }

    @Test
    fun `resetGame restores clear initial state`() {
        viewModel.dispatch(GameAction.RecordVerdict("Q_1", "Test", VerdictDecision.ALIGNED))
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.resetGame()

        val state = viewModel.uiState.value
        assertTrue(state.eternalLog.first().contains("Wyczyszczono logi"))
        assertEquals(0, state.ledger.entries.size)
    }
}
