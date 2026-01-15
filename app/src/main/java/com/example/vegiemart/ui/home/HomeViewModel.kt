package com.example.vegiemart.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vegiemart.data.model.Vegetable
import com.example.vegiemart.data.repository.VegetableRepository
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private val repository = VegetableRepository()

    private val _vegetables = MutableLiveData<List<Vegetable>>()
    val vegetables: LiveData<List<Vegetable>> = _vegetables

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    init {
        loadVegetables()
    }

    fun loadVegetables() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            val result = repository.getVegetables()
            
            _isLoading.value = false
            result.onSuccess {
                _vegetables.value = it
            }.onFailure {
                _error.value = "Failed to load vegetables"
            }
        }
    }
}
