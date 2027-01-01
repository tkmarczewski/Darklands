package com.grimreich.domain.model

import kotlinx.serialization.Serializable

/**
 * Typ podmiotu w hierarchii bytu GrimReich (The Eternal Ledger).
 */
@Serializable
enum class SubjectType {
    VESSEL,           // Tymczasowe ciało podlegające prawom fizyki (L1)
    ANCHOR,           // Kotwica / Gracz - nadrzędny procesor stabilności
    COMPANION_SHADOW, // Cień Kompana - powidok martwej/alternatywnej wersji z poprzedniej pętli
    HOLLOW,           // Odrzut - błąd zapisu z zerową masą ontologiczną
    AWAKE,            // Przebudzony / Prorok - byt dostrzegający szwy symulacji
    WITNESS           // Świadek / Lyssa - katalizator collapse'u
}

/**
 * Siedem Wersji "Ja" (Unity of Seven), które muszą ulec zjednoczeniu w Warstwie 5 (The Breath).
 */
@Serializable
enum class SelfAspect {
    WRATH,   // Gniew (Krew)
    FEAR,    // Strach (Mgła)
    HOPE,    // Nadzieja (Pełnia)
    VOID,    // Pustka (Zero)
    LIGHT,   // Światło (Odbicie)
    SHADOW,  // Cień (Głębia)
    PEACE    // Pokój (Absolut)
}

/**
 * Piętno Traumy - trwałe ontologiczne zniekształcenie percepcji powstałe w wynikach zdarzeń krytycznych.
 */
@Serializable
data class TraumaMark(
    val id: String,
    val name: String,
    val description: String,
    val stabilityDecayMultiplier: Float = 1.0f,
    val echoPerceptionBonus: Int = 0
)

/**
 * Główna reprezentacja postaci gracza (Kotwicy) lub jej inkarnacji (Wędrowca).
 */
@Serializable
data class AnchorVessel(
    val id: String = "ANCHOR_PRIME",
    val name: String = "Wędrowiec",
    val subjectType: SubjectType = SubjectType.ANCHOR,
    val ontologicalMass: Int = 10,        // Masa Ontologiczna (odporność na wymazanie)
    val stability: Float = 100f,           // Spoistość Kotwicy (0-100%)
    val echoPerception: Int = 1,          // Słuch Echa (dostrzeganie ukrytej prawdy Szyfru)
    val metaAwareness: Int = 0,           // Poziom świadomości symulacji/UI
    val traumaMarks: List<TraumaMark> = emptyList(),
    val unitedSelves: Set<SelfAspect> = emptySet(),
    val currentLayer: Int = 1             // Warstwy 1-4 (Logi) -> Warstwa 5 (The Breath)
) {
    val isErased: Boolean get() = ontologicalMass <= 0
    val isBreathing: Boolean get() = currentLayer >= 5 && stability >= 100f && unitedSelves.size >= 7
}
