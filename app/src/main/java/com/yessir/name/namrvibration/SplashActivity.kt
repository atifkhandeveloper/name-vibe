package com.yessir.name.namrvibration

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.yessir.name.namrvibration.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding
    private val splashDelay = 1400L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.logo.alpha = 0f
        binding.logo.scaleX = 0.8f
        binding.logo.scaleY = 0.8f
        binding.logo.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(800).start()

        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        val firstRun = prefs.getBoolean("first_run", true)

        Handler(Looper.getMainLooper()).postDelayed({
            if (firstRun) startActivity(Intent(this, OnboardingActivity::class.java))
            else startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, splashDelay)
    }
}
