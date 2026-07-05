package com.techquantum.masjidkhata.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "income_entries")
data class IncomeEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val mosqueId: Int,
    val category: String,           // Lillah / Zakat / Sadaqah / Fitra / Chanda /
                                    // Building Fund / Water Fund / Electricity Fund / Other
    val customCategory: String = "", // filled only if category == "Other"
    val donorName: String,
    val organizationName: String = "",
    val amount: Double,
    val dateTime: Long,             // epoch millis
    val collectorName: String,
    val paymentMode: String,        // Cash / UPI / Bank
    val receiptNumber: String = "",
    val remarks: String = "",
    val imageUri: String = ""
)
