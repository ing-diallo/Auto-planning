package com.labtech.autoplanning.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface VehiculeDao {

    @Insert
    suspend fun ajouter(vehicule: Vehicule): Long

    @Query("SELECT * FROM vehicule ORDER BY immatriculation")
    suspend fun lister(): List<Vehicule>

    @Query("SELECT * FROM vehicule WHERE id = :id")
    suspend fun parId(id: Int): Vehicule
}
