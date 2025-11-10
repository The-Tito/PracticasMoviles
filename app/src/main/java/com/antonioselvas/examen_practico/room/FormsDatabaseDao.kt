package com.antonioselvas.examen_practico.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.antonioselvas.examen_practico.model.Forms
import kotlinx.coroutines.flow.Flow

// interface = metodos -> Repositorio -> viewModel -> View

@Dao // Data acces observer
interface FormsDatabaseDao {

    @Query("SELECT * FROM forms")
    fun getForms(): Flow<List<Forms>>

    @Query("SELECT * FROM forms WHERE id = :id ")
    fun getFormById(id: Long): Flow<Forms>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertForm(forms: Forms)

    @Update(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updateForm(forms: Forms)

    @Delete
    suspend fun deleteForm(forms: Forms)
}