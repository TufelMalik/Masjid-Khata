package com.techquantum.masjidkhata.data.db.dao

import androidx.room.*
import com.techquantum.masjidkhata.data.db.entity.ExpenseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expense_entries WHERE mosqueId = :mosqueId ORDER BY date DESC")
    fun getExpenseByMosque(mosqueId: Int): Flow<List<ExpenseEntity>>

    @Query("""
        SELECT * FROM expense_entries 
        WHERE mosqueId = :mosqueId 
        AND date BETWEEN :startMs AND :endMs 
        ORDER BY date DESC
    """)
    fun getExpenseByDateRange(mosqueId: Int, startMs: Long, endMs: Long): Flow<List<ExpenseEntity>>

    @Query("SELECT COALESCE(SUM(amount), 0.0) FROM expense_entries WHERE mosqueId = :mosqueId")
    fun getTotalExpense(mosqueId: Int): Flow<Double>

    @Query("""
        SELECT COALESCE(SUM(amount), 0.0) FROM expense_entries 
        WHERE mosqueId = :mosqueId AND date BETWEEN :startMs AND :endMs
    """)
    fun getExpenseForPeriod(mosqueId: Int, startMs: Long, endMs: Long): Flow<Double>

    @Query("""
        SELECT COUNT(DISTINCT category) FROM expense_entries 
        WHERE mosqueId = :mosqueId 
        AND date BETWEEN :startMs AND :endMs
        AND category IN ('Imam Salary', 'Naib Imam Salary', 'Muazzin Salary')
    """)
    fun getPaidSalaryCountForPeriod(mosqueId: Int, startMs: Long, endMs: Long): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExpense(expense: ExpenseEntity): Long

    @Update
    suspend fun updateExpense(expense: ExpenseEntity)

    @Delete
    suspend fun deleteExpense(expense: ExpenseEntity)

    @Query("DELETE FROM expense_entries WHERE mosqueId = :mosqueId")
    suspend fun deleteAllExpenseForMosque(mosqueId: Int)
}
