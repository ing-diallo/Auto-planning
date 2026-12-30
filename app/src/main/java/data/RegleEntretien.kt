package com.labtech.autoplanning.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "regle_entretien",
    primaryKeys = ["modeleId", "typeId"],
    foreignKeys = [
        ForeignKey(entity = Modele::class, parentColumns = ["id"], childColumns = ["modeleId"]),
        ForeignKey(entity = TypeEntretien::class, parentColumns = ["id"], childColumns = ["typeId"])
    ],
    indices = [Index("typeId")]
)
data class RegleEntretien(
    val modeleId: Int,
    val typeId: Int,
    val intervalleKm: Int,
    val intervalleMois: Int
)