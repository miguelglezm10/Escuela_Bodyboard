
package com.example.escuelabodyboard.ui.screens.material

import android.telephony.data.RouteSelectionDescriptor
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.escuelabodyboard.data.database.AppDataBase
import com.example.escuelabodyboard.data.entidades.MaterialEntity
import com.example.escuelabodyboard.viewmodel.MaterialViewModel
import com.example.escuelabodyboard.viewmodel.MaterialViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun pantallaMaterial(
    onVolverClick: () -> Unit
) {

    val context = LocalContext.current

    val database = remember(context) {
        AppDataBase.getDataBase(context)
    }

    val materialViewModel: MaterialViewModel = viewModel(
        factory = MaterialViewModelFactory(database.materialConsultas())
    )

    val materiales by materialViewModel.materiales.collectAsState(
        initial = emptyList()
    )

    var nombre by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("") }
    var cantidad by remember { mutableStateOf("") }
    var estado by remember { mutableStateOf("") }

    var materialEditando by remember {
        mutableStateOf<MaterialEntity?>(null)
    }

    var desplegarTipo by remember { mutableStateOf(false) }
    var desplegarEstado by remember { mutableStateOf(false) }

    var mensaje by remember { mutableStateOf("") }

    val tipos = listOf("Tabla", "Aletas", "Traje", "Otro")
    val estados = listOf("Bueno", "Regular", "Deteriorado")

    fun limpiarFormulario() {
        nombre = ""
        tipo = ""
        cantidad = ""
        estado = ""
        materialEditando = null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color(0xFFE3F2FD))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedButton(
            onClick = onVolverClick
        ) {
            Text("← Volver")
        }
        Text(
            text = "Gestión de material",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre del material") },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )

        // Seleccionar tipo
        ExposedDropdownMenuBox(
            expanded = desplegarTipo,
            onExpandedChange = { desplegarTipo = it }
        ) {
            OutlinedTextField(
                value = tipo,
                onValueChange = {},
                readOnly = true,
                label = { Text("Tipo de material") },
                shape = RoundedCornerShape(12.dp),
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = desplegarTipo
                    )
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = desplegarTipo,
                onDismissRequest = { desplegarTipo = false }
            ) {
                tipos.forEach { opcion ->
                    DropdownMenuItem(
                        text = { Text(opcion) },
                        onClick = {
                            tipo = opcion
                            desplegarTipo = false
                        }
                    )
                }
            }
        }

        OutlinedTextField(
            value = cantidad,
            onValueChange = { cantidad = it },
            label = { Text("Cantidad") },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        // Seleccionar estado
        ExposedDropdownMenuBox(
            expanded = desplegarEstado,
            onExpandedChange = { desplegarEstado = it }
        ) {
            OutlinedTextField(
                value = estado,
                onValueChange = {},
                readOnly = true,
                label = { Text("Estado del material") },
                shape = RoundedCornerShape(12.dp),
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = desplegarEstado
                    )
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = desplegarEstado,
                onDismissRequest = { desplegarEstado = false }
            ) {
                estados.forEach { opcion ->
                    DropdownMenuItem(
                        text = { Text(opcion) },
                        onClick = {
                            estado = opcion
                            desplegarEstado = false
                        }
                    )
                }
            }
        }

        // Guardar o actualizar
        Button(
            onClick = {
                val cantidadNumero = cantidad.toIntOrNull()

                if (
                    nombre.isNotBlank() &&
                    tipo.isNotBlank() &&
                    cantidadNumero != null &&
                    cantidadNumero >= 0 &&
                    estado.isNotBlank()
                ) {

                    if (materialEditando == null) {

                        val nuevoMaterial = MaterialEntity(
                            nombre = nombre,
                            tipo = tipo,
                            cantidad = cantidadNumero,
                            estado = estado
                        )

                        materialViewModel.insertarMaterial(nuevoMaterial)

                    } else {

                        val materialActualizado = materialEditando!!.copy(
                            nombre = nombre,
                            tipo = tipo,
                            cantidad = cantidadNumero,
                            estado = estado
                        )

                        materialViewModel.actualizarMaterial(materialActualizado)
                    }

                    limpiarFormulario()
                    mensaje = "Material guardado correctamente"

                } else {
                    mensaje = "Completa todos los campos correctamente"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (materialEditando == null) {
                    "Guardar material"
                } else {
                    "Actualizar material"
                }
            )
        }

        if (materialEditando != null) {
            OutlinedButton(
                onClick = {
                    limpiarFormulario()
                    mensaje = ""
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cancelar edición")
            }
        }

        if (mensaje.isNotEmpty()) {
            Text(mensaje)
        }

        HorizontalDivider()

        Text(
            text = "Inventario de material",
            style = MaterialTheme.typography.titleLarge
        )

        // Mostrar materiales guardados
        materiales.forEach { material ->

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

                    Text("Nombre: ${material.nombre}")
                    Text("Tipo: ${material.tipo}")
                    Text("Cantidad: ${material.cantidad}")
                    Text("Estado: ${material.estado}")

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        Button(
                            onClick = {
                                materialEditando = material

                                nombre = material.nombre
                                tipo = material.tipo
                                cantidad = material.cantidad.toString()
                                estado = material.estado
                            }
                        ) {
                            Text("Editar")
                        }

                        Button(
                            onClick = {
                                materialViewModel.eliminarMaterial(material)

                                if (materialEditando?.idMaterial ==
                                    material.idMaterial
                                ) {
                                    limpiarFormulario()
                                }
                            }
                        ) {
                            Text("Eliminar")
                        }
                    }
                }
            }
        }
    }
}
