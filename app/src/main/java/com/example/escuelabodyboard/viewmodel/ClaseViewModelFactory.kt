package com.example.escuelabodyboard.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.escuelabodyboard.data.consultas.ClaseConsultas

class ClaseViewModelFactory(
    private val claseConsultas: ClaseConsultas
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        if (modelClass.isAssignableFrom(ClaseViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ClaseViewModel(claseConsultas) as T
        }

        throw IllegalArgumentException("ViewModel desconocido")
    }
}