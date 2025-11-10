package com.antonioselvas.examen_practico.di

import android.content.Context
import androidx.room.Room
import com.antonioselvas.examen_practico.room.FormsDatabase
import com.antonioselvas.examen_practico.room.FormsDatabaseDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideFormsDatabase(@ApplicationContext context: Context): FormsDatabase {
        return Room.databaseBuilder(
                    context,
                    FormsDatabase::class.java,
                    "forms_database"
                ).fallbackToDestructiveMigration(false)
            .build()
    }

    @Provides
    @Singleton
    fun provideFormsDatabaseDao(database: FormsDatabase): FormsDatabaseDao {
        return database.formsDao()
    }
}