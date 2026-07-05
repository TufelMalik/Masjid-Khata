package com.techquantum.masjidkhata.module.settings.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techquantum.masjidkhata.data.db.dao.ExpenseDao
import com.techquantum.masjidkhata.data.db.dao.IncomeDao
import com.techquantum.masjidkhata.data.db.dao.MosqueDao
import com.techquantum.masjidkhata.data.db.entity.MosqueEntity
import com.techquantum.masjidkhata.data.preferences.AppPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsState(
    val mosque: MosqueEntity? = null,
    val isPinEnabled: Boolean = false,
    val isLoading: Boolean = false
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val mosqueDao: MosqueDao,
    private val incomeDao: IncomeDao,
    private val expenseDao: ExpenseDao,
    private val appPreferences: AppPreferences
) : ViewModel() {

    private val _state = MutableStateFlow(SettingsState())
    val state: StateFlow<SettingsState> = _state.asStateFlow()

    init {
        loadSettings()
    }

    private fun loadSettings() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            appPreferences.isPinEnabled().collectLatest { enabled ->
                _state.update { it.copy(isPinEnabled = enabled, isLoading = false) }
            }
        }
    }

    fun togglePin(enabled: Boolean) {
        viewModelScope.launch {
            if (!enabled) {
                appPreferences.setPinEnabled(false)
                appPreferences.savePinHash("")
            } else {
                // If enabling, UI should navigate to CreatePinScreen
                // This is handled in UI by checking current PIN state
            }
        }
    }

    fun clearAllData(mosqueId: Int) {
        viewModelScope.launch {
            incomeDao.deleteAllIncomeForMosque(mosqueId)
            expenseDao.deleteAllExpenseForMosque(mosqueId)
            mosqueDao.getMosqueById(mosqueId)?.let {
                mosqueDao.deleteMosque(it)
            }
        }
    }
}
