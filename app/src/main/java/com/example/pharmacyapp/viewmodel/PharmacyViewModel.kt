package com.example.pharmacyapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pharmacyapp.data.local.PharmacyEntity
import com.example.pharmacyapp.repository.PharmacyRepository
import kotlinx.coroutines.launch

class PharmacyViewModel(private val repository: PharmacyRepository) : ViewModel() {

    private val _pharmacies = MutableLiveData<List<PharmacyEntity>>()
    val pharmacies: LiveData<List<PharmacyEntity>> get() = _pharmacies

    fun loadPharmacies() {
        viewModelScope.launch {
            val data = repository.getPharmacies()
            _pharmacies.postValue(data)
        }
    }
}