package com.example.escuelabodyboard.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.escuelabodyboard.data.consultas.AlumnoConsultas
import com.example.escuelabodyboard.data.entity.AlumnoEntity
import android.content.Context
import androidx.room.Room
import com.example.escuelabodyboard.data.consultas.ClaseConsultas
import com.example.escuelabodyboard.data.consultas.MonitorConsultas
import com.example.escuelabodyboard.data.consultas.ReservaConsultas
import com.example.escuelabodyboard.data.consultas.MaterialConsultas
import com.example.escuelabodyboard.data.entidades.MaterialEntity
import com.example.escuelabodyboard.data.entity.ClaseEntity
import com.example.escuelabodyboard.data.entity.MonitorEntity
import com.example.escuelabodyboard.data.entity.ReservaEntity

@Database(
    entities = [AlumnoEntity::class, ClaseEntity::class, MonitorEntity::class, ReservaEntity::class, MaterialEntity::class],
    version = 5,
    exportSchema = false
)
abstract class AppDataBase : RoomDatabase() {
    abstract fun alumnoConsultas() : AlumnoConsultas
    abstract fun monitorConsultas(): MonitorConsultas

    abstract fun claseConsultas(): ClaseConsultas

    abstract fun reservaConsultas(): ReservaConsultas

    abstract fun materialConsultas():  MaterialConsultas
    companion object {
        @Volatile
        private var INSTANCE: AppDataBase? = null

        fun getDataBase(context: Context): AppDataBase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDataBase::class.java,
                    "escuela_bodyboard_database"
                )
                    .fallbackToDestructiveMigration(true)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}