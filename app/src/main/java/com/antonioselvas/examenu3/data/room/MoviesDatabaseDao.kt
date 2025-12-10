package com.antonioselvas.examenu3.data.room

import androidx.navigation.NavDeepLinkDsl
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.antonioselvas.examenu3.data.model.Movies
import kotlinx.coroutines.flow.Flow


@Dao
interface MoviesDatabaseDao {

    @Query("SELECT * FROM movies")
    fun getFavoritesMovies(): Flow<List<Movies>>

    @Query("SELECT * FROM movies WHERE id = :id")
    fun getFavoriteMoviesById(id: Long): Flow<Movies?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavoriteMovies(movie: Movies)

    @Delete
    suspend fun deleteFavoriteMovies(movie: Movies)
}