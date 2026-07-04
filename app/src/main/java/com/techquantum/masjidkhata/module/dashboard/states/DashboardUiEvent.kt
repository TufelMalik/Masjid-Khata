package com.techquantum.masjidkhata.module.dashboard.states

sealed interface DashboardUiEvent {
    object NavigateToSettings : DashboardUiEvent
    object NavigateToHistory : DashboardUiEvent
    object NavigateToAddIncome : DashboardUiEvent
    object NavigateToAddExpense : DashboardUiEvent
}