package com.yessir.name.namrvibration

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.yessir.name.namrvibration.databinding.ActivityOnboardingBinding
import com.yessir.name.namrvibration.databinding.ItemOnboardBinding


data class OnboardItem(val title: String, val desc: String)

class OnboardAdapter(private val items: List<OnboardItem>) : RecyclerView.Adapter<OnboardAdapter.VH>() {
    inner class VH(private val binding: ItemOnboardBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: OnboardItem) {
            binding.title.text = item.title
            binding.desc.text = item.desc
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemOnboardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }
    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(items[position])
    override fun getItemCount(): Int = items.size
}

class OnboardingActivity : AppCompatActivity() {
    private lateinit var binding: ActivityOnboardingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val items = listOf(
            OnboardItem("Name Vibe", "Turn names into playful vibrations and share the fun."),
            OnboardItem("Customize", "Change vibration intensity and theme from settings."),
            OnboardItem("Private & Offline", "Everything stays on your device. No accounts.")
        )

        val adapter = OnboardAdapter(items)
        binding.viewPager.adapter = adapter

        binding.btnNext.setOnClickListener {
            if (binding.viewPager.currentItem < adapter.itemCount - 1) {
                binding.viewPager.currentItem = binding.viewPager.currentItem + 1
            } else {
                finishOnboarding()
            }
        }

        binding.btnSkip.setOnClickListener { finishOnboarding() }
    }

    private fun finishOnboarding() {
        getSharedPreferences("app_prefs", MODE_PRIVATE).edit().putBoolean("first_run", false).apply()
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
