package com.techquantum.masjidkhata.module.home.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.techquantum.masjidkhata.module.home.ui.HomeScreen

fun NavGraphBuilder.homeGraph(navController: NavHostController) {

    composable<HomeRoute.Home> {
        HomeScreen()
    }

}