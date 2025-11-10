package com.antonioselvas.examen_practico.presentation.views


import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.antonioselvas.examen_practico.R
import com.antonioselvas.examen_practico.components.DownStrokeTextField
import com.antonioselvas.examen_practico.components.NavBar
import com.antonioselvas.examen_practico.model.Forms
import com.antonioselvas.examen_practico.viewModels.FormsViewModel

@OptIn(ExperimentalMaterial3Api::class)
//@Preview(showBackground = true)
@Composable
fun FormView(navController: NavController, formViewModel: FormsViewModel){
    Scaffold(
        topBar ={
            CenterAlignedTopAppBar(
                title = {
                    Text("Agregar un usuario")
                }
            )
        }
    ) {
        FormViewContent( it, formViewModel, navController)
    }
}


@Composable
fun FormViewContent(paddingValues: PaddingValues, formViewModel: FormsViewModel, navController: NavController){
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val uiColor = if(isSystemInDarkTheme()) White else Black
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            modifier = Modifier
                .width(300.dp)
                .height(300.dp),
            painter = painterResource(id = R.drawable.register),
            contentDescription = "Register"
        )
        Spacer(modifier = Modifier.height(15.dp))
        Column(
            modifier = Modifier
                .width(350.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            DownStrokeTextField(
                modifier = Modifier
                    .width(350.dp),
                modifierField = Modifier.fillMaxWidth(),
                label = "Name",
                imageVector = Icons.Default.Person,
                verticalAl = Alignment.CenterVertically,
                value = name,
                onValue = { name = it }
            )
            Spacer(modifier = Modifier.height(15.dp))
            DownStrokeTextField(
                modifier = Modifier
                    .width(350.dp),
                modifierField = Modifier.fillMaxWidth(),
                label = "Email",
                imageVector = Icons.Default.Email,
                verticalAl = Alignment.CenterVertically,
                value = email,
                onValue = { email = it }

            )
            Spacer(modifier = Modifier.height(15.dp))
            DownStrokeTextField(
                modifier = Modifier
                    .width(350.dp),
                modifierField = Modifier.fillMaxWidth(),
                label = "Password",
                imageVector = Icons.Default.Lock,
                verticalAl = Alignment.CenterVertically,
                value = password,
                onValue = { password = it }

            )
            Spacer(modifier = Modifier.height(15.dp))
            Button(
                modifier = Modifier
                    .fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                onClick = {
                    formViewModel.addForm(
                        Forms(
                            name = name,
                            email = email,
                            password = password
                        )
                    )
                    name = ""
                    email = ""
                    password = ""
                    navController.navigate("Inicio")
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue

                )
            ) {
                Text("Guardar", color = White)
            }
        }



    }
}