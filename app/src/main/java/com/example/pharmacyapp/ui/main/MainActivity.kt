package com.example.pharmacyapp.ui.main

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pharmacyapp.R
import com.example.pharmacyapp.data.local.AppDatabase
import com.example.pharmacyapp.data.remote.RetrofitInstance
import com.example.pharmacyapp.repository.PharmacyRepository
import com.example.pharmacyapp.ui.login.LoginActivity
import com.example.pharmacyapp.viewmodel.PharmacyViewModel
import com.example.pharmacyapp.viewmodel.PharmacyViewModelFactory
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: PharmacyViewModel
    private lateinit var adapter: PharmacyAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewPharmacies)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = PharmacyAdapter(emptyList())
        recyclerView.adapter = adapter

        val database = AppDatabase.getDatabase(this)
        val repository = PharmacyRepository(RetrofitInstance.api, database.pharmacyDao(), this)
        val factory = PharmacyViewModelFactory(repository)

        viewModel = ViewModelProvider(this, factory)[PharmacyViewModel::class.java]

        viewModel.pharmacies.observe(this) { list ->
            adapter.updateData(list)
        }

        viewModel.loadPharmacies()

        val fabLogout = findViewById<FloatingActionButton>(R.id.fabLogout)
        fabLogout.setOnClickListener {
            logoutUser()
        }
    }

    private fun logoutUser() {
        val sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        editor.clear()
        editor.apply()

        Toast.makeText(this, "Déconnexion réussie", Toast.LENGTH_SHORT).show()

        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}