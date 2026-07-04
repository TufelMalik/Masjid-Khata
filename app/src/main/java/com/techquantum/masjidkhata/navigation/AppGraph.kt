package com.techquantum.masjidkhata.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.techquantum.masjidkhata.module.dashboard.ui.DashboardScreen
import com.techquantum.masjidkhata.module.dashboard.ui.MosqueSetupScreen
import com.techquantum.masjidkhata.module.splash.SplashScreen
import com.techquantum.masjidkhata.module.history.ui.AddExpenseScreen
import com.techquantum.masjidkhata.module.history.ui.AddIncomeScreen
import com.techquantum.masjidkhata.module.history.ui.HistoryScreen
import com.techquantum.masjidkhata.module.reports.ui.ReportsScreen
import com.techquantum.masjidkhata.module.settings.ui.BackupRestoreScreen
import com.techquantum.masjidkhata.module.settings.ui.ChangePinScreen
import com.techquantum.masjidkhata.module.settings.ui.PinEntryScreen
import com.techquantum.masjidkhata.module.settings.ui.SettingsScreen

fun NavGraphBuilder.homeGraph(navController: NavHostController) {
    composable<MasjidAppRoute.Splash> {
        SplashScreen(navController = navController)
    }

    composable<MasjidAppRoute.Home> {
        DashboardScreen(navController = navController)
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

    composable<MasjidAppRoute.AddIncome> {
        AddIncomeScreen(navController = navController)
    }

    composable<MasjidAppRoute.AddExpense> {
        AddExpenseScreen(navController = navController)
    }

    composable<MasjidAppRoute.MosqueSetup> {
        MosqueSetupScreen(navController = navController)
    }

    composable<MasjidAppRoute.BackupRestore> {
        BackupRestoreScreen(navController = navController)
    }

    composable<MasjidAppRoute.ChangePin> {
        ChangePinScreen(navController = navController)
    }

    composable<MasjidAppRoute.PinEntry> {
        PinEntryScreen(navController = navController)
    }
}