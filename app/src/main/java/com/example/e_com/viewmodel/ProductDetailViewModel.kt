package com.example.e_com.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.e_com.data.db.AppDatabase
import com.example.e_com.data.model.CartItem
import com.example.e_com.data.model.Product
import com.example.e_com.repository.CartRepository
import com.example.e_com.repository.ProductRepository
import com.example.e_com.utils.Resource
import kotlinx.coroutines.launch

/**
 * ViewModel for Product Detail screen.
 * Fetches single product and handles add-to-cart.
 */
class ProductDetailViewModel(application: Application) : AndroidViewModel(application) {

    private val productRepository = ProductRepository()
    private val cartRepository: CartRepository

    private val _product = MutableLiveData<Resource<Product>>()
    val product: LiveData<Resource<Product>> = _product

    private val _addToCartState = MutableLiveData<String>()
    val addToCartState: LiveData<String> = _addToCartState

    init {
        val cartDao = AppDatabase.getInstance(application).cartDao()
        cartRepository = CartRepository(cartDao)
    }

    fun fetchProductById(id: Int) {
        _product.value = Resource.Loading
        viewModelScope.launch {
            _product.value = productRepository.getProductById(id)
        }
    }

    fun addToCart(product: Product) {
        viewModelScope.launch {
            val cartItem = CartItem(
                productId = product.id,
                title = product.title,
                price = product.price,
                image = product.image,
                category = product.category,
                quantity = 1
            )
            cartRepository.addToCart(cartItem)
            _addToCartState.value = "Added to cart!"
        }
    }
}
