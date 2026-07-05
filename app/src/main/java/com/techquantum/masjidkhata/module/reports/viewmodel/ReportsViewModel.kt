package com.techquantum.masjidkhata.module.reports.viewmodel

import android.content.Context
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.techquantum.masjidkhata.data.db.dao.ExpenseDao
import com.techquantum.masjidkhata.data.db.dao.IncomeDao
import com.techquantum.masjidkhata.data.db.dao.MosqueDao
import com.techquantum.masjidkhata.module.history.model.TransactionItem
import com.techquantum.masjidkhata.module.history.model.TransactionType
import com.techquantum.masjidkhata.navigation.MasjidAppRoute
import com.techquantum.masjidkhata.utils.getMonthEndMs
import com.techquantum.masjidkhata.utils.getMonthStartMs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

enum class ReportPreset { THIS_MONTH, LAST_MONTH, INCOME_ONLY, EXPENSE_ONLY, CUSTOM }

data class ReportsState(
    val mosqueName: String = "",
    val selectedPreset: ReportPreset = ReportPreset.THIS_MONTH,
    val dateRangeStart: Long = 0,
    val dateRangeEnd: Long = 0,
    val totalIncome: Double = 0.0,
    val totalExpense: Double = 0.0,
    val netBalance: Double = 0.0,
    val transactions: List<TransactionItem> = emptyList(),
    val isGenerating: Boolean = false
)

@HiltViewModel
class ReportsViewModel @Inject constructor(
    private val mosqueDao: MosqueDao,
    private val incomeDao: IncomeDao,
    private val expenseDao: ExpenseDao,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val mosqueId = savedStateHandle.toRoute<MasjidAppRoute.Reports>().mosqueId

    private val _state = MutableStateFlow(ReportsState())
    val state: StateFlow<ReportsState> = _state.asStateFlow()

    init {
        val calendar = Calendar.getInstance()
        onPresetChange(ReportPreset.THIS_MONTH)
        loadMosqueInfo()
    }

    private fun loadMosqueInfo() {
        viewModelScope.launch {
            val mosque = mosqueDao.getMosqueById(mosqueId)
            _state.update { it.copy(mosqueName = mosque?.name ?: "") }
        }
    }

    fun onPresetChange(preset: ReportPreset) {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)

        val (start, end) = when (preset) {
            ReportPreset.THIS_MONTH -> {
                Pair(getMonthStartMs(year, month), getMonthEndMs(year, month))
            }
            ReportPreset.LAST_MONTH -> {
                calendar.add(Calendar.MONTH, -1)
                val lastYear = calendar.get(Calendar.YEAR)
                val lastMonth = calendar.get(Calendar.MONTH)
                Pair(getMonthStartMs(lastYear, lastMonth), getMonthEndMs(lastYear, lastMonth))
            }
            ReportPreset.INCOME_ONLY, ReportPreset.EXPENSE_ONLY -> {
                Pair(0L, System.currentTimeMillis())
            }
            ReportPreset.CUSTOM -> {
                Pair(_state.value.dateRangeStart, _state.value.dateRangeEnd)
            }
        }

        _state.update { it.copy(selectedPreset = preset, dateRangeStart = start, dateRangeEnd = end) }
        loadData()
    }

    fun onCustomDateRangeChange(start: Long, end: Long) {
        _state.update { it.copy(selectedPreset = ReportPreset.CUSTOM, dateRangeStart = start, dateRangeEnd = end) }
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            val currentState = _state.value
            val start = currentState.dateRangeStart
            val end = currentState.dateRangeEnd

            combine(
                incomeDao.getIncomeByDateRange(mosqueId, start, end),
                expenseDao.getExpenseByDateRange(mosqueId, start, end)
            ) { incomes, expenses ->
                val incomeItems = incomes.map {
                    TransactionItem(it.id, TransactionType.INCOME, it.category, it.donorName, it.amount, it.dateTime, it.paymentMode)
                }
                val expenseItems = expenses.map {
                    TransactionItem(it.id, TransactionType.EXPENSE, it.category, it.paidTo, it.amount, it.date, it.paymentMode)
                }

                val filtered = when (currentState.selectedPreset) {
                    ReportPreset.INCOME_ONLY -> incomeItems
                    ReportPreset.EXPENSE_ONLY -> expenseItems
                    else -> (incomeItems + expenseItems).sortedByDescending { it.dateMs }
                }

                val totalInc = filtered.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
                val totalExp = filtered.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }

                _state.update { 
                    it.copy(
                        transactions = filtered,
                        totalIncome = totalInc,
                        totalExpense = totalExp,
                        netBalance = totalInc - totalExp
                    )
                }
            }.collect {}
        }
    }

    fun generatePdf(context: Context) {
        // Implementation for PDF generation
    }

    fun exportCsv(context: Context) {
        // Implementation for CSV export
    }

    fun printReport(context: Context) {
        // Implementation for Printing
    }
}
