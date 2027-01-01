package com.grimreich.domain.model

/**
 * Jawne Akcje Gry przetwarzane w deterministycznym Reducerze (OntologicalEngine).
 */
sealed interface GameAction {
    // Interakcje z Echem i Masą
    data class AbsorbEcho(val echoId: String, val massGain: Int = 2) : GameAction
    data class SufferTrauma(val mark: TraumaMark) : GameAction
    data class UnifySelfAspect(val aspect: SelfAspect) : GameAction

    // Interakcje z Rejestrem i Wyrokami
    data class RecordVerdict(val questId: String, val title: String, val verdict: VerdictDecision) : GameAction
    data class UnlockTruth(val truthId: String) : GameAction

    // Fenomeny i Rozpad Światowy
    data class SwitchPhenomenon(val phenomenon: Phenomenon) : GameAction
    data class TriggerCollapse(val phenomenonType: PhenomenonType) : GameAction
    data object AdvanceOntologicalTick : GameAction

    // Nawigacja po Warstwach Symulacji
    data class AscendLayer(val targetLayer: SimulationLayer) : GameAction
}
