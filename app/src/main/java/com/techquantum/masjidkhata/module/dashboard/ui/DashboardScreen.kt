package com.techquantum.masjidkhata.module.dashboard.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.toRoute
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.module.dashboard.components.DashboardContentGrid
import com.techquantum.masjidkhata.module.dashboard.viewmodel.DashboardUiEvent
import com.techquantum.masjidkhata.module.dashboard.viewmodel.DashboardViewModel
import com.techquantum.masjidkhata.navigation.MasjidAppRoute
import com.techquantum.masjidkhata.theme.PrimaryGreen
import com.techquantum.masjidkhata.theme.TextSecondary
import com.techquantum.masjidkhata.theme.White
import com.techquantum.masjidkhata.utils.components.CreamScreenWrapper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: NavHostController,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val route = navController.currentBackStackEntry?.toRoute<MasjidAppRoute.Dashboard>()
    val mosqueId = route?.mosqueId ?: -1

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                DashboardUiEvent.NavigateToSettings -> navController.navigate(MasjidAppRoute.Settings)
                DashboardUiEvent.NavigateToHistory -> navController.navigate(MasjidAppRoute.History(mosqueId))
                DashboardUiEvent.NavigateToAddIncome -> navController.navigate(MasjidAppRoute.AddIncome(mosqueId))
                DashboardUiEvent.NavigateToAddExpense -> navController.navigate(MasjidAppRoute.AddExpense(mosqueId))
                DashboardUiEvent.NavigateToReports -> navController.navigate(MasjidAppRoute.Reports(mosqueId))
            }
        }
    }

    CreamScreenWrapper(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = White
                ),
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = stringResource(id = R.string.title_dashboard),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryGreen
                        )
                        Text(
                            text = state.mosqueName,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextSecondary
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.onSettingsClicked() }) {
                        Icon(
                            imageVector = Icons.Outlined.Settings,
                            contentDescription = stringResource(id = R.string.nav_settings),
                            tint = TextSecondary,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        if (state.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = PrimaryGreen)
            }
        } else {
            DashboardContentGrid(
                paddingValues = innerPadding,
                state = state,
                viewModel = viewModel,
                navController = navController
            )
        }
    }
}
