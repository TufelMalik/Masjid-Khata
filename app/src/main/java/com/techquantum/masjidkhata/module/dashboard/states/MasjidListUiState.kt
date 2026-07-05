package com.techquantum.masjidkhata.module.dashboard.states

import com.techquantum.masjidkhata.model.mosque.MosqueItem

sealed class MasjidListUiState {
    data object Loading : MasjidListUiState()
    data class Success(val mosques: List<MosqueItem>) : MasjidListUiState()
    data class Error(val message: String) : MasjidListUiState()
}
