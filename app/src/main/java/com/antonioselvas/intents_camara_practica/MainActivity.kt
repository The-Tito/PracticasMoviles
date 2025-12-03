package com.antonioselvas.intents_camara_practica

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.antonioselvas.intents_camara_practica.ui.theme.Intentscamara_practicaTheme
import com.antonioselvas.intents_camara_practica.viewmodels.ScannerViewModel
import com.antonioselvas.intents_camara_practica.views.CameraView
import com.antonioselvas.intents_camara_practica.views.TabsView

class MainActivity : ComponentActivity() {
    private val viewModel: ScannerViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TabsView(viewModel)
        }
    }
}
