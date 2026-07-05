package com.techquantum.masjidkhata.module.settings.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techquantum.masjidkhata.data.preferences.AppPreferences
import com.techquantum.masjidkhata.data.preferences.hashPin
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ChangePinState(
    val oldPin: String = "",
    val newPin: String = "",
    val confirmPin: String = "",
    val oldPinError: String? = null,
    val newPinError: String? = null,
    val confirmPinError: String? = null,
    val isSaving: Boolean = false,
    val saveSuccess: Boolean = false
)

@HiltViewModel
class ChangePinViewModel @Inject constructor(
    private val appPreferences: AppPreferences
) : ViewModel() {

    private val _state = MutableStateFlow(ChangePinState())
    val state: StateFlow<ChangePinState> = _state.asStateFlow()

    fun onOldPinChange(value: String) = _state.update { it.copy(oldPin = value, oldPinError = null) }
    fun onNewPinChange(value: String) = _state.update { it.copy(newPin = value, newPinError = null) }
    fun onConfirmPinChange(value: String) = _state.update { it.copy(confirmPin = value, confirmPinError = null) }

    fun validateAndSave() {
        val currentState = _state.value
        var hasError = false

        viewModelScope.launch {
            val storedHash = appPreferences.getPinHash()
            if (hashPin(currentState.oldPin) != storedHash) {
                _state.update { it.copy(oldPinError = "Purana PIN galat hai") }
                hasError = true
            }

            if (currentState.newPin.length != 4) {
                _state.update { it.copy(newPinError = "PIN 4 digit ka hona chahiye") }
                hasError = true
            }

            if (currentState.newPin != currentState.confirmPin) {
                _state.update { it.copy(confirmPinError = "Naya PIN match nahi kiya") }
                hasError = true
            }

            if (currentState.newPin == currentState.oldPin) {
                _state.update { it.copy(newPinError = "Naya PIN purane se alag hona chahiye") }
                hasError = true
            }

            if (hasError) return@launch

            _state.update { it.copy(isSaving = true) }
            val newHash = hashPin(currentState.newPin)
            appPreferences.savePinHash(newHash)
            _state.update { it.copy(isSaving = false, saveSuccess = true) }
        }
    }
}
