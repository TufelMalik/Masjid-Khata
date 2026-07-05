package com.techquantum.masjidkhata.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class MasjidAppRoute {
    @Serializable
    data object Splash : MasjidAppRoute()
    
    @Serializable
    data object EmptyDashboard : MasjidAppRoute()
    
    @Serializable
    data class MosqueSetup(val mosqueId: Int? = null) : MasjidAppRoute()
    
    @Serializable
    data object CreatePin : MasjidAppRoute()
    
    @Serializable
    data object PinEntry : MasjidAppRoute()
    
    @Serializable
    data object MasjidList : MasjidAppRoute()
    
    @Serializable
    data class Dashboard(val mosqueId: Int) : MasjidAppRoute()
    
    @Serializable
    data class AddIncome(val mosqueId: Int) : MasjidAppRoute()
    
    @Serializable
    data class AddExpense(val mosqueId: Int) : MasjidAppRoute()
    
    @Serializable
    data class History(val mosqueId: Int) : MasjidAppRoute()
    
    @Serializable
    data class Reports(val mosqueId: Int) : MasjidAppRoute()
    
    @Serializable
    data object Settings : MasjidAppRoute()
    
    @Serializable
    data object BackupRestore : MasjidAppRoute()
    
    @Serializable
    data object ChangePin : MasjidAppRoute()
}
