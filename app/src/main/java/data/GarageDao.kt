package com.labtech.autoplanning.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface GarageDao {
    @Insert
    suspend fun ajouter(garage: Garage): Long

    @Query("SELECT * FROM garage ORDER BY nom")
    suspend fun lister(): List<Garage>
}