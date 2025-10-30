package com.example.midterm_project

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class OrderFragment : Fragment() {

    // Map to hold quantities for each food item
    private val quantities = mutableMapOf(
        "Sushi" to 0,
        "Milkshake" to 0,
        "Burger" to 0,
        "Fries" to 0,
        "Pizza" to 0
    )

    private val prices = mapOf(
        "Sushi" to 12.50,
        "Milkshake" to 5.00,
        "Burger" to 8.75,
        "Fries" to 3.25,
        "Pizza" to 15.00
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_order, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup listeners for all + and - buttons
        setupQuantityControls(view, "Sushi", R.id.buttonIncreaseSushi, R.id.buttonDecreaseSushi, R.id.textViewQuantitySushi)
        setupQuantityControls(view, "Milkshake", R.id.buttonIncreaseMilkshake, R.id.buttonDecreaseMilkshake, R.id.textViewQuantityMilkshake)
        setupQuantityControls(view, "Burger", R.id.buttonIncreaseBurger, R.id.buttonDecreaseBurger, R.id.textViewQuantityBurger)
        setupQuantityControls(view, "Fries", R.id.buttonIncreaseFries, R.id.buttonDecreaseFries, R.id.textViewQuantityFries)
        setupQuantityControls(view, "Pizza", R.id.buttonIncreasePizza, R.id.buttonDecreasePizza, R.id.textViewQuantityPizza)

        val placeOrderButton: Button = view.findViewById(R.id.btnPlaceOrder)
        placeOrderButton.setOnClickListener {
            placeOrder()
        }
    }

    private fun setupQuantityControls(view: View, itemName: String, increaseId: Int, decreaseId: Int, quantityId: Int) {
        val increaseButton: Button = view.findViewById(increaseId)
        val decreaseButton: Button = view.findViewById(decreaseId)
        val quantityTextView: TextView = view.findViewById(quantityId)

        increaseButton.setOnClickListener {
            quantities[itemName] = (quantities[itemName] ?: 0) + 1
            quantityTextView.text = quantities[itemName].toString()
        }

        decreaseButton.setOnClickListener {
            val currentQuantity = quantities[itemName] ?: 0
            if (currentQuantity > 0) {
                quantities[itemName] = currentQuantity - 1
                quantityTextView.text = quantities[itemName].toString()
            }
        }
    }

    private fun placeOrder() {
        val orderItems = mutableListOf<OrderItem>()
        var total = 0.0

        for ((item, quantity) in quantities) {
            if (quantity > 0) {
                val price = prices[item] ?: 0.0
                orderItems.add(OrderItem(item, quantity, price))
                total += price * quantity
            }
        }

        if (orderItems.isEmpty()) {
            Toast.makeText(requireContext(), "Your cart is empty!", Toast.LENGTH_SHORT).show()
        } else {
            // Here, you would typically proceed to a summary or payment screen.
            // For now, we'll just show a Toast and navigate to the order progress screen.
            val totalText = "%.2f".format(total)
            Toast.makeText(requireContext(), "Order placed! Total: ₱$totalText", Toast.LENGTH_LONG).show()

            // Navigate to the OrderProgressActivity
            // We can pass a simulated order ID
            val intent = OrderProgressActivity.newIntent(requireContext(), "SIM-${System.currentTimeMillis() % 10000}")
            startActivity(intent)
        }
    }
}