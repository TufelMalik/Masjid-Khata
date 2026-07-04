package com.techquantum.masjidkhata.module.history.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techquantum.masjidkhata.module.dashboard.states.UiTransactionItem
import com.techquantum.masjidkhata.module.history.states.HistoryUiState
import com.techquantum.masjidkhata.repository.transaction.TransactionRepository
import com.techquantum.masjidkhata.utils.formatIndianAmount
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HistoryViewModel(
    private val repository: TransactionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HistoryUiState())
    val uiState: StateFlow<HistoryUiState> = _uiState.asStateFlow()

    init {
        loadTransactions()
    }

    private fun loadTransactions() {
        viewModelScope.launch {
            repository.getAllTransactions().collect { list ->
                val uiList: List<UiTransactionItem> = list.map { domainModel ->
                    UiTransactionItem(
                        id = domainModel.id,
                        titleResId = domainModel.titleResId,
                        date = domainModel.dateText, // FIXED: Maps domain dateText property accurately
                        formattedAmount = "₹${formatIndianAmount(domainModel.amount)}",
                        isIncome = domainModel.isIncome,
                        iconType = domainModel.iconType,
                        categoryResId = domainModel.categoryResId
                    )
                }
                // FIXED: Explicit type declarations handle grouping safely
                val grouped: Map<String, List<UiTransactionItem>> = uiList.groupBy { it.date }
                _uiState.update { it.copy(groupedTransactions = grouped) }
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectFilter(filter: String) {
        _uiState.update { it.copy(activeFilter = filter) }
    }

    fun toggleTransactionSelection(id: String) {
        _uiState.update { state ->
            val updated = state.selectedTransactionIds.toMutableSet()
            if (updated.contains(id)) updated.remove(id) else updated.add(id)
            state.copy(
                selectedTransactionIds = updated,
                isSelectMode = updated.isNotEmpty()
            )
        }
    }

    fun clearSelection() {
        _uiState.update { it.copy(selectedTransactionIds = emptySet(), isSelectMode = false) }
    }

    fun deleteSelected() {
        viewModelScope.launch {
            repository.deleteTransactions(_uiState.value.selectedTransactionIds)
            clearSelection()
            loadTransactions()
        }
    }
}