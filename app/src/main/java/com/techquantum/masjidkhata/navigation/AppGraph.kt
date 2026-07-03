package com.techquantum.masjidkhata.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.techquantum.masjidkhata.module.dashboard.ui.DashboardScreen

fun NavGraphBuilder.homeGraph(navController: NavHostController) {

    composable<MasjidAppRoute.Home> {
        DashboardScreen()
    }

}