package com.antonioselvas.presentation.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.antonioselvas.examenu3.components.CardComponent
import com.antonioselvas.examenu3.ui.theme.bgColor
import com.antonioselvas.examenu3.ui.theme.bgColorCard
import com.antonioselvas.presentation.viewModel.MoviesViewModel

const val SEARCH_ROUTE = "Buscar"


@Composable
fun SearchView(navController: NavController, viewModel: MoviesViewModel) {
    Scaffold(

    ) {
        SearchContent(it, navController, viewModel)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchContent(
    paddingValues: PaddingValues,
    navController: NavController,
    viewModel: MoviesViewModel
) {

    var query by remember { mutableStateOf("") }
    var active by remember { mutableStateOf(false) }

    val searchResults by viewModel.searchResults.collectAsState()

    val favoriteMovies by viewModel.favoritesList.collectAsState()

    Column(
        Modifier
            .padding(paddingValues)
            .fillMaxSize()
            .background(bgColor),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SearchBar(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = if (active) 0.dp else 16.dp)
            ,

            query = query,
            onQueryChange = { newQuery ->
                query = newQuery
                if (newQuery.length > 2) viewModel.searchMovies(newQuery)
            },
            onSearch = { newQuery ->
                active = false
                viewModel.searchMovies(newQuery)
            },
            active = active,
            onActiveChange = { active = it },

            placeholder = { Text("Buscar películas...") },
            leadingIcon = {
                Icon(
                    Icons.Default.Search,
                    contentDescription = "Buscar"
                )
            },

            trailingIcon = {
                if (active) {
                    IconButton(onClick = {
                        if (query.isNotEmpty()) {
                            query = ""
                        } else {
                            navController.popBackStack()
                        }
                    }) {
                        Icon(
                            Icons.Outlined.Close,
                            contentDescription = "Cerrar"
                        )
                    }
                }
            }
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxWidth()
            ) {
                items(searchResults) { movie ->

                    val isFavorite = favoriteMovies.any { it.id.toInt() == movie.id }
                    CardComponent(
                        title = movie.title ?: "N/A",
                        overview = movie.overview ?: "Sin descripcion",
                        vote_average = movie.vote_average,
                        vote_count = movie.vote_count,
                        poster_path = movie.poster_path ?: "",
                        onClick = {
                            navController.navigate(DETAILS_ROUTE+"/${movie.id}")
                        },
                        onFavoriteClick = {
                            viewModel.toggleFavoriteMovie(movie.id)
                        },
                        isFavorite = isFavorite
                    )
                }

                if (searchResults.isEmpty() && query.isNotEmpty()) {
                    item {
                        Text(
                            text = "No se encontraron resultados para \"$query\"",
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}