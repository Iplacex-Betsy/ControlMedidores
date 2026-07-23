package com.example.controlmedidores.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.controlmedidores.viewmodel.MedicionViewModel

@Composable
fun ControlMedidoresNav(
    viewModel: MedicionViewModel
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "lista"
    ) {

        composable("lista") {

            ListaMedicionesScreen(
                viewModel = viewModel,
                navController = navController
            )
        }

        composable("formulario") {

            FormularioMedicionScreen(
                viewModel = viewModel,
                navController = navController
            )

        }
    }
}