package com.example.escuelabodyboard.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.escuelabodyboard.data.consultas.ClaseConsultas
import com.example.escuelabodyboard.data.consultas.MonitorConsultas
import com.example.escuelabodyboard.data.entity.ClaseEntity
import com.example.escuelabodyboard.data.entity.MonitorEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class ClaseViewModel (
    private val claseConsultas: ClaseConsultas
) : ViewModel() {

    val clases: Flow<List<ClaseEntity>> =
        claseConsultas.obtenerClases()

    fun insertarClase(clase: ClaseEntity) {

        viewModelScope.launch {
            claseConsultas.insertarClase(clase)
        }
    }
    fun eliminarClase(clase: ClaseEntity) {
        viewModelScope.launch {
            claseConsultas.borrarClase(clase)
        }
    }
    fun actualizarClase(clase: ClaseEntity) {
        viewModelScope.launch {
            claseConsultas.actualizarClase(clase)
        }
    }
}