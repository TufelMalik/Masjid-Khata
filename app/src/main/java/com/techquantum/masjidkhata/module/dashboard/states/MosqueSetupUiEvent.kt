package com.techquantum.masjidkhata.module.dashboard.states

sealed class MosqueSetupUiEvent {
    data object SaveSuccess : MosqueSetupUiEvent()
    data class SaveError(val message: String) : MosqueSetupUiEvent()
    data object ValidationError : MosqueSetupUiEvent()
}

