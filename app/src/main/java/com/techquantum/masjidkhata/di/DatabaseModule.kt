package com.techquantum.masjidkhata.di

import android.content.Context
import androidx.room.Room
import com.techquantum.masjidkhata.data.db.MasjidKhataDatabase
import com.techquantum.masjidkhata.data.db.dao.ExpenseDao
import com.techquantum.masjidkhata.data.db.dao.IncomeDao
import com.techquantum.masjidkhata.data.db.dao.MosqueDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MasjidKhataDatabase {
        return Room.databaseBuilder(
            context,
            MasjidKhataDatabase::class.java,
            "masjid_khata_db"
        ).build()
    }

    @Provides
    fun provideMosqueDao(database: MasjidKhataDatabase): MosqueDao {
        return database.mosqueDao()
    }

    @Provides
    fun provideIncomeDao(database: MasjidKhataDatabase): IncomeDao {
        return database.incomeDao()
    }

    @Provides
    fun provideExpenseDao(database: MasjidKhataDatabase): ExpenseDao {
        return database.expenseDao()
    }
}
