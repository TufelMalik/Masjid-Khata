package com.techquantum.masjidkhata.model.reports

data class ReportData(
    val mosqueName: String,
    val fromDate: String,
    val toDate: String,
    val totalIncome: Double,
    val totalExpense: Double,
    val netBalance: Double
)
