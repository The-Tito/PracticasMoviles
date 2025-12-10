package com.antonioselvas.examenu3.repository

import android.util.Log
import androidx.compose.ui.res.painterResource
import com.antonioselvas.examenu3.data.ApiMovies
import com.antonioselvas.examenu3.model.MovieDetail
import com.antonioselvas.examenu3.model.MovieLists
import com.antonioselvas.examenu3.model.MoviesModel
import com.antonioselvas.examenu3.util.Constants.Companion.TOKEN
import javax.inject.Inject

class MoviesRepository @Inject constructor(
    private val apiMovies: ApiMovies
) {

    suspend fun getDiscoverMovies(page: Int): List<MovieLists>? {
        return try {
            val response: MoviesModel = apiMovies.getDiscoverMovies(
                token = "Bearer ${TOKEN}",
                page = page
            )
            response.results
        }catch (e: Exception){
            e.printStackTrace()
            null
        }
    }

    suspend fun getMovieById(movie_id: Int): MovieDetail? {
        return try {
            val response: MovieDetail = apiMovies.getMovieById(
                token = "Bearer ${TOKEN}",
                movie_id = movie_id)
            Log.e("Repo", response.toString())
            response
        }catch (e: Exception){
            e.printStackTrace()
            null
        }
    }

    suspend fun getMoviesBySearch(query: String): List<MovieLists>?{
        return try {
            val response: MoviesModel = apiMovies.getMoviesBySearch(
                token = "Bearer ${TOKEN}",
                search = query
            )

            response.results
        }catch (e: Exception){
            e.printStackTrace()
            null
        }
    }

}