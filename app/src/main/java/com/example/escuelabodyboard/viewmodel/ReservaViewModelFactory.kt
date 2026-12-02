package com.example.escuelabodyboard.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.escuelabodyboard.data.consultas.ReservaConsultas

class ReservaViewModelFactory(
    private val reservaConsultas: ReservaConsultas
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(ReservaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ReservaViewModel(reservaConsultas) as T
        }

        throw IllegalArgumentException("ViewModel desconocido")
    }
}