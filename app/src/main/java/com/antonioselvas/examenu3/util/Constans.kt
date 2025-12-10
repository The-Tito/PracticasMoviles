package com.antonioselvas.examenu3.util

class Constants {

    companion object {
        const val BASE_URL = "https://api.themoviedb.org/3/"
        const val BASE_URL_IMG = "https://image.tmdb.org/t/p/"
        const val ENDPOINT_DETAILS = "movie"
        const val ENDPOINT_SEARCH = "search/movie"
        const val ENDPOINT_DISCOVER = "discover/movie?include_adult=false&include_video=false&language=en-US&page=1&sort_by=popularity.desc"
        const val TOKEN =
            "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiIzNGEwMzljMTMzNDc1ZTdhNzU5ZGE1YjJiNjU1ZGExNSIsIm5iZiI6MTc2NTIyNzEwOC4yNDk5OTk4LCJzdWIiOiI2OTM3M2E2NDAyMGUzM2YwZjYzY2U0NTQiLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.LLvjduIFpJN4tJGd46J9Wvb89XmS9kkUGr1OxeMEaw0"
    }
}