package com.techquantum.masjidkhata.repository.dashboard

import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.model.dashboard.DashboardOverview
import com.techquantum.masjidkhata.model.transaction.Transaction
import com.techquantum.masjidkhata.model.transaction.IconType
import com.techquantum.masjidkhata.model.mosque.MosqueItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class DashboardRepositoryImpl : DashboardRepository {

    override fun getDashboardOverview(monthOffset: Int): Flow<DashboardOverview> = flow {
        val selectedMonthStr = when (monthOffset) {
            -1 -> "May 2025"
            0 -> "June 2025"
            1 -> "July 2025"
            else -> "June 2025"
        }

        val overview = DashboardOverview(
            mosqueName = "Jama Masjid, Bharuch",
            selectedMonth = selectedMonthStr,
            totalBalance = 142850.0,
            totalIncome = 85200.0,
            totalExpense = 32450.0,
            balanceTrendText = "+4.2% mahina-ba-mahina",
            pendingSalariesCount = 3,
            recentTransactions = listOf(
                Transaction("1", R.string.tx_juma_chanda, "15 June 2025", 12400.0, true, IconType.VOLUNTEER_ACTIVISM, R.string.cat_chanda, "Cash"),
                Transaction("2", R.string.tx_bijli_bill, "14 June 2025", 4500.0, false, IconType.ELECTRIC_BOLT, R.string.cat_bijli, "Bank"),
                Transaction("3", R.string.tx_marammat, "12 June 2025", 1200.0, false, IconType.HOME_REPAIR_SERVICE, R.string.cat_repair, "Cash"),
                Transaction("4", R.string.tx_zunair_chanda, "10 June 2025", 5000.0, true, IconType.PERSON, R.string.cat_chanda, "Cash")
            )
        )
        emit(overview)
    }

    override fun getMosques(): Flow<List<MosqueItem>> = flow {
        val mosques = listOf(
            MosqueItem("1", "Masjid Al-Huda", "Downing St, Civil Lines, Mumbai", 245000.0, 0xFFE0E7E2),
            MosqueItem("2", "Jama Masjid", "Main Chowk, Chandni, Delhi", 112500.0, 0xFFFFF3E0),
            MosqueItem("3", "Madina Masjid", "Green Valley Road, Hyderabad", 125000.0, 0xFFE8F5E9)
        )
        emit(mosques)
    }
}
