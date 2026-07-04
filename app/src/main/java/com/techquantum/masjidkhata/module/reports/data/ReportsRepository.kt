package com.techquantum.masjidkhata.module.reports.data

import com.techquantum.masjidkhata.module.reports.states.ReportPreset
import kotlinx.coroutines.flow.Flow

interface ReportsRepository {
    fun getReportPresets(): Flow<List<ReportPreset>>
    fun getReportData(preset: String): Flow<ReportData>
}

data class ReportData(
    val mosqueName: String,
    val fromDate: String,
    val toDate: String,
    val totalIncome: Double,
    val totalExpense: Double,
    val netBalance: Double
)
