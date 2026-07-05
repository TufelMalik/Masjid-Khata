package com.techquantum.masjidkhata.module.dashboard.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.techquantum.masjidkhata.module.dashboard.components.EmptyDashboardContent
import com.techquantum.masjidkhata.module.dashboard.components.EmptyDashboardHeader
import com.techquantum.masjidkhata.module.dashboard.states.EmptyDashboardUiEvent
import com.techquantum.masjidkhata.module.dashboard.viewmodel.EmptyDashboardViewModel
import com.techquantum.masjidkhata.utils.components.CreamScreenWrapper

@Composable
fun EmptyDashboardScreen(
    onNavigateToSetup: () -> Unit,
    viewModel: EmptyDashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is EmptyDashboardUiEvent.NavigateToSetup -> onNavigateToSetup()
            }
        }
    }

    CreamScreenWrapper(
        topBar = {
            EmptyDashboardHeader()
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            EmptyDashboardContent(
                onGetStartedClick = { viewModel.onGetStartedClick() }
            )
        }
    }
}
