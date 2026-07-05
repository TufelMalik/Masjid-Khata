package com.techquantum.masjidkhata.module.dashboard.states

import androidx.compose.runtime.Immutable
import com.techquantum.masjidkhata.model.dashboard.UiTransactionItem

@Immutable
sealed interface DashboardUiState {
    object Loading : DashboardUiState
    data class Success(
        val mosqueName: String,
        val selectedMonth: String,
        val totalBalance: String,
        val totalIncome: String,
        val totalExpense: String,
        val balanceTrend: String,
        val pendingSalariesCount: Int,
        val recentTransactions: List<UiTransactionItem>
    ) : DashboardUiState
    data class Error(val message: String) : DashboardUiState
}
