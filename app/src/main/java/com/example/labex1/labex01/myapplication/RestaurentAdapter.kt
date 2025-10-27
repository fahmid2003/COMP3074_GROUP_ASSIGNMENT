package com.example.labex1.labex01.myapplication

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RestaurantAdapter(
    private val context: Context,
    private val restaurantList: ArrayList<Restaurant>
) : RecyclerView.Adapter<RestaurantAdapter.RestaurantViewHolder>() {

    inner class RestaurantViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvAddress: TextView = itemView.findViewById(R.id.tvAddress)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RestaurantViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_restaurent, parent, false)
        return RestaurantViewHolder(view)
    }

    override fun onBindViewHolder(holder: RestaurantViewHolder, position: Int) {
        val restaurant = restaurantList[position]
        holder.tvName.text = restaurant.name
        holder.tvAddress.text = restaurant.address

        // Click on restaurant → open details page
        holder.itemView.setOnClickListener {
            val intent = Intent(context, RestaurantDetailsActivity::class.java)
            intent.putExtra("name", restaurant.name)
            intent.putExtra("address", restaurant.address)
            intent.putExtra("phone", restaurant.phone)
            intent.putExtra("description", restaurant.description)
            intent.putExtra("tags", restaurant.tags)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = restaurantList.size
}
