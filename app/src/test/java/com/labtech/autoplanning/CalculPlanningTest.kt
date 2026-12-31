package com.labtech.autoplanning

import com.labtech.autoplanning.domain.CalculPlanning
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.Assert.assertTrue

class CalculPlanningTest {
    @Test
    fun unEntretienDepasseResteEnRetard() {
        val jour = 1_800_000_000_000L
        val ancien = jour - 400 * 86_400_000L
        val liste = CalculPlanning.prochaines(ancien, 50000, 50000, jour, 0.0, 10000, 12)

        assertTrue(liste.first().date < jour)
    }
    @Test
    fun troisEntretiensSurUnAn() {
        val jour = 1_800_000_000_000L
        val liste = CalculPlanning.prochaines(jour, 50000, 50000, jour, 100.0, 10000, 12)

        assertEquals(3, liste.size)
        assertEquals(60000, liste[0].km)
    }
}