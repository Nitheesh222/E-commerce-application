package com.example.e_com.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.e_com.data.db.AppDatabase
import com.example.e_com.data.model.User
import com.example.e_com.repository.UserRepository
import com.example.e_com.utils.Resource
import kotlinx.coroutines.launch

/**
 * ViewModel for Login and SignUp screens.
 * Handles user registration and authentication via Room DB.
 */
class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: UserRepository

    private val _loginState = MutableLiveData<Resource<User>>()
    val loginState: LiveData<Resource<User>> = _loginState

    private val _signupState = MutableLiveData<Resource<String>>()
    val signupState: LiveData<Resource<String>> = _signupState

    init {
        val userDao = AppDatabase.getInstance(application).userDao()
        repository = UserRepository(userDao)
    }

    fun login(email: String, password: String) {
        _loginState.value = Resource.Loading
        viewModelScope.launch {
            val user = repository.loginUser(email, password)
            if (user != null) {
                _loginState.value = Resource.Success(user)
            } else {
                _loginState.value = Resource.Error("Invalid email or password")
            }
        }
    }

    fun signUp(name: String, email: String, password: String) {
        _signupState.value = Resource.Loading
        viewModelScope.launch {
            val alreadyExists = repository.isEmailRegistered(email)
            if (alreadyExists) {
                _signupState.value = Resource.Error("Email already registered")
            } else {
                val user = User(name = name, email = email, password = password)
                repository.registerUser(user)
                _signupState.value = Resource.Success("Registration successful")
            }
        }
    }
}
