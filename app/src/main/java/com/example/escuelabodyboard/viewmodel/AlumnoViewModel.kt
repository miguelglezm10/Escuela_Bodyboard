package com.example.escuelabodyboard.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.escuelabodyboard.data.consultas.AlumnoConsultas
import com.example.escuelabodyboard.data.entity.AlumnoEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class AlumnoViewModel(
    private val alumnoConsultas: AlumnoConsultas
) : ViewModel() {

    val alumnos: Flow<List<AlumnoEntity>> =
        alumnoConsultas.obtenerAlumnos()

    fun insertarAlumno(alumno: AlumnoEntity) {

        viewModelScope.launch {
            alumnoConsultas.insertarAlumno(alumno)
        }
    }
    fun eliminarAlumno(alumno: AlumnoEntity) {
        viewModelScope.launch {
            alumnoConsultas.borrarAlumno(alumno)
        }
    }
    fun actualizarAlumno(alumno: AlumnoEntity) {
        viewModelScope.launch {
            alumnoConsultas.actualizarAlumno(alumno)
        }
    }
}