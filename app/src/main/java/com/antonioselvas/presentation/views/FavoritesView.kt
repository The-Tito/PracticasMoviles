package com.antonioselvas.presentation.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.antonioselvas.examenu3.components.CardComponent
import com.antonioselvas.examenu3.ui.theme.bgColor
import com.antonioselvas.presentation.viewModel.MoviesViewModel


const val FAVORITE_ROUTE = "Favoritos"


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteView(navController: NavController, viewModel: MoviesViewModel){
    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = bgColor
                ),
                title = { Text("Mis Favoritos", color = Color.White) }
            )
        }
    ) {
        FavoriteContent(it, navController, viewModel)
    }
}

@Composable
fun FavoriteContent(
    paddingValues: PaddingValues,
    navController: NavController,
    viewModel: MoviesViewModel
) {
    // 1. 🎬 Recolectar la lista de favoritos desde el ViewModel
    val favoriteMovies by viewModel.favoritesList.collectAsState()

    Column(
        Modifier
            .padding(paddingValues)
            .fillMaxSize()
            .background(color = bgColor)
    ) {
        if (favoriteMovies.isEmpty()) {
            Text(
                text = "Aún no tienes películas favoritas.",
                color = Color.White,
                modifier = Modifier.padding(16.dp)
            )
        } else {
            LazyColumn {
                items(favoriteMovies){ movie ->
                    CardComponent(
                        title = movie.title,
                        overview = movie.overview,
                        vote_average = movie.vote_average,
                        vote_count = movie.vote_count,
                        poster_path = movie.poster_path,
                        onClick = {
                            navController.navigate(DETAILS_ROUTE+"/${movie.id}")
                        },
                        onFavoriteClick = {

                            viewModel.toggleFavoriteMovie(movie.id.toInt())
                        },
                        isFavorite = true
                    )
                }
            }
        }
    }
}