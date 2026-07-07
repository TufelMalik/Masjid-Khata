package com.techquantum.masjidkhata.module.dashboard.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.techquantum.masjidkhata.module.dashboard.components.MasjidListHeader
import com.techquantum.masjidkhata.module.dashboard.components.MosqueItemCard
import com.techquantum.masjidkhata.module.dashboard.viewmodel.MasjidListState
import com.techquantum.masjidkhata.module.dashboard.viewmodel.MasjidListViewModel
import com.techquantum.masjidkhata.navigation.MasjidAppRoute
import com.techquantum.masjidkhata.theme.PrimaryGreen
import com.techquantum.masjidkhata.theme.White
import com.techquantum.masjidkhata.utils.components.CreamScreenWrapper

@Composable
fun MasjidListScreen(
    navController: NavHostController,
    viewModel: MasjidListViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    CreamScreenWrapper(
        floatingActionButton = {
            if (state.mosques.isNotEmpty()) {
                FloatingActionButton(
                    onClick = { navController.navigate(MasjidAppRoute.MosqueSetup()) },
                    containerColor = PrimaryGreen,
                    contentColor = White,
                    shape = androidx.compose.foundation.shape.CircleShape
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add Mosque")
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            MasjidListHeader(showListHeaderContent = state.mosques.isNotEmpty())

            MasjidListContent(
                state = state,
                viewModel = viewModel,
                navController = navController
            )
        }
    }
}

@Composable
private fun MasjidListContent(
    state: MasjidListState,
    navController: NavHostController,
    viewModel: MasjidListViewModel
) {
    if (state.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = PrimaryGreen)
        }
    } else {
        if (state.mosques.isEmpty()) {
            EmptyDashboardScreen(onAddMasjidClick = { navController.navigate(MasjidAppRoute.MosqueSetup()) })
        }
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            items(state.mosques) { mosqueWithBalance ->
                MosqueItemCard(
                    mosque = mosqueWithBalance.mosque,
                    balance = mosqueWithBalance.currentBalance,
                    onManageClick = {
                        navController.navigate(MasjidAppRoute.Dashboard(it.id))
                    },
                    onDeleteClick = {
                        viewModel.deleteMosque(it)
                    }
                )
            }
        }
    }
}
