package com.antonioselvas.examen_practico.repository

import com.antonioselvas.examen_practico.model.Forms
import com.antonioselvas.examen_practico.room.FormsDatabaseDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class FormsRepository @Inject constructor(private val formsDatabaseDao: FormsDatabaseDao) {

    suspend fun addForm(form: Forms) = formsDatabaseDao.insertForm(form)
    suspend fun updateForm(form: Forms) = formsDatabaseDao.updateForm(form)
    suspend fun deleteForm(form: Forms) = formsDatabaseDao.deleteForm(form)
    fun getAllForms(): Flow<List<Forms>> = formsDatabaseDao.getForms().flowOn(Dispatchers.IO).conflate()
    fun getByIdForm(id: Long): Flow<Forms> = formsDatabaseDao.getFormById(id).flowOn(Dispatchers.IO).conflate()


}