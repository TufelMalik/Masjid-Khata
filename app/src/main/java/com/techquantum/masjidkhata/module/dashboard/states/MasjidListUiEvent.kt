package com.techquantum.masjidkhata.module.dashboard.states

sealed class MasjidListUiEvent {
    data class NavigateToDashboard(val mosqueId: String) : MasjidListUiEvent()
    data object NavigateToSetup : MasjidListUiEvent()
}
