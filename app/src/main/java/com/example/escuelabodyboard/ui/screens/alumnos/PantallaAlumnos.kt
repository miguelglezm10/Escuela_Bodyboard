package com.example.escuelabodyboard.ui.screens.alumnos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.material3.ButtonDefaults
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.escuelabodyboard.data.database.AppDataBase
import com.example.escuelabodyboard.viewmodel.AlumnoViewModelFactory
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.collectAsState
import com.example.escuelabodyboard.data.entity.AlumnoEntity
import com.example.escuelabodyboard.viewmodel.AlumnoViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.material3.Card
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
@Composable
fun pantallaAlumnos(
    onVolverClick: () -> Unit
    ) {
    val context = LocalContext.current
    val database = AppDataBase.getDataBase(context)
    val factory = AlumnoViewModelFactory(
        database.alumnoConsultas()
    )
    val viewModel: AlumnoViewModel = viewModel(
        factory = factory
    )
    var alumnoEditando by remember {
        mutableStateOf<AlumnoEntity?>(null)
    }
    val alumnos by viewModel.alumnos.collectAsState(initial = emptyList())
    var nombre by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var nivel by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE3F2FD))
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedButton(
            onClick = onVolverClick
        ) {
            Text("← Volver")
        }
        Text(
            text = "Gestión de Alumnos",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF0277BD),
            fontWeight = FontWeight.Bold
        )
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        OutlinedTextField(
            value = apellidos,
            onValueChange = { apellidos = it },
            label = { Text("Apellidos") },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = telefono,
            onValueChange = { telefono = it },
            label = { Text("Teléfono") },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = nivel,
            onValueChange = { nivel = it },
            label = { Text("Nivel") },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                if (alumnoEditando == null) {
                    val alumno = AlumnoEntity(
                        nombre = nombre,
                        apellidos = apellidos,
                        telefono = telefono,
                        email = email,
                        nivel = nivel
                    )

                    viewModel.insertarAlumno(alumno)
                } else  {
                    val alumnoActualizado = alumnoEditando!!.copy(
                        nombre= nombre,
                        apellidos = apellidos,
                        telefono = telefono,
                        email = email,
                        nivel = nivel
                    )
                    viewModel.actualizarAlumno(alumnoActualizado)

                    alumnoEditando = null
                }
                nombre = ""
                apellidos = ""
                telefono = ""
                email = ""
                nivel = ""
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF0277BD)
            )
        ) {
            Text(
                if(alumnoEditando == null) {
                    "Guardar alumno"
                } else {
                    "Actualizar alumno"
                }
            )
        }
        alumnos.forEach { alumno ->
            TarjetaAlumno(
                alumno = alumno,
                onElimninar = {
                    viewModel.eliminarAlumno(alumno)
                },
                onEditar = {
                    alumnoEditando = alumno

                    nombre = alumno.nombre
                    apellidos = alumno.apellidos
                    telefono = alumno.telefono
                    email = alumno.email
                    nivel = alumno.nivel
                }
            )
        }
    }
}
@Composable
fun TarjetaAlumno(
    alumno: AlumnoEntity,
    onElimninar: () -> Unit,
    onEditar: () -> Unit
    ) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "${alumno.nombre} ${alumno.apellidos}"
            )

            Text(
                text = "Nivel: ${alumno.nivel}"
            )

            Text(
                text = "Teléfono: ${alumno.telefono}"
            )

            Text(
                text = "Email: ${alumno.email}"
            )
            Button(
                onClick = onElimninar
            ) {
                Text(
                    text = "Eliminar"
                )
            }
            Button(
                onClick = onEditar
            ) {
                Text(
                    text = "Editar"
                )
            }
        }
    }
}
