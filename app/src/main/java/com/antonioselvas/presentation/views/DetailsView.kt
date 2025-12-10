package com.antonioselvas.presentation.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.antonioselvas.examenu3.ui.theme.bgColor
import com.antonioselvas.examenu3.util.Constants.Companion.BASE_URL_IMG
import com.antonioselvas.presentation.viewModel.MoviesViewModel


const val DETAILS_ROUTE = "details"
private val BACKDROP_HEIGHT = 450.dp

@Composable
fun MovieDetailView(navController: NavController, viewModel: MoviesViewModel, id: Int?) {

    if (id != null) {
        if (viewModel.movieDetail.collectAsState().value == null || viewModel.movieDetail.collectAsState().value?.id != id) {
            viewModel.getMovieById(id)
        }
    }

    val movie = viewModel.movieDetail.collectAsState().value

    val backdropHeightPx = with(LocalDensity.current) { BACKDROP_HEIGHT.toPx() }

    val favoriteMovies by viewModel.favoritesList.collectAsState()

    val isFavorite = movie?.id?.let { movieId ->
        favoriteMovies.any { it.id.toInt() == movieId }
    } ?: false

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor)
            .verticalScroll(rememberScrollState())
    ) {
        AsyncImage(
            model = BASE_URL_IMG + "w1280" + movie?.backdrop_path ?: "",
            contentDescription = "Movie Backdrop",
            modifier = Modifier
                .fillMaxWidth()
                .height(BACKDROP_HEIGHT),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.6f)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.8f),
                        ),
                        startY = 0f,
                        endY = backdropHeightPx
                    )
                )
        )
        IconButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp)
                .statusBarsPadding()
                .background(
                    Color.Black.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(50)
                )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Retroceder",
                tint = Color.White
            )
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(BACKDROP_HEIGHT))
            Text(
                text = movie?.title ?: "",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(top = 16.dp)
            )
            Text(
                text = "Runtime: ${movie?.runtime ?: ""} min | Release Date: ${movie?.release_date ?: ""}",
                fontSize = 16.sp,
                color = Color.White.copy(alpha = 0.7f),
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatItem(label = "Vote Avg", value = movie?.vote_average.toString())
                StatItem(label = "Votes", value = movie?.vote_count.toString())
                StatItem(label = "Popularity", value = movie?.popularity.toString())
            }
            Text(
                text = movie?.overview ?: "",
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.8f),
                modifier = Modifier.padding(bottom = 24.dp)
            )
        }

        FloatingActionButton(
            onClick = {
                if (movie?.id != null) {
                viewModel.toggleFavoriteMovie(movie.id)
            }},
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = (-20).dp, y = (400).dp),
            containerColor = if (isFavorite) Color.Red else Color.LightGray,
            shape = RoundedCornerShape(50)
        ) {
            Icon(
                Icons.Filled.Favorite,
                contentDescription = "Favorite",
                tint = if (isFavorite) Color.White else Color.Black
            )
        }
    }
}

@Composable
fun StatItem(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            text = label,
            fontSize = 12.sp,
            color = Color.White.copy(alpha = 0.6f)
        )
    }
}
