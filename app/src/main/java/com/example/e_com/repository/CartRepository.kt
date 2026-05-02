package com.example.e_com.repository

import com.example.e_com.data.db.CartDao
import com.example.e_com.data.model.CartItem
import kotlinx.coroutines.flow.Flow

/**
 * Repository for shopping cart operations using Room + Flow.
 * All cart changes are automatically propagated to UI via Flow.
 */
class CartRepository(private val cartDao: CartDao) {

    val allCartItems: Flow<List<CartItem>> = cartDao.getAllCartItems()

    val cartItemCount: Flow<Int> = cartDao.getCartItemCount()

    suspend fun addToCart(cartItem: CartItem) {
        val existing = cartDao.getCartItemById(cartItem.productId)
        if (existing != null) {
            existing.quantity += 1
            cartDao.updateCartItem(existing)
        } else {
            cartDao.insertCartItem(cartItem)
        }
    }

    suspend fun removeFromCart(cartItem: CartItem) {
        cartDao.deleteCartItem(cartItem)
    }

    suspend fun updateQuantity(cartItem: CartItem) {
        cartDao.updateCartItem(cartItem)
    }

    suspend fun clearCart() {
        cartDao.clearCart()
    }

    suspend fun getCartItemById(productId: Int): CartItem? {
        return cartDao.getCartItemById(productId)
    }
}
