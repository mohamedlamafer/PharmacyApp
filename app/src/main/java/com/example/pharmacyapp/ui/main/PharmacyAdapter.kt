package com.example.pharmacyapp.ui.main

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.pharmacyapp.R
import com.example.pharmacyapp.data.local.PharmacyEntity

class PharmacyAdapter(private var pharmacies: List<PharmacyEntity>) :
    RecyclerView.Adapter<PharmacyAdapter.PharmacyViewHolder>() {

    class PharmacyViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvAddress: TextView = view.findViewById(R.id.tvAddress)
        val tvPhone: TextView = view.findViewById(R.id.tvPhone)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PharmacyViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pharmacy, parent, false)
        return PharmacyViewHolder(view)
    }

    override fun onBindViewHolder(holder: PharmacyViewHolder, position: Int) {
        val pharmacy = pharmacies[position]
        holder.tvName.text = pharmacy.name
        holder.tvAddress.text = pharmacy.address
        holder.tvPhone.text = pharmacy.phone
    }

    override fun getItemCount() = pharmacies.size

    fun updateData(newPharmacies: List<PharmacyEntity>) {
        this.pharmacies = newPharmacies
        notifyDataSetChanged()
    }
}