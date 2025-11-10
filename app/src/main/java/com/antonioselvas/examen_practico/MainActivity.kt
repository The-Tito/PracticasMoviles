package com.antonioselvas.examen_practico

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import com.antonioselvas.examen_practico.Domain.Store.StoreDarkMode
import com.antonioselvas.examen_practico.presentation.navegation.NavManager
import com.antonioselvas.examen_practico.ui.theme.ExamenPracticoTheme
import com.antonioselvas.examen_practico.viewModels.FormsViewModel
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.lifecycle.HiltViewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val viewModel: FormsViewModel by viewModels()
        setContent {

            val darkModeStore = StoreDarkMode(this)
            val darkMode = darkModeStore.getDarkMode.collectAsState(initial = false)
            ExamenPracticoTheme(
                darkTheme = darkMode.value
            ) {
                NavManager(darkModeStore, darkMode.value, viewModel)
            }
        }
    }
}

