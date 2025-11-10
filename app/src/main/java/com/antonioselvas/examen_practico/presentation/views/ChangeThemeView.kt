package com.antonioselvas.examen_practico.presentation.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.antonioselvas.examen_practico.Domain.Store.StoreDarkMode
import com.antonioselvas.examen_practico.components.NavBar
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChangeThemeView(navController: NavController, darkModeStore: StoreDarkMode, darkMode: Boolean){
    Scaffold(
        topBar ={
            CenterAlignedTopAppBar(
                title = {
                    Text("Cambiar tema")
                }
            )
        },

    ) {

        ChangeThemeContent(navController, it, darkModeStore, darkMode)
    }
}

@Composable
fun ChangeThemeContent(navController: NavController, paddingValues: PaddingValues, darkModeStore: StoreDarkMode, darkMode: Boolean){
    val scope = rememberCoroutineScope()
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
    ) {
        Switch(
            checked = darkMode,
            onCheckedChange = {
                scope.launch {
                    if(darkMode){
                        darkModeStore.saveDarkMode(false)
                    }else{
                        darkModeStore.saveDarkMode(true)
                    }
                }
            }
        )

    }
}

