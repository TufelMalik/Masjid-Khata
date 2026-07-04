package com.techquantum.masjidkhata.module.history.states

sealed class AddIncomeUiEvent {
    data class AmountChanged(val amount: String) : AddIncomeUiEvent()
    data class DonorNameChanged(val donorName: String) : AddIncomeUiEvent()
    data class OrganizationChanged(val organization: String) : AddIncomeUiEvent()
    data class CategorySelected(val category: String) : AddIncomeUiEvent()
    data class DateChanged(val date: String) : AddIncomeUiEvent()
    data class TimeChanged(val time: String) : AddIncomeUiEvent()
    data class CollectorChanged(val collector: String) : AddIncomeUiEvent()
    data class PaymentModeSelected(val mode: String) : AddIncomeUiEvent()
    data class ReceiptNoChanged(val receiptNo: String) : AddIncomeUiEvent()
    data class RemarksChanged(val remarks: String) : AddIncomeUiEvent()
    data class AttachmentChanged(val uri: String) : AddIncomeUiEvent()
    object SaveTransaction : AddIncomeUiEvent()
    object NavigateBack : AddIncomeUiEvent()
}
