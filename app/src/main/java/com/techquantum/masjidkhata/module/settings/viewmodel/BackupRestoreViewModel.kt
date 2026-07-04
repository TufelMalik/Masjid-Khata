package com.techquantum.masjidkhata.module.settings.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class BackupFile(
    val fileName: String,
    val date: String,
    val size: String
)

data class BackupRestoreState(
    val backups: List<BackupFile> = listOf(
        BackupFile("masjidkhata_backup_2025_06_13.db", "13 June 2025", "142 KB"),
        BackupFile("masjidkhata_backup_2025_06_01.db", "01 June 2025", "138 KB")
    ),
    val statusMessage: String = ""
)

class BackupRestoreViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(BackupRestoreState())
    val uiState: StateFlow<BackupRestoreState> = _uiState.asStateFlow()

    fun createLocalBackup() {
        val newBackups = _uiState.value.backups.toMutableList()
        val timestamp = System.currentTimeMillis()
        newBackups.add(0, BackupFile("masjidkhata_backup_manual_$timestamp.db", "Today", "145 KB"))
        _uiState.value = _uiState.value.copy(
            backups = newBackups,
            statusMessage = "Local Backup created successfully!"
        )
    }

    fun restoreBackup(fileName: String) {
        _uiState.value = _uiState.value.copy(
            statusMessage = "Restore completed from $fileName!"
        )
    }

    fun clearStatus() {
        _uiState.value = _uiState.value.copy(statusMessage = "")
    }
}
