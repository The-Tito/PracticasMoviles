package com.antonioselvas.examen_practico.presentation.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.antonioselvas.examen_practico.viewModels.FormsViewModel
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PersonPin
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.antonioselvas.examen_practico.R


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardView(navController: NavController, viewModel: FormsViewModel){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Dashboard")
                }
            )
        },

    ) {
        DashboardContent(navController, it, viewModel)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardContent(navController: NavController, paddingValues: PaddingValues, viewModel: FormsViewModel){
    val userList by viewModel.formList.collectAsState()
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .padding(vertical = 10.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LazyColumn {
            items(userList){ user ->
                Card(
                    modifier = Modifier
                        .padding(6.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Icon(
                            modifier = Modifier
                                .size(60.dp)
                                .padding(horizontal = 10.dp),
                            painter = painterResource(R.drawable.outline_supervised_user_circle_24),
                            contentDescription = "Usuario"
                        )
                        Column(
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                user.name,
                                fontSize = 22.sp,
                                fontWeight = Bold
                            )
                            Text(user.email)
                        }
                    }

                }
            }
        }


    }
}