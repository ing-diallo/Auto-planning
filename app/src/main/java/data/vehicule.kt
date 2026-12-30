package com.labtech.autoplanning.data


import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "vehicule",
    indices = [Index(value = ["immatriculation"], unique = true)]
)
data class Vehicule(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val immatriculation: String,
    val modeleId: Int,
    val garageId: Int,
    val kmInitial: Int,
    val dateMiseEnService: Long
)




