package com.example.e_com.utils

import android.content.Context
import android.content.SharedPreferences
import com.example.e_com.utils.Constants.KEY_IS_LOGGED_IN
import com.example.e_com.utils.Constants.KEY_USER_EMAIL
import com.example.e_com.utils.Constants.KEY_USER_NAME
import com.example.e_com.utils.Constants.PREF_NAME

/**
 * Manages user session using SharedPreferences.
 * Stores login state, email, and display name persistently.
 */
class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun saveLoginSession(email: String, name: String) {
        prefs.edit()
            .putBoolean(KEY_IS_LOGGED_IN, true)
            .putString(KEY_USER_EMAIL, email)
            .putString(KEY_USER_NAME, name)
            .apply()
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_IS_LOGGED_IN, false)

    fun getUserEmail(): String = prefs.getString(KEY_USER_EMAIL, "") ?: ""

    fun getUserName(): String = prefs.getString(KEY_USER_NAME, "") ?: ""

    fun logout() {
        prefs.edit()
            .putBoolean(KEY_IS_LOGGED_IN, false)
            .remove(KEY_USER_EMAIL)
            .remove(KEY_USER_NAME)
            .apply()
    }
}
