package com.example.escuelabodyboard.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.escuelabodyboard.data.consultas.AlumnoConsultas

class AlumnoViewModelFactory(
    private val alumnoConsultas: AlumnoConsultas
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        if (modelClass.isAssignableFrom(AlumnoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AlumnoViewModel(alumnoConsultas) as T
        }

        throw IllegalArgumentException("ViewModel desconocido")
    }
}