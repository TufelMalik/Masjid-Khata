package com.techquantum.masjidkhata.module.history.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.module.history.model.TransactionItem
import com.techquantum.masjidkhata.module.history.model.TransactionType
import com.techquantum.masjidkhata.module.history.viewmodel.FilterType
import com.techquantum.masjidkhata.module.history.viewmodel.HistoryViewModel
import com.techquantum.masjidkhata.theme.*
import com.techquantum.masjidkhata.utils.formatDate
import com.techquantum.masjidkhata.utils.formatIndianAmount

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(
    viewModel: HistoryViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        modifier = Modifier.imePadding(),
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                ),
                title = {
                    Text(
                        text = stringResource(R.string.title_history),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryGreen
                    )
                }
            )
        },
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = BgCream
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))
            
            // Search Input
            OutlinedTextField(
                value = state.searchQuery,
                onValueChange = { viewModel.onSearchQueryChange(it) },
                placeholder = {
                    Text(
                        text = stringResource(id = R.string.hint_search_transactions),
                        fontSize = 14.sp,
                        color = TextHint
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = null,
                        tint = TextHint,
                        modifier = Modifier.size(20.dp)
                    )
                },
                singleLine = true,
                textStyle = TextStyle(color = TextPrimary, fontSize = 14.sp),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = PrimaryGreen,
                    unfocusedBorderColor = BorderColor,
                    cursorColor = PrimaryGreen
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Filters
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChipItem(
                    label = stringResource(id = R.string.filter_all),
                    isSelected = state.filterType == FilterType.ALL,
                    onClick = { viewModel.onFilterTypeChange(FilterType.ALL) }
                )
                FilterChipItem(
                    label = stringResource(id = R.string.filter_income),
                    isSelected = state.filterType == FilterType.INCOME,
                    onClick = { viewModel.onFilterTypeChange(FilterType.INCOME) }
                )
                FilterChipItem(
                    label = stringResource(id = R.string.filter_expense),
                    isSelected = state.filterType == FilterType.EXPENSE,
                    onClick = { viewModel.onFilterTypeChange(FilterType.EXPENSE) }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (state.isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = PrimaryGreen)
                }
            } else if (state.filteredTransactions.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = if (state.searchQuery.isEmpty()) stringResource(id = R.string.msg_no_records_found) else stringResource(id = R.string.msg_no_search_results),
                        color = TextSecondary
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    val grouped = state.filteredTransactions.groupBy { formatDate(it.dateMs) }
                    grouped.forEach { (date, transactions) ->
                        item {
                            Text(
                                text = date,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = TextSecondary,
                                modifier = Modifier.padding(vertical = 4.dp)
                            )
                        }
                        items(transactions) { item ->
                            HistoryTransactionCard(item = item)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FilterChipItem(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(9999.dp))
            .background(if (isSelected) PrimaryGreen else Color.White)
            .border(1.dp, if (isSelected) PrimaryGreen else BorderColor, RoundedCornerShape(9999.dp))
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = label,
            color = if (isSelected) Color.White else TextSecondary,
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
private fun HistoryTransactionCard(item: TransactionItem) {
    val isIncome = item.type == TransactionType.INCOME
    
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(if (isIncome) GreenTint else RedTint),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isIncome) Icons.Outlined.VolunteerActivism else Icons.Outlined.ElectricBolt,
                    contentDescription = null,
                    tint = if (isIncome) PrimaryGreen else RedFill,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.name.ifBlank { item.category },
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = TextPrimary
                )
                Text(
                    text = item.category,
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = (if (isIncome) "+" else "−") + formatIndianAmount(item.amount),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = if (isIncome) PrimaryGreen else RedFill
                )
                Spacer(modifier = Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(SurfaceGray)
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(text = item.paymentMode, fontSize = 10.sp, color = TextSecondary)
                }
            }
        }
    }
}
