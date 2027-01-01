package com.grimreich.domain.model

import kotlinx.serialization.Serializable

/**
 * Cień Kompana (Companion Shadow) - powidok z poprzedniej pętli symulacji.
 * Rekrutowany nie za złoto, lecz uwalniany z Echa poprzez zjednoczenie Wersji "Ja".
 */
@Serializable
data class CompanionShadow(
    val id: String,
    val name: String,
    val aspect: SelfAspect,
    val ontologicalMass: Int = 8,
    val stability: Float = 90f,
    val specialEchoAbility: String = "",
    val isDead: Boolean = false
)
