package com.techquantum.masjidkhata.module.history.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.techquantum.masjidkhata.data.db.dao.IncomeDao
import com.techquantum.masjidkhata.data.db.entity.IncomeEntity
import com.techquantum.masjidkhata.navigation.MasjidAppRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AddIncomeState(
    val category: String = "Chanda",
    val customCategory: String = "",
    val donorName: String = "",
    val organizationName: String = "",
    val amount: String = "",
    val selectedDateTime: Long = System.currentTimeMillis(),
    val collectorName: String = "",
    val paymentMode: String = "Cash",
    val receiptNumber: String = "",
    val remarks: String = "",
    val imageUri: String = "",
    val categoryError: String? = null,
    val donorNameError: String? = null,
    val amountError: String? = null,
    val collectorNameError: String? = null,
    val isSaving: Boolean = false,
    val saveSuccess: Boolean = false
)

@HiltViewModel
class AddIncomeViewModel @Inject constructor(
    private val incomeDao: IncomeDao,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val mosqueId = savedStateHandle.toRoute<MasjidAppRoute.AddIncome>().mosqueId

    private val _state = MutableStateFlow(AddIncomeState())
    val state: StateFlow<AddIncomeState> = _state.asStateFlow()

    fun onCategoryChange(value: String) = _state.update { it.copy(category = value, categoryError = null) }
    fun onCustomCategoryChange(value: String) = _state.update { it.copy(customCategory = value, categoryError = null) }
    fun onDonorNameChange(value: String) = _state.update { it.copy(donorName = value, donorNameError = null) }
    fun onOrganizationNameChange(value: String) = _state.update { it.copy(organizationName = value) }
    fun onAmountChange(value: String) = _state.update { it.copy(amount = value, amountError = null) }
    fun onDateTimeChange(value: Long) = _state.update { it.copy(selectedDateTime = value) }
    fun onCollectorNameChange(value: String) = _state.update { it.copy(collectorName = value, collectorNameError = null) }
    fun onPaymentModeChange(value: String) = _state.update { it.copy(paymentMode = value) }
    fun onReceiptNumberChange(value: String) = _state.update { it.copy(receiptNumber = value) }
    fun onRemarksChange(value: String) = _state.update { it.copy(remarks = value) }
    fun onImageUriChange(value: String) = _state.update { it.copy(imageUri = value) }

    fun validateAndSave() {
        val currentState = _state.value
        var hasError = false

        if (currentState.category == "Other" && currentState.customCategory.isBlank()) {
            _state.update { it.copy(categoryError = "Category name is required") }
            hasError = true
        }

        if (currentState.donorName.isBlank()) {
            _state.update { it.copy(donorNameError = "Donor name is required") }
            hasError = true
        } else if (currentState.donorName.length < 2) {
            _state.update { it.copy(donorNameError = "Name must be at least 2 characters long") }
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

        if (currentState.collectorName.isBlank()) {
            _state.update { it.copy(collectorNameError = "Collector name is required") }
            hasError = true
        }

        if (hasError) return

        _state.update { it.copy(isSaving = true) }

        viewModelScope.launch {
            val income = IncomeEntity(
                mosqueId = mosqueId,
                category = currentState.category,
                customCategory = currentState.customCategory,
                donorName = currentState.donorName,
                organizationName = currentState.organizationName,
                amount = amountVal ?: 0.0,
                dateTime = currentState.selectedDateTime,
                collectorName = currentState.collectorName,
                paymentMode = currentState.paymentMode,
                receiptNumber = currentState.receiptNumber,
                remarks = currentState.remarks,
                imageUri = currentState.imageUri
            )
            incomeDao.insertIncome(income)
            _state.update { it.copy(isSaving = false, saveSuccess = true) }
        }
    }
}
