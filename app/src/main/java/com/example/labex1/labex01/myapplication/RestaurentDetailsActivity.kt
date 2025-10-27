package com.example.labex1.labex01.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RestaurantDetailsActivity : AppCompatActivity() {

    private lateinit var tvName: TextView
    private lateinit var tvAddress: TextView
    private lateinit var tvPhone: TextView
    private lateinit var tvDescription: TextView
    private lateinit var tvTags: TextView
    private lateinit var btnViewMap: Button
    private lateinit var btnAddPairing: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_restaurant_details)

        // Initialize views
        tvName = findViewById(R.id.tvName)
        tvAddress = findViewById(R.id.tvAddress)
        tvPhone = findViewById(R.id.tvPhone)
        tvDescription = findViewById(R.id.tvDescription)
        tvTags = findViewById(R.id.tvTags)
        btnViewMap = findViewById(R.id.btnViewMap)
        btnAddPairing = findViewById(R.id.btnAddPairing)

        // Get restaurant data from Intent
        val name = intent.getStringExtra("name")
        val address = intent.getStringExtra("address")
        val phone = intent.getStringExtra("phone")
        val description = intent.getStringExtra("description")
        val tags = intent.getStringExtra("tags")

        // Set data to views
        tvName.text = name
        tvAddress.text = address
        tvPhone.text = phone
        tvDescription.text = description
        tvTags.text = tags

        // Button → View on Map
        btnViewMap.setOnClickListener {
            val intent = Intent(this, MapActivity::class.java)
            intent.putExtra("name", name)
            intent.putExtra("address", address)
            startActivity(intent)
        }

        // Button → Add Pairing
        btnAddPairing.setOnClickListener {
            val intent = Intent(this, AddPairingActivity::class.java)
            intent.putExtra("restaurantName", name)
            startActivity(intent)
        }
    }
}
