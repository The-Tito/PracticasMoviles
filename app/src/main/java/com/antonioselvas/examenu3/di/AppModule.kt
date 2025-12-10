package com.antonioselvas.examenu3.di


import android.content.Context
import androidx.room.Room
import com.antonioselvas.examenu3.data.ApiMovies
import com.antonioselvas.examenu3.data.room.MoviesDatabase
import com.antonioselvas.examenu3.data.room.MoviesDatabaseDao
import com.antonioselvas.examenu3.util.Constants.Companion.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton
import kotlin.jvm.java


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun providesRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Singleton
    @Provides
    fun providesApiMovies(retrofit: Retrofit): ApiMovies {
        return retrofit.create(ApiMovies::class.java)
    }

    @Singleton
    @Provides
    fun providesMoviesDao(moviesDatabase: MoviesDatabase): MoviesDatabaseDao{
        return moviesDatabase.moviesDao()
    }

    @Singleton
    @Provides
    fun providesMoviesDatabase(@ApplicationContext context: Context): MoviesDatabase {
        return Room.databaseBuilder(
                context,
                MoviesDatabase::class.java, "movies_db"
            ).fallbackToDestructiveMigration(false)
            .build()
    }

}