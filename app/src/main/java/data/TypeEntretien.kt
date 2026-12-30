package com.labtech.autoplanning.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "type_entretien")
data class TypeEntretien(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val libelle: String
)