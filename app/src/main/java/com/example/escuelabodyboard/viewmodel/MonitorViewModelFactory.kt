package com.example.escuelabodyboard.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.escuelabodyboard.data.consultas.MonitorConsultas

class MonitorViewModelFactory(
    private val monitorConsultas: MonitorConsultas
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        if (modelClass.isAssignableFrom(MonitorViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MonitorViewModel(monitorConsultas) as T
        }

        throw IllegalArgumentException("ViewModel desconocido")
    }
}