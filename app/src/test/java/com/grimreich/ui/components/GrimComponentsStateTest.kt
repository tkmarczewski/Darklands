package com.grimreich.ui.components

import com.grimreich.ui.theme.AbsoluteGold
import com.grimreich.ui.theme.BloodRed
import com.grimreich.ui.theme.CipherCyan
import org.junit.Assert.assertEquals
import org.junit.Test

class GrimComponentsStateTest {

    @Test
    fun `calculateProgressBarColor returns BloodRed when value is below 30`() {
        assertEquals(BloodRed, calculateProgressBarColor(15f))
        assertEquals(BloodRed, calculateProgressBarColor(0f))
    }

    @Test
    fun `calculateProgressBarColor returns AbsoluteGold when value is between 30 and 70`() {
        assertEquals(AbsoluteGold, calculateProgressBarColor(50f))
        assertEquals(AbsoluteGold, calculateProgressBarColor(30f))
    }

    @Test
    fun `calculateProgressBarColor returns CipherCyan when value is 70 or above`() {
        assertEquals(CipherCyan, calculateProgressBarColor(85f))
        assertEquals(CipherCyan, calculateProgressBarColor(100f))
    }
}
