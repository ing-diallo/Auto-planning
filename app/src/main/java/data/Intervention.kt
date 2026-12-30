package com.labtech.autoplanning.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "intervention",
    foreignKeys = [
        ForeignKey(entity = Vehicule::class, parentColumns = ["id"], childColumns = ["vehiculeId"]),
        ForeignKey(entity = TypeEntretien::class, parentColumns = ["id"], childColumns = ["typeId"]),
        ForeignKey(entity = Garage::class, parentColumns = ["id"], childColumns = ["garageId"])
    ],
    indices = [Index("vehiculeId"), Index("typeId"), Index("garageId")]
)
data class Intervention(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val vehiculeId: Int,
    val typeId: Int,
    val garageId: Int,
    val date: Long,
    val kilometrage: Int
)