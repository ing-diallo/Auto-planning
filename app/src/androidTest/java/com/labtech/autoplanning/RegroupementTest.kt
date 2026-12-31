package com.labtech.autoplanning

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.labtech.autoplanning.domain.RegroupementNatif
import org.junit.Assert.assertArrayEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RegroupementTest {
    @Test
    fun regroupeParGarage() {
        val j = 86_400_000L
        val resultat = RegroupementNatif.regrouper(
            intArrayOf(1, 1, 1, 2), longArrayOf(0, 5 * j, 20 * j, 5 * j), 7
        )
        assertArrayEquals(longArrayOf(0, 0, 20 * j, 5 * j), resultat)
    }
}