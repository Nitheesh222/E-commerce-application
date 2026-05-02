package com.example.e_com.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.GridLayoutManager
import com.example.e_com.adapter.ProductAdapter
import com.example.e_com.databinding.ActivityHomeBinding
import com.example.e_com.utils.Constants.EXTRA_PRODUCT_ID
import com.example.e_com.utils.Resource
import com.example.e_com.utils.SessionManager
import com.example.e_com.utils.hide
import com.example.e_com.utils.show
import com.example.e_com.utils.toast
import com.example.e_com.viewmodel.CartViewModel
import com.example.e_com.viewmodel.HomeViewModel

/**
 * Home screen showing all products in a 2-column grid.
 * Supports live search. Clicking a product opens ProductDetailActivity.
 */
class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private val homeViewModel: HomeViewModel by viewModels()
    private val cartViewModel: CartViewModel by viewModels()
    private lateinit var productAdapter: ProductAdapter
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)

        setupRecyclerView()
        setupSearchView()
        setupClickListeners()
        observeViewModels()

        binding.tvUserName.text = "Hi, ${sessionManager.getUserName().split(" ").first()} 👋"
    }

    private fun setupRecyclerView() {
        productAdapter = ProductAdapter { product ->
            val intent = Intent(this, ProductDetailActivity::class.java)
            intent.putExtra(EXTRA_PRODUCT_ID, product.id)
            startActivity(intent)
        }
        binding.rvProducts.apply {
            layoutManager = GridLayoutManager(this@HomeActivity, 2)
            adapter = productAdapter
            setHasFixedSize(true)
        }
    }

    private fun setupSearchView() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false
            override fun onQueryTextChange(newText: String?): Boolean {
                homeViewModel.searchProducts(newText ?: "")
                return true
            }
        })
    }

    private fun setupClickListeners() {
        binding.fabCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        binding.ivLogout.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Yes") { _, _ ->
                    sessionManager.logout()
                    startActivity(Intent(this, LoginActivity::class.java))
                    finishAffinity()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        binding.swipeRefresh.setOnRefreshListener {
            homeViewModel.fetchAllProducts()
        }
    }

    private fun observeViewModels() {
        homeViewModel.products.observe(this) { state ->
            when (state) {
                is Resource.Loading -> {
                    binding.progressBar.show()
                    binding.rvProducts.hide()
                    binding.tvError.hide()
                }
                is Resource.Success -> {
                    binding.progressBar.hide()
                    binding.swipeRefresh.isRefreshing = false
                    binding.rvProducts.show()
                    binding.tvError.hide()
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                    binding.swipeRefresh.isRefreshing = false
                    binding.rvProducts.hide()
                    binding.tvError.show()
                    binding.tvError.text = state.message
                    toast(state.message)
                }
            }
        }

        homeViewModel.filteredProducts.observe(this) { products ->
            productAdapter.submitList(products)
            if (products.isEmpty()) {
                binding.tvNoResult.show()
            } else {
                binding.tvNoResult.hide()
            }
        }

        cartViewModel.cartItemCount.observe(this) { count ->
            if (count > 0) {
                binding.tvCartBadge.show()
                binding.tvCartBadge.text = count.toString()
            } else {
                binding.tvCartBadge.hide()
            }
        }
    }
}
