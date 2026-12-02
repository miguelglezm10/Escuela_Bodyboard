package com.example.escuelabodyboard.ui.screens.monitores

import android.widget.Button
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.escuelabodyboard.data.database.AppDataBase
import com.example.escuelabodyboard.viewmodel.MonitorViewModelFactory
import com.example.escuelabodyboard.viewmodel.MonitorViewModel
import com.example.escuelabodyboard.data.consultas.MonitorConsultas
import com.example.escuelabodyboard.data.entity.MonitorEntity
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.ui.graphics.Color


@Composable
fun pantallaMonitores(
    onVolverClick: () -> Unit
) {
    val context = LocalContext.current
    val database = AppDataBase.getDataBase(context)
    val factory = MonitorViewModelFactory(
        database.monitorConsultas()
    )
    val viewModel: MonitorViewModel = viewModel (
        factory = factory
    )
    var monitorEditando by remember {
        mutableStateOf<MonitorEntity?>(null)
    }
    val monitor by viewModel.monitores.collectAsState(initial = emptyList())
    var nombre by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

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
            text = "Monitores",
            style = MaterialTheme.typography.titleLarge
        )
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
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

        Button(
            onClick = {
                if (monitorEditando == null) {
                    val monitor = MonitorEntity(
                        nombre = nombre,
                        apellidos = apellidos,
                        telefono = telefono,
                        email = email
                    )

                    viewModel.insertarMonitor(monitor)
                } else {
                    val monitorActualizado = monitorEditando!!.copy(
                        nombre = nombre,
                        apellidos = apellidos,
                        telefono = telefono,
                        email = email
                    )
                    viewModel.actualizarMonitor(monitorActualizado)

                    monitorEditando = null
                }
                nombre = ""
                apellidos = ""
                telefono = ""
                email = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (monitorEditando == null) {
                    "Guardar monitor"
                } else {
                    "Actualizar monitor"
                }
            )
        }
        monitor.forEach { monitor ->
            TarjetaMonitor(
                monitor = monitor,
                onElimninar = {
                    viewModel.eliminarMonitor(monitor)
                },
                onEditar = {
                    monitorEditando = monitor

                    nombre = monitor.nombre
                    apellidos = monitor.apellidos
                    telefono = monitor.telefono
                    email = monitor.email
                }
            )
        }
    }
}
@Composable
fun TarjetaMonitor(
    monitor: MonitorEntity,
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
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "${monitor.nombre} ${monitor.apellidos}"
            )

            Text(
                text = "Teléfono: ${monitor.telefono}"
            )

            Text(
                text = "Email: ${monitor.email}"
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
