package com.example.escuelabodyboard.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "reserva",
    foreignKeys = [
        ForeignKey(
            entity = AlumnoEntity::class,
            parentColumns = ["idAlumno"],
            childColumns = ["idAlumno"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = ClaseEntity::class,
            parentColumns = ["idClase"],
            childColumns = ["idClase"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["idAlumno"]),
        Index(value = ["idClase"]),
        Index(value = ["idAlumno", "idClase"], unique = true)
    ]
)
data class ReservaEntity(
    @PrimaryKey(autoGenerate = true)
    val idReserva: Int = 0,

    val idAlumno: Int,
    val idClase: Int,
    val estado: String = "Confirmada"
)