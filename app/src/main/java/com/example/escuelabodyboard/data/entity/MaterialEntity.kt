package com.example.escuelabodyboard.data.entidades

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "material")
data class MaterialEntity(
    @PrimaryKey(autoGenerate = true)
    val idMaterial: Int = 0,

    val nombre: String,
    val tipo: String,
    val cantidad: Int,
    val estado: String
)