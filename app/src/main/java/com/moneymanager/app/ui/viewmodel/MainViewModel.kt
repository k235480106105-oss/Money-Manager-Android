package com.moneymanager.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.moneymanager.app.data.local.TransactionEntity
import com.moneymanager.app.data.model.Category
import com.moneymanager.app.data.model.PaymentMethod
import com.moneymanager.app.data.model.TransactionType
import com.moneymanager.app.data.preferences.UserPreferencesRepository
import com.moneymanager.app.data.repository.TransactionRepository
import com.moneymanager.app.util.Formatters
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar

private data class FilterState(
    val selectedYear: Int,
    val selectedMonth: Int,
    val searchQuery: String,
    val filterType: TransactionType?,
    val filterCategory: Category?
)

class MainViewModel(
    private val transactionRepository: TransactionRepository,
    private val preferencesRepository: UserPreferencesRepository
) : ViewModel() {

    private val initialCal = Calendar.getInstance()
    private val filterState = MutableStateFlow(
        FilterState(
            selectedYear = initialCal.get(Calendar.YEAR),
            selectedMonth = initialCal.get(Calendar.MONTH),
            searchQuery = "",
            filterType = null,
            filterCategory = null
        )
    )

    init {
        viewModelScope.launch {
            val prefs = preferencesRepository.preferencesFlow.first()
            if (!prefs.sampleInitialized) {
                transactionRepository.seedSampleDataIfNeeded()
                preferencesRepository.markSampleInitialized()
            }
        }
    }

    val uiState: StateFlow<MainUiState> = combine(
        transactionRepository.allTransactions,
        transactionRepository.sampleCount,
        preferencesRepository.preferencesFlow,
        filterState
    ) { transactions, sampleCount, prefs, filter ->
        val totalIncomeAll = transactions
            .filter { it.type == TransactionType.INCOME }
            .sumOf { it.amount }
        val totalExpenseAll = transactions
            .filter { it.type == TransactionType.EXPENSE }
            .sumOf { it.amount }

        val monthTransactions = transactions.filter {
            Formatters.isInMonth(it.timestamp, filter.selectedYear, filter.selectedMonth)
        }
        val monthlyIncome = monthTransactions
            .filter { it.type == TransactionType.INCOME }
            .sumOf { it.amount }
        val monthlyExpense = monthTransactions
            .filter { it.type == TransactionType.EXPENSE }
            .sumOf { it.amount }

        val categoryTotals = monthTransactions
            .filter { it.type == TransactionType.EXPENSE }
            .groupBy { it.category }
            .mapValues { entry -> entry.value.sumOf { it.amount } }
            .toList()
            .sortedByDescending { it.second }

        val categorySummaries = if (monthlyExpense > 0L) {
            categoryTotals.map { (cat, sum) ->
                CategoryExpenseSummary(
                    category = cat,
                    amount = sum,
                    percentage = (sum.toFloat() / monthlyExpense.toFloat()) * 100f
                )
            }
        } else {
            emptyList()
        }

        // Biểu đồ cột 6 tháng kết thúc tại tháng đang chọn
        val monthlyTrend = (5 downTo 0).map { offset ->
            val cal = Calendar.getInstance().apply {
                set(Calendar.YEAR, filter.selectedYear)
                set(Calendar.MONTH, filter.selectedMonth)
                set(Calendar.DAY_OF_MONTH, 1)
                add(Calendar.MONTH, -offset)
            }
            val y = cal.get(Calendar.YEAR)
            val m = cal.get(Calendar.MONTH)
            val inMonth = transactions.filter { Formatters.isInMonth(it.timestamp, y, m) }
            MonthlyBarPoint(
                year = y,
                monthZeroBased = m,
                label = Formatters.formatShortMonth(m),
                income = inMonth.filter { it.type == TransactionType.INCOME }.sumOf { it.amount },
                expense = inMonth.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
            )
        }

        val query = filter.searchQuery.trim().lowercase()
        val filtered = transactions.filter { tx ->
            val matchesQuery = query.isEmpty() ||
                tx.title.lowercase().contains(query) ||
                tx.category.displayName.lowercase().contains(query) ||
                tx.paymentMethod.displayName.lowercase().contains(query)
            val matchesType = filter.filterType == null || tx.type == filter.filterType
            val matchesCategory = filter.filterCategory == null || tx.category == filter.filterCategory
            matchesQuery && matchesType && matchesCategory
        }

        MainUiState(
            allTransactions = transactions,
            filteredTransactions = filtered,
            recentTransactions = transactions.take(5),
            selectedYear = filter.selectedYear,
            selectedMonth = filter.selectedMonth,
            totalBalance = totalIncomeAll - totalExpenseAll,
            monthlyIncome = monthlyIncome,
            monthlyExpense = monthlyExpense,
            searchQuery = filter.searchQuery,
            filterType = filter.filterType,
            filterCategory = filter.filterCategory,
            categorySummaries = categorySummaries,
            monthlyTrend = monthlyTrend,
            sampleCount = sampleCount,
            preferences = prefs,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = MainUiState(
            selectedYear = initialCal.get(Calendar.YEAR),
            selectedMonth = initialCal.get(Calendar.MONTH)
        )
    )

    fun selectMonth(year: Int, monthZeroBased: Int) {
        filterState.value = filterState.value.copy(
            selectedYear = year,
            selectedMonth = monthZeroBased
        )
    }

    fun updateSearchQuery(query: String) {
        filterState.value = filterState.value.copy(searchQuery = query)
    }

    fun updateFilterType(type: TransactionType?) {
        val currentCat = filterState.value.filterCategory
        val nextCat = if (type != null && currentCat != null && currentCat.type != type) {
            null
        } else {
            currentCat
        }
        filterState.value = filterState.value.copy(
            filterType = type,
            filterCategory = nextCat
        )
    }

    fun updateFilterCategory(category: Category?) {
        filterState.value = filterState.value.copy(filterCategory = category)
    }

    fun addTransaction(
        amount: Long,
        title: String,
        type: TransactionType,
        category: Category,
        paymentMethod: PaymentMethod,
        timestamp: Long
    ) {
        if (amount <= 0L) return
        viewModelScope.launch {
            transactionRepository.insert(
                TransactionEntity(
                    amount = amount,
                    title = title.trim().ifEmpty { category.displayName },
                    type = type,
                    category = category,
                    paymentMethod = paymentMethod,
                    timestamp = timestamp,
                    isSample = false
                )
            )
        }
    }

    fun updateTransaction(
        original: TransactionEntity,
        amount: Long,
        title: String,
        type: TransactionType,
        category: Category,
        paymentMethod: PaymentMethod,
        timestamp: Long
    ) {
        if (amount <= 0L) return
        viewModelScope.launch {
            transactionRepository.update(
                original.copy(
                    amount = amount,
                    title = title.trim().ifEmpty { category.displayName },
                    type = type,
                    category = category,
                    paymentMethod = paymentMethod,
                    timestamp = timestamp,
                    isSample = false
                )
            )
        }
    }

    fun deleteTransaction(transaction: TransactionEntity) {
        viewModelScope.launch {
            transactionRepository.delete(transaction)
        }
    }

    fun updateProfile(name: String, email: String) {
        viewModelScope.launch {
            preferencesRepository.updateProfile(name, email)
        }
    }

    fun updateMonthlyBudget(budget: Long) {
        if (budget < 0L) return
        viewModelScope.launch {
            preferencesRepository.updateMonthlyBudget(budget)
        }
    }

    fun setDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setDarkMode(enabled)
        }
    }

    fun deleteSampleData() {
        viewModelScope.launch {
            transactionRepository.deleteSampleData()
        }
    }

    fun loadSampleData() {
        viewModelScope.launch {
            transactionRepository.loadSampleData()
        }
    }

    fun deleteAllData() {
        viewModelScope.launch {
            transactionRepository.deleteAll()
            preferencesRepository.markSampleInitialized()
        }
    }

    class Factory(
        private val transactionRepository: TransactionRepository,
        private val preferencesRepository: UserPreferencesRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
                return MainViewModel(transactionRepository, preferencesRepository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
