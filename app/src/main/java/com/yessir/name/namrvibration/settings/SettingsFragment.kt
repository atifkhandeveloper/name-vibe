package com.yessir.name.namrvibration.settings

import android.os.Bundle
import androidx.preference.EditTextPreference
import androidx.preference.PreferenceFragmentCompat
import com.yessir.name.namrvibration.R


class SettingsFragment : PreferenceFragmentCompat() {
    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.pref_settings, rootKey)
        val intensityPref = findPreference<EditTextPreference>("vibe_intensity")
        intensityPref?.summaryProvider = EditTextPreference.SimpleSummaryProvider.getInstance()
    }
}
