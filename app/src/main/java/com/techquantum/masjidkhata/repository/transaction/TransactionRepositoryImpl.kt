package com.techquantum.masjidkhata.repository.transaction

import com.techquantum.masjidkhata.R
import com.techquantum.masjidkhata.model.transaction.IconType
import com.techquantum.masjidkhata.model.transaction.Transaction
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class TransactionRepositoryImpl : TransactionRepository {
    private var mockDatabase = mutableListOf(
        Transaction(
            "1",
            R.string.tx_juma_chanda,
            "15 June 2025",
            45200.0,
            true,
            IconType.VOLUNTEER_ACTIVISM,
            R.string.cat_chanda,
            "Naqd"
        ),
        Transaction("2", R.string.tx_bijli_bill, "15 June 2025", 12450.0, false, IconType.ELECTRIC_BOLT, R.string.cat_bijli, "Bank"),
        // FIXED: Used existing clean resource mappings to avoid string drift
        Transaction("3", R.string.tx_zunair_chanda, "14 June 2025", 100000.0, true, IconType.PERSON, R.string.cat_chanda, "Cheque"),
        Transaction("4", R.string.tx_marammat, "14 June 2025", 25000.0, false, IconType.HOME_REPAIR_SERVICE, R.string.cat_repair, "Naqd")
    )

    override fun getAllTransactions(): Flow<List<Transaction>> = flow {
        emit(mockDatabase)
    }

    override fun getCategories(isIncome: Boolean): Flow<List<String>> = flow {
        if (isIncome) {
            emit(listOf("Lillah", "Zakat", "Sadaqah", "Fitra", "Chanda", "Other"))
        } else {
            emit(listOf("Imam Tankhwah", "Naib Imam", "Muazzin", "Bijli Bill", "Taamir", "Other"))
        }
    }

    override fun getPaymentModes(): Flow<List<String>> = flow {
        emit(listOf("Naqd", "UPI", "Bank", "Cheque"))
    }

    // FIXED: Clean abstract function declaration
    override suspend fun saveTransaction(transaction: Transaction): Result<Unit> {
        mockDatabase.add(0, transaction)
        return Result.success(Unit)
    }

    // FIXED: Removed invalid nested keyword wrapper signatures
    override suspend fun deleteTransactions(ids: Set<String>): Result<Unit> {
        mockDatabase.removeAll { it.id in ids }
        return Result.success(Unit)
    }
}