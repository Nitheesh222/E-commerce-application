package com.example.e_com.data.api

import com.example.e_com.data.model.Product
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Retrofit API interface for FakeStore API endpoints.
 */
interface ApiService {

    @GET("products")
    suspend fun getAllProducts(): List<Product>

    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Int): Product

    @GET("products/categories")
    suspend fun getCategories(): List<String>

    @GET("products/category/{category}")
    suspend fun getProductsByCategory(@Path("category") category: String): List<Product>
}
