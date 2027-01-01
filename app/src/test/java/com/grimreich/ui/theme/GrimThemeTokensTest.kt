package com.grimreich.ui.theme

import org.junit.Assert.assertEquals
import org.junit.Test

class GrimThemeTokensTest {

    @Test
    fun `getSimulationLayerColor returns correct color tokens per layer`() {
        assertEquals(BoneWhite, getSimulationLayerColor(1))
        assertEquals(BloodRed, getSimulationLayerColor(2))
        assertEquals(CipherCyan, getSimulationLayerColor(3))
        assertEquals(AbsoluteGold, getSimulationLayerColor(5))
    }

    @Test
    fun `getSimulationLayerColor falls back to BoneWhite for unknown layers`() {
        assertEquals(BoneWhite, getSimulationLayerColor(99))
    }
}
