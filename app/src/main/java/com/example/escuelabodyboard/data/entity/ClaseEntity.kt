package com.example.escuelabodyboard.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "clase",
    foreignKeys = [
        ForeignKey(
            entity = MonitorEntity::class,
            parentColumns = ["idMonitor"],
            childColumns = ["idMonitor"],
            onDelete = ForeignKey.RESTRICT
        )
    ]

)
data class ClaseEntity (
    @PrimaryKey(autoGenerate = true)
    val idClase: Int = 0,
    val fecha: String,
    val hora: String,
    val nivel: String,
    val plazasMaximas: Int,
    val ubicacion: String,
    val idMonitor: Int

)