package com.techquantum.masjidkhata.module.dashboard.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.outlined.TrendingUp
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.outlined.ElectricBolt
import androidx.compose.material.icons.outlined.HomeRepairService
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.model.data.IconType
import com.techquantum.masjidkhata.module.dashboard.states.DashboardUiState
import com.techquantum.masjidkhata.module.dashboard.states.UiTransactionItem
import com.techquantum.masjidkhata.module.dashboard.viewmodel.DashboardViewModel
import com.techquantum.masjidkhata.theme.*
import com.techquantum.masjidkhata.utils.components.MasjidCard

@Composable
fun DashboardContentGrid(
    paddingValues: PaddingValues,
    state: DashboardUiState.Success,
    viewModel: DashboardViewModel,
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
            MonthSelector(
                selectedMonth = state.selectedMonth,
                onPrev = { viewModel.prevMonth() },
                onNext = { viewModel.nextMonth() }
            )
        }

        // 2. Total Balance Card
        item(span = { GridItemSpan(maxLineSpan) }) {
            BalanceSummaryCard(
                totalBalance = state.totalBalance,
                balanceTrend = state.balanceTrend
            )
        }

        // 3. Summary Cards (Income & Expense)
        item {
            QuickSummaryCard(
                title = stringResource(id = R.string.label_income_heading),
                amount = state.totalIncome,
                accentColor = PrimaryGreen
            )
        }
        item {
            QuickSummaryCard(
                title = stringResource(id = R.string.label_expense_heading),
                amount = state.totalExpense,
                accentColor = RedFill
            )
        }

        // 4. Pending Salary Banner
        item(span = { GridItemSpan(maxLineSpan) }) {
            PendingSalaryBanner(
                pendingCount = state.pendingSalariesCount,
                onClick = { viewModel.onHistoryClicked() }
            )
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
    }
}

@Composable
private fun MonthSelector(
    selectedMonth: String,
    onPrev: () -> Unit,
    onNext: () -> Unit
) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(32.dp))
                .background(Color.White)
                .border(1.dp, BorderColor, RoundedCornerShape(32.dp))
                .padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Previous",
                tint = TextSecondary,
                modifier = Modifier
                    .size(24.dp)
                    .clickable { onPrev() }
            )
            Text(
                text = selectedMonth,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Next",
                tint = TextSecondary,
                modifier = Modifier
                    .size(24.dp)
                    .clickable { onNext() }
            )
        }
    }
}

@Composable
private fun BalanceSummaryCard(
    totalBalance: String,
    balanceTrend: String
) {
    MasjidCard(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(0.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth().padding(24.dp)) {
            // Background Wallet Icon
            Icon(
                imageVector = Icons.Default.AccountBalanceWallet,
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(80.dp)
                    .alpha(0.1f),
                tint = Color.Black
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(id = R.string.label_balance_heading),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextSecondary,
                    letterSpacing = 1.2.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = totalBalance,
                    fontSize = 38.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryGreen
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.TrendingUp,
                        contentDescription = null,
                        tint = PrimaryGreen,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = balanceTrend,
                        fontSize = 13.sp,
                        color = TextSecondary,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickSummaryCard(
    title: String,
    amount: String,
    accentColor: Color
) {
    MasjidCard(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(0.dp)
    ) {
        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
            // Left Accent Bar
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(5.dp)
                    .background(accentColor)
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = title,
                    color = TextSecondary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = amount,
                    color = accentColor,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun PendingSalaryBanner(
    pendingCount: Int,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(AmberTint)
            .border(1.dp, AmberFill.copy(alpha = 0.15f), RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(FabBrown.copy(alpha = 0.8f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Payments,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(id = R.string.label_salaries_pending, pendingCount),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = FabBrown
                )
                Text(
                    text = stringResource(id = R.string.label_salaries_pending_sub),
                    fontSize = 13.sp,
                    color = FabBrown.copy(alpha = 0.7f)
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                contentDescription = null,
                tint = FabBrown,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
private fun ActionButtonsRow(
    onAddIncome: () -> Unit,
    onAddExpense: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Income Button
        Box(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(12.dp))
                .background(PrimaryGreen)
                .clickable { onAddIncome() }
                .padding(vertical = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(22.dp)
                        .border(1.5.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = stringResource(id = R.string.btn_add_income_action_full),
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Expense Button
        Box(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(12.dp))
                .border(1.dp, RedFill, RoundedCornerShape(12.dp))
                .background(Color.White)
                .clickable { onAddExpense() }
                .padding(vertical = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(22.dp)
                        .border(1.5.dp, RedFill, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Remove,
                        contentDescription = null,
                        tint = RedFill,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = stringResource(id = R.string.btn_add_expense_action_full),
                    color = RedFill,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun RecentTransactionsHeader(
    onViewAll: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Text(
            text = stringResource(id = R.string.header_recent_transactions),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
        Text(
            text = stringResource(id = R.string.btn_view_all_transactions),
            fontSize = 15.sp,
            color = PrimaryGreen,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.clickable { onViewAll() }
        )
    }
}

@Composable
private fun TransactionRowItem(
    item: UiTransactionItem,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        val uiIcon = when (item.iconType) {
            IconType.VOLUNTEER_ACTIVISM -> Icons.Outlined.VolunteerActivism
            IconType.ELECTRIC_BOLT -> Icons.Outlined.ElectricBolt
            IconType.HOME_REPAIR_SERVICE -> Icons.Outlined.HomeRepairService
            IconType.PERSON -> Icons.Outlined.Person
        }

        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(if (item.isIncome) GreenTint else RedTint),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = uiIcon,
                contentDescription = null,
                tint = if (item.isIncome) PrimaryGreen else RedFill,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = stringResource(id = item.titleResId),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = item.date,
                fontSize = 13.sp,
                color = TextSecondary
            )
        }

        Text(
            text = item.formattedAmount,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = if (item.isIncome) PrimaryGreen else RedFill
        )
    }
}
