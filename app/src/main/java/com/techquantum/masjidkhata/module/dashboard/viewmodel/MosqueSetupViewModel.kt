package com.techquantum.masjidkhata.module.dashboard.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.techquantum.masjidkhata.data.db.dao.MosqueDao
import com.techquantum.masjidkhata.data.db.entity.MosqueEntity
import com.techquantum.masjidkhata.navigation.MasjidAppRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MosqueSetupState(
    val name: String = "",
    val address: String = "",
    val contact: String = "",
    val registrationNo: String = "",
    val nameError: String? = null,
    val addressError: String? = null,
    val contactError: String? = null,
    val isSaving: Boolean = false,
    val saveSuccess: Boolean = false,
    val mosqueId: Int? = null
)

@HiltViewModel
class MosqueSetupViewModel @Inject constructor(
    private val mosqueDao: MosqueDao,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val routeData = savedStateHandle.toRoute<MasjidAppRoute.MosqueSetup>()
    
    private val _state = MutableStateFlow(MosqueSetupState(mosqueId = routeData.mosqueId))
    val state: StateFlow<MosqueSetupState> = _state.asStateFlow()

    init {
        routeData.mosqueId?.let {
            loadMosque(it)
        }
    }

    fun onNameChange(value: String) {
        _state.update { it.copy(name = value, nameError = null) }
    }

    fun onAddressChange(value: String) {
        _state.update { it.copy(address = value, addressError = null) }
    }

    fun onContactChange(value: String) {
        _state.update { it.copy(contact = value, contactError = null) }
    }

    fun onRegistrationNoChange(value: String) {
        _state.update { it.copy(registrationNo = value) }
    }

    fun loadMosque(id: Int) {
        viewModelScope.launch {
            val mosque = mosqueDao.getMosqueById(id)
            mosque?.let {
                _state.update { state ->
                    state.copy(
                        mosqueId = it.id,
                        name = it.name,
                        address = it.address,
                        contact = it.contact,
                        registrationNo = it.registrationNo
                    )
                }
            }
        }
    }

    fun saveMosque() {
        val currentState = _state.value
        var hasError = false

        if (currentState.name.isBlank()) {
            _state.update { it.copy(nameError = "Mosque name is required") }
            hasError = true
        }

        if (currentState.address.isBlank()) {
            _state.update { it.copy(addressError = "Address is required") }
            hasError = true
        }

        if (currentState.contact.isNotBlank() && currentState.contact.length != 10) {
            _state.update { it.copy(contactError = "Please enter a valid 10-digit number") }
            hasError = true
        }

        if (hasError) return

        _state.update { it.copy(isSaving = true) }

        viewModelScope.launch {
            val mosque = MosqueEntity(
                id = currentState.mosqueId ?: 0,
                name = currentState.name,
                address = currentState.address,
                contact = currentState.contact,
                registrationNo = currentState.registrationNo
            )
            
            if (currentState.mosqueId == null || currentState.mosqueId == 0) {
                mosqueDao.insertMosque(mosque)
            } else {
                mosqueDao.updateMosque(mosque)
            }
            
            _state.update { it.copy(isSaving = false, saveSuccess = true) }
        }
    }
}
