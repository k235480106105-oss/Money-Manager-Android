package com.moneymanager.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.moneymanager.app.ui.navigation.MoneyManagerApp
import com.moneymanager.app.ui.theme.MoneyManagerTheme
import com.moneymanager.app.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val app = application as MoneyManagerApplication
        setContent {
            val viewModel: MainViewModel = viewModel(
                factory = MainViewModel.Factory(
                    transactionRepository = app.transactionRepository,
                    preferencesRepository = app.userPreferencesRepository
                )
            )
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            MoneyManagerTheme(darkTheme = uiState.preferences.isDarkMode) {
                MoneyManagerApp(
                    uiState = uiState,
                    onSelectMonth = viewModel::selectMonth,
                    onSearchQueryChange = viewModel::updateSearchQuery,
                    onFilterTypeChange = viewModel::updateFilterType,
                    onFilterCategoryChange = viewModel::updateFilterCategory,
                    onAddTransaction = viewModel::addTransaction,
                    onUpdateTransaction = viewModel::updateTransaction,
                    onDeleteTransaction = viewModel::deleteTransaction,
                    onUpdateProfile = viewModel::updateProfile,
                    onUpdateBudget = viewModel::updateMonthlyBudget,
                    onToggleDarkMode = viewModel::setDarkMode,
                    onDeleteSampleData = viewModel::deleteSampleData,
                    onRestoreSampleData = viewModel::loadSampleData,
                    onDeleteAllData = viewModel::deleteAllData
                )
            }
        }
    }
}
