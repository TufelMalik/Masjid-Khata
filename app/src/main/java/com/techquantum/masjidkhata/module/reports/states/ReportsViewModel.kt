package com.techquantum.masjidkhata.module.reports.states

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class ReportsState(
    val selectedPreset: String = "This Month",
    val fromDate: String = "01/10/2023",
    val toDate: String = "31/10/2023",
    val mosqueName: String = "Masjid Al-Huda",
    val previewTotalIncome: Double = 124500.0,
    val previewTotalExpense: Double = 42300.0,
    val previewNetBalance: Double = 82200.0
)

class ReportsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ReportsState())
    val uiState: StateFlow<ReportsState> = _uiState.asStateFlow()

    fun selectPreset(preset: String) {
        val updatedState = when (preset) {
            "This Month" -> _uiState.value.copy(
                selectedPreset = preset,
                fromDate = "01/06/2025",
                toDate = "30/06/2025",
                previewTotalIncome = 85200.0,
                previewTotalExpense = 32450.0,
                previewNetBalance = 52750.0
            )
            "Last Month" -> _uiState.value.copy(
                selectedPreset = preset,
                fromDate = "01/05/2025",
                toDate = "31/05/2025",
                previewTotalIncome = 95000.0,
                previewTotalExpense = 40000.0,
                previewNetBalance = 55000.0
            )
            "Income Only" -> _uiState.value.copy(
                selectedPreset = preset,
                previewTotalIncome = 124500.0,
                previewTotalExpense = 0.0,
                previewNetBalance = 124500.0
            )
            "Expense Only" -> _uiState.value.copy(
                selectedPreset = preset,
                previewTotalIncome = 0.0,
                previewTotalExpense = 42300.0,
                previewNetBalance = -42300.0
            )
            else -> _uiState.value.copy(selectedPreset = preset)
        }
        _uiState.value = updatedState
    }

    fun updateDates(from: String, to: String) {
        _uiState.value = _uiState.value.copy(fromDate = from, toDate = to)
    }
}
