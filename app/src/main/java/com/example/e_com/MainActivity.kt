package com.example.e_com

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.e_com.ui.SplashActivity

/**
 * Entry point — immediately delegates to SplashActivity.
 * Keeping this file satisfies any legacy references.
 */
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startActivity(Intent(this, SplashActivity::class.java))
        finish()
    }
}