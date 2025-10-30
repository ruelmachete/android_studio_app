package com.example.midterm_project

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.midterm_project.databinding.FragmentHistoryListBinding

class ReservationHistoryFragment : Fragment() {

    private var _binding: FragmentHistoryListBinding? = null
    private val binding get() = _binding!!

    private val repository: DataRepository by lazy {
        (requireActivity().application as MyApplication).repository
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHistoryListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val reservations = repository.loadReservationHistory()
        val reservationAdapter = ReservationHistoryAdapter(repository)

        binding.historyRecyclerView.apply {
            adapter = reservationAdapter
            layoutManager = LinearLayoutManager(context)
        }

        binding.tvEmptyMessage.text = "No past reservations found."

        binding.tvEmptyMessage.isVisible = reservations.isEmpty()
        binding.historyRecyclerView.isVisible = reservations.isNotEmpty()
        reservationAdapter.submitList(reservations.sortedByDescending { it.dateTime })
    }

    // Refresh the list when the user comes back to this tab
    override fun onResume() {
        super.onResume()
        if (_binding != null) {
            val reservations = repository.loadReservationHistory()
            binding.tvEmptyMessage.isVisible = reservations.isEmpty()
            binding.historyRecyclerView.isVisible = reservations.isNotEmpty()
            (binding.historyRecyclerView.adapter as? ReservationHistoryAdapter)?.submitList(reservations.sortedByDescending { it.dateTime })
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}