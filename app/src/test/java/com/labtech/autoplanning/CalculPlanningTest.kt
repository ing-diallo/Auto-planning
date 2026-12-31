package com.labtech.autoplanning

import com.labtech.autoplanning.domain.CalculPlanning
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculPlanningTest {
    @Test
    fun troisEntretiensSurUnAn() {
        val jour = 1_800_000_000_000L
        val liste = CalculPlanning.prochaines(jour, 50000, 50000, jour, 100.0, 10000, 12)

        assertEquals(3, liste.size)
        assertEquals(60000, liste[0].km)
    }
}