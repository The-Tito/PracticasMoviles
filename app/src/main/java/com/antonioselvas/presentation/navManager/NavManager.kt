package com.antonioselvas.presentation.navManager

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.antonioselvas.examen_practico.components.NavBar
import com.antonioselvas.presentation.viewModel.MoviesViewModel
import com.antonioselvas.presentation.views.DETAILS_ROUTE
import com.antonioselvas.presentation.views.FAVORITE_ROUTE
import com.antonioselvas.presentation.views.FavoriteView
import com.antonioselvas.presentation.views.HOME_ROUTE
import com.antonioselvas.presentation.views.HomeView
import com.antonioselvas.presentation.views.MovieDetailView
import com.antonioselvas.presentation.views.SEARCH_ROUTE
import com.antonioselvas.presentation.views.SearchView
import kotlin.collections.listOf


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun NavManager(viewModel: MoviesViewModel) {

    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavBar(
                navController
            )
        }
    ) {
    NavHost(
        navController = navController,
        startDestination = HOME_ROUTE
    ) {
        composable(HOME_ROUTE) { HomeView(navController, viewModel) }

        composable(
            DETAILS_ROUTE+"/{id}",
            arguments = listOf(
                navArgument(name = "id") {
                    type = NavType.IntType
                }
            )
        ) {backstackEntry ->
            val id = backstackEntry.arguments?.getInt("id")
            MovieDetailView(navController,viewModel,id)
        }

        composable( SEARCH_ROUTE ) { SearchView(navController,viewModel) }

        composable(FAVORITE_ROUTE ) { FavoriteView(navController, viewModel) }

    }
    }
}