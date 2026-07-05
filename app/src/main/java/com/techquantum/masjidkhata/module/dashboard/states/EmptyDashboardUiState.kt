package com.techquantum.masjidkhata.module.dashboard.states

data class EmptyDashboardUiState(
    val isLoading: Boolean = false
)

sealed class EmptyDashboardUiEvent {
    data object NavigateToSetup : EmptyDashboardUiEvent()
}
