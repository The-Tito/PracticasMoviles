package com.antonioselvas.examen_practico.presentation.navegation


import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.*
import androidx.navigation.compose.rememberNavController
import com.antonioselvas.examen_practico.Domain.Store.StoreDarkMode
import com.antonioselvas.examen_practico.components.NavBar
import com.antonioselvas.examen_practico.presentation.views.ChangeThemeView
import com.antonioselvas.examen_practico.presentation.views.DashboardView
import com.antonioselvas.examen_practico.presentation.views.FormView
import com.antonioselvas.examen_practico.viewModels.FormsViewModel
import dagger.hilt.android.lifecycle.HiltViewModel


@Composable
fun NavManager(darkModeStore: StoreDarkMode, darkMode: Boolean, viewModel: FormsViewModel){
    val navController = rememberNavController()
    Scaffold(
        bottomBar = {
            NavBar(navController)
        }
    ) {
        NavHost(
            modifier = Modifier.padding(it),
            navController = navController,
            startDestination = "Inicio"
        ){
            composable(
                "Inicio"
            ){
                DashboardView(navController, viewModel)
            }

            composable(
                "Tema"
            ){
                ChangeThemeView(navController, darkModeStore, darkMode)
            }

            composable(
                "agregar"
            ) {

                FormView(navController, viewModel)
            }

        }
    }

}

