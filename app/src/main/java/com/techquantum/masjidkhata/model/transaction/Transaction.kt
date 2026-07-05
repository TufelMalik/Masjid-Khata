package com.techquantum.masjidkhata.model.transaction

data class Transaction(
    val id: String,
    val titleResId: Int,
    val dateText: String,
    val amount: Double,
    val isIncome: Boolean,
    val iconType: IconType,
    val categoryResId: Int,
    val paymentModeText: String
)
