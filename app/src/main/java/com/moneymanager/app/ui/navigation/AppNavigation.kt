
package com.moneymanager.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PieChart
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.moneymanager.app.data.local.TransactionEntity
import com.moneymanager.app.data.model.Category
import com.moneymanager.app.data.model.PaymentMethod
import com.moneymanager.app.data.model.TransactionType
import com.moneymanager.app.ui.components.TransactionFormSheet
import com.moneymanager.app.ui.screens.OverviewScreen
import com.moneymanager.app.ui.screens.ProfileScreen
import com.moneymanager.app.ui.screens.StatisticsScreen
import com.moneymanager.app.ui.screens.TransactionsScreen
import com.moneymanager.app.ui.theme.EmeraldPrimary
import com.moneymanager.app.ui.viewmodel.MainUiState

sealed class NavTab(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    object Overview : NavTab(
        "overview", "Tổng quan", Icons.Rounded.Home
    )

    object Transactions : NavTab(
        "transactions", "Giao dịch", Icons.AutoMirrored.Rounded.ReceiptLong
    )

    object Statistics : NavTab(
        "statistics", "Thống kê", Icons.Rounded.PieChart
    )

    object Profile : NavTab(
        "profile", "Cá nhân", Icons.Rounded.Person
    )

    companion object {
        // Tạo danh sách mới khi truy cập, tránh lưu danh sách
        // có thể gặp vấn đề trong quá trình khởi tạo đối tượng.
        val items: List<NavTab>
            get() = listOf(
                Overview,
                Transactions,
                Statistics,
                Profile
            )
    }
}

@Composable
fun MoneyManagerApp(
    uiState: MainUiState,
    onSelectMonth: (year: Int, monthZeroBased: Int) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onFilterTypeChange: (TransactionType?) -> Unit,
    onFilterCategoryChange: (Category?) -> Unit,
    onAddTransaction: (Long, String, TransactionType, Category, PaymentMethod, Long) -> Unit,
    onUpdateTransaction: (TransactionEntity, Long, String, TransactionType, Category, PaymentMethod, Long) -> Unit,
    onDeleteTransaction: (TransactionEntity) -> Unit,
    onUpdateProfile: (String, String) -> Unit,
    onUpdateBudget: (Long) -> Unit,
    onToggleDarkMode: (Boolean) -> Unit,
    onDeleteSampleData: () -> Unit,
    onRestoreSampleData: () -> Unit,
    onDeleteAllData: () -> Unit
) {
    val navController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
        ?: NavTab.Overview.route

    var showFormSheet by remember {
        mutableStateOf(false)
    }

    var editingTransaction by remember {
        mutableStateOf<TransactionEntity?>(null)
    }

    val openNewForm = {
        editingTransaction = null
        showFormSheet = true
    }

    val openEditForm: (TransactionEntity) -> Unit = { tx ->
        editingTransaction = tx
        showFormSheet = true
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,

        floatingActionButton = {
            if (
                currentRoute == NavTab.Overview.route ||
                currentRoute == NavTab.Transactions.route
            ) {
                FloatingActionButton(
                    onClick = openNewForm,
                    containerColor = EmeraldPrimary,
                    contentColor = Color.White
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = "Thêm giao dịch"
                    )
                }
            }
        },

        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                NavTab.items.forEach { tab ->
                    val selected = currentRoute == tab.route

                    NavigationBarItem(
                        selected = selected,

                        onClick = {
                            navController.navigate(tab.route) {
                                popUpTo(
                                    navController.graph.findStartDestination().id
                                ) {
                                    saveState = true
                                }

                                launchSingleTop = true
                                restoreState = true
                            }
                        },

                        icon = {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = tab.label
                            )
                        },

                        label = {
                            Text(text = tab.label)
                        },

                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = NavTab.Overview.route,
            modifier = Modifier.padding(innerPadding)
        ) {

            composable(NavTab.Overview.route) {
                OverviewScreen(
                    uiState = uiState,
                    onAddClick = openNewForm,
                    onEditTransaction = openEditForm,
                    onSeeAllTransactions = {
                        navController.navigate(NavTab.Transactions.route) {
                            popUpTo(
                                navController.graph.findStartDestination().id
                            ) {
                                saveState = true
                            }

                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }

            composable(NavTab.Transactions.route) {
                TransactionsScreen(
                    uiState = uiState,
                    onSearchQueryChange = onSearchQueryChange,
                    onFilterTypeChange = onFilterTypeChange,
                    onFilterCategoryChange = onFilterCategoryChange,
                    onEditTransaction = openEditForm,
                    onDeleteTransaction = onDeleteTransaction,
                    onAddClick = openNewForm
                )
            }

            composable(NavTab.Statistics.route) {
                StatisticsScreen(
                    uiState = uiState,
                    onSelectMonth = onSelectMonth
                )
            }

            composable(NavTab.Profile.route) {
                ProfileScreen(
                    uiState = uiState,
                    onUpdateProfile = onUpdateProfile,
                    onUpdateBudget = onUpdateBudget,
                    onToggleDarkMode = onToggleDarkMode,
                    onDeleteSampleData = onDeleteSampleData,
                    onRestoreSampleData = onRestoreSampleData,
                    onDeleteAllData = onDeleteAllData
                )
            }
        }
    }

    if (showFormSheet) {
        TransactionFormSheet(
            editingTransaction = editingTransaction,

            onDismiss = {
                showFormSheet = false
                editingTransaction = null
            },

            onSave = {
                    amount,
                    title,
                    type,
                    category,
                    paymentMethod,
                    timestamp ->

                val current = editingTransaction

                if (current == null) {
                    onAddTransaction(
                        amount,
                        title,
                        type,
                        category,
                        paymentMethod,
                        timestamp
                    )
                } else {
                    onUpdateTransaction(
                        current,
                        amount,
                        title,
                        type,
                        category,
                        paymentMethod,
                        timestamp
                    )
                }

                showFormSheet = false
                editingTransaction = null
            },

            onDelete = if (editingTransaction != null) {
                { tx ->
                    onDeleteTransaction(tx)
                    showFormSheet = false
                    editingTransaction = null
                }
            } else {
                null
            }
        )
    }
}
