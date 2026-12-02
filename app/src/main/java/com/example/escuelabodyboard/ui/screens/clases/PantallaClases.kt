package com.example.escuelabodyboard.ui.screens.clases

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.escuelabodyboard.data.database.AppDataBase
import com.example.escuelabodyboard.viewmodel.ClaseViewModel
import com.example.escuelabodyboard.viewmodel.ClaseViewModelFactory
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.escuelabodyboard.viewmodel.MonitorViewModel
import com.example.escuelabodyboard.viewmodel.MonitorViewModelFactory
import com.example.escuelabodyboard.data.entity.MonitorEntity
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.runtime.collectAsState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Button
import com.example.escuelabodyboard.data.entity.ClaseEntity
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.contextmenu.modifier.filterTextContextMenuComponents
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedButton
import androidx.compose.ui.graphics.Color

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun pantallaClases(
    onVolverClick: () -> Unit
) {
    val context = LocalContext.current

    val database = AppDataBase.getDataBase(context)

    val factory = ClaseViewModelFactory(
        claseConsultas = database.claseConsultas()
    )

    val viewModel: ClaseViewModel = viewModel(
        factory = factory
    )

    var fecha by remember { mutableStateOf("") }
    var hora by remember { mutableStateOf("") }
    var nivel by remember { mutableStateOf("") }
    var plazasMaximas by remember { mutableStateOf("") }
    var ubicacion by remember { mutableStateOf("") }
    val monitorFactory = MonitorViewModelFactory(
        monitorConsultas = database.monitorConsultas()
    )

    val monitorViewModel: MonitorViewModel = viewModel(
        factory = monitorFactory
    )
    var monitorSeleccionado by remember {
        mutableStateOf<MonitorEntity?>(null)
    }
    var desplegado by remember {
        mutableStateOf(false)
    }
    val monitores by monitorViewModel.monitores.collectAsState(
        initial = emptyList()
    )
    val clases by viewModel.clases.collectAsState(
        initial = emptyList()
    )
    var claseEditando by remember {
        mutableStateOf<ClaseEntity?>(null)
    }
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
            text = "Clases"
        )

        OutlinedTextField(
            value = fecha,
            onValueChange = { fecha = it },
            label = { Text("Fecha (dd/mm/aaaa)") },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )


        OutlinedTextField(
            value = hora,
            onValueChange = { hora = it },
            label = { Text("Hora") },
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

        OutlinedTextField(
            value = plazasMaximas,
            onValueChange = { plazasMaximas = it },
            label = { Text("Plazas máximas") },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = ubicacion,
            onValueChange = { ubicacion = it },
            label = { Text("Ubicación") },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )
        ExposedDropdownMenuBox(
            expanded = desplegado,
            onExpandedChange = {
                desplegado = !desplegado
            }
        ) {

            OutlinedTextField(
                value = if (monitorSeleccionado == null) {
                    ""
                } else {
                    "${monitorSeleccionado!!.nombre} ${monitorSeleccionado!!.apellidos}"
                },
                onValueChange = {},
                readOnly = true,
                label = { Text("Monitor") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = desplegado
                    )
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = desplegado,
                onDismissRequest = {
                    desplegado = false
                }
            ) {

                monitores.forEach { monitor ->

                    DropdownMenuItem(
                        text = {
                            Text("${monitor.nombre} ${monitor.apellidos}")
                        },
                        onClick = {
                            monitorSeleccionado = monitor
                            desplegado = false
                        }
                    )
                }
            }
        }
        Button(
            onClick = {

                val plazas = plazasMaximas.toIntOrNull()
                val monitor = monitorSeleccionado

                if (
                    fecha.isNotBlank() &&
                    hora.isNotBlank() &&
                    nivel.isNotBlank() &&
                    plazas != null &&
                    plazas > 0 &&
                    ubicacion.isNotBlank() &&
                    monitor != null
                ) {

                    if (claseEditando == null) {

                        // Crear clase nueva
                        val nuevaClase = ClaseEntity(
                            fecha = fecha,
                            hora = hora,
                            nivel = nivel,
                            plazasMaximas = plazas,
                            ubicacion = ubicacion,
                            idMonitor = monitor.idMonitor
                        )

                        viewModel.insertarClase(nuevaClase)

                    } else {

                        // Actualizar clase existente
                        val claseActualizada = claseEditando!!.copy(
                            fecha = fecha,
                            hora = hora,
                            nivel = nivel,
                            plazasMaximas = plazas,
                            ubicacion = ubicacion,
                            idMonitor = monitor.idMonitor
                        )

                        viewModel.actualizarClase(claseActualizada)
                    }

                    // Limpiar formulario
                    fecha = ""
                    hora = ""
                    nivel = ""
                    plazasMaximas = ""
                    ubicacion = ""
                    monitorSeleccionado = null
                    claseEditando = null
                }
            }
        ) {
            Text(
                if (claseEditando == null) {
                    "Guardar clase"
                } else {
                    "Actualizar clase"
                }
            )
        }
        clases.forEach { clase ->

            val monitorClase = monitores.find {
                it.idMonitor == clase.idMonitor
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text("Fecha: ${clase.fecha}")
                    Text("Hora: ${clase.hora}")
                    Text("Nivel: ${clase.nivel}")
                    Text("Plazas máximas: ${clase.plazasMaximas}")
                    Text("Ubicación: ${clase.ubicacion}")

                    Text(
                        "Monitor: ${
                            if (monitorClase != null) {
                                "${monitorClase.nombre} ${monitorClase.apellidos}"
                            } else {
                                "Sin monitor"
                            }
                        }"
                    )
                    Button(
                        onClick = {
                            viewModel.eliminarClase(clase)
                        }
                    ) {
                        Text("Eliminar clase")
                    }
                    Button(
                        onClick = {
                            claseEditando = clase

                            fecha = clase.fecha
                            hora = clase.hora
                            nivel = clase.nivel
                            plazasMaximas = clase.plazasMaximas.toString()
                            ubicacion = clase.ubicacion

                            monitorSeleccionado = monitores.find {
                                it.idMonitor == clase.idMonitor
                            }
                        }
                    ) {
                        Text("Editar clase")
                    }
                }
            }
        }
    }
}