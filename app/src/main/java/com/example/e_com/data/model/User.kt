package com.example.e_com.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity representing a registered user.
 * Used for local authentication (signup / login).
 */
@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val email: String,
    val password: String
)
