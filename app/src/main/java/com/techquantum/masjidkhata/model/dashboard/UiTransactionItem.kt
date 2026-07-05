package com.techquantum.masjidkhata.model.dashboard

import androidx.compose.runtime.Immutable
import com.techquantum.masjidkhata.model.transaction.IconType

@Immutable
data class UiTransactionItem(
    val id: String,
    val titleResId: Int,
    val date: String,
    val formattedAmount: String,
    val isIncome: Boolean,
    val iconType: IconType,
    val categoryResId: Int
)
