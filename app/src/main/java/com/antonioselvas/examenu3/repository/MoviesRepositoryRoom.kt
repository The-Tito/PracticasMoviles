package com.antonioselvas.examenu3.repository

import com.antonioselvas.examenu3.data.model.Movies
import com.antonioselvas.examenu3.data.room.MoviesDatabaseDao
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.flowOn


class MoviesRepositoryRoom @Inject constructor(
    private val moviesDatabaseDao: MoviesDatabaseDao
) {

    suspend fun addFavoriteMovie(movie: Movies) = moviesDatabaseDao.insertFavoriteMovies(movie)

    suspend fun deleteFavoriteMovie(movie: Movies) = moviesDatabaseDao.deleteFavoriteMovies(movie)

    fun getAllFavoriteMovies(): Flow<List<Movies>> = moviesDatabaseDao.getFavoritesMovies().flowOn(
        Dispatchers.IO
    ).conflate()

    fun getByIdFavoriteMovie(id: Long): Flow<Movies?> = moviesDatabaseDao.getFavoriteMoviesById(id).flowOn(
        Dispatchers.IO
    ).conflate()


}