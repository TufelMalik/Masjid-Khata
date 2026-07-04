package com.techquantum.masjidkhata.module.dashboard.viewmodel

import androidx.lifecycle.ViewModel
import com.techquantum.masjidkhata.module.dashboard.states.MosqueSetupUiEvent
import com.techquantum.masjidkhata.module.dashboard.states.MosqueSetupUiState
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MosqueSetupViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(MosqueSetupUiState())
    val uiState: StateFlow<MosqueSetupUiState> = _uiState.asStateFlow()

    private val _uiEvent = MutableSharedFlow<MosqueSetupUiEvent>()
    val uiEvent: SharedFlow<MosqueSetupUiEvent> = _uiEvent.asSharedFlow()

    fun updateName(value: String) = _uiState.update { it.copy(name = value) }

    fun updateAddress(value: String) = _uiState.update { it.copy(address = value) }

    fun updateCommittee(value: String) = _uiState.update { it.copy(committeeName = value) }

    fun updateContact(value: String) = _uiState.update { it.copy(contactNo = value) }

    /**
     * Validates the mosque setup form data
     * @return true if validation passes, false otherwise
     */
    fun validateForm(): Boolean {
        val state = _uiState.value
        return state.name.isNotBlank() && state.address.isNotBlank()
    }

    /**
     * Saves the mosque setup data
     * In a real app, this would call a repository to persist the data
     */
    fun saveMosqueSetup() {
        if (!validateForm()) {
            // Emit validation error event
            return
        }
        // Emit success event when data is saved
    }
}
