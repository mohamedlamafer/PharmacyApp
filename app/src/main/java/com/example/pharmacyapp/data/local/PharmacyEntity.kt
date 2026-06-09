package com.example.pharmacyapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pharmacies")
data class PharmacyEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val address: String,
    val phone: String
)