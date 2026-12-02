package com.example.escuelabodyboard.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.escuelabodyboard.data.consultas.ReservaConsultas
import com.example.escuelabodyboard.data.entity.ReservaEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class ReservaViewModel(
    private val reservaConsultas: ReservaConsultas
) : ViewModel() {

    // Obtener todas las reservas
    val reservas: Flow<List<ReservaEntity>> =
        reservaConsultas.obtenerReservas()

    // Insertar una reserva
    fun insertarReserva(reserva: ReservaEntity) {
        viewModelScope.launch {
            reservaConsultas.insertarReserva(reserva)
        }
    }

    // Actualizar una reserva
    fun actualizarReserva(reserva: ReservaEntity) {
        viewModelScope.launch {
            reservaConsultas.actualizarReserva(reserva)
        }
    }

    // Eliminar una reserva
    fun eliminarReserva(reserva: ReservaEntity) {
        viewModelScope.launch {
            reservaConsultas.borrarReserva(reserva)
        }
    }
}