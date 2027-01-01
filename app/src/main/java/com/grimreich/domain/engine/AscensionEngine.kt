package com.grimreich.domain.engine

import com.grimreich.domain.model.GameAction
import com.grimreich.domain.model.GameState
import com.grimreich.domain.model.SelfAspect
import com.grimreich.domain.model.SimulationLayer

/**
 * Silnik Awansu do Warstwy 5 (The Breath) i Zjednoczenia 7 Ja (AscensionEngine).
 * Deterministycznie sprawdza warunki Inhalacji i przejścia Szyfru w Stan Oddechu.
 */
class AscensionEngine {

    private val mainEngine = OntologicalEngine()

    /**
     * Sprawdza, czy Kotwica spełnia warunki Awansu do Warstwy 5 (The Breath).
     * Warunki Kanoniczne:
     * 1. Zjednoczono 7 Wersji Ja (Unity of Seven)
     * 2. Masa Ontologiczna >= 12
     * 3. Spoistość Kotwicy >= 100%
     */
    fun canAscendToBreath(state: GameState): Boolean {
        val hasSevenSelves = state.anchor.unitedSelves.size >= 7
        val hasMass = state.anchor.ontologicalMass >= 12
        val hasStability = state.anchor.stability >= 100f
        return hasSevenSelves && hasMass && hasStability
    }

    /**
     * Wykonuje procedurę Zjednoczenia Aspektu Ja oraz ewentualny Awans do Warstwy 5.
     */
    fun processAspectUnification(state: GameState, aspect: SelfAspect): GameState {
        var newState = mainEngine.reduce(state, GameAction.UnifySelfAspect(aspect))

        // Jeśli spełnione są warunki Oddechu, upewniamy się, że stan jest w L5 i dopisujemy kanoniczny log
        if (canAscendToBreath(newState)) {
            if (newState.currentLayer != SimulationLayer.L5_THE_BREATH) {
                newState = mainEngine.reduce(newState, GameAction.AscendLayer(SimulationLayer.L5_THE_BREATH))
            }
            newState = newState.copy(
                eternalLog = newState.eternalLog + "KANON: Ostateczny Obrót zakończony. Błędy wymazane. Świat oddycha sam."
            )
        }

        return newState
    }
}
