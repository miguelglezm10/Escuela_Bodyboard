package com.example.escuelabodyboard.data.consultas

import androidx.annotation.RequiresPermission
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.escuelabodyboard.data.entidades.MaterialEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MaterialConsultas {
    @Insert
    suspend fun insertarMaterial(material : MaterialEntity)

    @Query ("SELECT * FROM material ORDER BY nombre ASC")
    fun obtenerMaterial() : Flow<List<MaterialEntity>>
    @Update
    suspend fun actualizarMaterial(material: MaterialEntity)

    @Delete
    suspend fun borrarMaterial(material: MaterialEntity)


}
