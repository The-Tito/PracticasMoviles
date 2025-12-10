package com.antonioselvas.examenu3.model

data class MoviesModel(
    val page: Int,
    val results: List<MovieLists>
)

data class MovieLists(
    val backdrop_path: String,
    val id: Int,
    val original_title: String,
    val overview: String,
    val popularity: Double,
    val poster_path: String,
    val release_date: String,
    val title: String,
    val vote_average: Double,
    val vote_count: Int
)

data class MovieDetail(
    val id: Int? = null,
    val title: String,
    val overview: String,
    val vote_average: Double,
    val vote_count: Int,
    val backdrop_path: String,
    val poster_path: String,
    val popularity: Double,
    val runtime: Int,
    val release_date: String,
)