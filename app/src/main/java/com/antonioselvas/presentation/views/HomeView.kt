package com.antonioselvas.presentation.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.antonioselvas.examenu3.components.CardComponent
import com.antonioselvas.examenu3.ui.theme.bgColor
import com.antonioselvas.presentation.viewModel.MoviesViewModel


const val HOME_ROUTE = "Inicio"


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(navController: NavController, viewModel: MoviesViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = bgColor
                ),
                title = { Text("Tus peliculas favoritas", color = Color.White) },
//                actions = {
//                    IconButton(
//                        onClick = {
//                            navController.navigate(SEARCH_ROUTE)
//                        }
//                    ) {
//                        Icon(
//                            imageVector = Icons.Outlined.Search,
//                            contentDescription = "search",
//                            tint = Color.White
//                        )
//                    }
//                }
            )
        }
    ) {
        HomeContent(it, navController, viewModel)
    }
}

@Composable
fun HomeContent(
    paddingValues: PaddingValues,
    navController: NavController,
    viewModel: MoviesViewModel
) {
    val movies = viewModel.movies.collectAsState()
    val favoriteMovies by viewModel.favoritesList.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    val listState = rememberLazyListState()

    val shouldLoadMore = remember(listState) {
        derivedStateOf {
            val lastVisibleItemIndex = listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
            lastVisibleItemIndex >= movies.value.size - 5 && movies.value.isNotEmpty()
        }
    }

    LaunchedEffect(shouldLoadMore.value) {
        if (shouldLoadMore.value && !isLoading) {
            viewModel.getDiscoverMovies()
        }
    }
    Column(
        Modifier
            .padding(paddingValues)
            .fillMaxSize()
            .background(color = bgColor)
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize()
        ) {
            items(movies.value){movie ->

                val isFavorite = favoriteMovies.any { it.id.toInt() == movie.id }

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
                        viewModel.toggleFavoriteMovie(movie.id)
                    },
                    isFavorite = isFavorite
                )
            }
        if (isLoading) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator(color = Color.White)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Cargando más películas...", color = Color.White)
                }
            }
        }
        }

    }
}