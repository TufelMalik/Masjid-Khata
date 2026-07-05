package com.techquantum.masjidkhata.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expense_entries")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val mosqueId: Int,
    val category: String,           // Imam Salary / Naib Imam Salary /
                                    // Muazzin Salary / Other
    val customCategory: String = "",
    val amount: Double,
    val date: Long,                 // epoch millis
    val paidTo: String,
    val paymentMode: String,        // Cash / UPI / Bank
    val remarks: String = "",
    val attachmentUri: String = ""
)
