package com.techquantum.masjidkhata.module.reports.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.module.reports.ui.components.DateSelectionCard
import com.techquantum.masjidkhata.module.reports.ui.components.ExportActions
import com.techquantum.masjidkhata.module.reports.ui.components.QuickReportItem
import com.techquantum.masjidkhata.module.reports.ui.components.ReportPreviewCard
import com.techquantum.masjidkhata.theme.*

import com.techquantum.masjidkhata.utils.components.CreamScreenWrapper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportsScreen(
    navController: NavHostController,
    viewModel: ReportsViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    CreamScreenWrapper(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                ),
                title = {
                    Text(
                        text = stringResource(R.string.title_reports),
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = PrimaryGreen
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = stringResource(R.string.btn_back),
                            tint = TextPrimary
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Text(
                    text = stringResource(R.string.header_presets),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextSecondary
                )
            }

            items(uiState.presets) { preset ->
                QuickReportItem(
                    name = preset.name,
                    isSelected = preset.name == uiState.selectedPreset,
                    onClick = { viewModel.selectPreset(preset.name) }
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                DateSelectionCard(
                    fromDate = uiState.fromDate,
                    toDate = uiState.toDate,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                ReportPreviewCard(
                    mosqueName = uiState.mosqueName,
                    fromDate = uiState.fromDate,
                    toDate = uiState.toDate,
                    totalIncome = uiState.totalIncome,
                    totalExpense = uiState.totalExpense,
                    netBalance = uiState.netBalance,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                ExportActions(
                    onPrintClick = { /* Handle Print */ },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
