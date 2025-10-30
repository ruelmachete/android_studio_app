package com.example.midterm_project

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// This adapter now correctly uses the OrderItem data class.
class OrderAdapter(private val orderItems: List<OrderItem>) :
    RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTextView: TextView = itemView.findViewById(R.id.textViewOrderName)
        val quantityTextView: TextView = itemView.findViewById(R.id.textViewOrderQuantity)
        val priceTextView: TextView = itemView.findViewById(R.id.textViewOrderPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)
        return OrderViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val currentItem = orderItems[position]

        // The errors are fixed because 'currentItem' is now an OrderItem
        // and has the 'name', 'quantity', and 'price' properties.
        holder.nameTextView.text = currentItem.name
        holder.quantityTextView.text = "Quantity: ${currentItem.quantity}"
        holder.priceTextView.text = "Price: ₱${"%.2f".format(currentItem.price * currentItem.quantity)}"
    }

    override fun getItemCount() = orderItems.size
}