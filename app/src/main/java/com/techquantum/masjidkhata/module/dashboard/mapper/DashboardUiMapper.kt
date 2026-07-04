package com.techquantum.masjidkhata.module.dashboard.mapper

import com.techquantum.masjidkhata.model.data.DashboardOverview
import com.techquantum.masjidkhata.module.dashboard.states.DashboardUiState
import com.techquantum.masjidkhata.module.dashboard.states.UiTransactionItem
import com.techquantum.masjidkhata.utils.formatIndianAmount

object DashboardUiMapper {
    fun mapToUiState(domain: DashboardOverview): DashboardUiState.Success {
        return DashboardUiState.Success(
            mosqueName = domain.mosqueName,
            selectedMonth = domain.selectedMonth,
            totalBalance = "₹ ${formatIndianAmount(domain.totalBalance)}",
            totalIncome = "₹ ${formatIndianAmount(domain.totalIncome)}",
            totalExpense = "₹ ${formatIndianAmount(domain.totalExpense)}",
            balanceTrend = domain.balanceTrendText,
            pendingSalariesCount = domain.pendingSalariesCount,
            recentTransactions = domain.recentTransactions.map {
                UiTransactionItem(
                    id = it.id,
                    titleResId = it.titleResId,
                    date = it.dateText,
                    formattedAmount = "${if (it.isIncome) "+ " else "- "}₹ ${formatIndianAmount(it.amount)}",
                    isIncome = it.isIncome,
                    iconType = it.iconType,
                    categoryResId = it.categoryResId
                )
            }
        )
    }
}