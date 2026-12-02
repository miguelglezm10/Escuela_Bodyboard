package com.example.escuelabodyboard.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (tableName = "alumno")
data class AlumnoEntity (
    @PrimaryKey (autoGenerate = true)
    val idAlumno: Int = 0,
    val nombre: String,
    val apellidos: String,
    val telefono: String,
    val email: String,
    val nivel: String
)