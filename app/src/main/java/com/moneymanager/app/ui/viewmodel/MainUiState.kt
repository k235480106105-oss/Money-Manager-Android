package com.moneymanager.app.ui.viewmodel

import com.moneymanager.app.data.local.TransactionEntity
import com.moneymanager.app.data.model.Category
import com.moneymanager.app.data.model.TransactionType
import com.moneymanager.app.data.preferences.UserPreferences

data class CategoryExpenseSummary(
    val category: Category,
    val amount: Long,
    val percentage: Float
)

data class MonthlyBarPoint(
    val year: Int,
    val monthZeroBased: Int,
    val label: String,
    val income: Long,
    val expense: Long
)

data class MainUiState(
    val allTransactions: List<TransactionEntity> = emptyList(),
    val filteredTransactions: List<TransactionEntity> = emptyList(),
    val recentTransactions: List<TransactionEntity> = emptyList(),
    val selectedYear: Int = 2025,
    val selectedMonth: Int = 0, // 0..11
    val totalBalance: Long = 0L,
    val monthlyIncome: Long = 0L,
    val monthlyExpense: Long = 0L,
    val searchQuery: String = "",
    val filterType: TransactionType? = null,
    val filterCategory: Category? = null,
    val categorySummaries: List<CategoryExpenseSummary> = emptyList(),
    val monthlyTrend: List<MonthlyBarPoint> = emptyList(),
    val sampleCount: Int = 0,
    val preferences: UserPreferences = UserPreferences(),
    val isLoading: Boolean = true
) {
    val isOverBudget: Boolean
        get() = preferences.monthlyBudget > 0L && monthlyExpense > preferences.monthlyBudget

    val budgetUsageRatio: Float
        get() = if (preferences.monthlyBudget > 0L) {
            (monthlyExpense.toFloat() / preferences.monthlyBudget.toFloat()).coerceAtLeast(0f)
        } else {
            0f
        }
}
