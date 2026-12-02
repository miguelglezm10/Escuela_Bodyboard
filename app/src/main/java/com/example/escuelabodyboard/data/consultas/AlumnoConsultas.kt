package com.example.escuelabodyboard.data.consultas

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.escuelabodyboard.data.entity.AlumnoEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface AlumnoConsultas {
    @Insert
    suspend fun insertarAlumno(alumno: AlumnoEntity)

    @Query("SELECT * FROM alumno ORDER BY nombre ASC")
    fun obtenerAlumnos(): Flow<List<AlumnoEntity>>

    @Update
    suspend fun actualizarAlumno(alumno: AlumnoEntity)

    @Delete
    suspend fun borrarAlumno(alumno: AlumnoEntity)
}