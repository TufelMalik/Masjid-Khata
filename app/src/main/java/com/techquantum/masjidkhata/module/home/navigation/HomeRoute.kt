package com.techquantum.masjidkhata.module.home.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class HomeRoute {
    @Serializable
    data object Home  : HomeRoute()

}