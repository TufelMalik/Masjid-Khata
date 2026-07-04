package com.techquantum.masjidkhata.module.settings.states

import androidx.compose.runtime.Immutable

@Immutable
data class SettingsUiState(
    val mosqueName: String = "Masjid Al-Huda",
    val mosqueAddress: String = "Plot 12, Gulshan-e-Iqbal, Karachi",
    val isAppLockEnabled: Boolean = true,
    val lastBackupText: String = "Last backup: 2 days ago"
)