package com.example.careercraft.utils

import java.text.NumberFormat
import java.util.Locale
import kotlin.math.roundToLong

object DataUtils {
    fun formatDuration(duration: String?): String {
        if (duration.isNullOrEmpty()) return ""
        // duration looks like "34922s" -> parse seconds
        val seconds = duration.removeSuffix("s").toIntOrNull() ?: return ""
        val hours = seconds / 3600
        val minutes = (seconds % 3600) / 60
        return when {
            hours > 0 -> "${hours}h ${minutes}m"
            else -> "${minutes}m"
        }
    }

    fun formatDistance(meters: Int?): String {
        if (meters == null) return ""
        return if (meters >= 1000) {
            "%.1f km".format(meters / 1000.0)
        } else {
            "$meters m"
        }
    }



}