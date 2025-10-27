package com.example.labex1.labex01.myapplication

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class AddRestaurantActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etAddress: EditText
    private lateinit var etPhone: EditText
    private lateinit var etDescription: EditText
    private lateinit var etTags: EditText
    private lateinit var btnSave: Button
    private lateinit var btnCancel: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_restaurent) // matches your XML

        // Initialize views
        etName = findViewById(R.id.etName)
        etAddress = findViewById(R.id.etAddress)
        etPhone = findViewById(R.id.etPhone)
        etDescription = findViewById(R.id.etDescription)
        etTags = findViewById(R.id.etTags)
        btnSave = findViewById(R.id.btnSave)
        btnCancel = findViewById(R.id.btnCancel)

        // Save button → return data to HomeActivity
        btnSave.setOnClickListener {
            val resultIntent = Intent()
            resultIntent.putExtra("name", etName.text.toString())
            resultIntent.putExtra("address", etAddress.text.toString())
            resultIntent.putExtra("phone", etPhone.text.toString())
            resultIntent.putExtra("description", etDescription.text.toString())
            resultIntent.putExtra("tags", etTags.text.toString())
            setResult(Activity.RESULT_OK, resultIntent)
            finish() // close this activity
        }

        // Cancel button → just close activity
        btnCancel.setOnClickListener {
            finish()
        }
    }
}
