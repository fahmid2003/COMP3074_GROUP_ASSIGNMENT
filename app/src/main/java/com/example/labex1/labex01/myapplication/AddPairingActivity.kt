package com.example.labex1.labex01.myapplication

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AddPairingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_pairing)

        val btnSave = findViewById<Button>(R.id.btnSave)
        btnSave.setOnClickListener {
            finish() // return to RestaurantDetailsActivity
        }
    }
}
