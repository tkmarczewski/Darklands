package com.grimreich.ui

import androidx.annotation.DrawableRes
import androidx.lifecycle.ViewModel
import com.grimreich.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class GrimTab(val label: String, @DrawableRes val iconRes: Int) {
    PUSTE_DROGI("Puste Drogi", R.drawable.nav_puste_drogi),
    STARCIE_WYMAZANIA("Starcie Wymazania", R.drawable.nav_starcie_wymazania),
    REJESTR_PRAWDY("Rejestr Prawdy", R.drawable.nav_rejestr_prawdy)
}

data class PhenomenonZone(
    val id: String,
    val shortTitle: String,
    val fullTitle: String,
    val prophet: String,
    val description: String,
    val unlocked: Boolean,
    @DrawableRes val iconRes: Int
)

data class SelfAspect(
    val id: String,
    val name: String,
    val unified: Boolean,
    @DrawableRes val lockedIconRes: Int,
    @DrawableRes val unifiedIconRes: Int
)

data class TribunalVerdict(
    val id: String,
    val seriesCode: String,
    val subject: String,
    val status: String
)

data class EnemyEncounter(
    val name: String,
    val subtitle: String,
    val drainPerTurn: Int,
    val integrityMax: Int,
    val integrityCurrent: Int
)

data class GrimGameState(
    val activeTab: GrimTab = GrimTab.PUSTE_DROGI,
    val characterName: String = "WĘDROWIEC",
    val layerSubtitle: String = "Warstwa I — Materialna",
    val anchorCohesion: Int = 100,
    val anchorMax: Int = 100,
    val ontologicalMass: Int = 10,
    val echoCount: Int = 1,
    val globalInstabilityPct: Int = 100,
    val activeZoneIndex: Int = 0,
    val zones: List<PhenomenonZone> = defaultZones(),
    val enemy: EnemyEncounter = EnemyEncounter(
        name = "CIEŃ ODARTY Z TOŻSAMOŚCI",
        subtitle = "Podmiot Niezgodny — Korekta",
        drainPerTurn = 2,
        integrityMax = 24,
        integrityCurrent = 24
    ),
    val lastCombatNote: String = "Procedura w toku. Brak wpisu w księdze urodzeń.",
    val aspects: List<SelfAspect> = defaultAspects(),
    val verdicts: List<TribunalVerdict> = listOf(
        TribunalVerdict("v1", "SERIA 704", "Henrik Kael — Wydział III", "WYROK WYKONANY"),
        TribunalVerdict("v2", "SERIA 704", "Lira Voss — Garbarska 14/7", "KOREKTA ZAMKNIĘTA")
    )
) {
    val activeZone: PhenomenonZone get() = zones[activeZoneIndex.coerceIn(zones.indices)]
    val unifiedCount: Int get() = aspects.count { it.unified }
}

private fun defaultZones(): List<PhenomenonZone> = listOf(
    PhenomenonZone(
        id = "mgla",
        shortTitle = "Mgła",
        fullTitle = "MGŁA ZAPOMNIENIA",
        prophet = "Aelion",
        description = "Świat zapomina własną nazwę, ukrywając ból przed Absolutem.",
        unlocked = true,
        iconRes = R.drawable.phenomenon_mgla
    ),
    PhenomenonZone(
        id = "krew",
        shortTitle = "Krew",
        fullTitle = "KREW CIERPIENIA",
        prophet = "Xyrel",
        description = "Rana staje się jedynym dowodem, że ciało przetrwało poprzednią pętlę.",
        unlocked = false,
        iconRes = R.drawable.phenomenon_krew
    ),
    PhenomenonZone(
        id = "odbicie",
        shortTitle = "Odbicie",
        fullTitle = "ODBICIE PRAWDY",
        prophet = "Mira",
        description = "Wszystkie odrzucone decyzje istnieją równolegle w pękniętym lustrze.",
        unlocked = false,
        iconRes = R.drawable.phenomenon_odbicie
    ),
    PhenomenonZone(
        id = "pelnia",
        shortTitle = "Pełnia",
        fullTitle = "PEŁNIA NADŚWIADOMOŚCI",
        prophet = "Sereth",
        description = "Ciężar wiedzy absolutnej, której nie wolno zapomnieć ani zamknąć.",
        unlocked = false,
        iconRes = R.drawable.phenomenon_pelnia
    ),
    PhenomenonZone(
        id = "glebia",
        shortTitle = "Głębia",
        fullTitle = "GŁĘBIA CIĘŻARU",
        prophet = "Ferrun",
        description = "Trwałość bez zmiany — bezpieczna cisza za cenę wolnej woli.",
        unlocked = false,
        iconRes = R.drawable.phenomenon_glebia
    ),
    PhenomenonZone(
        id = "pekniecie",
        shortTitle = "Pęknięcie",
        fullTitle = "PĘKNIĘCIE NICOŚCI",
        prophet = "Noctyros",
        description = "Szczelina między warstwami Szyfru, w której budzą się Siedem Wersji Ja.",
        unlocked = false,
        iconRes = R.drawable.phenomenon_pekniecie
    ),
    PhenomenonZone(
        id = "anomalia",
        shortTitle = "Anomalia",
        fullTitle = "ANOMALIA CHAOSU",
        prophet = "Lyssa",
        description = "Obszar poza ewidencją Imperium — miejsce narodzin Warstwy Piątej.",
        unlocked = false,
        iconRes = R.drawable.phenomenon_anomalia
    )
)

private fun defaultAspects(): List<SelfAspect> = listOf(
    SelfAspect("gniew", "Gniew", false, R.drawable.self_gniew_locked, R.drawable.self_gniew_unified),
    SelfAspect("strach", "Strach", false, R.drawable.self_strach_locked, R.drawable.self_strach_unified),
    SelfAspect("nadzieja", "Nadzieja", false, R.drawable.self_nadzieja_locked, R.drawable.self_nadzieja_unified),
    SelfAspect("pustka", "Pustka", false, R.drawable.self_pustka_locked, R.drawable.self_pustka_unified),
    SelfAspect("swiatlo", "Światło", false, R.drawable.self_swiatlo_locked, R.drawable.self_swiatlo_unified),
    SelfAspect("cien", "Cień", false, R.drawable.self_cien_locked, R.drawable.self_cien_unified),
    SelfAspect("pokoj", "Pokój", false, R.drawable.self_pokoj_locked, R.drawable.self_pokoj_unified)
)

class GrimReichViewModel : ViewModel() {
    private val _state = MutableStateFlow(GrimGameState())
    val state: StateFlow<GrimGameState> = _state.asStateFlow()

    fun selectTab(tab: GrimTab) {
        _state.update { it.copy(activeTab = tab) }
    }

    fun selectZone(index: Int) {
        _state.update { s ->
            if (index in s.zones.indices && s.zones[index].unlocked) {
                s.copy(activeZoneIndex = index)
            } else s
        }
    }

    fun extractMass() {
        _state.update { s ->
            val netMass = (s.ontologicalMass + 4 - s.enemy.drainPerTurn).coerceAtLeast(0)
            val newCohesion = (s.anchorCohesion - 3).coerceAtLeast(0)
            s.copy(
                ontologicalMass = netMass,
                anchorCohesion = newCohesion,
                lastCombatNote = "Wyciągnięto +4 Masy. Korekta zabrała ${s.enemy.drainPerTurn} Masy i 3 Spoistości."
            )
        }
    }

    fun blockErasure() {
        _state.update { s ->
            if (s.ontologicalMass < 3) {
                s.copy(lastCombatNote = "Za mało Masy Ontologicznej (wymagane 3), by zablokować procedurę.")
            } else {
                val newEnemyHp = (s.enemy.integrityCurrent - 8).coerceAtLeast(0)
                val newCohesion = (s.anchorCohesion + 6).coerceAtMost(s.anchorMax)
                val defeated = newEnemyHp == 0
                val updatedVerdicts = if (defeated) {
                    listOf(
                        TribunalVerdict(
                            id = "v_${s.verdicts.size + 1}",
                            seriesCode = "SERIA 704",
                            subject = s.enemy.name,
                            status = "PROCEDURA ZABLOKOWANA"
                        )
                    ) + s.verdicts
                } else s.verdicts

                s.copy(
                    ontologicalMass = s.ontologicalMass - 3,
                    anchorCohesion = newCohesion,
                    echoCount = if (defeated) s.echoCount + 1 else s.echoCount,
                    enemy = if (defeated) {
                        s.enemy.copy(integrityCurrent = s.enemy.integrityMax)
                    } else {
                        s.enemy.copy(integrityCurrent = newEnemyHp)
                    },
                    verdicts = updatedVerdicts,
                    lastCombatNote = if (defeated) {
                        "Wymazanie zatrzymane! Zdobyto +1 Echo i wpisano opór do Rejestru."
                    } else {
                        "Zablokowano wymazanie (-3 Masy). Odmowa zapomnienia osłabiła Cień."
                    }
                )
            }
        }
    }

    fun unifyNextAspect() {
        _state.update { s ->
            val nextIdx = s.aspects.indexOfFirst { !it.unified }
            if (nextIdx == -1 || s.echoCount <= 0) return@update s
            val updatedAspects = s.aspects.mapIndexed { i, a ->
                if (i == nextIdx) a.copy(unified = true) else a
            }
            // Odblokuj kolejną strefę Fenomenu za każdy zjednoczony aspekt
            val unlockTarget = (nextIdx + 1).coerceAtMost(s.zones.lastIndex)
            val updatedZones = s.zones.mapIndexed { i, z ->
                if (i <= unlockTarget) z.copy(unlocked = true) else z
            }
            s.copy(
                echoCount = s.echoCount - 1,
                aspects = updatedAspects,
                zones = updatedZones,
                globalInstabilityPct = (s.globalInstabilityPct - 12).coerceAtLeast(16)
            )
        }
    }
}
