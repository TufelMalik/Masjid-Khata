package com.techquantum.masjidkhata.data.db.dao

import androidx.room.*
import com.techquantum.masjidkhata.data.db.entity.IncomeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface IncomeDao {
    @Query("SELECT * FROM income_entries WHERE mosqueId = :mosqueId ORDER BY dateTime DESC")
    fun getIncomeByMosque(mosqueId: Int): Flow<List<IncomeEntity>>

    @Query("""
        SELECT * FROM income_entries 
        WHERE mosqueId = :mosqueId 
        AND dateTime BETWEEN :startMs AND :endMs 
        ORDER BY dateTime DESC
    """)
    fun getIncomeByDateRange(mosqueId: Int, startMs: Long, endMs: Long): Flow<List<IncomeEntity>>

    @Query("SELECT COALESCE(SUM(amount), 0.0) FROM income_entries WHERE mosqueId = :mosqueId")
    fun getTotalIncome(mosqueId: Int): Flow<Double>

    @Query("""
        SELECT COALESCE(SUM(amount), 0.0) FROM income_entries 
        WHERE mosqueId = :mosqueId AND dateTime BETWEEN :startMs AND :endMs
    """)
    fun getIncomeForPeriod(mosqueId: Int, startMs: Long, endMs: Long): Flow<Double>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIncome(income: IncomeEntity): Long

    @Update
    suspend fun updateIncome(income: IncomeEntity)

    @Delete
    suspend fun deleteIncome(income: IncomeEntity)

    @Query("DELETE FROM income_entries WHERE mosqueId = :mosqueId")
    suspend fun deleteAllIncomeForMosque(mosqueId: Int)
}
