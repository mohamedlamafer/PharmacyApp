package com.example.pharmacyapp.data.remote

import com.example.pharmacyapp.data.local.PharmacyEntity
import retrofit2.http.GET

interface ApiService {
    @GET("pharmacies")
    suspend fun getPharmacies(): List<PharmacyEntity>
}