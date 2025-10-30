package com.example.midterm_project

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

// NOTE: The duplicate data class and adapter have been removed from this file.
// They now live in Order.kt and OrderHistoryAdapter.kt respectively.

class OrderHistoryFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_history_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val historyRecyclerView: RecyclerView = view.findViewById(R.id.historyRecyclerView)
        val emptyMessage: TextView = view.findViewById(R.id.tvEmptyMessage)

        // Create some fake data using the Order class from Order.kt
        val orders = listOf(
            Order("54321", "Mon, May 27, 2024", "• 1 x Burger\n• 1 x Fries", "Total: ₱12.00"),
            Order("54322", "Tue, May 28, 2024", "• 2 x Pizza\n• 1 x Milkshake", "Total: ₱35.00"),
            Order("54323", "Tue, May 28, 2024", "• 3 x Sushi", "Total: ₱37.50")
        )

        if (orders.isEmpty()) {
            emptyMessage.visibility = View.VISIBLE
            historyRecyclerView.visibility = View.GONE
        } else {
            emptyMessage.visibility = View.GONE
            historyRecyclerView.visibility = View.VISIBLE
            historyRecyclerView.layoutManager = LinearLayoutManager(requireContext())
            // Use the OrderHistoryAdapter from OrderHistoryAdapter.kt
            historyRecyclerView.adapter = OrderHistoryAdapter(orders) { order ->
                val intent = OrderProgressActivity.newIntent(requireContext(), order.orderId)
                startActivity(intent)
            }
        }
    }
}