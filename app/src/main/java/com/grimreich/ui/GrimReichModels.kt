package com.grimreich.ui

import androidx.annotation.DrawableRes
import androidx.lifecycle.ViewModel
import com.grimreich.R
import com.grimreich.domain.engine.ContentCampaignEngine
import com.grimreich.domain.model.PhenomenonType
import com.grimreich.domain.model.QuestChoice
import com.grimreich.domain.model.SelfAspect
import com.grimreich.domain.model.VerdictDecision
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class GrimTab {
    PUSTE_DROGI,
    STARCIE_WYMAZANIA,
    REJESTR_PRAWDY
}

data class PhenomenonZone(
    val id: String,
    val shortTitle: String,
    val fullTitle: String,
    val prophet: String,
    val description: String,
    val unlocked: Boolean = false,
    @param:DrawableRes val iconRes: Int
)

data class SelfAspectUi(
    val aspect: SelfAspect,
    val name: String,
    val unified: Boolean = false,
    @param:DrawableRes val lockedIconRes: Int,
    @param:DrawableRes val unifiedIconRes: Int
)

data class TribunalVerdict(
    val id: String,
    val seriesCode: String,
    val subject: String,
    val status: String
)

data class EnemyData(
    val name: String,
    val subtitle: String,
    val drainPerTurn: Int,
    val integrityCurrent: Int,
    val integrityMax: Int
)

// Nowy stan UI dla aktywnego śledztwa (Questa)
data class ActiveQuestUiState(
    val questId: String,
    val title: String,
    val description: String,
    val choices: List<QuestChoiceUi>
)

// Dedykowany model wyboru dla UI, aby nie mieszać z czystą domeną w tym miejscu (ominięcie błędu kompilacji)
data class QuestChoiceUi(
    val choiceId: String,
    val text: String,
    val requiredEchoPerception: Int,
    val resultingVerdict: VerdictDecision
)

data class GrimGameState(
    val characterName: String = "WĘDROWIEC",
    val layerSubtitle: String = "L1 — WARSTWA MATERIALNA (SZYFR)",
    val ontologicalMass: Int = 10,
    val echoCount: Int = 1,
    val echoPerception: Int = 1, // Ważne dla odblokowywania opcji szeptu Szyfru
    val anchorCohesion: Int = 100,
    val anchorMax: Int = 100,
    val activeTab: GrimTab = GrimTab.PUSTE_DROGI,
    val activeZoneIndex: Int = 0,
    val globalInstabilityPct: Int = 100,
    val zones: List<PhenomenonZone> = defaultZones(),
    val enemy: EnemyData = defaultEnemy(),
    val lastCombatNote: String = "SZYFR: Wykryto próbę korekty przez Garbage Collector.",
    val aspects: List<SelfAspectUi> = defaultAspects(),
    val verdicts: List<TribunalVerdict> = defaultVerdicts(),
    val activeQuest: ActiveQuestUiState? = null // Jeśli null, modal śledztwa jest zamknięty
) {
    val activeZone: PhenomenonZone get() = zones.getOrElse(activeZoneIndex) { zones.first() }
    val unifiedCount: Int get() = aspects.count { it.unified }
}

fun defaultZones(): List<PhenomenonZone> = listOf(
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
        description = "Istnienie potwierdzane przez ból materii — skroplona wola życia.",
        unlocked = false,
        iconRes = R.drawable.phenomenon_krew
    ),
    PhenomenonZone(
        id = "odbicie",
        shortTitle = "Odbicie",
        fullTitle = "ODBICIE PRAWDY",
        prophet = "Mira",
        description = "Rzeczywistość bez skazy, w której każdy błąd materializuje się natychmiast.",
        unlocked = false,
        iconRes = R.drawable.phenomenon_odbicie
    ),
    PhenomenonZone(
        id = "pelnia",
        shortTitle = "Pełnia",
        fullTitle = "PEŁNIA NADŚWIADOMOŚCI",
        prophet = "Sereth",
        description = "Światło księżyca, które nie pozwala na sen. Świadomość, która parzy.",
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

fun defaultEnemy(): EnemyData = EnemyData(
    name = "CIEŃ ODARTY Z TOŻSAMOŚCI",
    subtitle = "Podmiot Niezgodny — Korekta",
    drainPerTurn = 2,
    integrityCurrent = 24,
    integrityMax = 30
)

fun defaultAspects(): List<SelfAspectUi> = listOf(
    SelfAspectUi(SelfAspect.WRATH, "Gniew", false, R.drawable.self_gniew_locked, R.drawable.self_gniew_unified),
    SelfAspectUi(SelfAspect.FEAR, "Strach", false, R.drawable.self_strach_locked, R.drawable.self_strach_unified),
    SelfAspectUi(SelfAspect.HOPE, "Nadzieja", false, R.drawable.self_nadzieja_locked, R.drawable.self_nadzieja_unified),
    SelfAspectUi(SelfAspect.VOID, "Pustka", false, R.drawable.self_pustka_locked, R.drawable.self_pustka_unified),
    SelfAspectUi(SelfAspect.LIGHT, "Światło", false, R.drawable.self_swiatlo_locked, R.drawable.self_swiatlo_unified),
    SelfAspectUi(SelfAspect.SHADOW, "Cień", false, R.drawable.self_cien_locked, R.drawable.self_cien_unified),
    SelfAspectUi(SelfAspect.PEACE, "Pokój", false, R.drawable.self_pokoj_locked, R.drawable.self_pokoj_unified)
)

fun defaultVerdicts(): List<TribunalVerdict> = listOf(
    TribunalVerdict("V-101", "VERDICT-I", "Sprawa Zaginionego Wpisu w Rejestrze", "ZGODNY Z PARADYGMATEM"),
    TribunalVerdict("V-102", "BLOOD-IV", "Szept Krwawej Ikony w Równinach Koronnych", "KOREKTA W TOKU")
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

    // -------------------------------------------------------------------------
    // QUEST LOOP ENGINE (ŚLEDZTWA)
    // -------------------------------------------------------------------------

    fun openActiveQuestForZone(zone: PhenomenonZone) {
        // Zależnie od strefy ładujemy odpowiedni Quest.
        // Docelowo podpięte będzie tu wyciąganie z LedgerAssetLoader'a
        val questState = ActiveQuestUiState(
            questId = "Q_DEMO_${zone.id}",
            title = "Śledztwo w strefie: ${zone.shortTitle}",
            description = "Gęsta, dławiąca ${zone.shortTitle.lowercase()} wdziera się w płuca.\n\nOdrzut, stojący na rogu zrujnowanej ulicy, błaga o zachowanie jego wspomnień. Procesor Trybunału klasyfikuje go jednak jako błąd krytyczny Szyfru i żąda natychmiastowego wymazania.\n\nCo zapiszesz w Rejestrze Prawdy?",
            choices = listOf(
                QuestChoiceUi(
                    choiceId = "C_1",
                    text = "Zastosuj się do Paradygmatu (Zezwól na wymazanie) [Nagroda: +2 Masy]",
                    requiredEchoPerception = 0,
                    resultingVerdict = VerdictDecision.ALIGNED
                ),
                QuestChoiceUi(
                    choiceId = "C_2",
                    text = "Przedłuż Procedurę (Zablokuj procesor Trybunału) [Nagroda: +1 Echo]",
                    requiredEchoPerception = 1,
                    resultingVerdict = VerdictDecision.TRANSGRESSED
                )
            )
        )
        _state.update { it.copy(activeQuest = questState) }
    }

    fun closeActiveQuest() {
        _state.update { it.copy(activeQuest = null) }
    }

    fun resolveQuestChoice(choice: QuestChoiceUi) {
        _state.update { s ->
            // Sprawdzenie, czy gracz ma odpowiedni poziom Słuchu Echa, aby w ogóle wybrać opcję szeptu Szyfru.
            if (s.echoPerception < choice.requiredEchoPerception) {
                return@update s // Brak uprawnień do tego wyboru.
            }

            // Aplikowanie nagród/kar z wyboru.
            val newEchoCount = if (choice.resultingVerdict == VerdictDecision.TRANSGRESSED) s.echoCount + 1 else s.echoCount
            val newMass = if (choice.resultingVerdict == VerdictDecision.ALIGNED) s.ontologicalMass + 2 else s.ontologicalMass
            val newInstability = if (choice.resultingVerdict == VerdictDecision.TRANSGRESSED) (s.globalInstabilityPct + 5).coerceAtMost(100) else s.globalInstabilityPct

            val formattedStatus = when (choice.resultingVerdict) {
                VerdictDecision.ALIGNED -> "ZGODNY Z PARADYGMATEM"
                VerdictDecision.TRANSGRESSED -> "KOREKTA W TOKU"
                VerdictDecision.ERASED -> "WYMAZANY Z REJESTRU"
                VerdictDecision.ABSORBED -> "WCHŁONIĘTY PRZEZ KOTWICĘ"
            }

            val newVerdict = TribunalVerdict(
                id = "v_${s.verdicts.size + 1}",
                seriesCode = "SERIA 101",
                subject = s.activeQuest?.title ?: "Nieznane Śledztwo",
                status = formattedStatus
            )

            s.copy(
                activeQuest = null, // Zamyka modal
                echoCount = newEchoCount,
                ontologicalMass = newMass,
                globalInstabilityPct = newInstability,
                verdicts = listOf(newVerdict) + s.verdicts
            )
        }
    }

    // -------------------------------------------------------------------------
    // COMBAT & UNIFICATION
    // -------------------------------------------------------------------------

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
