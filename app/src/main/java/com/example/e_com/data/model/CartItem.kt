package com.example.e_com.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity representing an item in the shopping cart.
 * productId is unique per cart entry; quantity can be updated.
 */
@Entity(tableName = "cart_items")
data class CartItem(
    @PrimaryKey
    val productId: Int,
    val title: String,
    val price: Double,
    val image: String,
    val category: String,
    var quantity: Int = 1
)
