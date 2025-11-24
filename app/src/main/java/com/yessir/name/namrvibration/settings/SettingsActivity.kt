package com.yessir.name.namrvibration.settings

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.yessir.name.namrvibration.databinding.ActivitySettingsBinding

class SettingsActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySettingsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Settings"

        supportFragmentManager.beginTransaction()
            .replace(binding.container.id, SettingsFragment())
            .commit()
    }

    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}
