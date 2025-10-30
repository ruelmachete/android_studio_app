package com.example.midterm_project

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class CartItem(
    val name: String,
    val quantity: Int,
    val price: Double
) : Parcelable