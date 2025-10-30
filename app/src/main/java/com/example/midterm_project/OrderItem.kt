package com.example.midterm_project

// Represents a single item in a user's current order/cart.
data class OrderItem(
    val name: String,
    val quantity: Int,
    val price: Double
)