package com.techquantum.masjidkhata.module.history.ui

import com.techquantum.masjidkhata.R
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.techquantum.masjidkhata.module.dashboard.states.UiTransactionItem
import com.techquantum.masjidkhata.module.history.viewmodel.HistoryViewModel
import com.techquantum.masjidkhata.theme.*

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.techquantum.masjidkhata.repository.transaction.TransactionRepositoryImpl

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(
    viewModel: HistoryViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return HistoryViewModel(TransactionRepositoryImpl()) as T
            }
        }
    )
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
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
                    Text(
                        text = if (uiState.isSelectMode) "${uiState.selectedTransactionIds.size} selected" else "Lain-Dain ki Fehrist",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryGreen
                    )
                },
                navigationIcon = {
                    if (uiState.isSelectMode) {
                        IconButton(onClick = { viewModel.clearSelection() }) {
                            Icon(
                                imageVector = Icons.Outlined.Close,
                                contentDescription = null,
                                tint = PrimaryGreen
                            )
                        }
                    }
                }
            )
        },
        bottomBar = {
            if (uiState.isSelectMode) {
                SelectionActionBar(onExport = {}, onDelete = { viewModel.deleteSelected() })
            }
        },
        containerColor = BgCream
    ) { innerPadding ->
        // Mandatory Responsive LazyVerticalGrid Implementation Layout
        LazyVerticalGrid(
            columns = GridCells.Fixed(1),
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Search Input Block Component
            item {
                // FIXED: Modern clean implementation using standard Material 3 components
                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = { viewModel.updateSearchQuery(it) },
                    placeholder = {
                        Text(
                            text = stringResource(id = R.string.hint_search_transactions),
                            fontSize = 14.sp
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Search,
                            contentDescription = "Search icon",
                            tint = TextHint,
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    singleLine = true,
                    textStyle = TextStyle(color = TextPrimary, fontSize = 14.sp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .height(48.dp), // Touch target height alignment
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = SurfaceGray,
                        unfocusedContainerColor = SurfaceGray,
                        focusedBorderColor = PrimaryGreen,
                        unfocusedBorderColor = Color.Transparent
                    )
                )
            }

            // Categorization Chips via Horizontal Flow Layer mapping
            item {
                FlowFiltersRow(
                    selectedFilter = uiState.activeFilter,
                    onSelect = { viewModel.selectFilter(it) })
            }

            // Relational Database mapping iteration
            uiState.groupedTransactions.forEach { (dateHeader, transactions) ->
                item {
                    Text(
                        text = dateHeader,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextSecondary,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }

                items(transactions) { item ->
                    val isSelected = uiState.selectedTransactionIds.contains(item.id)
                    HistoryTransactionCard(
                        item = item,
                        isSelected = isSelected,
                        onClick = {
                            if (uiState.isSelectMode) viewModel.toggleTransactionSelection(item.id)
                        },
                        onLongClick = { viewModel.toggleTransactionSelection(item.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun FlowFiltersRow(selectedFilter: String, onSelect: (String) -> Unit) {
    val items = listOf("Sab", "Aamdan", "Kharcha", "Is Maah", "Pichla Maah")
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        items.forEach { filter ->
            val isActive = filter == selectedFilter
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(9999.dp))
                    .background(if (isActive) GreenFill else Color.White)
                    .border(1.dp, BorderColor, RoundedCornerShape(9999.dp))
                    .clickable { onSelect(filter) }
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(
                    text = filter,
                    color = if (isActive) Color.White else TextSecondary,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun HistoryTransactionCard(
    item: UiTransactionItem,
    isSelected: Boolean,
    onClick: () -> Unit,
    onLongClick: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = if (isSelected) GreenTint else Color.White),
        border = BorderStroke(1.dp, if (isSelected) PrimaryGreen else BorderColor),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(onClick = onClick, onLongClick = onLongClick)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(if (item.isIncome) PrimaryLight else Color(0xFFFFDAD6)),
                contentAlignment = Alignment.Center
            ) {
                if (isSelected) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = PrimaryGreen
                    )
                } else {
                    Icon(
                        imageVector = if (item.isIncome) Icons.Outlined.VolunteerActivism else Icons.Outlined.ElectricBolt,
                        contentDescription = null,
                        tint = if (item.isIncome) PrimaryGreen else RedFill
                    )
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(id = item.titleResId),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = TextPrimary
                )
                Text(
                    text = stringResource(id = item.categoryResId),
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = item.formattedAmount,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = if (item.isIncome) PrimaryGreen else RedFill
                )
                Spacer(modifier = Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(SurfaceGray)
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(text = "Naqd", fontSize = 12.sp, color = TextSecondary)
                }
            }
        }
    }
}

@Composable
private fun SelectionActionBar(onExport: () -> Unit, onDelete: () -> Unit) {
    Surface(
        tonalElevation = 8.dp,
        shadowElevation = 8.dp,
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .height(56.dp)
    ) {
        Row(
            modifier = Modifier
                .background(SurfaceGray)
                .fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onExport,
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Outlined.IosShare,
                    contentDescription = null,
                    tint = PrimaryGreen
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Export", color = PrimaryGreen)
            }
            VerticalDivider(
                color = BorderColor,
                modifier = Modifier
                    .fillMaxHeight()
                    .width(1.dp)
                    .padding(vertical = 12.dp)
            )
            Button(
                onClick = onDelete,
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                modifier = Modifier.weight(1f)
            ) {
                Icon(imageVector = Icons.Outlined.Delete, contentDescription = null, tint = RedFill)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Delete", color = RedFill)
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
fun HistoryScreenPreview() {
    MasjidKhataTheme {
        HistoryScreen(
            viewModel = viewModel()
        )
    }
}