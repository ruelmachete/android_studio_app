package com.example.midterm_project

import java.util.Date

// Add this enum to define the possible order statuses
enum class OrderStatus {
    IN_PROGRESS,
    IN_TRANSIT,
    DELIVERED
}

data class OrderItemSummary(
    val name: String,
    val quantity: Int
)

data class OrderHistoryItem(
    val orderId: String,
    val orderDate: Date,
    val items: List<OrderItemSummary>,
    val totalPrice: Double,
    val status: OrderStatus // Add the status field
)