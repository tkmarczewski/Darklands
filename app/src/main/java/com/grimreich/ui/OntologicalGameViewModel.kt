package com.grimreich.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.grimreich.data.LedgerAssetLoader
import com.grimreich.data.OntologicalSaveManager
import com.grimreich.data.RawQuestItem
import com.grimreich.domain.engine.OntologicalEngine
import com.grimreich.domain.model.GameAction
import com.grimreich.domain.model.GameState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

/**
 * Główny ViewModel Gry (OntologicalGameViewModel).
 * Obsługuje architekturę MVI: wystawia immutowalny `StateFlow<GameState>` i przetwarza akcje `dispatch(GameAction)`.
 */
@HiltViewModel
class OntologicalGameViewModel @Inject constructor(
    private val saveManager: OntologicalSaveManager,
    private val assetLoader: LedgerAssetLoader
) : ViewModel() {

    private val engine = OntologicalEngine()

    private val _uiState = MutableStateFlow(GameState())
    val uiState: StateFlow<GameState> = _uiState.asStateFlow()

    /**
     * Główny punkt wejścia dla akcji interfejsu i systemu gry (MVI Dispatcher).
     */
    fun dispatch(action: GameAction) {
        viewModelScope.launch {
            val currentState = _uiState.value
            val newState = engine.reduce(currentState, action)
            _uiState.value = newState
        }
    }

    /**
     * Inicjalizuje stan z wczytanej listy questów.
     */
    fun initWithQuests(rawQuests: List<RawQuestItem>) {
        val initialLedger = assetLoader.buildInitialLedgerState(rawQuests)
        val currentState = _uiState.value
        _uiState.value = currentState.copy(ledger = initialLedger)
    }

    /**
     * Zapisuje stan gry do podanego pliku.
     */
    fun saveGame(targetFile: File): Boolean {
        return saveManager.saveToFile(_uiState.value, targetFile)
    }

    /**
     * Wczytuje stan gry z podanego pliku.
     */
    fun loadGame(sourceFile: File) {
        val restoredState = saveManager.loadFromFile(sourceFile)
        _uiState.value = restoredState
    }

    /**
     * Wyczyszczenie stanu gry (Destrukcja / Nowa Kotwica).
     */
    fun resetGame() {
        _uiState.value = GameState(
            eternalLog = listOf("SZYFR: Wyczyszczono logi symulacji. Utworzono nową Kotwicę.")
        )
    }
}
