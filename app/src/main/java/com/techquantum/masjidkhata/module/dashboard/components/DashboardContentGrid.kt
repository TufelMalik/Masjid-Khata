package com.techquantum.masjidkhata.module.dashboard.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.module.dashboard.viewmodel.DashboardState
import com.techquantum.masjidkhata.module.dashboard.viewmodel.DashboardViewModel
import com.techquantum.masjidkhata.theme.BorderColor
import com.techquantum.masjidkhata.theme.DividerColor
import com.techquantum.masjidkhata.theme.PrimaryGreen
import com.techquantum.masjidkhata.theme.RedFill
import com.techquantum.masjidkhata.utils.components.MasjidCard

@Composable
fun DashboardContentGrid(
    paddingValues: PaddingValues,
    state: DashboardState,
    viewModel: DashboardViewModel,
    navController: NavHostController
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Month Controller
        item(span = { GridItemSpan(maxLineSpan) }) {
            // MonthSelector might need update to accept year/month
            // For now I'll just pass them
            MonthSelector(
                year = state.selectedYear,
                month = state.selectedMonth,
                onPrev = { 
                    val newMonth = if (state.selectedMonth == 0) 11 else state.selectedMonth - 1
                    val newYear = if (state.selectedMonth == 0) state.selectedYear - 1 else state.selectedYear
                    viewModel.onMonthChange(newYear, newMonth)
                },
                onNext = { 
                    val newMonth = if (state.selectedMonth == 11) 0 else state.selectedMonth + 1
                    val newYear = if (state.selectedMonth == 11) state.selectedYear + 1 else state.selectedYear
                    viewModel.onMonthChange(newYear, newMonth)
                }
            )
        }

        // 2. Total Balance Card
        item(span = { GridItemSpan(maxLineSpan) }) {
            BalanceSummaryCard(
                totalBalance = state.currentBalance
            )
        }

        // 3. Summary Cards (Income & Expense)
        item {
            QuickSummaryCard(
                title = stringResource(id = R.string.label_income_heading),
                amount = state.thisMonthIncome,
                accentColor = PrimaryGreen
            )
        }
        item {
            QuickSummaryCard(
                title = stringResource(id = R.string.label_expense_heading),
                amount = state.thisMonthExpense,
                accentColor = RedFill
            )
        }

        // 4. Pending Salary Banner
        if (state.pendingSalaryCount > 0) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                PendingSalaryBanner(
                    pendingCount = state.pendingSalaryCount,
                    onClick = { viewModel.onHistoryClicked() }
                )
            }
        }

        // 5. Action Buttons
        item(span = { GridItemSpan(maxLineSpan) }) {
            ActionButtonsRow(
                onAddIncome = { viewModel.onAddIncomeClicked() },
                onAddExpense = { viewModel.onAddExpenseClicked() }
            )
        }

        // 6. Recent Transactions Header
        item(span = { GridItemSpan(maxLineSpan) }) {
            RecentTransactionsHeader(
                onViewAll = { viewModel.onHistoryClicked() }
            )
        }

        // 7. Recent Transactions List
        if (state.recentTransactions.isNotEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                MasjidCard(
                    contentPadding = PaddingValues(0.dp),
                    borderColor = BorderColor
                ) {
                    state.recentTransactions.forEachIndexed { index, item ->
                        TransactionRowItem(item = item, onClick = { viewModel.onHistoryClicked() })
                        if (index < (state.recentTransactions.size - 1)) {
                            HorizontalDivider(
                                color = DividerColor,
                                thickness = 1.dp,
                                modifier = Modifier.padding(horizontal = 12.dp)
                            )
                        }
                    }
                }
            }
        } else {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Text(
                    text = "Abhi tak koi lain-dain nahi",
                    modifier = Modifier.padding(16.dp),
                    color = com.techquantum.masjidkhata.theme.TextSecondary
                )
            }
        }
    }
}
