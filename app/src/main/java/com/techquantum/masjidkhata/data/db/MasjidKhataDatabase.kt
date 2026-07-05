package com.techquantum.masjidkhata.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.techquantum.masjidkhata.data.db.dao.ExpenseDao
import com.techquantum.masjidkhata.data.db.dao.IncomeDao
import com.techquantum.masjidkhata.data.db.dao.MosqueDao
import com.techquantum.masjidkhata.data.db.entity.ExpenseEntity
import com.techquantum.masjidkhata.data.db.entity.IncomeEntity
import com.techquantum.masjidkhata.data.db.entity.MosqueEntity

@Database(
    entities = [MosqueEntity::class, IncomeEntity::class, ExpenseEntity::class],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class MasjidKhataDatabase : RoomDatabase() {
    abstract fun mosqueDao(): MosqueDao
    abstract fun incomeDao(): IncomeDao
    abstract fun expenseDao(): ExpenseDao
}
