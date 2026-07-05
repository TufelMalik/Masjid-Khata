package com.techquantum.masjidkhata.module.reports.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techquantum.masjidkhata.module.reports.data.ReportsRepository
import com.techquantum.masjidkhata.module.reports.data.ReportsRepositoryImpl
import com.techquantum.masjidkhata.model.reports.ReportData
import com.techquantum.masjidkhata.module.reports.states.ReportsUiState
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ReportsViewModel(
    private val repository: ReportsRepository = ReportsRepositoryImpl()
) : ViewModel() {
    private val _uiState = MutableStateFlow(ReportsUiState())
    val uiState: StateFlow<ReportsUiState> = _uiState.asStateFlow()

    init {
        loadPresets()
        loadReportData(_uiState.value.selectedPreset)
    }

    private fun loadPresets() {
        viewModelScope.launch {
            repository.getReportPresets().collect { presets ->
                _uiState.update { it.copy(presets = presets) }
            }
        }
    }

    fun selectPreset(presetName: String) {
        _uiState.update { it.copy(selectedPreset = presetName) }
        loadReportData(presetName)
    }

    private fun loadReportData(preset: String) {
        viewModelScope.launch {
            repository.getReportData(preset).collect { data ->
                _uiState.update {
                    it.copy(
                        mosqueName = data.mosqueName,
                        fromDate = data.fromDate,
                        toDate = data.toDate,
                        totalIncome = data.totalIncome,
                        totalExpense = data.totalExpense,
                        netBalance = data.netBalance
                    )
                }
            }
        }
    }
}
