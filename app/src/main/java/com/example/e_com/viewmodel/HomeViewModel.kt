package com.example.e_com.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.e_com.data.model.Product
import com.example.e_com.repository.ProductRepository
import com.example.e_com.utils.Resource
import kotlinx.coroutines.launch

/**
 * ViewModel for the Home screen.
 * Fetches all products and supports search filtering.
 */
class HomeViewModel : ViewModel() {

    private val repository = ProductRepository()

    private val _products = MutableLiveData<Resource<List<Product>>>()
    val products: LiveData<Resource<List<Product>>> = _products

    private val _filteredProducts = MutableLiveData<List<Product>>()
    val filteredProducts: LiveData<List<Product>> = _filteredProducts

    private var allProductsList: List<Product> = emptyList()

    init {
        fetchAllProducts()
    }

    fun fetchAllProducts() {
        _products.value = Resource.Loading
        viewModelScope.launch {
            val result = repository.getAllProducts()
            _products.value = result
            if (result is Resource.Success) {
                allProductsList = result.data
                _filteredProducts.value = allProductsList
            }
        }
    }

    fun searchProducts(query: String) {
        if (query.isEmpty()) {
            _filteredProducts.value = allProductsList
        } else {
            _filteredProducts.value = allProductsList.filter {
                it.title.contains(query, ignoreCase = true) ||
                it.category.contains(query, ignoreCase = true)
            }
        }
    }
}
