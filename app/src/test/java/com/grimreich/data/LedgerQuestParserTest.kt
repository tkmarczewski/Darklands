package com.grimreich.data

import com.grimreich.domain.model.QuestCategory
import com.grimreich.domain.model.VerdictDecision
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class LedgerQuestParserTest {

    private lateinit var parser: LedgerQuestParser

    @Before
    fun setUp() {
        parser = LedgerQuestParser()
    }

    @Test
    fun `parsing structured quest JSON creates valid LedgerQuest list`() {
        val jsonText = """
            [
                {
                    "id": "Q_VERDICT_01",
                    "title": "Gabinet bez Śladów",
                    "description": "Zaginione wpisy z rejestru Trybunału.",
                    "category": "VERDICT",
                    "choices": [
                        { "choiceId": "C_1", "text": "Zapisz Zgodnie", "requiredEchoPerception": 0, "resultingVerdict": "ALIGNED" },
                        { "choiceId": "C_2", "text": "Wymaż Wpis", "requiredEchoPerception": 3, "resultingVerdict": "ERASED" }
                    ]
                }
            ]
        """.trimIndent()

        val quests = parser.parseQuests(jsonText)

        assertEquals(1, quests.size)
        val quest = quests.first()
        assertEquals("Q_VERDICT_01", quest.id)
        assertEquals("Gabinet bez Śladów", quest.title)
        assertEquals(QuestCategory.VERDICT, quest.category)
        assertEquals(2, quest.choices.size)
        assertEquals(VerdictDecision.ERASED, quest.choices[1].resultingVerdict)
        assertEquals(3, quest.choices[1].requiredEchoPerception)
    }

    @Test
    fun `validateQuests returns true for valid distinct quest list`() {
        val jsonText = """
            [
                { "id": "Q_01", "title": "T1", "description": "D1" },
                { "id": "Q_02", "title": "T2", "description": "D2" }
            ]
        """.trimIndent()

        val quests = parser.parseQuests(jsonText)
        assertTrue(parser.validateQuests(quests))
    }

    @Test
    fun `validateQuests returns false for duplicate quest IDs`() {
        val jsonText = """
            [
                { "id": "Q_01", "title": "T1", "description": "D1" },
                { "id": "Q_01", "title": "T2", "description": "D2" }
            ]
        """.trimIndent()

        val quests = parser.parseQuests(jsonText)
        assertFalse(parser.validateQuests(quests))
    }
}
