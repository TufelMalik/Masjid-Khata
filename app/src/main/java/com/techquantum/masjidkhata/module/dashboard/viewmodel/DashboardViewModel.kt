package com.techquantum.masjidkhata.module.dashboard.viewmodel

import androidx.lifecycle.ViewModel
import com.techquantum.masjidkhata.module.dashboard.mapper.DashboardUiMapper
import com.techquantum.masjidkhata.module.dashboard.states.DashboardUiEvent
import com.techquantum.masjidkhata.module.dashboard.states.DashboardUiState
import com.techquantum.masjidkhata.repository.dashboard.DashboardRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch



@OptIn(ExperimentalCoroutinesApi::class)
class DashboardViewModel(
    private val repository: DashboardRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<DashboardUiState>(DashboardUiState.Loading)
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    private val _uiEvent = MutableSharedFlow<DashboardUiEvent>()
    val uiEvent: SharedFlow<DashboardUiEvent> = _uiEvent.asSharedFlow()

    private val currentMonthOffset = MutableStateFlow(0)

    init {
        viewModelScope.launch {
            currentMonthOffset
                .flatMapLatest { offset -> repository.getDashboardOverview(offset) }
                .catch { _uiState.value = DashboardUiState.Error(it.localizedMessage ?: "Unknown Error") }
                .collect { overview ->
                    _uiState.value = DashboardUiMapper.mapToUiState(overview)
                }
        }
    }

    fun nextMonth() {
        currentMonthOffset.value += 1
    }

    fun prevMonth() {
        currentMonthOffset.value -= 1
    }

    fun onSettingsClicked() = viewModelScope.launch { _uiEvent.emit(DashboardUiEvent.NavigateToSettings) }
    fun onHistoryClicked() = viewModelScope.launch { _uiEvent.emit(DashboardUiEvent.NavigateToHistory) }
    fun onAddIncomeClicked() = viewModelScope.launch { _uiEvent.emit(DashboardUiEvent.NavigateToAddIncome) }
    fun onAddExpenseClicked() = viewModelScope.launch { _uiEvent.emit(DashboardUiEvent.NavigateToAddExpense) }
}