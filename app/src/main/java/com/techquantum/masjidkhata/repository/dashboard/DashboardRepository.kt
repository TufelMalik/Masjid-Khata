package com.techquantum.masjidkhata.repository.dashboard

import com.techquantum.masjidkhata.model.dashboard.DashboardOverview
import com.techquantum.masjidkhata.model.mosque.MosqueItem
import kotlinx.coroutines.flow.Flow

interface DashboardRepository {
    fun getDashboardOverview(monthOffset: Int): Flow<DashboardOverview>
    fun getMosques(): Flow<List<MosqueItem>>
}