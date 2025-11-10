package com.antonioselvas.examen_practico.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.antonioselvas.examen_practico.model.Forms


@Database(entities = [
    Forms::class
], version = 1, exportSchema = false)
abstract class FormsDatabase: RoomDatabase() {
    abstract fun formsDao(): FormsDatabaseDao
}