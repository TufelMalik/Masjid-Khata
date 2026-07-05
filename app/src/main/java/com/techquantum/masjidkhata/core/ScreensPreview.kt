package com.techquantum.masjidkhata.core

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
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
import com.techquantum.masjidkhata.module.settings.ui.PinEntryScreen
import com.techquantum.masjidkhata.module.settings.ui.SettingsScreen
import com.techquantum.masjidkhata.module.splash.SplashScreen
import com.techquantum.masjidkhata.theme.MasjidKhataTheme

// ── 0. App Launch Splash ─────────────────────────────────────────
@Preview(showBackground = true, heightDp = 1000)
@Composable
fun SplashScreenPreview1000() {
    MasjidKhataTheme {
        SplashScreen(navController = rememberNavController())
    }
}

// ── 1. Secure Start Gate ─────────────────────────────────────────\
@Preview(showBackground = true, heightDp = 1000)
@Composable
fun PinEntryScreenPreview1000() {
    MasjidKhataTheme {
        PinEntryScreen(navController = rememberNavController())
    }
}

// ── 2. Institution Initial Setup ─────────────────────────────────
@Preview(showBackground = true, heightDp = 1000)
@Composable
fun MosqueSetupScreenPreview1000() {
    MasjidKhataTheme {
        MosqueSetupScreen(navController = rememberNavController())
    }
}

// ── 3. Empty Mosque List State ─────────────────────────────────
@Preview(showBackground = true, heightDp = 1000)
@Composable
fun EmptyDashboardScreenPreview1000() {
    MasjidKhataTheme {
        EmptyDashboardScreen(onNavigateToSetup = {})
    }
}

// ── 3.1 Masjid List Screen ─────────────────────────────────────
@Preview(showBackground = true, heightDp = 1000)
@Composable
fun MasjidListScreenPreview1000() {
    MasjidKhataTheme {
        MasjidListScreen(navController = rememberNavController())
    }
}

// ── 4. Main Landing Dashboard ───────────────────────────────────
@Preview(showBackground = true, heightDp = 1000)
@Composable
fun DashboardScreenPreview1000() {
    MasjidKhataTheme {
        DashboardScreen(navController = rememberNavController())
    }
}

// ── 5. Transactions List (Ledger History) ───────────────────────
@Preview(showBackground = true, heightDp = 1000)
@Composable
fun HistoryScreenPreview1000() {
    MasjidKhataTheme {
        HistoryScreen()
    }
}

// ── 6. Add/Record Income Form ────────────────────────────────────
@Preview(showBackground = true, heightDp = 1000)
@Composable
fun AddIncomeScreenPreview1000() {
    MasjidKhataTheme {
        AddIncomeScreen(navController = rememberNavController())
    }
}

// ── 7. Add/Record Expense Form ───────────────────────────────────
@Preview(showBackground = true, heightDp = 1000)
@Composable
fun AddExpenseScreenPreview1000() {
    MasjidKhataTheme {
        AddExpenseScreen(navController = rememberNavController())
    }
}

// ── 8. Generate & Export Reports ─────────────────────────────────
@Preview(showBackground = true, heightDp = 1000)
@Composable
fun ReportsScreenPreview1000() {
    MasjidKhataTheme {
        ReportsScreen(navController = rememberNavController())
    }
}

// ── 9. Settings & Configurations ─────────────────────────────────
@Preview(showBackground = true, heightDp = 1000)
@Composable
fun SettingsScreenPreview1000() {
    MasjidKhataTheme {
        SettingsScreen(navController = rememberNavController())
    }
}

// ── 10. Security - Modify lock PIN ────────────────────────────────
@Preview(showBackground = true, heightDp = 1000)
@Composable
fun ChangePinScreenPreview1000() {
    MasjidKhataTheme {
        ChangePinScreen(navController = rememberNavController())
    }
}

// ── 11. Database Backup & Restore ────────────────────────────────
@Preview(showBackground = true, heightDp = 1000)
@Composable
fun BackupRestoreScreenPreview1000() {
    MasjidKhataTheme {
        BackupRestoreScreen(navController = rememberNavController())
    }
}
