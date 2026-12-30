package com.labtech.autoplanning

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.labtech.autoplanning.data.AppDatabase
import com.labtech.autoplanning.data.Vehicule
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import com.labtech.autoplanning.data.Modele
import com.labtech.autoplanning.data.Garage

@RunWith(AndroidJUnit4::class)
class VehiculeDaoTest {

    private lateinit var db: AppDatabase

    @Before
    fun ouvrir() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
    }

    @After
    fun fermer() {
        db.close()
    }

    @Test
    fun ajouterPuisLister() = runBlocking<Unit> {
        val idModele = db.modeleDao().ajouter(Modele(nom = "Modele test")).toInt()
        val idGarage = db.garageDao().ajouter(Garage(nom = "Garage test", adresse = "Abidjan")).toInt()
        val vehicule = Vehicule(
            immatriculation = "1234AB01",
            modeleId = 1,
            garageId = 1,
            kmInitial = 50000,
            dateMiseEnService = System.currentTimeMillis()
        )

        db.vehiculeDao().ajouter(vehicule)
        val liste = db.vehiculeDao().lister()

        assertEquals(1, liste.size)
        assertEquals("1234AB01", liste[0].immatriculation)
    }
}