package com.example.e_com.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.e_com.data.db.AppDatabase
import com.example.e_com.data.model.CartItem
import com.example.e_com.repository.CartRepository
import kotlinx.coroutines.launch

/**
 * ViewModel for the Cart screen.
 * Exposes cart items as LiveData (via Flow) and handles quantity/removal.
 */
class CartViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: CartRepository

    val cartItems: LiveData<List<CartItem>>
    val cartItemCount: LiveData<Int>

    private val _totalPrice = MutableLiveData<Double>()
    val totalPrice: LiveData<Double> = _totalPrice

    init {
        val cartDao = AppDatabase.getInstance(application).cartDao()
        repository = CartRepository(cartDao)
        cartItems = repository.allCartItems.asLiveData()
        cartItemCount = repository.cartItemCount.asLiveData()
    }

    fun removeFromCart(cartItem: CartItem) {
        viewModelScope.launch {
            repository.removeFromCart(cartItem)
        }
    }

    fun increaseQuantity(cartItem: CartItem) {
        viewModelScope.launch {
            cartItem.quantity += 1
            repository.updateQuantity(cartItem)
        }
    }

    fun decreaseQuantity(cartItem: CartItem) {
        viewModelScope.launch {
            if (cartItem.quantity > 1) {
                cartItem.quantity -= 1
                repository.updateQuantity(cartItem)
            } else {
                repository.removeFromCart(cartItem)
            }
        }
    }

    fun calculateTotal(items: List<CartItem>): Double {
        return items.sumOf { it.price * it.quantity }
    }

    fun clearCart() {
        viewModelScope.launch {
            repository.clearCart()
        }
    }
}
