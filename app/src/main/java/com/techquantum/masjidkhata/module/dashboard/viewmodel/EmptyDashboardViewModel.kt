package com.techquantum.masjidkhata.module.dashboard.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techquantum.masjidkhata.module.dashboard.states.EmptyDashboardUiEvent
import com.techquantum.masjidkhata.module.dashboard.states.EmptyDashboardUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EmptyDashboardViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(EmptyDashboardUiState())
    val uiState: StateFlow<EmptyDashboardUiState> = _uiState.asStateFlow()

    private val _uiEvent = MutableSharedFlow<EmptyDashboardUiEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    fun onGetStartedClick() {
        viewModelScope.launch {
            _uiEvent.emit(EmptyDashboardUiEvent.NavigateToSetup)
        }
    }
}
