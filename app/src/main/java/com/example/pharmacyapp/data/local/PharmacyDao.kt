package com.example.pharmacyapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface PharmacyDao {
    @Query("SELECT * FROM pharmacies")
    suspend fun getAllPharmacies(): List<PharmacyEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPharmacies(pharmacies: List<PharmacyEntity>)
}