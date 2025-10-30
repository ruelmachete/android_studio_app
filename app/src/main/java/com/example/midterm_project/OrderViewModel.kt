package com.example.midterm_project

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.map
import java.util.*

// ** UPDATED: ViewModel now takes the repository as a parameter **
class OrderViewModel(private val repository: DataRepository) : ViewModel() {

    private val _orders: MutableLiveData<List<OrderHistoryItem>>

    init {
        // ** Load history when the ViewModel is first created **
        _orders = MutableLiveData(repository.loadOrderHistory())
    }

    val orders: LiveData<List<OrderHistoryItem>> = _orders

    fun getOrderById(orderId: String): LiveData<OrderHistoryItem?> {
        return orders.map { orderList ->
            orderList.find { it.orderId == orderId }
        }
    }

    fun addOrder(cartItems: List<OrderItem>) {
        val validItems = cartItems.filter { it.quantity > 0 }
        if (validItems.isEmpty()) return

        var total = 0.0
        val itemSummaries = validItems.map {
            total += it.price * it.quantity
            OrderItemSummary(name = it.name, quantity = it.quantity)
        }

        val newOrder = OrderHistoryItem(
            orderId = UUID.randomUUID().toString(),
            orderDate = Date(),
            items = itemSummaries,
            totalPrice = total,
            status = OrderStatus.IN_PROGRESS
        )

        val currentList = _orders.value ?: emptyList()
        val newList = currentList + newOrder
        _orders.value = newList

        // ** Save the updated list to SharedPreferences **
        repository.saveOrderHistory(newList)
    }

    fun updateOrderStatus(orderId: String) {
        val currentList = _orders.value ?: return
        val updatedList = currentList.map { order ->
            if (order.orderId == orderId) {
                val nextStatus = when (order.status) {
                    OrderStatus.IN_PROGRESS -> OrderStatus.IN_TRANSIT
                    OrderStatus.IN_TRANSIT -> OrderStatus.DELIVERED
                    OrderStatus.DELIVERED -> OrderStatus.DELIVERED
                }
                order.copy(status = nextStatus)
            } else {
                order
            }
        }
        _orders.value = updatedList

        // ** Save the updated list to SharedPreferences **
        repository.saveOrderHistory(updatedList)
    }
}