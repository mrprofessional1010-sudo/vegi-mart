package com.example.vegiemart.ui.splash

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.vegiemart.data.local.SharedPrefsManager
import com.example.vegiemart.data.repository.AuthRepository
import com.example.vegiemart.databinding.ActivitySplashBinding
import com.example.vegiemart.ui.login.LoginActivity
import com.example.vegiemart.ui.main.MainActivity

class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding
    private lateinit var authRepository: AuthRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize dependencies (Manual DI for Phase 1)
        val prefsManager = SharedPrefsManager(applicationContext)
        authRepository = AuthRepository(prefsManager)

        // Navigate after delay
        Handler(Looper.getMainLooper()).postDelayed({
            checkSession()
        }, 1500) // 1.5 second splash
    }

    private fun checkSession() {
        if (authRepository.isLoggedIn()) {
            startActivity(Intent(this, MainActivity::class.java))
        } else {
            startActivity(Intent(this, LoginActivity::class.java))
        }
        finish()
    }
}
