package com.techquantum.masjidkhata.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.techquantum.masjidkhata.module.home.navigation.HomeRoute
import com.techquantum.masjidkhata.module.home.navigation.homeGraph

@Composable
fun AppNavigation(
    navController: NavHostController,
    paddingValues: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = HomeRoute.Home,
        modifier = Modifier.padding(
            top = paddingValues.calculateTopPadding(),
            bottom = 0.dp
        )
    ) {
        homeGraph(navController = navController)
    }
}