package com.techquantum.masjidkhata.repository.transaction

import com.techquantum.masjidkhata.model.transaction.Transaction
import kotlinx.coroutines.flow.Flow

interface TransactionRepository {
    fun getAllTransactions(): Flow<List<Transaction>>
    fun getCategories(isIncome: Boolean): Flow<List<String>>
    fun getPaymentModes(): Flow<List<String>>
    suspend fun saveTransaction(transaction: Transaction): Result<Unit>
    suspend fun deleteTransactions(ids: Set<String>): Result<Unit>
}