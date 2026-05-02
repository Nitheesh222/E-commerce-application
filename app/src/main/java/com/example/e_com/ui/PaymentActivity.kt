package com.example.e_com.ui

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.e_com.databinding.ActivityPaymentBinding
import com.example.e_com.utils.hide
import com.example.e_com.utils.show
import com.example.e_com.utils.toast
import com.example.e_com.viewmodel.CartViewModel

/**
 * Payment screen with card details form.
 * On success, clears the cart and shows a success dialog then navigates home.
 */
class PaymentActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPaymentBinding
    private val cartViewModel: CartViewModel by viewModels()
    private var totalPrice: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPaymentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        totalPrice = intent.getDoubleExtra("total_price", 0.0)
        binding.tvOrderTotal.text = "Total: $${String.format("%.2f", totalPrice)}"

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.ivBack.setOnClickListener { onBackPressedDispatcher.onBackPressed() }

        binding.btnPay.setOnClickListener {
            if (validatePaymentForm()) {
                processPayment()
            }
        }
    }

    private fun validatePaymentForm(): Boolean {
        val name = binding.etCardHolder.text.toString().trim()
        val cardNumber = binding.etCardNumber.text.toString().trim()
        val expiry = binding.etExpiry.text.toString().trim()
        val cvv = binding.etCvv.text.toString().trim()

        if (name.isEmpty()) {
            binding.tilCardHolder.error = "Card holder name required"
            return false
        }
        binding.tilCardHolder.error = null

        if (cardNumber.length < 16) {
            binding.tilCardNumber.error = "Enter valid 16-digit card number"
            return false
        }
        binding.tilCardNumber.error = null

        if (expiry.isEmpty() || !expiry.matches(Regex("\\d{2}/\\d{2}"))) {
            binding.tilExpiry.error = "Enter expiry as MM/YY"
            return false
        }

        val parts = expiry.split("/")
        val month = parts[0].toIntOrNull() ?: 0
        val year = parts[1].toIntOrNull() ?: 0

        val calendar = java.util.Calendar.getInstance()
        val currentYear = calendar.get(java.util.Calendar.YEAR) % 100
        val currentMonth = calendar.get(java.util.Calendar.MONTH) + 1

        if (month !in 1..12) {
            binding.tilExpiry.error = "Invalid month"
            return false
        }

        if (year < currentYear || (year == currentYear && month < currentMonth)) {
            binding.tilExpiry.error = "Card has expired"
            return false
        }
        binding.tilExpiry.error = null

        if (cvv.length < 3) {
            binding.tilCvv.error = "Enter valid CVV"
            return false
        }
        binding.tilCvv.error = null

        return true
    }

    private fun processPayment() {
        binding.btnPay.isEnabled = false
        binding.progressBar.show()

        Handler(Looper.getMainLooper()).postDelayed({
            binding.progressBar.hide()
            cartViewModel.clearCart()
            showSuccessScreen()
        }, 2000)
    }

    private fun showSuccessScreen() {
        binding.paymentFormLayout.hide()
        binding.successLayout.show()

        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }, 3000)
    }
}
