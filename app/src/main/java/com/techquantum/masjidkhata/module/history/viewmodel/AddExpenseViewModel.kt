package com.techquantum.masjidkhata.module.history.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AddExpenseState(
    val amount: String = "0.00",
    val description: String = "",
    val categories: List<String> = listOf("Imam Tankhwah", "Naib Imam", "Muazzin", "Bijli Bill", "Taamir", "Other"),
    val selectedCategory: String = "Imam Tankhwah",
    val date: String = "27-10-2023",
    val paymentModes: List<String> = listOf("Cash", "UPI", "Bank"),
    val selectedPaymentMode: String = "Cash",
    val paidTo: String = "",
    val attachments: List<String> = emptyList()
)

class AddExpenseViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(AddExpenseState())
    val uiState: StateFlow<AddExpenseState> = _uiState.asStateFlow()

    fun updateAmount(amount: String) {
        if (amount.all { it.isDigit() }) {
            _uiState.value = _uiState.value.copy(amount = amount)
        }
    }

    fun updateDescription(desc: String) {
        _uiState.value = _uiState.value.copy(description = desc)
    }

    fun selectCategory(cat: String) {
        _uiState.value = _uiState.value.copy(selectedCategory = cat)
    }

    fun selectPaymentMode(mode: String) {
        _uiState.value = _uiState.value.copy(selectedPaymentMode = mode)
    }

    fun updateDate(date: String) {
        _uiState.value = _uiState.value.copy(date = date)
    }

    fun updatePaidTo(paidTo: String) {
        _uiState.value = _uiState.value.copy(paidTo = paidTo)
    }

    fun removeAttachment(index: Int) {
        val list = _uiState.value.attachments.toMutableList()
        if (index in list.indices) {
            list.removeAt(index)
            _uiState.value = _uiState.value.copy(attachments = list)
        }
    }

    fun addAttachment() {
        val list = _uiState.value.attachments.toMutableList()
        list.add("receipt_${list.size + 1}.png")
        _uiState.value = _uiState.value.copy(attachments = list)
    }
}
