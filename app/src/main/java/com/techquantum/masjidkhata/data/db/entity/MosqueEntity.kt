package com.techquantum.masjidkhata.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mosques")
data class MosqueEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val address: String,
    val contact: String = "",
    val registrationNo: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
