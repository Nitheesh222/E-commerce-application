package com.example.e_com.repository

import com.example.e_com.data.api.RetrofitClient
import com.example.e_com.data.model.Product
import com.example.e_com.utils.Resource

/**
 * Repository for product-related API operations.
 * Wraps Retrofit calls in Resource sealed class for clean state handling.
 */
class ProductRepository {

    private val apiService = RetrofitClient.apiService

    suspend fun getAllProducts(): Resource<List<Product>> {
        return try {
            val response = apiService.getAllProducts()
            Resource.Success(response)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Unknown error occurred")
        }
    }

    suspend fun getProductById(id: Int): Resource<Product> {
        return try {
            val response = apiService.getProductById(id)
            Resource.Success(response)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Unknown error occurred")
        }
    }

    suspend fun getCategories(): Resource<List<String>> {
        return try {
            val response = apiService.getCategories()
            Resource.Success(response)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Unknown error occurred")
        }
    }
}
