package com.labtech.autoplanning.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Vehicule::class, Modele::class, Garage::class,
        Releve::class, TypeEntretien::class, RegleEntretien::class,
        Intervention::class, Planning::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {


    abstract fun vehiculeDao(): VehiculeDao
    abstract fun releveDao(): ReleveDao
    abstract fun typeEntretienDao(): TypeEntretienDao
    abstract fun regleEntretienDao(): RegleEntretienDao
    abstract fun interventionDao(): InterventionDao
    abstract fun planningDao(): PlanningDao
    abstract fun modeleDao(): ModeleDao
    abstract fun garageDao(): GarageDao

    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "autoplanning.db"
                ).build().also { instance = it }
            }
    }
}
