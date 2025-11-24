package com.yessir.name.namrvibration

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.yessir.name.namrvibration.databinding.ActivityPrivacyPolicyBinding

class PrivacyPolicyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPrivacyPolicyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPrivacyPolicyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set back button
        binding.btnAgree.setOnClickListener { finish() }

        // Set detailed privacy policy text
        binding.tvPrivacyContent.text = """
            Name Vibe — Privacy Policy
            Effective Date: November 24, 2025
            
            1. Information Collection
            Name Vibe does not collect any personal data. All input and processing happen locally on your device.
            
            2. Permissions
            - VIBRATE: Needed to provide vibration effects for the name vibration feature. No other permissions are required.
            
            3. Third-Party Services
            This app does not use analytics, ads, or external SDKs. Your usage is completely private.
            
            4. Data Security
            Since no data is transmitted or stored externally, your information is secure.
            
            5. Children’s Privacy
            No personal data is collected from children.
            
            6. Changes
            We may update this privacy policy occasionally. Updates will be reflected here with a revised effective date.
       
        """.trimIndent()
    }
}
