package com.techquantum.masjidkhata.data.db.dao

import androidx.room.*
import com.techquantum.masjidkhata.data.db.entity.MosqueEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MosqueDao {
    @Query("SELECT * FROM mosques ORDER BY createdAt DESC")
    fun getAllMosques(): Flow<List<MosqueEntity>>

    @Query("SELECT COUNT(*) FROM mosques")
    suspend fun getMosqueCount(): Int

    @Query("SELECT * FROM mosques WHERE id = :id")
    suspend fun getMosqueById(id: Int): MosqueEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMosque(mosque: MosqueEntity): Long

    @Update
    suspend fun updateMosque(mosque: MosqueEntity)

    @Delete
    suspend fun deleteMosque(mosque: MosqueEntity)
}
