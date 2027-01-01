package com.grimreich.ui.exploration

import com.grimreich.domain.model.PhenomenonType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HollowRoadsNavigatorTest {

    @Test
    fun `CanonicalPhenomenaList contains all 7 canonical phenomena`() {
        assertEquals(7, CanonicalPhenomenaList.size)
        val types = CanonicalPhenomenaList.map { it.type }.toSet()
        assertTrue(types.contains(PhenomenonType.MST))
        assertTrue(types.contains(PhenomenonType.BLOOD))
        assertTrue(types.contains(PhenomenonType.REFLECTION))
        assertTrue(types.contains(PhenomenonType.FULLNESS))
        assertTrue(types.contains(PhenomenonType.DEPTH))
        assertTrue(types.contains(PhenomenonType.FRACTURE))
        assertTrue(types.contains(PhenomenonType.ANOMALY))
    }

    @Test
    fun `calculatePhenomenonInstability correctly applies anomaly multiplier`() {
        val mist = CanonicalPhenomenaList.first { it.type == PhenomenonType.MST }
        val anomaly = CanonicalPhenomenaList.first { it.type == PhenomenonType.ANOMALY }

        val mistInstability = calculatePhenomenonInstability(mist, 50f)
        val anomalyInstability = calculatePhenomenonInstability(anomaly, 50f)

        assertEquals(50f, mistInstability, 0.01f)
        assertEquals(100f, anomalyInstability, 0.01f)
    }
}
