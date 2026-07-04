package com.techquantum.masjidkhata.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class MasjidAppRoute {
    @Serializable
    data object Splash : MasjidAppRoute()
    @Serializable
    data object Home  : MasjidAppRoute()
    @Serializable
    data object History  : MasjidAppRoute()
    @Serializable
    data object Reports  : MasjidAppRoute()
    @Serializable
    data object Settings  : MasjidAppRoute()
    @Serializable
    data object AddIncome  : MasjidAppRoute()
    @Serializable
    data object AddExpense  : MasjidAppRoute()
    @Serializable
    data object MosqueSetup  : MasjidAppRoute()
    @Serializable
    data object BackupRestore  : MasjidAppRoute()
    @Serializable
    data object ChangePin  : MasjidAppRoute()
    @Serializable
    data object PinEntry  : MasjidAppRoute()
}