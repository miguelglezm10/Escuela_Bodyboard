package com.example.escuelabodyboard.data.consultas

import androidx.annotation.RequiresPermission
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import com.example.escuelabodyboard.data.entity.ClaseEntity

@Dao
interface ClaseConsultas {

    @Insert
    suspend fun insertarClase(clase: ClaseEntity)

    @Query("SELECT * FROM clase ORDER BY fecha ASC")
    fun obtenerClases(): Flow<List<ClaseEntity>>

    @Update
    suspend fun actualizarClase(clase: ClaseEntity)

    @Delete
    suspend fun borrarClase(clase: ClaseEntity)
}