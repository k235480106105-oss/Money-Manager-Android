package com.moneymanager.app

import android.app.Application
import com.moneymanager.app.data.local.AppDatabase
import com.moneymanager.app.data.preferences.UserPreferencesRepository
import com.moneymanager.app.data.repository.TransactionRepository

class MoneyManagerApplication : Application() {
    val database: AppDatabase by lazy { AppDatabase.getInstance(this) }
    val transactionRepository: TransactionRepository by lazy {
        TransactionRepository(database.transactionDao())
    }
    val userPreferencesRepository: UserPreferencesRepository by lazy {
        UserPreferencesRepository(this)
    }
}
