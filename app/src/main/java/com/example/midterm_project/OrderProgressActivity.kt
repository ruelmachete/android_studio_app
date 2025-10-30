package com.example.midterm_project

import android.animation.ArgbEvaluator
import android.animation.ValueAnimator
import android.graphics.Color
import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class OrderProgressActivity : AppCompatActivity() {

    private enum class OrderStage {
        PREPARING,
        IN_TRANSIT,
        DELIVERED
    }

    private var currentStage = OrderStage.PREPARING

    // UI Components
    private lateinit var ivInProgress: ImageView
    private lateinit var tvInProgress: TextView
    private lateinit var ivInTransit: ImageView
    private lateinit var tvInTransit: TextView
    private lateinit var ivDelivered: ImageView
    private lateinit var tvDelivered: TextView
    private lateinit var progressBar1: View
    private lateinit var progressBar2: View
    private lateinit var btnNextStage: Button
    private lateinit var ivRiderIcon: ImageView
    private lateinit var tvEstimatedTime: TextView
    private lateinit var tvDeliveryAddress: TextView
    private lateinit var tvOrderIdHeader: TextView

    companion object {
        const val EXTRA_ORDER_ID = "extra_order_id"

        fun newIntent(context: android.content.Context, orderId: String): android.content.Intent {
            val intent = android.content.Intent(context, OrderProgressActivity::class.java)
            intent.putExtra(EXTRA_ORDER_ID, orderId)
            return intent
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_progress)

        // Initialize Toolbar
        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        // Enable the back arrow (up button)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Track Your Order"

        // Initialize other views
        ivInProgress = findViewById(R.id.ivInProgress)
        tvInProgress = findViewById(R.id.tvInProgress)
        ivInTransit = findViewById(R.id.ivInTransit)
        tvInTransit = findViewById(R.id.tvInTransit)
        ivDelivered = findViewById(R.id.ivDelivered)
        tvDelivered = findViewById(R.id.tvDelivered)
        progressBar1 = findViewById(R.id.progress_bar_1)
        progressBar2 = findViewById(R.id.progress_bar_2)
        btnNextStage = findViewById(R.id.btnNextStage)
        ivRiderIcon = findViewById(R.id.ivRiderIcon)
        tvEstimatedTime = findViewById(R.id.tvEstimatedTime)
        tvDeliveryAddress = findViewById(R.id.tvDeliveryAddress)
        tvOrderIdHeader = findViewById(R.id.tvOrderIdHeader)

        val orderId = intent.getStringExtra(EXTRA_ORDER_ID) ?: "12345"
        tvOrderIdHeader.text = "Tracking Order #$orderId"

        updateUIForCurrentStage()

        btnNextStage.setOnClickListener {
            advanceToNextStage()
        }
    }

    // Handle clicks on the back arrow
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            onBackPressedDispatcher.onBackPressed()
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    // (The rest of your OrderProgressActivity code remains the same)
    // ... advanceToNextStage(), updateUIForCurrentStage(), etc.
    private fun advanceToNextStage() {
        currentStage = when (currentStage) {
            OrderStage.PREPARING -> OrderStage.IN_TRANSIT
            OrderStage.IN_TRANSIT -> OrderStage.DELIVERED
            OrderStage.DELIVERED -> { // Reset for simulation purposes
                currentStage = OrderStage.PREPARING
                resetUI()
                return
            }
        }
        updateUIForCurrentStage()
    }

    private fun updateUIForCurrentStage() {
        val activeColor = ContextCompat.getColor(this, R.color.colorPrimary)
        val inactiveColor = ContextCompat.getColor(this, R.color.nav_item_color_unchecked)

        when (currentStage) {
            OrderStage.PREPARING -> {
                tvEstimatedTime.text = "Estimated Delivery: 12:30 PM"
                tvDeliveryAddress.text = "123 Main Street, Anytown, USA"
                animateIconActivation(ivInProgress, tvInProgress, activeColor)
                animateRider(20f, 30f, 0L, 0f)
            }
            OrderStage.IN_TRANSIT -> {
                btnNextStage.text = "Simulate Delivered"
                animateProgressBar(progressBar1, activeColor)
                animateIconActivation(ivInTransit, tvInTransit, activeColor)
                animateRider(150f, 120f, 1500L, 360f)
            }
            OrderStage.DELIVERED -> {
                btnNextStage.text = "Start New Simulation"
                tvEstimatedTime.text = "Delivered at 12:25 PM"
                animateProgressBar(progressBar2, activeColor)
                animateIconActivation(ivDelivered, tvDelivered, activeColor)
                animateRider(260f, 80f, 1500L, 0f)
            }
        }
    }

    private fun resetUI() {
        val inactiveColor = ContextCompat.getColor(this, R.color.nav_item_color_unchecked)
        val inactiveColorFilter = PorterDuffColorFilter(inactiveColor, PorterDuff.Mode.SRC_IN)
        val inactiveProgressColor = Color.parseColor("#E0E0E0")

        ivInProgress.colorFilter = inactiveColorFilter
        tvInProgress.setTextColor(inactiveColor)
        ivInTransit.colorFilter = inactiveColorFilter
        tvInTransit.setTextColor(inactiveColor)
        ivDelivered.colorFilter = inactiveColorFilter
        tvDelivered.setTextColor(inactiveColor)

        progressBar1.setBackgroundColor(inactiveProgressColor)
        progressBar2.setBackgroundColor(inactiveProgressColor)
        btnNextStage.text = "Simulate Next Stage"

        currentStage = OrderStage.PREPARING
        updateUIForCurrentStage()
    }

    private fun animateIconActivation(icon: ImageView, text: TextView, activeColor: Int) {
        val inactiveColor = ContextCompat.getColor(this, R.color.nav_item_color_unchecked)

        val colorAnimator = ValueAnimator.ofObject(ArgbEvaluator(), inactiveColor, activeColor)
        colorAnimator.duration = 500
        colorAnimator.addUpdateListener { animator ->
            val color = animator.animatedValue as Int
            icon.colorFilter = PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN)
        }
        colorAnimator.start()

        text.setTextColor(activeColor)

        icon.animate()
            .scaleX(1.2f)
            .scaleY(1.2f)
            .setDuration(250)
            .withEndAction {
                icon.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250).start()
            }
            .start()
    }

    private fun animateProgressBar(progressBar: View, activeColor: Int) {
        val inactiveColor = Color.parseColor("#E0E0E0")
        val colorAnimator = ValueAnimator.ofObject(ArgbEvaluator(), inactiveColor, activeColor)
        colorAnimator.duration = 1000
        colorAnimator.addUpdateListener {
            progressBar.setBackgroundColor(it.animatedValue as Int)
        }
        colorAnimator.start()
    }

    private fun animateRider(transX: Float, transY: Float, duration: Long, rotation: Float) {
        ivRiderIcon.animate()
            .translationX(transX)
            .translationY(transY)
            .rotation(rotation)
            .setDuration(duration)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .start()
    }
}