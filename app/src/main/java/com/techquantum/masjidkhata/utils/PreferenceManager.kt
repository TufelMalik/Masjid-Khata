package com.techquantum.masjidkhata.utils

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class PreferenceManager(context: Context) {
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("masjid_khata_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_IS_MOSQUE_ADDED = "is_mosque_added"
        private const val KEY_PIN = "security_pin"
    }

    var isMosqueAdded: Boolean
        get() = sharedPreferences.getBoolean(KEY_IS_MOSQUE_ADDED, false)
        set(value) = sharedPreferences.edit { putBoolean(KEY_IS_MOSQUE_ADDED, value) }

    var securityPin: String?
        get() = sharedPreferences.getString(KEY_PIN, null)
        set(value) = sharedPreferences.edit {putString(KEY_PIN, value)}
}
