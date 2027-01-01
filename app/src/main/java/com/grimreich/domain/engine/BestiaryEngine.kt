package com.grimreich.domain.engine

import com.grimreich.domain.model.GameAction
import com.grimreich.domain.model.GameState
import com.grimreich.domain.model.HollowEnemy

/**
 * Silnik Bestiariusza i Logiki Starć Ontologicznych (BestiaryEngine).
 */
class BestiaryEngine {

    private val mainEngine = OntologicalEngine()

    /**
     * Przetwarza atak/turę przeciwnika, obniżając Masę Ontologiczną oraz Spoistość Kotwicy gracza.
     */
    fun processEnemyAction(enemy: HollowEnemy, state: GameState): GameState {
        val newMass = (state.anchor.ontologicalMass - enemy.massDrainPerTurn).coerceAtLeast(0)
        val newStability = (state.anchor.stability - enemy.stabilityDecay).coerceAtLeast(0f)

        val updatedAnchor = state.anchor.copy(
            ontologicalMass = newMass,
            stability = newStability
        )

        var newState = state.copy(
            anchor = updatedAnchor,
            eternalLog = state.eternalLog + "STARCIE: Przeciwnik [${enemy.name}] pobrał ${enemy.massDrainPerTurn} Masy Ontologicznej!"
        )

        // Jeśli przeciwnik nakłada Piętno Traumy
        if (enemy.traumaToApply != null) {
            newState = mainEngine.reduce(newState, GameAction.SufferTrauma(enemy.traumaToApply))
        }

        return newState
    }

    /**
     * Oblicza nagrodę po wymazaniu przeciwnika.
     */
    fun calculateDefeatReward(enemy: HollowEnemy): GameAction.AbsorbEcho {
        return GameAction.AbsorbEcho(
            echoId = "ECHO_${enemy.id}",
            massGain = enemy.rewardEchoGain
        )
    }
}
