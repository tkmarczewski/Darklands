package com.grimreich.domain.model

import kotlinx.serialization.Serializable

/**
 * Typ Fenomenu opisujący jeden z 7 Regionów Pęknięcia z Ksiąg GrimReich.
 */
@Serializable
enum class PhenomenonType {
    MST,        // Wybrzeże Północne (Mgła / Zapomnienie / Prorok Aelion)
    BLOOD,       // Równiny Koronne (Krew / Cierpienie / Prorok Xyrel)
    REFLECTION,  // Serce Krainy (Odbicie / Prawda / Sędzia Mira)
    FULLNESS,    // Południowe Ruiny (Pełnia / Nadświadomość / Strażnik Sereth)
    DEPTH,       // Góry Południowe (Głębia / Ciężar Materii / Prorok Ferrun)
    FRACTURE,    // Pogranicze Stepowe (Pęknięcie / Nicość / Noctyros)
    ANOMALY      // Ziemie Dzikie (Anomalia / Czysty Chaos)
}

/**
 * Opis pojedynczego Fenomenu Regionalnego.
 */
@Serializable
data class Phenomenon(
    val id: String,
    val name: String,
    val type: PhenomenonType,
    val decayRate: Float = 0.5f,
    val description: String = ""
)

/**
 * Stan Ontologiczny Świata (World State in Ledger Canon).
 */
@Serializable
data class WorldOntology(
    val globalStability: Float = 100f,
    val activePhenomenon: Phenomenon = Phenomenon(
        id = "P_MIST",
        name = "Mgła Zapomnienia",
        type = PhenomenonType.MST,
        decayRate = 0.5f,
        description = "Świat zapomina własną nazwę, ukrywając ból przed Absolutem."
    ),
    val discoveredPhenomena: Set<PhenomenonType> = setOf(PhenomenonType.MST),
    val hollowRoadsUnlocked: Boolean = false,
    val absoluteVersionStage: Int = 1 // 1: Mist, 2: Chaos, 3: Zero, 4: Absolute
)
