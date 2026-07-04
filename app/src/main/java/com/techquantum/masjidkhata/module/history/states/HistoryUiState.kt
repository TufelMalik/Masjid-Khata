package com.techquantum.masjidkhata.module.history.states

import androidx.compose.runtime.Immutable
import com.techquantum.masjidkhata.module.dashboard.states.UiTransactionItem

@Immutable
data class HistoryUiState(
    val searchQuery: String = "",
    val activeFilter: String = "Sab",
    val isSelectMode: Boolean = false,
    val selectedTransactionIds: Set<String> = emptySet(),
    val groupedTransactions: Map<String, List<UiTransactionItem>> = emptyMap(),
    val isLoading: Boolean = false
)