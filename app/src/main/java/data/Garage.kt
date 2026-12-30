package com.labtech.autoplanning.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "garage")
data class Garage(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nom: String,
    val adresse: String
)