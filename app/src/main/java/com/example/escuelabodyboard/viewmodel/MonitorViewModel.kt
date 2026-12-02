package com.example.escuelabodyboard.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.escuelabodyboard.data.consultas.MonitorConsultas
import com.example.escuelabodyboard.data.entity.MonitorEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class MonitorViewModel (
    private val monitorConsultas: MonitorConsultas
) : ViewModel() {

    val monitores: Flow<List<MonitorEntity>> =
        monitorConsultas.obtenerMonitor()

    fun insertarMonitor(monitor: MonitorEntity) {

        viewModelScope.launch {
            monitorConsultas.insertarMonitor(monitor)
        }
    }
    fun eliminarMonitor(monitor: MonitorEntity) {
        viewModelScope.launch {
            monitorConsultas.borrarMonitor(monitor)
        }
    }
    fun actualizarMonitor(monitor: MonitorEntity) {
        viewModelScope.launch {
            monitorConsultas.actualizarMonitor(monitor)
        }
    }
}