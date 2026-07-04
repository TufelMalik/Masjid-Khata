package com.techquantum.masjidkhata.module.reports.states

import androidx.compose.runtime.Immutable

@Immutable
data class ReportsUiState(
    val selectedPreset: String = "General Ledger",
    val fromDate: String = "01/10/2023",
    val toDate: String = "31/10/2023",
    val mosqueName: String = "Masjid Al-Huda",
    val totalIncome: Double = 124500.0,
    val totalExpense: Double = 42300.0,
    val netBalance: Double = 82200.0,
    val presets: List<ReportPreset> = emptyList()
)

data class ReportPreset(
    val name: String,
    val iconName: String
)