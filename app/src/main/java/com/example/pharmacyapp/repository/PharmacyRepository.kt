package com.example.pharmacyapp.repository

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.example.pharmacyapp.data.local.PharmacyDao
import com.example.pharmacyapp.data.local.PharmacyEntity
import com.example.pharmacyapp.data.remote.ApiService

class PharmacyRepository(
    private val apiService: ApiService,
    private val pharmacyDao: PharmacyDao,
    private val context: Context
) {
    suspend fun getPharmacies(): List<PharmacyEntity> {
        return if (isInternetAvailable(context)) {
            try {
                val remoteData = apiService.getPharmacies()
                pharmacyDao.insertPharmacies(remoteData)
                remoteData
            } catch (e: Exception) {
                pharmacyDao.getAllPharmacies()
            }
        } else {
            pharmacyDao.getAllPharmacies()
        }
    }
    private fun isInternetAvailable(context: Context): Boolean {
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val activeNetwork = connectivityManager.getNetworkCapabilities(network) ?: return false
        return when {
            activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> true
            activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> true
            else -> false
        }
    }
}