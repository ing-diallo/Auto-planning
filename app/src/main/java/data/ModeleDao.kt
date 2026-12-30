package com.labtech.autoplanning.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ModeleDao {
    @Insert
    suspend fun ajouter(modele: Modele): Long

    @Query("SELECT * FROM modele ORDER BY nom")
    suspend fun lister(): List<Modele>
}