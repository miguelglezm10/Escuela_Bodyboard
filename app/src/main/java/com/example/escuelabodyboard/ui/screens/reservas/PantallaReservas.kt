package com.example.escuelabodyboard.ui.screens.reservas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.escuelabodyboard.data.database.AppDataBase
import com.example.escuelabodyboard.data.entity.AlumnoEntity
import com.example.escuelabodyboard.data.entity.ClaseEntity
import com.example.escuelabodyboard.data.entity.ReservaEntity
import com.example.escuelabodyboard.viewmodel.AlumnoViewModel
import com.example.escuelabodyboard.viewmodel.AlumnoViewModelFactory
import com.example.escuelabodyboard.viewmodel.ClaseViewModel
import com.example.escuelabodyboard.viewmodel.ClaseViewModelFactory
import com.example.escuelabodyboard.viewmodel.ReservaViewModel
import com.example.escuelabodyboard.viewmodel.ReservaViewModelFactory
import androidx.compose.ui.platform.LocalContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun pantallaReservas(
    onVolverClick: () -> Unit
) {

    val context = LocalContext.current
    val database = remember(context) {
        AppDataBase.getDataBase(context)
    }

    val reservaViewModel: ReservaViewModel = viewModel(
        factory = ReservaViewModelFactory(database.reservaConsultas())
    )

    val alumnoViewModel: AlumnoViewModel = viewModel(
        factory = AlumnoViewModelFactory(database.alumnoConsultas())
    )

    val claseViewModel: ClaseViewModel = viewModel(
        factory = ClaseViewModelFactory(database.claseConsultas())
    )

    val reservas by reservaViewModel.reservas.collectAsState(
        initial = emptyList()
    )

    val alumnos by alumnoViewModel.alumnos.collectAsState(
        initial = emptyList()
    )

    val clases by claseViewModel.clases.collectAsState(
        initial = emptyList()
    )

    fun plazasOcupadas(idClase: Int): Int {
        return reservas.count {
            it.idClase == idClase &&
                    it.estado == "Confirmada"
        }
    }

    var alumnoSeleccionado by remember {
        mutableStateOf<AlumnoEntity?>(null)
    }

    var claseSeleccionada by remember {
        mutableStateOf<ClaseEntity?>(null)
    }

    var desplegarAlumnos by remember { mutableStateOf(false) }
    var desplegarClases by remember { mutableStateOf(false) }

    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE3F2FD))
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        OutlinedButton(
            onClick = onVolverClick
        ) {
            Text("← Volver")
        }

        Text(
            text = "Reservas",
            style = MaterialTheme.typography.headlineMedium
        )

        // Seleccionar alumno
        ExposedDropdownMenuBox(
            expanded = desplegarAlumnos,
            onExpandedChange = { desplegarAlumnos = it }
        ) {
            OutlinedTextField(
                value = alumnoSeleccionado?.let {
                    "${it.nombre} ${it.apellidos}"
                } ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("Alumno") },
                shape = RoundedCornerShape(12.dp),
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = desplegarAlumnos
                    )
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = desplegarAlumnos,
                onDismissRequest = { desplegarAlumnos = false }
            ) {
                alumnos.forEach { alumno ->
                    DropdownMenuItem(
                        text = {
                            Text("${alumno.nombre} ${alumno.apellidos}")
                        },
                        onClick = {
                            alumnoSeleccionado = alumno
                            desplegarAlumnos = false
                        }
                    )
                }
            }
        }

        // Seleccionar clase
        ExposedDropdownMenuBox(
            expanded = desplegarClases,
            onExpandedChange = { desplegarClases = it }
        ) {
            OutlinedTextField(
                value = claseSeleccionada?.let {
                    "${it.fecha} - ${it.hora} - ${it.nivel}"
                } ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("Clase") },
                shape = RoundedCornerShape(12.dp),
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = desplegarClases
                    )
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = desplegarClases,
                onDismissRequest = { desplegarClases = false }
            ) {
                clases.forEach { clase ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                "${clase.fecha} - ${clase.hora} - ${clase.nivel}"
                            )
                        },
                        onClick = {
                            claseSeleccionada = clase
                            desplegarClases = false
                        }
                    )
                }
            }
        }

        claseSeleccionada?.let { clase ->

            val ocupadas = plazasOcupadas(clase.idClase)
            val disponibles = clase.plazasMaximas - ocupadas

            Text(
                text = "Plazas disponibles: $disponibles / ${clase.plazasMaximas}"
            )
        }

        Button(
            onClick = {
                val alumno = alumnoSeleccionado
                val clase = claseSeleccionada

                if (alumno != null && clase != null) {

                    val yaReservada = reservas.any {
                        it.idAlumno == alumno.idAlumno &&
                                it.idClase == clase.idClase
                    }

                    val ocupadas = plazasOcupadas(clase.idClase)

                    if (yaReservada) {

                        mensaje = "Este alumno ya tiene una reserva para esta clase"

                    } else if (ocupadas >= clase.plazasMaximas) {

                        mensaje = "No quedan plazas disponibles para esta clase"

                    } else {

                        reservaViewModel.insertarReserva(
                            ReservaEntity(
                                idAlumno = alumno.idAlumno,
                                idClase = clase.idClase,
                                estado = "Confirmada"
                            )
                        )

                        alumnoSeleccionado = null
                        claseSeleccionada = null
                        mensaje = "Reserva guardada"
                    }

                } else {
                    mensaje = "Selecciona un alumno y una clase"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar reserva")
        }

        if (mensaje.isNotEmpty()) {
            Text(mensaje)
        }

        HorizontalDivider()

        Text(
            text = "Reservas registradas",
            style = MaterialTheme.typography.titleLarge
        )

        reservas.forEach { reserva ->

            val alumno = alumnos.find {
                it.idAlumno == reserva.idAlumno
            }

            val clase = clases.find {
                it.idClase == reserva.idClase
            }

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
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        "Alumno: ${alumno?.nombre ?: "Desconocido"} " +
                                (alumno?.apellidos ?: "")
                    )

                    Text(
                        "Clase: ${clase?.fecha ?: "Desconocida"} " +
                                "- ${clase?.hora ?: ""}"
                    )

                    Text("Estado: ${reserva.estado}")

                    Button(
                        onClick = {
                            if (reserva.estado == "Confirmada") {

                                reservaViewModel.actualizarReserva(
                                    reserva.copy(estado = "Cancelada")
                                )

                                mensaje = "Reserva cancelada"

                            } else {

                                val clase = clases.find {
                                    it.idClase == reserva.idClase
                                }

                                if (clase == null) {

                                    mensaje = "No se ha encontrado la clase"

                                } else if (
                                    plazasOcupadas(clase.idClase) >= clase.plazasMaximas
                                ) {

                                    mensaje = "No quedan plazas para confirmar esta reserva"

                                } else {

                                    reservaViewModel.actualizarReserva(
                                        reserva.copy(estado = "Confirmada")
                                    )

                                    mensaje = "Reserva confirmada"
                                }
                            }
                        }
                    ) {
                        Text(
                            if (reserva.estado == "Confirmada") {
                                "Cancelar reserva"
                            } else {
                                "Confirmar reserva"
                            }
                        )
                    }

                    Button(
                        onClick = {
                            reservaViewModel.eliminarReserva(reserva)
                        }
                    ) {
                        Text("Eliminar reserva")
                    }
                }
            }
        }
    }
}