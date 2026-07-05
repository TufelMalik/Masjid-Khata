package com.techquantum.masjidkhata.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.techquantum.masjidkhata.module.dashboard.ui.DashboardScreen
import com.techquantum.masjidkhata.module.dashboard.ui.EmptyDashboardScreen
import com.techquantum.masjidkhata.module.dashboard.ui.MasjidListScreen
import com.techquantum.masjidkhata.module.dashboard.ui.MosqueSetupScreen
import com.techquantum.masjidkhata.module.history.ui.AddExpenseScreen
import com.techquantum.masjidkhata.module.history.ui.AddIncomeScreen
import com.techquantum.masjidkhata.module.history.ui.HistoryScreen
import com.techquantum.masjidkhata.module.reports.ui.ReportsScreen
import com.techquantum.masjidkhata.module.settings.ui.BackupRestoreScreen
import com.techquantum.masjidkhata.module.settings.ui.ChangePinScreen
import com.techquantum.masjidkhata.module.settings.ui.CreatePinScreen
import com.techquantum.masjidkhata.module.settings.ui.PinEntryScreen
import com.techquantum.masjidkhata.module.settings.ui.SettingsScreen
import com.techquantum.masjidkhata.module.splash.SplashScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    paddingValues: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = MasjidAppRoute.Splash,
        modifier = Modifier.padding(paddingValues)
    ) {
        composable<MasjidAppRoute.Splash> {
            SplashScreen(navController = navController)
        }
        
        composable<MasjidAppRoute.EmptyDashboard> {
            EmptyDashboardScreen(
                onNavigateToSetup = {
                    navController.navigate(MasjidAppRoute.MosqueSetup())
                }
            )
        }
        
        composable<MasjidAppRoute.MosqueSetup> {
            MosqueSetupScreen(navController = navController)
        }
        
        composable<MasjidAppRoute.CreatePin> {
            CreatePinScreen(navController = navController)
        }
        
        composable<MasjidAppRoute.PinEntry> {
            PinEntryScreen(navController = navController)
        }
        
        composable<MasjidAppRoute.MasjidList> {
            MasjidListScreen(navController = navController)
        }
        
        composable<MasjidAppRoute.Dashboard> {
            DashboardScreen(navController = navController)
        }
        
        composable<MasjidAppRoute.AddIncome> {
            AddIncomeScreen(navController = navController)
        }
        
        composable<MasjidAppRoute.AddExpense> {
            AddExpenseScreen(navController = navController)
        }
        
        composable<MasjidAppRoute.History> {
            HistoryScreen()
        }
        
        composable<MasjidAppRoute.Reports> {
            ReportsScreen(navController = navController)
        }
        
        composable<MasjidAppRoute.Settings> {
            SettingsScreen(navController = navController)
        }
        
        composable<MasjidAppRoute.BackupRestore> {
            BackupRestoreScreen(navController = navController)
        }
        
        composable<MasjidAppRoute.ChangePin> {
            ChangePinScreen(navController = navController)
        }
    }
}
