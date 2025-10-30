package com.example.midterm_project

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class OrderItemSummaryAdapter : ListAdapter<OrderItemSummary, OrderItemSummaryAdapter.SummaryViewHolder>(DiffCallback()) {

    // Inflates the layout from XML
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SummaryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order_summary, parent, false)
        return SummaryViewHolder(view)
    }

    // Binds data to the ViewHolder
    override fun onBindViewHolder(holder: SummaryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    // The ViewHolder now uses findViewById, which is robust
    class SummaryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvItemQuantity: TextView = itemView.findViewById(R.id.tvItemQuantity)
        private val tvItemName: TextView = itemView.findViewById(R.id.tvItemName)

        fun bind(item: OrderItemSummary) {
            tvItemQuantity.text = "${item.quantity}x"
            tvItemName.text = item.name
        }
    }

    // DiffUtil helps the RecyclerView be efficient
    class DiffCallback : DiffUtil.ItemCallback<OrderItemSummary>() {
        override fun areItemsTheSame(oldItem: OrderItemSummary, newItem: OrderItemSummary): Boolean {
            return oldItem.name == newItem.name // Assuming name is unique within an order
        }

        override fun areContentsTheSame(oldItem: OrderItemSummary, newItem: OrderItemSummary): Boolean {
            return oldItem == newItem
        }
    }
}