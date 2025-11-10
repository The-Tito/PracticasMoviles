package com.antonioselvas.examen_practico.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.antonioselvas.examen_practico.model.Forms
import com.antonioselvas.examen_practico.repository.FormsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FormsViewModel @Inject constructor(private val repository: FormsRepository): ViewModel() {

    private val _formList = MutableStateFlow<List<Forms>>(emptyList())
    val formList = _formList.asStateFlow()

    init {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getAllForms().collect {item ->
                if (item.isNullOrEmpty()){
                    _formList.value = emptyList()
                }else{
                    _formList.value = item
                }

            }
        }
    }


    fun addForm(form: Forms) = viewModelScope.launch { repository.addForm(form) }
    fun updateForm(form: Forms) = viewModelScope.launch { repository.updateForm(form) }
    fun deleteForm(form: Forms) = viewModelScope.launch { repository.deleteForm(form) }

}