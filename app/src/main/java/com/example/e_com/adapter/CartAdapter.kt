package com.example.e_com.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.e_com.R
import com.example.e_com.data.model.CartItem
import com.example.e_com.databinding.ItemCartBinding

/**
 * RecyclerView adapter for cart items.
 * Supports increase/decrease quantity and remove actions.
 */
class CartAdapter(
    private val onIncrease: (CartItem) -> Unit,
    private val onDecrease: (CartItem) -> Unit,
    private val onRemove: (CartItem) -> Unit
) : ListAdapter<CartItem, CartAdapter.CartViewHolder>(DiffCallback()) {

    inner class CartViewHolder(private val binding: ItemCartBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(cartItem: CartItem) {
            binding.tvTitle.text = cartItem.title
            binding.tvPrice.text = "$${String.format("%.2f", cartItem.price)}"
            binding.tvQuantity.text = cartItem.quantity.toString()
            binding.tvCategory.text = cartItem.category.replaceFirstChar { it.uppercase() }

            Glide.with(binding.root.context)
                .load(cartItem.image)
                .placeholder(R.drawable.ic_placeholder)
                .into(binding.ivProduct)

            binding.btnIncrease.setOnClickListener { onIncrease(cartItem) }
            binding.btnDecrease.setOnClickListener { onDecrease(cartItem) }
            binding.btnRemove.setOnClickListener { onRemove(cartItem) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<CartItem>() {
        override fun areItemsTheSame(oldItem: CartItem, newItem: CartItem) =
            oldItem.productId == newItem.productId
        override fun areContentsTheSame(oldItem: CartItem, newItem: CartItem) =
            oldItem == newItem
    }
}
