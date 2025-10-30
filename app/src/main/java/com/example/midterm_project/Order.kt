package com.example.midterm_project

// This file now holds the single, official definition for an Order.
data class Order(
    val orderId: String,
    val date: String,
    val items: String,
    val total: String
)