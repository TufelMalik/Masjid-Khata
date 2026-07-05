package com.techquantum.masjidkhata.module.reports.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.module.reports.ui.components.DateSelectionCard
import com.techquantum.masjidkhata.module.reports.ui.components.ExportActions
import com.techquantum.masjidkhata.module.reports.ui.components.QuickReportItem
import com.techquantum.masjidkhata.module.reports.ui.components.ReportPreviewCard
import com.techquantum.masjidkhata.module.reports.viewmodel.ReportPreset
import com.techquantum.masjidkhata.module.reports.viewmodel.ReportsViewModel
import com.techquantum.masjidkhata.theme.PrimaryGreen
import com.techquantum.masjidkhata.theme.TextPrimary
import com.techquantum.masjidkhata.theme.TextSecondary
import com.techquantum.masjidkhata.theme.White
import com.techquantum.masjidkhata.utils.components.CreamScreenWrapper
import com.techquantum.masjidkhata.utils.components.MasjidDatePicker
import com.techquantum.masjidkhata.utils.formatDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportsScreen(
    navController: NavHostController,
    viewModel: ReportsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current

    var showFromDatePicker by remember { mutableStateOf(false) }
    var showToDatePicker by remember { mutableStateOf(false) }

    if (showFromDatePicker) {
        MasjidDatePicker(
            initialDateMillis = state.dateRangeStart,
            onDateSelected = { viewModel.onCustomDateRangeChange(it, state.dateRangeEnd) },
            onDismiss = { showFromDatePicker = false }
        )
    }

    if (showToDatePicker) {
        MasjidDatePicker(
            initialDateMillis = state.dateRangeEnd,
            onDateSelected = { viewModel.onCustomDateRangeChange(state.dateRangeStart, it) },
            onDismiss = { showToDatePicker = false }
        )
    }

    CreamScreenWrapper(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = White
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
        val presets = listOf(
            ReportPreset.THIS_MONTH to stringResource(R.string.preset_this_month),
            ReportPreset.LAST_MONTH to stringResource(R.string.preset_last_month),
            ReportPreset.INCOME_ONLY to stringResource(R.string.preset_income_only),
            ReportPreset.EXPENSE_ONLY to stringResource(R.string.preset_expense_only)
        )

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

            items(presets) { (preset, label) ->
                QuickReportItem(
                    name = label,
                    isSelected = preset == state.selectedPreset,
                    onClick = { viewModel.onPresetChange(preset) }
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                DateSelectionCard(
                    fromDate = formatDate(state.dateRangeStart),
                    toDate = formatDate(state.dateRangeEnd),
                    onFromDateClick = { showFromDatePicker = true },
                    onToDateClick = { showToDatePicker = true },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                ReportPreviewCard(
                    mosqueName = state.mosqueName,
                    fromDate = formatDate(state.dateRangeStart),
                    toDate = formatDate(state.dateRangeEnd),
                    totalIncome = state.totalIncome,
                    totalExpense = state.totalExpense,
                    netBalance = state.netBalance,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                ExportActions(
                    onPrintClick = { viewModel.printReport(context) },
                    onPdfClick = { viewModel.generatePdf(context) },
                    onCsvClick = { viewModel.exportCsv(context) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
