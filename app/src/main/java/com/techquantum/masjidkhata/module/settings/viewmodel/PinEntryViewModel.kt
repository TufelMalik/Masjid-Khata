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

data class PinEntryState(
    val enteredPin: String = "",
    val error: String? = null,
    val isValidated: Boolean = false,
    val attemptCount: Int = 0
)

@HiltViewModel
class PinEntryViewModel @Inject constructor(
    private val appPreferences: AppPreferences
) : ViewModel() {

    private val _state = MutableStateFlow(PinEntryState())
    val state: StateFlow<PinEntryState> = _state.asStateFlow()

    fun onDigitEntered(digit: Int) {
        if (_state.value.enteredPin.length < 4) {
            _state.update { it.copy(enteredPin = it.enteredPin + digit, error = null) }
            if (_state.value.enteredPin.length == 4) {
                onPinComplete()
            }
        }
    }

    fun onBackspace() {
        if (_state.value.enteredPin.isNotEmpty()) {
            _state.update { it.copy(enteredPin = it.enteredPin.dropLast(1), error = null) }
        }
    }

    fun onPinComplete() {
        viewModelScope.launch {
            val enteredHashed = hashPin(_state.value.enteredPin)
            val storedHashed = appPreferences.getPinHash()
            
            if (enteredHashed == storedHashed) {
                _state.update { it.copy(isValidated = true) }
            } else {
                _state.update { 
                    it.copy(
                        enteredPin = "",
                        attemptCount = it.attemptCount + 1,
                        error = if (it.attemptCount + 1 >= 5) "Bahut zyada galat koshishein" else "Galat PIN, dobara koshish karein"
                    )
                }
            }
        }
    }
}
