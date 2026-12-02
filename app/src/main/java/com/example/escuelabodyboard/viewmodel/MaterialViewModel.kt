package com.example.escuelabodyboard.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.escuelabodyboard.data.consultas.MaterialConsultas
import com.example.escuelabodyboard.data.entidades.MaterialEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class MaterialViewModel(
    private val materialConsultas: MaterialConsultas
) : ViewModel() {

    val materiales: Flow<List<MaterialEntity>> =
        materialConsultas.obtenerMaterial()

    fun insertarMaterial(material: MaterialEntity) {
        viewModelScope.launch {
            materialConsultas.insertarMaterial(material)
        }
    }

    fun actualizarMaterial(material: MaterialEntity) {
        viewModelScope.launch {
            materialConsultas.actualizarMaterial(material)
        }
    }

    fun eliminarMaterial(material: MaterialEntity) {
        viewModelScope.launch {
            materialConsultas.borrarMaterial(material)
        }
    }
}