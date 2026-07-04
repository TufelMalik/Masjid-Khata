package com.techquantum.masjidkhata.model.data
data class Transaction(
    val id: String,
    val titleResId: Int,
    val dateText: String,
    val amount: Double,
    val isIncome: Boolean,
    val iconType: IconType,
    val categoryResId: Int,
    val paymentModeText: String
)

enum class IconType {
    VOLUNTEER_ACTIVISM,
    ELECTRIC_BOLT,
    HOME_REPAIR_SERVICE,
    PERSON
}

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