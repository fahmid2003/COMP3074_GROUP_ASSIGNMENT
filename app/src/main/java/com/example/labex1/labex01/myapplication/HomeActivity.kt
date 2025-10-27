package com.example.labex1.labex01.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HomeActivity : AppCompatActivity() {

    private lateinit var restaurantRecyclerView: RecyclerView
    private lateinit var adapter: RestaurantAdapter
    private val restaurantList = ArrayList<Restaurant>()

    // Modern Activity Result API to receive data from AddRestaurantActivity
    private val addRestaurantLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                result.data?.let { data ->
                    // Create new Restaurant object from returned data
                    val restaurant = Restaurant(
                        data.getStringExtra("name") ?: "",
                        data.getStringExtra("address") ?: "",
                        data.getStringExtra("phone") ?: "",
                        data.getStringExtra("description") ?: "",
                        data.getStringExtra("tags") ?: ""
                    )
                    // Add to list and update RecyclerView
                    restaurantList.add(restaurant)
                    adapter.notifyDataSetChanged()
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home_restaurents)

        // Toolbar setup
        val toolbar = findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        // RecyclerView setup
        restaurantRecyclerView = findViewById(R.id.restaurantRecyclerView)
        adapter = RestaurantAdapter(this, restaurantList)
        restaurantRecyclerView.adapter = adapter
        restaurantRecyclerView.layoutManager = LinearLayoutManager(this)

        // Floating Action Button → Add Restaurant
        val fabAddRestaurant = findViewById<FloatingActionButton>(R.id.fabAddRestaurant)
        fabAddRestaurant.setOnClickListener {
            val intent = Intent(this, AddRestaurantActivity::class.java)
            addRestaurantLauncher.launch(intent)
        }
    }

    // Inflate toolbar menu
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.home_toolbar_menu, menu)
        return true
    }

    // Toolbar menu clicks
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_main_menu -> {
                startActivity(Intent(this, MainActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
