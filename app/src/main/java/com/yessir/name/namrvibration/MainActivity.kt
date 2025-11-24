package com.yessir.name.namrvibration

import com.yessir.name.namrvibration.databinding.ActivityMainBinding
import com.yessir.name.namrvibration.settings.SettingsActivity

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var engine: NameVibeEngine

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        engine = NameVibeEngine(this)

        // Vibe button
        binding.btnVibe.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            if (name.isBlank()) {
                binding.tvResult.text = "Please enter a name"
            } else {
                binding.tvResult.text = "Vibing: $name"
                engine.vibeName(name)
            }
        }

        // Share button
        binding.btnShare.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            if (name.isBlank()) {
                Toast.makeText(this, "Please enter a name to share", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val shareText = "My Name Vibe: $name"
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, shareText)
            }
            startActivity(Intent.createChooser(intent, "Share via"))
        }

        // Find Name button (Dry Codes API)
        binding.btnFindName.setOnClickListener {
            fetchRandomName()
        }
    }

    // Menu for Settings & Privacy
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.menu_settings -> startActivity(Intent(this, SettingsActivity::class.java))
            R.id.menu_privacy -> startActivity(Intent(this, PrivacyPolicyActivity::class.java))
        }
        return super.onOptionsItemSelected(item)
    }

    // Fetch random name from Dry Codes API
    private fun fetchRandomName() {
        lifecycleScope.launch {
            try {
                val retrofit = Retrofit.Builder()
                    .baseUrl("https://randomuser.me/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()

                val api = retrofit.create(RandomUserApi::class.java)
                val response = api.getRandomUser()
                if (response.results.isNotEmpty()) {
                    val user = response.results[0].name
                    val randomName = "${user.first} ${user.last}"
                    binding.etName.setText(randomName)
                    binding.tvResult.text = "Found Name: $randomName"
                    engine.vibeName(randomName)
                } else {
                    Toast.makeText(this@MainActivity, "No names found", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(this@MainActivity, "Failed to fetch name. Check your internet.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // Retrofit API interface
    interface RandomUserApi {
        @GET("api/")
        suspend fun getRandomUser(@Query("results") count: Int = 1): RandomUserResponse
    }

    // Data classes for API response
    data class RandomUserResponse(val results: List<UserResult>)
    data class UserResult(val name: UserName)
    data class UserName(val title: String, val first: String, val last: String)

}