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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.module.dashboard.components.DashboardContentGrid
import com.techquantum.masjidkhata.module.dashboard.states.DashboardUiEvent
import com.techquantum.masjidkhata.module.dashboard.states.DashboardUiState
import com.techquantum.masjidkhata.module.dashboard.viewmodel.DashboardViewModel
import com.techquantum.masjidkhata.navigation.MasjidAppRoute
import com.techquantum.masjidkhata.repository.dashboard.DashboardRepositoryImpl
import com.techquantum.masjidkhata.theme.PrimaryGreen
import com.techquantum.masjidkhata.theme.RedFill
import com.techquantum.masjidkhata.theme.TextSecondary
import com.techquantum.masjidkhata.utils.components.CreamScreenWrapper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: NavHostController,
    viewModel: DashboardViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return DashboardViewModel(DashboardRepositoryImpl()) as T
            }
        },
    )
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                DashboardUiEvent.NavigateToSettings -> navController.navigate(MasjidAppRoute.Settings)
                DashboardUiEvent.NavigateToHistory -> navController.navigate(MasjidAppRoute.History)
                DashboardUiEvent.NavigateToAddIncome -> navController.navigate(MasjidAppRoute.AddIncome)
                DashboardUiEvent.NavigateToAddExpense -> navController.navigate(MasjidAppRoute.AddExpense)
            }
        }
    }

    CreamScreenWrapper(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    scrolledContainerColor = Color.Unspecified,
                    navigationIconContentColor = Color.Unspecified,
                    titleContentColor = Color.Unspecified,
                    actionIconContentColor = Color.Unspecified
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
                            text = stringResource(id = R.string.label_mosque_name_default),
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
        when (val state = uiState) {
            is DashboardUiState.Loading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = PrimaryGreen)
                }
            }

            is DashboardUiState.Error -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = state.message, color = RedFill)
                }
            }

            is DashboardUiState.Success -> {
                DashboardContentGrid(
                    paddingValues = innerPadding,
                    state = state,
                    viewModel = viewModel
                )
            }
        }
    }
}
