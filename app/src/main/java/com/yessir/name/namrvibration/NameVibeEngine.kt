package com.yessir.name.namrvibration

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import kotlin.text.iterator


import android.widget.Toast

class NameVibeEngine(private val ctx: Context) {

    private val vibrator = ctx.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator

    /** Convert name to vibration pattern (ms) */
    private fun nameToPattern(name: String): LongArray {
        val pattern = ArrayList<Long>()
        pattern.add(0L) // initial delay

        val normalized = name.lowercase().trim()
        for (ch in normalized) {
            val value = when (ch) {
                in 'a'..'z' -> (ch - 'a') + 1
                in '0'..'9' -> (ch - '0') + 1
                ' ' -> 1
                else -> ch.code % 10
            }

            val vib = 50 + value * 20L      // vibration duration
            val pause = 30 + value * 10L    // pause duration

            pattern.add(vib)
            pattern.add(pause)
        }

        // Add a final short vibration
        pattern.add(100L)
        return pattern.toLongArray()
    }

    /** Vibrate the device according to the name */
    fun vibeName(name: String) {
        if (!vibrator.hasVibrator()) {
            Toast.makeText(ctx, "Device does not support vibration", Toast.LENGTH_SHORT).show()
            return
        }

        val pattern = nameToPattern(name)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val effect = VibrationEffect.createWaveform(pattern, -1) // -1 = do not repeat
            vibrator.vibrate(effect)
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(pattern, -1)
        }
    }
}