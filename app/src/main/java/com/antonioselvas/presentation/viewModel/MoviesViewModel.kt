package com.antonioselvas.presentation.viewModel

import androidx.compose.ui.geometry.Rect
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import coil.util.CoilUtils.result
import com.antonioselvas.examenu3.data.model.Movies
import com.antonioselvas.examenu3.model.MovieDetail
import com.antonioselvas.examenu3.model.MovieLists
import com.antonioselvas.examenu3.repository.MoviesRepository
import com.antonioselvas.examenu3.repository.MoviesRepositoryRoom
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject


@HiltViewModel
class MoviesViewModel @Inject constructor(
    private val repo: MoviesRepository,
    private val repositoryRoom: MoviesRepositoryRoom
): ViewModel() {

    private val _movies = MutableStateFlow<List<MovieLists>>(emptyList())
    val movies = _movies.asStateFlow()

    private val _movieDetail = MutableStateFlow<MovieDetail?>(null)
    val movieDetail: StateFlow<MovieDetail?> = _movieDetail.asStateFlow()

    private val _searchResults = MutableStateFlow<List<MovieLists>>(emptyList())
    val searchResults: StateFlow<List<MovieLists>> = _searchResults.asStateFlow()

    private val _favoritesList = MutableStateFlow<List<Movies>>(emptyList())
    val favoritesList: StateFlow<List<Movies>> = _favoritesList.asStateFlow()

    private var currentPage = 1
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        getDiscoverMovies()
        getAllFavoriteMovies()
    }


    fun getDiscoverMovies(){
        if (_isLoading.value) return

        viewModelScope.launch {
            _isLoading.value = true
            try {
                val result = repo.getDiscoverMovies(currentPage)

                withContext(Dispatchers.IO){
                    if (!result.isNullOrEmpty()){
                        _movies.value = _movies.value + result
                        currentPage++
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }
    fun getMovieById(movie_id: Int?){
        viewModelScope.launch {
            withContext(Dispatchers.IO){
                if (movie_id != null){
                val result = repo.getMovieById(movie_id)

                _movieDetail.value = result
                }else{
                    return@withContext
                }
            }
        }
    }
    fun searchMovies(query: String) {
        if (query.isBlank()) {
            _searchResults.value = emptyList()
            return
        }

        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                val results = repo.getMoviesBySearch(query)
                _searchResults.value = results ?: emptyList()
            }
        }
    }


    fun getAllFavoriteMovies() = viewModelScope.launch(Dispatchers.IO) {
        repositoryRoom.getAllFavoriteMovies().collect { it ->
            if (it.isNullOrEmpty()){
                _favoritesList.value = emptyList()
            }else{
                _favoritesList.value = it
            }
        }
    }
    fun addFavoriteMovie(movie: Movies)= viewModelScope.launch { repositoryRoom.addFavoriteMovie(movie) }
    fun deleteFavoriteMovie(movie: Movies)= viewModelScope.launch { repositoryRoom.deleteFavoriteMovie(movie) }

    fun toggleFavoriteMovie(movieId: Int) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {

                val existingFavorite = repositoryRoom.getByIdFavoriteMovie(movieId.toLong()).firstOrNull()

                if (existingFavorite != null) {

                    repositoryRoom.deleteFavoriteMovie(existingFavorite)
                } else {
                    val detail = repo.getMovieById(movieId)

                    if (detail != null && detail.id != null) {

                        val movieToSave = Movies(
                            id = detail.id.toLong(),
                            title = detail.title,
                            overview = detail.overview,
                            vote_average = detail.vote_average,
                            vote_count = detail.vote_count,
                            backdrop_path = detail.backdrop_path,
                            poster_path = detail.poster_path,
                            popularity = detail.popularity,
                            runtime = detail.runtime,
                            release_date = detail.release_date
                        )

                        repositoryRoom.addFavoriteMovie(movieToSave)
                    }
                }
            }
        }
    }

    fun isFavorite(movieId: Int): Boolean {
        return _favoritesList.value.any { it.id.toInt() == movieId }
    }
}