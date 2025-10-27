package com.example.labex1.labex01.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize buttons
        val btnExplore = findViewById<Button>(R.id.btnExplore)
        val btnAddRestaurant = findViewById<Button>(R.id.btnAddRestaurant)
        val btnLeaderboard = findViewById<Button>(R.id.btnLeaderboard)

        // Explore Restaurants → HomeActivity
        btnExplore.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        // Add New Restaurent → AddRestaurantActivity
        btnAddRestaurant.setOnClickListener {
            startActivity(Intent(this, AddRestaurantActivity::class.java))
        }

        // Leaderboard placeholder → HomeActivity (change later if needed)
        btnLeaderboard.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }
    }
}
