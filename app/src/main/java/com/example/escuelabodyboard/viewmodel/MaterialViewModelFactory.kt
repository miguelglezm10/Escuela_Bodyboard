package com.example.escuelabodyboard.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.escuelabodyboard.data.consultas.MaterialConsultas

class MaterialViewModelFactory(
    private val materialConsultas: MaterialConsultas
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(MaterialViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MaterialViewModel(materialConsultas) as T
        }

        throw IllegalArgumentException("ViewModel desconocido")
    }
}