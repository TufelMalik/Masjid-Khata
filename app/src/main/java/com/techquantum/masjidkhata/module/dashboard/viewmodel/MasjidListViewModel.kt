package com.techquantum.masjidkhata.module.dashboard.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techquantum.masjidkhata.data.db.dao.ExpenseDao
import com.techquantum.masjidkhata.data.db.dao.IncomeDao
import com.techquantum.masjidkhata.data.db.dao.MosqueDao
import com.techquantum.masjidkhata.data.db.entity.MosqueEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MosqueWithBalance(
    val mosque: MosqueEntity,
    val currentBalance: Double
)

data class MasjidListState(
    val mosques: List<MosqueWithBalance> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class MasjidListViewModel @Inject constructor(
    private val mosqueDao: MosqueDao,
    private val incomeDao: IncomeDao,
    private val expenseDao: ExpenseDao
) : ViewModel() {

    private val _state = MutableStateFlow(MasjidListState())
    val state: StateFlow<MasjidListState> = _state.asStateFlow()

    init {
        loadMosques()
    }

    private fun loadMosques() {
        viewModelScope.launch {
            mosqueDao.getAllMosques().collectLatest { mosqueEntities ->
                val listWithBalance = mosqueEntities.map { mosque ->
                    val totalIncome = incomeDao.getTotalIncome(mosque.id).first()
                    val totalExpense = expenseDao.getTotalExpense(mosque.id).first()
                    MosqueWithBalance(
                        mosque = mosque,
                        currentBalance = totalIncome - totalExpense
                    )
                }
                _state.update { it.copy(mosques = listWithBalance, isLoading = false) }
            }
        }
    }

    fun deleteMosque(mosque: MosqueEntity) {
        viewModelScope.launch {
            incomeDao.deleteAllIncomeForMosque(mosque.id)
            expenseDao.deleteAllExpenseForMosque(mosque.id)
            mosqueDao.deleteMosque(mosque)
        }
    }
}
