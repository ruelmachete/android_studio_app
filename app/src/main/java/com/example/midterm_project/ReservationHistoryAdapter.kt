package com.example.midterm_project

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class ReservationHistoryAdapter(private val repository: DataRepository) :
    ListAdapter<ReservationHistoryItem, ReservationHistoryAdapter.ReservationViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReservationViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_reservation_history, parent, false)
        return ReservationViewHolder(view, repository)
    }

    override fun onBindViewHolder(holder: ReservationViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ReservationViewHolder(itemView: View, private val repository: DataRepository) : RecyclerView.ViewHolder(itemView) {
        private val tvDate: TextView = itemView.findViewById(R.id.tvReservationDate)
        private val tvDetails: TextView = itemView.findViewById(R.id.tvReservationDetails)

        fun bind(item: ReservationHistoryItem) {
            tvDate.text = repository.formatReservationDate(item.dateTime)
            val guestText = if (item.guestCount > 1) "guests" else "guest"
            tvDetails.text = "Reservation for ${item.name} (${item.guestCount} $guestText)"
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<ReservationHistoryItem>() {
        override fun areItemsTheSame(oldItem: ReservationHistoryItem, newItem: ReservationHistoryItem): Boolean {
            return oldItem.dateTime == newItem.dateTime && oldItem.name == newItem.name
        }
        override fun areContentsTheSame(oldItem: ReservationHistoryItem, newItem: ReservationHistoryItem): Boolean {
            return oldItem == newItem
        }
    }
}