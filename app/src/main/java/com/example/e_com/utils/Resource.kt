package com.example.e_com.utils

/**
 * A generic sealed class to wrap API/DB results with three states:
 * Loading, Success, and Error.
 */
sealed class Resource<out T> {
    object Loading : Resource<Nothing>()
    data class Success<T>(val data: T) : Resource<T>()
    data class Error(val message: String) : Resource<Nothing>()
}
