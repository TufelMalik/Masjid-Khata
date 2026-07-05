package com.techquantum.masjidkhata.utils

import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

// Indian number formatting: 1,42,850 NOT 142,850
fun formatIndianAmount(amount: Double): String {
    val format = NumberFormat.getInstance(Locale("en", "IN"))
    format.minimumFractionDigits = 0
    format.maximumFractionDigits = 2
    return "₹ ${format.format(amount)}"
}

// Month start and end epoch millis
fun getMonthStartMs(year: Int, month: Int): Long {
    val calendar = Calendar.getInstance()
    calendar.set(year, month, 1, 0, 0, 0)
    calendar.set(Calendar.MILLISECOND, 0)
    return calendar.timeInMillis
}

fun getMonthEndMs(year: Int, month: Int): Long {
    val calendar = Calendar.getInstance()
    calendar.set(year, month, 1, 23, 59, 59)
    calendar.set(Calendar.MILLISECOND, 999)
    calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH))
    return calendar.timeInMillis
}

// Format epoch to readable date
fun formatDate(epochMs: Long): String {
    val sdf = SimpleDateFormat("dd MMMM yyyy", Locale.getDefault())
    return sdf.format(Date(epochMs))
}

fun formatDateTime(epochMs: Long): String {
    val sdf = SimpleDateFormat("dd MMMM yyyy, hh:mm a", Locale.getDefault())
    return sdf.format(Date(epochMs))
}

// Display category (use customCategory if category == "Other")
fun resolveCategory(category: String, customCategory: String): String {
    return if (category.equals("Other", ignoreCase = true) && customCategory.isNotBlank()) {
        customCategory
    } else {
        category
    }
}
