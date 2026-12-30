package com.moneymanager.app.data.repository

import com.moneymanager.app.data.local.SampleData
import com.moneymanager.app.data.local.TransactionDao
import com.moneymanager.app.data.local.TransactionEntity
import kotlinx.coroutines.flow.Flow

class TransactionRepository(private val dao: TransactionDao) {
    val allTransactions: Flow<List<TransactionEntity>> = dao.observeAll()
    val sampleCount: Flow<Int> = dao.observeSampleCount()

    suspend fun seedSampleDataIfNeeded() {
        if (dao.countAll() == 0) {
            dao.insertAll(SampleData.initialTransactions())
        }
    }

    suspend fun loadSampleData() {
        dao.insertAll(SampleData.initialTransactions())
    }

    suspend fun insert(transaction: TransactionEntity): Long =
        dao.insert(transaction.copy(isSample = false))

    suspend fun update(transaction: TransactionEntity) =
        dao.update(transaction.copy(isSample = false))

    suspend fun delete(transaction: TransactionEntity) =
        dao.delete(transaction)

    suspend fun deleteSampleData() =
        dao.deleteSampleTransactions()

    suspend fun deleteAll() =
        dao.deleteAll()
}
