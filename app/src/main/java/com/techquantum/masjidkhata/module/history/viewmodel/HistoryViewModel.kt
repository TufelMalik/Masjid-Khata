package com.techquantum.masjidkhata.module.history.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.techquantum.masjidkhata.data.db.dao.ExpenseDao
import com.techquantum.masjidkhata.data.db.dao.IncomeDao
import com.techquantum.masjidkhata.module.history.model.TransactionItem
import com.techquantum.masjidkhata.module.history.model.TransactionType
import com.techquantum.masjidkhata.navigation.MasjidAppRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class FilterType { ALL, INCOME, EXPENSE }

data class HistoryState(
    val allTransactions: List<TransactionItem> = emptyList(),
    val filteredTransactions: List<TransactionItem> = emptyList(),
    val searchQuery: String = "",
    val filterType: FilterType = FilterType.ALL,
    val filterDateRange: Pair<Long, Long>? = null,
    val isLoading: Boolean = true
)

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val incomeDao: IncomeDao,
    private val expenseDao: ExpenseDao,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val mosqueId = savedStateHandle.toRoute<MasjidAppRoute.History>().mosqueId

    private val _state = MutableStateFlow(HistoryState())
    val state: StateFlow<HistoryState> = _state.asStateFlow()

    init {
        loadTransactions()
    }

    private fun loadTransactions() {
        viewModelScope.launch {
            combine(
                incomeDao.getIncomeByMosque(mosqueId),
                expenseDao.getExpenseByMosque(mosqueId)
            ) { incomes, expenses ->
                val incomeItems = incomes.map {
                    TransactionItem(
                        id = it.id,
                        type = TransactionType.INCOME,
                        category = it.category,
                        name = it.donorName,
                        amount = it.amount,
                        dateMs = it.dateTime,
                        paymentMode = it.paymentMode,
                        remarks = it.remarks
                    )
                }
                val expenseItems = expenses.map {
                    TransactionItem(
                        id = it.id,
                        type = TransactionType.EXPENSE,
                        category = it.category,
                        name = it.paidTo,
                        amount = it.amount,
                        dateMs = it.date,
                        paymentMode = it.paymentMode,
                        remarks = it.remarks
                    )
                }
                (incomeItems + expenseItems).sortedByDescending { it.dateMs }
            }.collect { transactions ->
                _state.update { 
                    it.copy(
                        allTransactions = transactions,
                        isLoading = false
                    )
                }
                applyFilters()
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _state.update { it.copy(searchQuery = query) }
        applyFilters()
    }

    fun onFilterTypeChange(type: FilterType) {
        _state.update { it.copy(filterType = type) }
        applyFilters()
    }

    fun onDateRangeChange(range: Pair<Long, Long>?) {
        _state.update { it.copy(filterDateRange = range) }
        applyFilters()
    }

    private fun applyFilters() {
        val currentState = _state.value
        val filtered = currentState.allTransactions.filter { item ->
            val matchesSearch = item.name.contains(currentState.searchQuery, ignoreCase = true) ||
                    item.category.contains(currentState.searchQuery, ignoreCase = true) ||
                    item.remarks.contains(currentState.searchQuery, ignoreCase = true)
            
            val matchesType = when (currentState.filterType) {
                FilterType.ALL -> true
                FilterType.INCOME -> item.type == TransactionType.INCOME
                FilterType.EXPENSE -> item.type == TransactionType.EXPENSE
            }
            
            val matchesDate = currentState.filterDateRange?.let { range ->
                item.dateMs in range.first..range.second
            } ?: true
            
            matchesSearch && matchesType && matchesDate
        }
        _state.update { it.copy(filteredTransactions = filtered) }
    }
}
