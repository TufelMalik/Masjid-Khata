package com.techquantum.masjidkhata.module.reports.data

import com.techquantum.masjidkhata.model.reports.ReportData
import com.techquantum.masjidkhata.model.reports.ReportPreset
import kotlinx.coroutines.flow.Flow

interface ReportsRepository {
    fun getReportPresets(): Flow<List<ReportPreset>>
    fun getReportData(preset: String): Flow<ReportData>
}
