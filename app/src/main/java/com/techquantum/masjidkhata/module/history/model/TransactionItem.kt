package com.techquantum.masjidkhata.module.history.model

enum class TransactionType { INCOME, EXPENSE }

data class TransactionItem(
    val id: Int,
    val type: TransactionType,
    val category: String,
    val name: String,            // donorName for income, paidTo for expense
    val amount: Double,
    val dateMs: Long,
    val paymentMode: String,
    val remarks: String = ""
)
