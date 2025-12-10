package com.antonioselvas.examenu3.data

import android.icu.text.StringSearch
import androidx.room.Query
import com.antonioselvas.examenu3.model.MovieDetail
import com.antonioselvas.examenu3.model.MoviesModel
import com.antonioselvas.examenu3.util.Constants.Companion.ENDPOINT_DETAILS
import com.antonioselvas.examenu3.util.Constants.Companion.ENDPOINT_DISCOVER
import com.antonioselvas.examenu3.util.Constants.Companion.ENDPOINT_SEARCH
import okhttp3.Response
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path

interface ApiMovies {

    @GET(ENDPOINT_DISCOVER)
    suspend fun getDiscoverMovies(
        @Header("Authorization") token: String,
        @retrofit2.http.Query("page") page: Int
    ): MoviesModel

    @GET(ENDPOINT_DETAILS+"/{movie_id}")
    suspend fun getMovieById(@Header("Authorization") token: String, @Path("movie_id") movie_id: Int): MovieDetail

    @GET(ENDPOINT_SEARCH)
    suspend fun getMoviesBySearch(@Header("Authorization") token: String, @retrofit2.http.Query("query") search: String): MoviesModel
}