package com.example.e_com.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.e_com.adapter.CartAdapter
import com.example.e_com.databinding.ActivityCartBinding
import com.example.e_com.utils.hide
import com.example.e_com.utils.show
import com.example.e_com.viewmodel.CartViewModel

/**
 * Cart screen showing all cart items with quantity controls.
 * Displays total price and navigates to PaymentActivity on checkout.
 */
class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private val viewModel: CartViewModel by viewModels()
    private lateinit var cartAdapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupClickListeners()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(
            onIncrease = { viewModel.increaseQuantity(it) },
            onDecrease = { viewModel.decreaseQuantity(it) },
            onRemove = { viewModel.removeFromCart(it) }
        )
        binding.rvCartItems.apply {
            layoutManager = androidx.recyclerview.widget.LinearLayoutManager(this@CartActivity)
            adapter = cartAdapter
        }
    }

    private fun setupClickListeners() {
        binding.ivBack.setOnClickListener { onBackPressedDispatcher.onBackPressed() }

        binding.btnCheckout.setOnClickListener {
            val intent = Intent(this, PaymentActivity::class.java)
            intent.putExtra("total_price", viewModel.calculateTotal(cartAdapter.currentList))
            startActivity(intent)
        }
    }

    private fun observeViewModel() {
        viewModel.cartItems.observe(this) { items ->
            cartAdapter.submitList(items)
            if (items.isEmpty()) {
                binding.emptyLayout.show()
                binding.checkoutLayout.hide()
                binding.rvCartItems.hide()
            } else {
                binding.emptyLayout.hide()
                binding.checkoutLayout.show()
                binding.rvCartItems.show()
                val total = viewModel.calculateTotal(items)
                val tax = total * 0.15
                binding.tvSubtotal.text = "$${String.format("%.2f", total)}"
                binding.tvTax.text = "$${String.format("%.2f", tax)}"
                binding.tvTotal.text = "$${String.format("%.2f", total + tax)}"
            }
        }
    }
}
