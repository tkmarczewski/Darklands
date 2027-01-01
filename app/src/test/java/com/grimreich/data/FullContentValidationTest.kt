package com.grimreich.data

import com.grimreich.domain.model.QuestCategory
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class FullContentValidationTest {

    private lateinit var integrator: ContentIntegrator
    private lateinit var questParser: LedgerQuestParser

    @Before
    fun setUp() {
        questParser = LedgerQuestParser()
        integrator = ContentIntegrator(questParser)
    }

    @Test
    fun `integrating valid quest dataset returns valid content object`() {
        val jsonText = """
            [
                { "id": "Q_V_1", "title": "Gabinet bez Śladów", "description": "Opis", "category": "VERDICT" },
                { "id": "Q_B_1", "title": "Krzyk z Piwnicy", "description": "Opis", "category": "BLOOD" }
            ]
        """.trimIndent()

        val content = integrator.integrateContent(jsonText)

        assertTrue(content.isValid)
        assertEquals(2, content.quests.size)
        assertEquals(QuestCategory.VERDICT, content.quests[0].category)
        assertEquals(QuestCategory.BLOOD, content.quests[1].category)
    }

    @Test
    fun `integrating dataset with duplicate IDs sets isValid to false`() {
        val invalidJson = """
            [
                { "id": "Q_SAME", "title": "Q1", "description": "D1" },
                { "id": "Q_SAME", "title": "Q2", "description": "D2" }
            ]
        """.trimIndent()

        val content = integrator.integrateContent(invalidJson)
        assertFalse(content.isValid)
    }
}
