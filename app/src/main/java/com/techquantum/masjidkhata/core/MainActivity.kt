package com.techquantum.masjidkhata.core

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.navigation.NavGraph
import com.techquantum.masjidkhata.navigation.MasjidAppRoute
import com.techquantum.masjidkhata.theme.Divider
import com.techquantum.masjidkhata.theme.MasjidKhataTheme
import com.techquantum.masjidkhata.theme.PrimaryContainer
import com.techquantum.masjidkhata.theme.TextSecondary
import com.techquantum.masjidkhata.theme.White
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MasjidKhataTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                // Check if current screen is one of the main bottom navigation routes
                val showBottomBar = currentDestination?.let { dest ->
                    dest.hasRoute<MasjidAppRoute.Dashboard>() ||
                            dest.hasRoute<MasjidAppRoute.History>() ||
                            dest.hasRoute<MasjidAppRoute.Reports>() ||
                            dest.hasRoute<MasjidAppRoute.Settings>()
                } ?: false

                val currentMosqueId = try {
                    navBackStackEntry?.toRoute<MasjidAppRoute.Dashboard>()?.mosqueId
                        ?: navBackStackEntry?.toRoute<MasjidAppRoute.History>()?.mosqueId
                        ?: navBackStackEntry?.toRoute<MasjidAppRoute.Reports>()?.mosqueId
                        ?: 0
                } catch (e: Exception) {
                    e.printStackTrace()
                    0
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        if (showBottomBar) {
                            BottomNavBar(
                                navController = navController,
                                currentDestination = currentDestination,
                                mosqueId = currentMosqueId
                            )
                        }
                    }
                ) { innerPadding ->
                    NavGraph(
                        navController = navController,
                        paddingValues = innerPadding
                    )
                }
            }
        }
    }
}

@Composable
fun BottomNavBar(
    navController: NavHostController,
    currentDestination: androidx.navigation.NavDestination?,
    mosqueId: Int
) {
    val items = listOf(
        BottomNavItem(
            route = MasjidAppRoute.Dashboard(mosqueId),
            titleResId = R.string.nav_home,
            selectedIcon = Icons.Filled.Dashboard,
            unselectedIcon = Icons.Outlined.Dashboard
        ),
        BottomNavItem(
            route = MasjidAppRoute.History(mosqueId),
            titleResId = R.string.nav_history,
            selectedIcon = Icons.AutoMirrored.Filled.ReceiptLong,
            unselectedIcon = Icons.AutoMirrored.Outlined.ReceiptLong
        ),
        BottomNavItem(
            route = MasjidAppRoute.Reports(mosqueId),
            titleResId = R.string.nav_reports,
            selectedIcon = Icons.Filled.Analytics,
            unselectedIcon = Icons.Outlined.Analytics
        ),
        BottomNavItem(
            route = MasjidAppRoute.Settings,
            titleResId = R.string.nav_settings,
            selectedIcon = Icons.Filled.Settings,
            unselectedIcon = Icons.Outlined.Settings
        )
    )

    Column {
        HorizontalDivider(color = Divider, thickness = 1.dp)
        NavigationBar(
            containerColor = White,
            tonalElevation = 0.dp,
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp)
        ) {
            items.forEach { item ->
                val isSelected = currentDestination?.hasRoute(item.route::class) ?: false
                val title = stringResource(id = item.titleResId)
                NavigationBarItem(
                    selected = isSelected,
                    onClick = {
                        navController.navigate(item.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = {
                        Icon(
                            imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                            contentDescription = title
                        )
                    },
                    label = {
                        Text(
                            text = title,
                            fontSize = 11.sp
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = White,
                        selectedTextColor = PrimaryContainer,
                        unselectedIconColor = TextSecondary,
                        unselectedTextColor = TextSecondary,
                        indicatorColor = PrimaryContainer
                    )
                )
            }
        }
    }
}

data class BottomNavItem(
    val route: MasjidAppRoute,
    val titleResId: Int,
    val selectedIcon: androidx.compose.ui.graphics.vector.ImageVector,
    val unselectedIcon: androidx.compose.ui.graphics.vector.ImageVector
)