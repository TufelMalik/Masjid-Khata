package com.techquantum.masjidkhata.model.dashboard

import com.techquantum.masjidkhata.model.transaction.Transaction

data class DashboardOverview(
    val mosqueName: String,
    val selectedMonth: String,
    val totalBalance: Double,
    val totalIncome: Double,
    val totalExpense: Double,
    val balanceTrendText: String,
    val pendingSalariesCount: Int,
    val recentTransactions: List<Transaction>
)
