package com.labtech.autoplanning.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "modele", indices = [Index(value = ["nom"], unique = true)])
data class Modele(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nom: String
)