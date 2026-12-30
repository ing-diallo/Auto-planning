package com.labtech.autoplanning.data


import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.ForeignKey


@Entity(
    tableName = "vehicule",
    foreignKeys = [
        ForeignKey(entity = Modele::class, parentColumns = ["id"], childColumns = ["modeleId"]),
        ForeignKey(entity = Garage::class, parentColumns = ["id"], childColumns = ["garageId"])
    ],
    indices = [
        Index(value = ["immatriculation"], unique = true),
        Index("modeleId"),
        Index("garageId")
    ]
)
data class Vehicule(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val immatriculation: String,
    val modeleId: Int,
    val garageId: Int,
    val kmInitial: Int,
    val dateMiseEnService: Long
)




