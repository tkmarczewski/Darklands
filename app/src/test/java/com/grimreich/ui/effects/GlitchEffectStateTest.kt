package com.grimreich.ui.effects

import org.junit.Assert.assertEquals
import org.junit.Test

class GlitchEffectStateTest {

    @Test
    fun `calculateGlitchIntensity returns 0 when stability is high and metaAwareness is 0`() {
        val intensity = calculateGlitchIntensity(stability = 100f, metaAwareness = 0)
        assertEquals(0f, intensity, 0.01f)
    }

    @Test
    fun `calculateGlitchIntensity increases as stability drops below 30`() {
        val intensityAt20 = calculateGlitchIntensity(stability = 20f, metaAwareness = 0)
        assertEquals(1f, intensityAt20, 0.01f)

        val intensityAt0 = calculateGlitchIntensity(stability = 0f, metaAwareness = 0)
        assertEquals(3f, intensityAt0, 0.01f)
    }

    @Test
    fun `calculateGlitchIntensity increases with higher metaAwareness`() {
        val intensityMeta4 = calculateGlitchIntensity(stability = 100f, metaAwareness = 4)
        assertEquals(2f, intensityMeta4, 0.01f)
    }

    @Test
    fun `calculateGlitchIntensity caps at max value 5`() {
        val maxIntensity = calculateGlitchIntensity(stability = 0f, metaAwareness = 10)
        assertEquals(5f, maxIntensity, 0.01f)
    }
}
