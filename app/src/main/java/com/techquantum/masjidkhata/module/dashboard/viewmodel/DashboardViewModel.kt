package com.techquantum.masjidkhata.module.dashboard.viewmodel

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
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

data class DashboardState(
    val mosqueName: String = "",
    val mosqueAddress: String = "",
    val selectedMonth: Int = Calendar.getInstance().get(Calendar.MONTH),
    val selectedYear: Int = Calendar.getInstance().get(Calendar.YEAR),
    val totalIncome: Double = 0.0,
    val totalExpense: Double = 0.0,
    val currentBalance: Double = 0.0,
    val thisMonthIncome: Double = 0.0,
    val thisMonthExpense: Double = 0.0,
    val pendingSalaryCount: Int = 0,
    val recentTransactions: List<TransactionItem> = emptyList(),
    val isLoading: Boolean = true
)

sealed class DashboardUiEvent {
    object NavigateToSettings : DashboardUiEvent()
    object NavigateToHistory : DashboardUiEvent()
    object NavigateToAddIncome : DashboardUiEvent()
    object NavigateToAddExpense : DashboardUiEvent()
    object NavigateToReports : DashboardUiEvent()
}

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val mosqueDao: MosqueDao,
    private val incomeDao: IncomeDao,
    private val expenseDao: ExpenseDao,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val mosqueId = savedStateHandle.toRoute<MasjidAppRoute.Dashboard>().mosqueId

    private val _state = MutableStateFlow(DashboardState())
    val state: StateFlow<DashboardState> = _state.asStateFlow()

    private val _uiEvent = MutableSharedFlow<DashboardUiEvent>()
    val uiEvent: SharedFlow<DashboardUiEvent> = _uiEvent.asSharedFlow()

    private val selectedDate = MutableStateFlow(Pair(
        Calendar.getInstance().get(Calendar.YEAR),
        Calendar.getInstance().get(Calendar.MONTH)
    ))

    init {
        loadDashboardData()
    }

    private fun loadDashboardData() {
        viewModelScope.launch {
            val mosque = mosqueDao.getMosqueById(mosqueId)
            _state.update { it.copy(
                mosqueName = mosque?.name ?: "",
                mosqueAddress = mosque?.address ?: ""
            ) }

            combine(
                selectedDate,
                incomeDao.getTotalIncome(mosqueId),
                expenseDao.getTotalExpense(mosqueId)
            ) { date, totalInc, totalExp ->
                val startMs = getMonthStartMs(date.first, date.second)
                val endMs = getMonthEndMs(date.first, date.second)

                val mIncome = incomeDao.getIncomeForPeriod(mosqueId, startMs, endMs).first()
                val mExpense = expenseDao.getExpenseForPeriod(mosqueId, startMs, endMs).first()
                val paidSalaries = expenseDao.getPaidSalaryCountForPeriod(mosqueId, startMs, endMs).first()
                
                val incomes = incomeDao.getIncomeByMosque(mosqueId).first().take(10).map {
                    TransactionItem(it.id, TransactionType.INCOME, it.category, it.donorName, it.amount, it.dateTime, it.paymentMode)
                }
                val expenses = expenseDao.getExpenseByMosque(mosqueId).first().take(10).map {
                    TransactionItem(it.id, TransactionType.EXPENSE, it.category, it.paidTo, it.amount, it.date, it.paymentMode)
                }
                
                val combined = (incomes + expenses).sortedByDescending { it.dateMs }.take(5)

                _state.update { it.copy(
                    selectedYear = date.first,
                    selectedMonth = date.second,
                    totalIncome = totalInc,
                    totalExpense = totalExp,
                    currentBalance = totalInc - totalExp,
                    thisMonthIncome = mIncome,
                    thisMonthExpense = mExpense,
                    pendingSalaryCount = 3 - paidSalaries,
                    recentTransactions = combined,
                    isLoading = false
                ) }
            }.collect {}
        }
    }

    fun onMonthChange(year: Int, month: Int) {
        selectedDate.value = Pair(year, month)
    }

    fun onSettingsClicked() = viewModelScope.launch { _uiEvent.emit(DashboardUiEvent.NavigateToSettings) }
    fun onHistoryClicked() = viewModelScope.launch { _uiEvent.emit(DashboardUiEvent.NavigateToHistory) }
    fun onAddIncomeClicked() = viewModelScope.launch { _uiEvent.emit(DashboardUiEvent.NavigateToAddIncome) }
    fun onAddExpenseClicked() = viewModelScope.launch { _uiEvent.emit(DashboardUiEvent.NavigateToAddExpense) }
    fun onReportsClicked() = viewModelScope.launch { _uiEvent.emit(DashboardUiEvent.NavigateToReports) }
}
