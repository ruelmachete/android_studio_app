package com.example.midterm_project

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

// This file now holds the single, official definition for the Adapter.
class OrderHistoryAdapter(
    private val orders: List<Order>,
    private val onItemClick: (Order) -> Unit
) : RecyclerView.Adapter<OrderHistoryAdapter.OrderViewHolder>() {

    class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val orderDate: TextView = itemView.findViewById(R.id.tvOrderDate)
        val orderItems: TextView = itemView.findViewById(R.id.tvOrderItems)
        val orderTotal: TextView = itemView.findViewById(R.id.tvOrderTotal)
        val cardView: MaterialCardView = itemView as MaterialCardView
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order_history, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = orders[position]
        holder.orderDate.text = order.date
        holder.orderItems.text = order.items
        holder.orderTotal.text = order.total
        holder.cardView.setOnClickListener {
            onItemClick(order)
        }
    }

    override fun getItemCount() = orders.size
}