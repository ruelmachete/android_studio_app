package com.example.midterm_project

import android.animation.ObjectAnimator
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.example.midterm_project.databinding.FragmentReservationBinding
import java.text.SimpleDateFormat
import java.util.*

class ReservationFragment : Fragment() {

    private var _binding: FragmentReservationBinding? = null
    private val binding get() = _binding!!

    private var guestCount = 1
    private val selectedCalendar: Calendar = Calendar.getInstance()

    private val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
    private val timeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())

    // Get a reference to the repository
    private val repository: DataRepository by lazy {
        (requireActivity().application as MyApplication).repository
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReservationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        updateGuestCountDisplay()
        updateDateTimeDisplay()

        binding.btnIncreaseGuests.setOnClickListener {
            if (guestCount < 20) {
                guestCount++
                updateGuestCountDisplay(animate = true)
            }
        }
        binding.btnDecreaseGuests.setOnClickListener {
            if (guestCount > 1) {
                guestCount--
                updateGuestCountDisplay(animate = true)
            }
        }

        binding.datePickerLayout.setOnClickListener { showDatePicker() }
        binding.timePickerLayout.setOnClickListener { showTimePicker() }

        binding.btnConfirmReservation.setOnClickListener { confirmReservation() }
    }

    private fun updateGuestCountDisplay(animate: Boolean = false) {
        binding.tvGuestCount.text = guestCount.toString()
        if (animate) {
            val scaleX = ObjectAnimator.ofFloat(binding.tvGuestCount, "scaleX", 0.8f, 1f)
            val scaleY = ObjectAnimator.ofFloat(binding.tvGuestCount, "scaleY", 0.8f, 1f)
            scaleX.duration = 200
            scaleY.duration = 200
            scaleX.interpolator = AccelerateDecelerateInterpolator()
            scaleY.interpolator = AccelerateDecelerateInterpolator()
            scaleX.start()
            scaleY.start()
        }
    }

    private fun updateDateTimeDisplay() {
        binding.tvSelectedDate.text = dateFormat.format(selectedCalendar.time)
        binding.tvSelectedTime.text = timeFormat.format(selectedCalendar.time)
    }

    private fun showDatePicker() {
        val c = Calendar.getInstance()
        val datePickerDialog = DatePickerDialog(
            requireContext(),
            { _, year, month, dayOfMonth ->
                selectedCalendar.set(Calendar.YEAR, year)
                selectedCalendar.set(Calendar.MONTH, month)
                selectedCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                updateDateTimeDisplay()
            },
            selectedCalendar.get(Calendar.YEAR),
            selectedCalendar.get(Calendar.MONTH),
            selectedCalendar.get(Calendar.DAY_OF_MONTH)
        )
        datePickerDialog.datePicker.minDate = c.timeInMillis
        datePickerDialog.show()
    }

    private fun showTimePicker() {
        TimePickerDialog(
            requireContext(),
            { _, hourOfDay, minute ->
                selectedCalendar.set(Calendar.HOUR_OF_DAY, hourOfDay)
                selectedCalendar.set(Calendar.MINUTE, minute)
                updateDateTimeDisplay()
            },
            selectedCalendar.get(Calendar.HOUR_OF_DAY),
            selectedCalendar.get(Calendar.MINUTE),
            false
        ).show()
    }

    private fun confirmReservation() {
        val name = binding.etReservationName.text.toString().trim()
        if (TextUtils.isEmpty(name)) {
            binding.etReservationName.error = "Name is required"
            return
        } else {
            binding.etReservationName.error = null
        }

        // SAVE the reservation using the repository
        repository.addReservation(name, guestCount, selectedCalendar)

        val confirmationMessage =
            "Thank you, $name!\n\nYour table for $guestCount guests is confirmed for:\n${binding.tvSelectedDate.text} at ${binding.tvSelectedTime.text}"

        AlertDialog.Builder(requireContext())
            .setTitle("Reservation Confirmed")
            .setMessage(confirmationMessage)
            .setPositiveButton("OK") { _, _ ->
                // Optionally clear the form after confirmation
                binding.etReservationName.text?.clear()
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}