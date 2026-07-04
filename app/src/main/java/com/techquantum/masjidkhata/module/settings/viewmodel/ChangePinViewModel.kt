package com.techquantum.masjidkhata.module.settings.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class ChangePinState(
    val currentPin: String = "",
    val newPin: String = "",
    val confirmPin: String = "",
    val errorMessage: String = "",
    val success: Boolean = false
)

class ChangePinViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ChangePinState())
    val uiState: StateFlow<ChangePinState> = _uiState.asStateFlow()

    fun updateCurrentPin(pin: String) {
        if (pin.length <= 4 && pin.all { it.isDigit() }) {
            _uiState.value = _uiState.value.copy(currentPin = pin, errorMessage = "")
        }
    }

    fun updateNewPin(pin: String) {
        if (pin.length <= 4 && pin.all { it.isDigit() }) {
            _uiState.value = _uiState.value.copy(newPin = pin, errorMessage = "")
        }
    }

    fun updateConfirmPin(pin: String) {
        if (pin.length <= 4 && pin.all { it.isDigit() }) {
            _uiState.value = _uiState.value.copy(confirmPin = pin, errorMessage = "")
        }
    }

    fun submitPinChange() {
        val state = _uiState.value
        if (state.currentPin.length < 4 || state.newPin.length < 4 || state.confirmPin.length < 4) {
            _uiState.value = _uiState.value.copy(errorMessage = "PIN must be 4 digits.")
            return
        }
        if (state.newPin != state.confirmPin) {
            _uiState.value = _uiState.value.copy(errorMessage = "New PIN and Confirm PIN must match.")
            return
        }
        _uiState.value = _uiState.value.copy(success = true)
    }

    fun resetState() {
        _uiState.value = ChangePinState()
    }
}
