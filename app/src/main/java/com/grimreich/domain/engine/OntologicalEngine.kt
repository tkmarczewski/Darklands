package com.grimreich.domain.engine

import com.grimreich.domain.model.*

/**
 * Reducer Ontologiczny - Czysty, deterministyczny silnik gry w architekturze MVI.
 * Przekształca (GameState, GameAction) -> GameState bez jakichkolwiek efektów ubocznych (pure function).
 */
class OntologicalEngine {

    fun reduce(state: GameState, action: GameAction): GameState {
        return when (action) {
            is GameAction.AbsorbEcho -> processAbsorbEcho(state, action)
            is GameAction.SufferTrauma -> processSufferTrauma(state, action)
            is GameAction.UnifySelfAspect -> processUnifySelfAspect(state, action)
            is GameAction.RecordVerdict -> processRecordVerdict(state, action)
            is GameAction.UnlockTruth -> processUnlockTruth(state, action)
            is GameAction.SwitchPhenomenon -> processSwitchPhenomenon(state, action)
            is GameAction.TriggerCollapse -> processTriggerCollapse(state, action)
            GameAction.AdvanceOntologicalTick -> processTick(state)
            is GameAction.AscendLayer -> processAscendLayer(state, action)
        }
    }

    private fun processAbsorbEcho(state: GameState, action: GameAction.AbsorbEcho): GameState {
        val newMass = state.anchor.ontologicalMass + action.massGain
        val newPerception = state.anchor.echoPerception + 1
        val updatedAnchor = state.anchor.copy(
            ontologicalMass = newMass,
            echoPerception = newPerception
        )
        val logMsg = "TRYBUNAŁ: Wchłonięto Echo [${action.echoId}]. Masa Ontologiczna: $newMass, Percepcja Echa: $newPerception."
        return state.copy(
            anchor = updatedAnchor,
            eternalLog = state.eternalLog + logMsg
        )
    }

    private fun processSufferTrauma(state: GameState, action: GameAction.SufferTrauma): GameState {
        val newStability = (state.anchor.stability - 15f).coerceAtLeast(0f)
        val updatedAnchor = state.anchor.copy(
            stability = newStability,
            traumaMarks = state.anchor.traumaMarks + action.mark
        )
        val logMsg = "PIĘTNO: Nałożono traumę [${action.mark.name}]. Spoistość Kotwicy spadła do $newStability%."
        return state.copy(
            anchor = updatedAnchor,
            eternalLog = state.eternalLog + logMsg
        )
    }

    private fun processUnifySelfAspect(state: GameState, action: GameAction.UnifySelfAspect): GameState {
        val updatedSelves = state.anchor.unitedSelves + action.aspect
        val logMsg = "ZJEDNOCZENIE: Połączono Aspekt Ja [${action.aspect.name}]. Postęp Zjednoczenia: ${updatedSelves.size}/7."

        // Jeśli zjednoczono wszystkie 7 aspektów, otwieramy drogę do Warstwy 5 (The Breath)
        val isReadyForBreath = updatedSelves.size >= 7
        val targetLayer = if (isReadyForBreath) SimulationLayer.L5_THE_BREATH else state.currentLayer

        return state.copy(
            anchor = state.anchor.copy(
                unitedSelves = updatedSelves,
                currentLayer = if (isReadyForBreath) 5 else state.anchor.currentLayer
            ),
            currentLayer = targetLayer,
            eternalLog = state.eternalLog + logMsg + (if (isReadyForBreath) "SZYFR: Siedem Wersji Ja zjednoczone. Świat gotowy do Oddechu." else "")
        )
    }

    private fun processRecordVerdict(state: GameState, action: GameAction.RecordVerdict): GameState {
        val newEntry = LedgerEntry(
            id = action.questId,
            title = action.title,
            content = "Wyrok w sprawie [${action.questId}]: ${action.verdict.name}",
            layer = state.currentLayer.layerNumber,
            verdict = action.verdict
        )
        val updatedLedger = state.ledger.copy(
            entries = state.ledger.entries + newEntry,
            completedQuestIds = state.ledger.completedQuestIds + action.questId,
            totalVerdictsCount = state.ledger.totalVerdictsCount + 1
        )
        val logMsg = "REJESTR: Zapisano Wyrok w Sprawie [${action.title}] -> ${action.verdict.name}."
        return state.copy(
            ledger = updatedLedger,
            eternalLog = state.eternalLog + logMsg
        )
    }

    private fun processUnlockTruth(state: GameState, action: GameAction.UnlockTruth): GameState {
        val updatedLedger = state.ledger.copy(
            unlockedTruthIds = state.ledger.unlockedTruthIds + action.truthId
        )
        return state.copy(
            ledger = updatedLedger,
            eternalLog = state.eternalLog + "SZYFR: Odblokowano Prawdę [${action.truthId}]."
        )
    }

    private fun processSwitchPhenomenon(state: GameState, action: GameAction.SwitchPhenomenon): GameState {
        val updatedWorld = state.world.copy(
            activePhenomenon = action.phenomenon,
            discoveredPhenomena = state.world.discoveredPhenomena + action.phenomenon.type
        )
        return state.copy(
            world = updatedWorld,
            eternalLog = state.eternalLog + "WEJŚCIE DO REGIONU: ${action.phenomenon.name} (${action.phenomenon.type.name})."
        )
    }

    private fun processTriggerCollapse(state: GameState, action: GameAction.TriggerCollapse): GameState {
        return state.copy(
            isCollapsing = true,
            world = state.world.copy(globalStability = 0f),
            eternalLog = state.eternalLog + "CRITICAL COLLAPSE: Zapowiedziano załamanie paradygmatu w regionie ${action.phenomenonType.name}."
        )
    }

    private fun processTick(state: GameState): GameState {
        val decay = state.world.activePhenomenon.decayRate
        val newGlobalStability = (state.world.globalStability - decay).coerceAtLeast(0f)
        val isCollapseTriggered = newGlobalStability <= 0f && !state.isCollapsing

        val updatedWorld = state.world.copy(globalStability = newGlobalStability)
        val logs = if (isCollapseTriggered) {
            state.eternalLog + "OSTRZEŻENIE: Globalna stabilność spadła do 0%. Zapadanie w Echo aktywne."
        } else {
            state.eternalLog
        }

        return state.copy(
            world = updatedWorld,
            isCollapsing = state.isCollapsing || isCollapseTriggered,
            eternalLog = logs
        )
    }

    private fun processAscendLayer(state: GameState, action: GameAction.AscendLayer): GameState {
        return state.copy(
            currentLayer = action.targetLayer,
            anchor = state.anchor.copy(currentLayer = action.targetLayer.layerNumber),
            eternalLog = state.eternalLog + "PRZESUNIĘCIE WARSTWY: Wejście do ${action.targetLayer.layerName} (L${action.targetLayer.layerNumber})."
        )
    }
}
