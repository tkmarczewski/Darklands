package com.grimreich.data

import com.grimreich.domain.model.VerdictDecision
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class LedgerAssetLoaderTest {

    private lateinit var loader: LedgerAssetLoader

    @Before
    fun setUp() {
        loader = LedgerAssetLoader()
    }

    @Test
    fun `parsing quest JSON creates structured RawQuestItem list`() {
        val jsonText = """
            [
                { "id": "Q_VERDICT_01", "title": "Gabinet bez Śladów", "description": "Tajemnicze zaginięcie wpisu.", "region": "MIST" },
                { "id": "Q_BLOOD_01", "title": "Krzyk z Piwnicy", "description": "Organy tętniące życiem.", "region": "BLOOD" }
            ]
        """.trimIndent()

        val questList = loader.parseQuestsJson(jsonText)

        assertEquals(2, questList.size)
        assertEquals("Q_VERDICT_01", questList[0].id)
        assertEquals("Gabinet bez Śladów", questList[0].title)
        assertEquals("MIST", questList[0].region)
        assertEquals("Q_BLOOD_01", questList[1].id)
    }

    @Test
    fun `building initial LedgerState converts quest items into LedgerEntries`() {
        val rawList = listOf(
            RawQuestItem("Q_01", "Tytuł 1", "Opis 1", "MIST"),
            RawQuestItem("Q_02", "Tytuł 2", "Opis 2", "BLOOD"),
            RawQuestItem("Q_03", "Tytuł 3", "Opis 3", "REFLECTION"),
            RawQuestItem("Q_04", "Tytuł 4", "Opis 4", "FULLNESS")
        )

        val ledgerState = loader.buildInitialLedgerState(rawList)

        assertEquals(4, ledgerState.entries.size)
        assertEquals(3, ledgerState.activeQuestIds.size)
        assertTrue(ledgerState.activeQuestIds.contains("Q_01"))
        assertTrue(ledgerState.activeQuestIds.contains("Q_02"))
        assertTrue(ledgerState.activeQuestIds.contains("Q_03"))
        assertFalse(ledgerState.activeQuestIds.contains("Q_04"))
        assertEquals(VerdictDecision.ALIGNED, ledgerState.entries.first().verdict)
    }

    @Test
    fun `parsing invalid JSON returns empty list gracefully`() {
        val invalidJson = "{ invalid: true }"
        val result = loader.parseQuestsJson(invalidJson)
        assertTrue(result.isEmpty())
    }
}
