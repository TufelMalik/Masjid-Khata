package com.techquantum.masjidkhata.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.security.MessageDigest
import javax.inject.Inject
import javax.inject.Singleton

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

@Singleton
class AppPreferences @Inject constructor(
    @param:ApplicationContext private val context: Context
) {

    companion object {
        private val PIN_HASH_KEY = stringPreferencesKey("pin_hash")
        private val PIN_ENABLED_KEY = booleanPreferencesKey("pin_enabled")
        private val IS_FIRST_LAUNCH_KEY = booleanPreferencesKey("is_first_launch")
    }

    suspend fun savePinHash(hash: String) {
        context.dataStore.edit { preferences ->
            preferences[PIN_HASH_KEY] = hash
        }
    }

    suspend fun getPinHash(): String? {
        return context.dataStore.data.map { preferences ->
            preferences[PIN_HASH_KEY]
        }.first()
    }

    suspend fun setPinEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PIN_ENABLED_KEY] = enabled
        }
    }

    fun isPinEnabled(): Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[PIN_ENABLED_KEY] ?: false
    }

    suspend fun setFirstLaunchDone() {
        context.dataStore.edit { preferences ->
            preferences[IS_FIRST_LAUNCH_KEY] = false
        }
    }

    fun isFirstLaunch(): Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[IS_FIRST_LAUNCH_KEY] ?: true
    }
}

fun hashPin(pin: String): String {
    val digest = MessageDigest.getInstance("SHA-256")
    val hashBytes = digest.digest(pin.toByteArray(Charsets.UTF_8))
    return hashBytes.joinToString("") { "%02x".format(it) }
}
