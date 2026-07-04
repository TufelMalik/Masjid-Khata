package com.techquantum.masjidkhata.module.history.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techquantum.masjidkhata.module.history.states.AddIncomeUiEvent
import com.techquantum.masjidkhata.module.history.states.AddIncomeUiState
import com.techquantum.masjidkhata.repository.transaction.TransactionRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class AddIncomeViewModel(
    private val repository: TransactionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddIncomeUiState())
    val uiState: StateFlow<AddIncomeUiState> = _uiState.asStateFlow()

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            repository.getCategories(isIncome = true).collect { cats ->
                _uiState.update { it.copy(categories = cats, selectedCategory = cats.firstOrNull() ?: "Lillah") }
            }
        }
        viewModelScope.launch {
            repository.getPaymentModes().collect { modes ->
                _uiState.update { it.copy(paymentModes = modes, selectedMode = modes.firstOrNull() ?: "Cash") }
            }
        }
    }

    fun onEvent(event: AddIncomeUiEvent) {
        when (event) {
            is AddIncomeUiEvent.AmountChanged -> _uiState.update { it.copy(amount = event.amount) }
            is AddIncomeUiEvent.DonorNameChanged -> _uiState.update { it.copy(donorName = event.donorName) }
            is AddIncomeUiEvent.OrganizationChanged -> _uiState.update { it.copy(organization = event.organization) }
            is AddIncomeUiEvent.CategorySelected -> _uiState.update { it.copy(selectedCategory = event.category) }
            is AddIncomeUiEvent.DateChanged -> _uiState.update { it.copy(date = event.date) }
            is AddIncomeUiEvent.TimeChanged -> _uiState.update { it.copy(time = event.time) }
            is AddIncomeUiEvent.CollectorChanged -> _uiState.update { it.copy(collector = event.collector) }
            is AddIncomeUiEvent.PaymentModeSelected -> _uiState.update { it.copy(selectedMode = event.mode) }
            is AddIncomeUiEvent.ReceiptNoChanged -> _uiState.update { it.copy(receiptNo = event.receiptNo) }
            is AddIncomeUiEvent.RemarksChanged -> _uiState.update { it.copy(remarks = event.remarks) }
            is AddIncomeUiEvent.AttachmentChanged -> _uiState.update { it.copy(attachmentUri = event.uri) }
            AddIncomeUiEvent.SaveTransaction -> saveTransaction()
            AddIncomeUiEvent.NavigateBack -> { /* Handle in UI */ }
        }
    }

    private fun saveTransaction() {
        // Implementation for saving
    }
}
