package com.example.escuelabodyboard.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (tableName = "Monitor")
data class MonitorEntity (
    @PrimaryKey (autoGenerate = true)
    val idMonitor: Int = 0,
    val nombre: String,
    val apellidos: String,
    val telefono: String,
    val email: String
)