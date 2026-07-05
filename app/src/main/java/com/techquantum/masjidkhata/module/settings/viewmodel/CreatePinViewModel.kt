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

enum class PinStep { ENTER, CONFIRM }

data class CreatePinState(
    val pin: String = "",
    val confirmPin: String = "",
    val step: PinStep = PinStep.ENTER,
    val error: String? = null,
    val success: Boolean = false
)

@HiltViewModel
class CreatePinViewModel @Inject constructor(
    private val appPreferences: AppPreferences
) : ViewModel() {

    private val _state = MutableStateFlow(CreatePinState())
    val state: StateFlow<CreatePinState> = _state.asStateFlow()

    fun onDigitEntered(digit: Int) {
        if (_state.value.pin.length < 4) {
            _state.update { it.copy(pin = it.pin + digit, error = null) }
            if (_state.value.pin.length == 4) {
                onPinComplete()
            }
        }
    }

    fun onBackspace() {
        if (_state.value.pin.isNotEmpty()) {
            _state.update { it.copy(pin = it.pin.dropLast(1), error = null) }
        }
    }

    private fun onPinComplete() {
        val currentState = _state.value
        if (currentState.step == PinStep.ENTER) {
            _state.update { 
                it.copy(
                    step = PinStep.CONFIRM,
                    confirmPin = currentState.pin,
                    pin = ""
                )
            }
        } else {
            if (currentState.pin == currentState.confirmPin) {
                savePin(currentState.pin)
            } else {
                _state.update { 
                    it.copy(
                        step = PinStep.ENTER,
                        pin = "",
                        confirmPin = "",
                        error = "PIN match nahi kiya"
                    )
                }
            }
        }
    }

    private fun savePin(pin: String) {
        viewModelScope.launch {
            val hashedPin = hashPin(pin)
            appPreferences.savePinHash(hashedPin)
            appPreferences.setPinEnabled(true)
            appPreferences.setFirstLaunchDone()
            _state.update { it.copy(success = true) }
        }
    }
}
