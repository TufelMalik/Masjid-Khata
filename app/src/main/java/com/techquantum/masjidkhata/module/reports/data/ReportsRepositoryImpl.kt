package com.techquantum.masjidkhata.module.reports.data

import com.techquantum.masjidkhata.model.reports.ReportData
import com.techquantum.masjidkhata.model.reports.ReportPreset
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ReportsRepositoryImpl : ReportsRepository {
    override fun getReportPresets(): Flow<List<ReportPreset>> = flowOf(
        listOf(
            ReportPreset("General Ledger", "account_balance_wallet"),
            ReportPreset("Donation List", "volunteer_activism"),
            ReportPreset("Expense Audit", "receipt_long"),
            ReportPreset("Growth Analysis", "monitoring")
        )
    )

    override fun getReportData(preset: String): Flow<ReportData> = flowOf(
        ReportData(
            mosqueName = "Masjid Al-Huda",
            fromDate = "01/10/2023",
            toDate = "31/10/2023",
            totalIncome = 124500.0,
            totalExpense = 42300.0,
            netBalance = 82200.0
        )
    )
}
