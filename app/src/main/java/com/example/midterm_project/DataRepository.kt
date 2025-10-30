package com.example.midterm_project

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

// Data class for saving reservations
data class ReservationHistoryItem(
    val name: String,
    val guestCount: Int,
    val dateTime: Long // Store timestamp for easy sorting
)

class DataRepository(context: Context) {

    private val gson = Gson()
    private val prefs = context.getSharedPreferences("app_history", Context.MODE_PRIVATE)

    // --- Order History Functions ---

    fun saveOrderHistory(orders: List<OrderHistoryItem>) {
        val jsonString = gson.toJson(orders)
        prefs.edit().putString("order_history_key", jsonString).apply()
    }

    fun loadOrderHistory(): MutableList<OrderHistoryItem> {
        val jsonString = prefs.getString("order_history_key", null)
        return if (jsonString != null) {
            val type = object : TypeToken<MutableList<OrderHistoryItem>>() {}.type
            gson.fromJson(jsonString, type)
        } else {
            mutableListOf()
        }
    }

    // --- Reservation History Functions ---

    fun saveReservationHistory(reservations: List<ReservationHistoryItem>) {
        val jsonString = gson.toJson(reservations)
        prefs.edit().putString("reservation_history_key", jsonString).apply()
    }

    fun loadReservationHistory(): MutableList<ReservationHistoryItem> {
        val jsonString = prefs.getString("reservation_history_key", null)
        return if (jsonString != null) {
            val type = object : TypeToken<MutableList<ReservationHistoryItem>>() {}.type
            gson.fromJson(jsonString, type)
        } else {
            mutableListOf()
        }
    }

    fun addReservation(name: String, guestCount: Int, calendar: Calendar) {
        val currentList = loadReservationHistory()
        val newItem = ReservationHistoryItem(
            name = name,
            guestCount = guestCount,
            dateTime = calendar.timeInMillis
        )
        currentList.add(newItem)
        saveReservationHistory(currentList)
    }

    // Helper to format reservation date for display
    fun formatReservationDate(timestamp: Long): String {
        val sdf = SimpleDateFormat("EEE, MMM dd, yyyy 'at' hh:mm a", Locale.getDefault())
        return sdf.format(Date(timestamp))
    }
}