package com.grimreich.domain.engine

import com.grimreich.domain.model.DialogueNode
import com.grimreich.domain.model.DialogueOption
import com.grimreich.domain.model.DialogueTree
import com.grimreich.domain.model.GameState

/**
 * Silnik Dialogów z Warunkami Echa (DialogueEngine).
 * Deterministycznie ewaluuje dostępne opcje dialogowe w zależności od stanu Kotwicy.
 */
class DialogueEngine {

    /**
     * Zwraca tylko te opcje dialogowe, których wymagania `echoPerception` oraz `truthId` są spełnione przez stan gracza.
     */
    fun evaluateAvailableOptions(node: DialogueNode, state: GameState): List<DialogueOption> {
        val currentPerception = state.anchor.echoPerception
        val unlockedTruths = state.ledger.unlockedTruthIds

        return node.options.filter { option ->
            val satisfiesEcho = currentPerception >= option.requiredEchoPerception
            val satisfiesTruth = option.requiredTruthId == null || unlockedTruths.contains(option.requiredTruthId)
            satisfiesEcho && satisfiesTruth
        }
    }

    /**
     * Wybiera opcję i zwraca kolejny węzeł dialogowy w drzewie.
     */
    fun navigate(tree: DialogueTree, currentNodeId: String, selectedOptionId: String): DialogueNode? {
        val currentNode = tree.nodes[currentNodeId] ?: return null
        val selectedOption = currentNode.options.firstOrNull { it.optionId == selectedOptionId } ?: return null
        val nextId = selectedOption.nextNodeId ?: return null
        return tree.nodes[nextId]
    }
}
