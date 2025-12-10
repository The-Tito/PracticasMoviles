package com.antonioselvas.examenu3.data.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.antonioselvas.examenu3.data.model.Movies


@Database(entities = [Movies::class], version = 1, exportSchema = false)
abstract class MoviesDatabase: RoomDatabase() {
    abstract fun moviesDao(): MoviesDatabaseDao
}