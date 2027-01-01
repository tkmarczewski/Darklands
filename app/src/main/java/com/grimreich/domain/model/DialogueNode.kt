package com.grimreich.domain.model

import kotlinx.serialization.Serializable

/**
 * Opcja wyboru w drzewie dialogowym z wymaganiami percepcji Echa oraz odblokowanej Prawdy.
 */
@Serializable
data class DialogueOption(
    val optionId: String,
    val text: String,
    val nextNodeId: String? = null,
    val requiredEchoPerception: Int = 0,
    val requiredTruthId: String? = null,
    val isSecretEchoOption: Boolean = false
)

/**
 * Węzeł dialogowy w Szyfrze.
 */
@Serializable
data class DialogueNode(
    val nodeId: String,
    val npcId: String = "",
    val npcName: String = "",
    val text: String,
    val options: List<DialogueOption> = emptyList()
)

/**
 * Drzewo Dialogowe Szyfru.
 */
@Serializable
data class DialogueTree(
    val treeId: String,
    val npcName: String,
    val startNodeId: String,
    val nodes: Map<String, DialogueNode> = emptyMap()
)
