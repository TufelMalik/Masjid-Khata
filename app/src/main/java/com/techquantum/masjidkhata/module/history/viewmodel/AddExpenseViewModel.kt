package com.techquantum.masjidkhata.module.history.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.techquantum.masjidkhata.data.db.dao.ExpenseDao
import com.techquantum.masjidkhata.data.db.entity.ExpenseEntity
import com.techquantum.masjidkhata.navigation.MasjidAppRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AddExpenseState(
    val category: String = "Other",
    val customCategory: String = "",
    val amount: String = "",
    val selectedDate: Long = System.currentTimeMillis(),
    val paidTo: String = "",
    val paymentMode: String = "Cash",
    val remarks: String = "",
    val attachmentUri: String = "",
    val amountError: String? = null,
    val paidToError: String? = null,
    val categoryError: String? = null,
    val isSaving: Boolean = false,
    val saveSuccess: Boolean = false
)

@HiltViewModel
class AddExpenseViewModel @Inject constructor(
    private val expenseDao: ExpenseDao,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val mosqueId = savedStateHandle.toRoute<MasjidAppRoute.AddExpense>().mosqueId

    private val _state = MutableStateFlow(AddExpenseState())
    val state: StateFlow<AddExpenseState> = _state.asStateFlow()

    fun onCategoryChange(value: String) = _state.update { it.copy(category = value, categoryError = null) }
    fun onCustomCategoryChange(value: String) = _state.update { it.copy(customCategory = value, categoryError = null) }
    fun onAmountChange(value: String) = _state.update { it.copy(amount = value, amountError = null) }
    fun onDateChange(value: Long) = _state.update { it.copy(selectedDate = value) }
    fun onPaidToChange(value: String) = _state.update { it.copy(paidTo = value, paidToError = null) }
    fun onPaymentModeChange(value: String) = _state.update { it.copy(paymentMode = value) }
    fun onRemarksChange(value: String) = _state.update { it.copy(remarks = value) }
    fun onAttachmentUriChange(value: String) = _state.update { it.copy(attachmentUri = value) }

    fun validateAndSave() {
        val currentState = _state.value
        var hasError = false

        if (currentState.category == "Other" && currentState.customCategory.isBlank()) {
            _state.update { it.copy(categoryError = "Category name is required") }
            hasError = true
        }

        val amountVal = currentState.amount.toDoubleOrNull()
        if (amountVal == null) {
            _state.update { it.copy(amountError = "Please enter a valid amount") }
            hasError = true
        } else if (amountVal <= 0) {
            _state.update { it.copy(amountError = "Amount must be greater than zero") }
            hasError = true
        }

        if (currentState.paidTo.isBlank()) {
            _state.update { it.copy(paidToError = "Paid to name is required") }
            hasError = true
        }

        if (hasError) return

        _state.update { it.copy(isSaving = true) }

        viewModelScope.launch {
            val expense = ExpenseEntity(
                mosqueId = mosqueId,
                category = currentState.category,
                customCategory = currentState.customCategory,
                amount = amountVal ?: 0.0,
                date = currentState.selectedDate,
                paidTo = currentState.paidTo,
                paymentMode = currentState.paymentMode,
                remarks = currentState.remarks,
                attachmentUri = currentState.attachmentUri
            )
            expenseDao.insertExpense(expense)
            _state.update { it.copy(isSaving = false, saveSuccess = true) }
        }
    }
}
