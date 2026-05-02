package com.example.e_com.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.e_com.R
import com.example.e_com.databinding.ActivityProductDetailBinding
import com.example.e_com.utils.Constants.EXTRA_PRODUCT_ID
import com.example.e_com.utils.Resource
import com.example.e_com.utils.hide
import com.example.e_com.utils.show
import com.example.e_com.utils.toast
import com.example.e_com.viewmodel.ProductDetailViewModel

/**
 * Product Detail screen showing full product info with
 * Add to Cart and Buy Now buttons.
 */
class ProductDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailBinding
    private val viewModel: ProductDetailViewModel by viewModels()
    private var productId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        productId = intent.getIntExtra(EXTRA_PRODUCT_ID, -1)
        if (productId == -1) {
            toast("Invalid product")
            finish()
            return
        }

        setupToolbar()
        observeViewModel()
        viewModel.fetchProductById(productId)
    }

    private fun setupToolbar() {
        binding.ivBack.setOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    private fun observeViewModel() {
        viewModel.product.observe(this) { state ->
            when (state) {
                is Resource.Loading -> {
                    binding.progressBar.show()
                    binding.contentLayout.hide()
                }
                is Resource.Success -> {
                    binding.progressBar.hide()
                    binding.contentLayout.show()
                    val product = state.data
                    bindProduct(product)

                    binding.btnAddToCart.setOnClickListener {
                        viewModel.addToCart(product)
                    }

                    binding.btnBuyNow.setOnClickListener {
                        viewModel.addToCart(product)
                        startActivity(Intent(this, CartActivity::class.java))
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                    toast(state.message)
                }
            }
        }

        viewModel.addToCartState.observe(this) { message ->
            toast(message)
        }
    }

    private fun bindProduct(product: com.example.e_com.data.model.Product) {
        binding.tvTitle.text = product.title
        binding.tvPrice.text = "$${String.format("%.2f", product.price)}"
        binding.tvCategory.text = product.category.replaceFirstChar { it.uppercase() }
        binding.tvDescription.text = product.description
        binding.tvRatingValue.text = "${product.rating.rate}"
        binding.tvRatingCount.text = "(${product.rating.count} reviews)"
        binding.ratingBar.rating = product.rating.rate.toFloat()

        Glide.with(this)
            .load(product.image)
            .placeholder(R.drawable.ic_placeholder)
            .into(binding.ivProduct)
    }
}
