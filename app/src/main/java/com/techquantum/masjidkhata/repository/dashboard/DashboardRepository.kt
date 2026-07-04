package com.techquantum.masjidkhata.repository.dashboard

import com.techquantum.masjidkhata.model.data.DashboardOverview
import kotlinx.coroutines.flow.Flow

interface DashboardRepository {
    fun getDashboardOverview(monthOffset: Int): Flow<DashboardOverview>
}