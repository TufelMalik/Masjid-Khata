package com.techquantum.masjidkhata.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class MasjidAppRoute {
    @Serializable
    data object Home  : MasjidAppRoute()
    @Serializable
    data object History  : MasjidAppRoute()
    @Serializable
    data object Reports  : MasjidAppRoute()
    @Serializable
    data object Settings  : MasjidAppRoute()
}