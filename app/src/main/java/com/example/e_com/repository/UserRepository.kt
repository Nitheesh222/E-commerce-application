package com.example.e_com.repository

import com.example.e_com.data.db.UserDao
import com.example.e_com.data.model.User

/**
 * Repository for user authentication using Room database.
 * Handles signup and login logic.
 */
class UserRepository(private val userDao: UserDao) {

    suspend fun registerUser(user: User) {
        userDao.insertUser(user)
    }

    suspend fun loginUser(email: String, password: String): User? {
        return userDao.getUserByEmailAndPassword(email, password)
    }

    suspend fun isEmailRegistered(email: String): Boolean {
        return userDao.isEmailRegistered(email) > 0
    }

    suspend fun getUserByEmail(email: String): User? {
        return userDao.getUserByEmail(email)
    }
}
