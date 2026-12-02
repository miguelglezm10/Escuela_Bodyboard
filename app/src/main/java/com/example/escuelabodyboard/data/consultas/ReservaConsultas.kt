package com.example.escuelabodyboard.data.consultas

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.escuelabodyboard.data.entity.ReservaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ReservaConsultas {
    @Insert
    suspend fun insertarReserva(reserva: ReservaEntity)

    @Query("SELECT * FROM reserva ORDER BY idReserva DESC")
    fun obtenerReservas(): Flow<List<ReservaEntity>>

    @Update
    suspend fun actualizarReserva(reserva: ReservaEntity)

    @Delete
    suspend fun borrarReserva(reserva: ReservaEntity)
}