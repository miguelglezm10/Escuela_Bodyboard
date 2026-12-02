package com.example.escuelabodyboard.data.consultas

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.escuelabodyboard.data.entity.MonitorEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface MonitorConsultas {
    @Insert
    suspend fun insertarMonitor(monitor: MonitorEntity)

    @Query("SELECT * FROM monitor ORDER BY nombre ASC")
    fun obtenerMonitor(): Flow<List<MonitorEntity>>

    @Update
    suspend fun actualizarMonitor(monitor: MonitorEntity)

    @Delete
    suspend fun borrarMonitor(monitor: MonitorEntity)
}