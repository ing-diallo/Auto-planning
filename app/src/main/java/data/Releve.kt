package com.labtech.autoplanning.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "releve",
    foreignKeys = [
        ForeignKey(entity = Vehicule::class, parentColumns = ["id"], childColumns = ["vehiculeId"])
    ],
    indices = [Index("vehiculeId")]
)
data class Releve(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val vehiculeId: Int,
    val date: Long,
    val kilometrage: Int
)