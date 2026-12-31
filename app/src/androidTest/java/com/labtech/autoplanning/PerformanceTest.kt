package com.labtech.autoplanning

import android.util.Log
import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.labtech.autoplanning.data.*
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.system.measureTimeMillis

@RunWith(AndroidJUnit4::class)
class PerformanceTest {
    @Test
    fun planningDe200Vehicules() = runBlocking<Unit> {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        val maintenant = System.currentTimeMillis()

        val modele = db.modeleDao().ajouter(Modele(nom = "Test")).toInt()
        val type = db.typeEntretienDao().ajouter(TypeEntretien(libelle = "Vidange")).toInt()
        db.regleEntretienDao().ajouter(RegleEntretien(modele, type, 10000, 6))
        val garages = (1..5).map {
            db.garageDao().ajouter(Garage(nom = "G$it", adresse = "Abidjan")).toInt()
        }
        for (i in 1..200) {
            db.vehiculeDao().ajouter(
                Vehicule(
                    immatriculation = "V$i", modeleId = modele, garageId = garages[i % 5],
                    kmInitial = 20000, dateMiseEnService = maintenant - 365 * 86_400_000L
                )
            )
        }

        val duree = measureTimeMillis { PlanningRepository(db).recalculerTout(maintenant) }
        Log.d("PERF", "200 vehicules : $duree ms")

        assertTrue(db.planningDao().parGarage(garages[0]).isNotEmpty())
        assertTrue("Trop lent : $duree ms", duree < 500)
        db.close()
    }
}
