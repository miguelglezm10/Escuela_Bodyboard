package com.example.escuelabodyboard.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.escuelabodyboard.ui.screens.alumnos.pantallaAlumnos
import com.example.escuelabodyboard.ui.screens.clases.pantallaClases
import com.example.escuelabodyboard.ui.screens.inicio.PantallaInicio
import com.example.escuelabodyboard.ui.screens.material.pantallaMaterial
import com.example.escuelabodyboard.ui.screens.material.pantallaMaterial
import com.example.escuelabodyboard.ui.screens.monitores.pantallaMonitores
import com.example.escuelabodyboard.ui.screens.reservas.pantallaReservas

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "inicio"
    ) {

        composable("inicio") {

            PantallaInicio(
                onClasesClick = {
                    navController.navigate("clases")
                },
                 onAlumnosClick =  {
                    navController.navigate("alumnos")
                },
                onMaterialClick = {
                    navController.navigate("material")
                },
                onReservasClick = {
                    navController.navigate("reservas")
                },
                onMonitoresClick = {
                    navController.navigate("monitores")
                }
            )
        }

        composable("clases") {
            pantallaClases(
                onVolverClick = {
                    navController.popBackStack()
                }
            )
        }
        composable ("alumnos"){
            pantallaAlumnos(
                onVolverClick = {
                    navController.popBackStack()
                }
            )
        }
        composable ("material"){
            pantallaMaterial(
                onVolverClick = {
                    navController.popBackStack()
                }
            )
        }
        composable("reservas") {
            pantallaReservas(
                onVolverClick = {
                    navController.popBackStack()
                }
            )
        }
        composable ("monitores"){
            pantallaMonitores(
                onVolverClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}