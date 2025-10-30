package com.example.midterm_project

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class HistoryPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {

    override fun getItemCount(): Int = 2 // We have two tabs: Orders and Reservations

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> OrderHistoryFragment() // Fragment for the first tab
            1 -> ReservationHistoryFragment() // Fragment for the second tab
            else -> throw IllegalStateException("Invalid position: $position")
        }
    }
}