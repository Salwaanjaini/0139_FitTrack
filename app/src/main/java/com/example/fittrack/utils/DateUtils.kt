package com.example.fittrack.utils

import java.text.SimpleDateFormat
import java.util.Locale

object DateUtils {

    fun formatToIndonesianDate(rawDate: String?): String {
        if (rawDate.isNullOrBlank()) return "-"

        val cleanDate = rawDate.split("T").firstOrNull()?.trim() ?: rawDate.trim()

        val inputFormats = arrayOf(
            SimpleDateFormat("yyyy-MM-dd", Locale.US),
            SimpleDateFormat("dd/MM/yyyy", Locale.US),
            SimpleDateFormat("yyyy/MM/dd", Locale.US)
        )

        val idLocale = Locale.forLanguageTag("id-ID")

        for (format in inputFormats) {
            try {
                format.isLenient = false
                val parsed = format.parse(cleanDate)
                if (parsed != null) {
                    val outputFormat = SimpleDateFormat("d MMMM yyyy", idLocale)
                    return outputFormat.format(parsed)
                }
            } catch (_: Exception) {
            }
        }

        return rawDate
    }

    fun formatTimeWithWib(rawTime: String?): String {
        if (rawTime.isNullOrBlank()) return "-"
        val cleanTime = rawTime.take(5)
        return "$cleanTime WIB"
    }
}
