package com.moneymanager.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.moneymanager.app.data.local.TransactionEntity
import com.moneymanager.app.data.model.Category
import com.moneymanager.app.data.model.TransactionType
import com.moneymanager.app.ui.components.EmptyStateView
import com.moneymanager.app.ui.components.TransactionRow
import com.moneymanager.app.ui.theme.ExpenseRed
import com.moneymanager.app.ui.viewmodel.MainUiState
import com.moneymanager.app.util.Formatters

@Composable
fun TransactionsScreen(
    uiState: MainUiState,
    onSearchQueryChange: (String) -> Unit,
    onFilterTypeChange: (TransactionType?) -> Unit,
    onFilterCategoryChange: (Category?) -> Unit,
    onEditTransaction: (TransactionEntity) -> Unit,
    onDeleteTransaction: (TransactionEntity) -> Unit,
    onAddClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var pendingDelete by remember { mutableStateOf<TransactionEntity?>(null) }
    val categoriesForFilter = remember(uiState.filterType) {
        if (uiState.filterType == null) Category.entries else Category.forType(uiState.filterType)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "Sổ giao dịch",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )

            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onSearchQueryChange,
                placeholder = { Text("Tìm nội dung, danh mục, phương thức...") },
                leadingIcon = {
                    Icon(imageVector = Icons.Rounded.Search, contentDescription = null)
                },
                trailingIcon = {
                    if (uiState.searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchQueryChange("") }) {
                            Icon(imageVector = Icons.Rounded.Close, contentDescription = "Xóa tìm kiếm")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )

            // Lọc theo loại
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = uiState.filterType == null,
                    onClick = { onFilterTypeChange(null) },
                    label = { Text("Tất cả") }
                )
                FilterChip(
                    selected = uiState.filterType == TransactionType.INCOME,
                    onClick = { onFilterTypeChange(TransactionType.INCOME) },
                    label = { Text("Thu nhập") }
                )
                FilterChip(
                    selected = uiState.filterType == TransactionType.EXPENSE,
                    onClick = { onFilterTypeChange(TransactionType.EXPENSE) },
                    label = { Text("Chi tiêu") }
                )
            }

            // Lọc theo danh mục
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = uiState.filterCategory == null,
                        onClick = { onFilterCategoryChange(null) },
                        label = { Text("Mọi danh mục") }
                    )
                }
                items(categoriesForFilter) { category ->
                    FilterChip(
                        selected = uiState.filterCategory == category,
                        onClick = {
                            onFilterCategoryChange(
                                if (uiState.filterCategory == category) null else category
                            )
                        },
                        label = { Text(category.displayName) }
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (uiState.filteredTransactions.isEmpty()) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface
                    ) {
                        val isFiltered = uiState.searchQuery.isNotBlank() ||
                            uiState.filterType != null ||
                            uiState.filterCategory != null
                        EmptyStateView(
                            title = if (isFiltered) "Không tìm thấy giao dịch phù hợp" else "Chưa có giao dịch nào",
                            description = if (isFiltered) {
                                "Thử thay đổi từ khóa tìm kiếm hoặc bỏ bộ lọc đang chọn."
                            } else {
                                "Nhấn nút dấu + để bắt đầu thêm khoản thu hoặc chi tiêu của bạn."
                            },
                            actionLabel = if (isFiltered) "Xóa bộ lọc" else "Thêm giao dịch",
                            onAction = {
                                if (isFiltered) {
                                    onSearchQueryChange("")
                                    onFilterTypeChange(null)
                                    onFilterCategoryChange(null)
                                } else {
                                    onAddClick()
                                }
                            }
                        )
                    }
                }
            } else {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface
                    ) {
                        Column {
                            uiState.filteredTransactions.forEachIndexed { index, tx ->
                                TransactionRow(
                                    transaction = tx,
                                    onClick = { onEditTransaction(tx) },
                                    onDeleteClick = { pendingDelete = tx }
                                )
                                if (index < uiState.filteredTransactions.lastIndex) {
                                    HorizontalDivider(
                                        modifier = Modifier.padding(horizontal = 16.dp),
                                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)
                                    )
                                }
                            }
                        }
                    }
                }
                item {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Hiển thị ${uiState.filteredTransactions.size} giao dịch",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 4.dp)
                    )
                }
            }
        }
    }

    pendingDelete?.let { tx ->
        AlertDialog(
            onDismissRequest = { pendingDelete = null },
            title = { Text("Xóa giao dịch?") },
            text = {
                Text(
                    text = "Bạn có chắc muốn xóa \"${tx.title}\" (${Formatters.formatVnd(tx.amount)}) không?",
                    style = MaterialTheme.typography.bodyLarge
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteTransaction(tx)
                        pendingDelete = null
                    }
                ) {
                    Text("Xóa", color = ExpenseRed, fontWeight = FontWeight.SemiBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingDelete = null }) {
                    Text("Hủy")
                }
            }
        )
    }
}
