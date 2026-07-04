package com.techquantum.masjidkhata.module.history.states

data class AddIncomeUiState(
    val amount: String = "0.00",
    val donorName: String = "",
    val organization: String = "",
    val date: String = "27-10-2023",
    val time: String = "02:00",
    val collector: String = "Treasurer",
    val selectedCategory: String = "Lillah",
    val selectedMode: String = "Cash",
    val receiptNo: String = "",
    val remarks: String = "",
    val attachmentUri: String? = null,
    val categories: List<String> = emptyList(),
    val paymentModes: List<String> = emptyList()
)
