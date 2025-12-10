package com.antonioselvas.examenu3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.antonioselvas.examenu3.ui.theme.ExamenU3Theme
import com.antonioselvas.presentation.viewModel.MoviesViewModel
import com.antonioselvas.presentation.navManager.NavManager
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewModel: MoviesViewModel by viewModels()
        enableEdgeToEdge()
        setContent {
            ExamenU3Theme {
                NavManager(viewModel)
            }
        }
    }
}
