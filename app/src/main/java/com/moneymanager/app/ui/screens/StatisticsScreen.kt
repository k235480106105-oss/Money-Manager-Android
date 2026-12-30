package com.moneymanager.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.moneymanager.app.ui.components.CategoryProgressBar
import com.moneymanager.app.ui.components.EmptyStateView
import com.moneymanager.app.ui.components.ExpensePieChart
import com.moneymanager.app.ui.components.MonthSelector
import com.moneymanager.app.ui.components.MonthlyIncomeExpenseBarChart
import com.moneymanager.app.ui.theme.EmeraldPrimary
import com.moneymanager.app.ui.theme.ExpenseRed
import com.moneymanager.app.ui.viewmodel.MainUiState
import com.moneymanager.app.util.Formatters

@Composable
fun StatisticsScreen(
    uiState: MainUiState,
    onSelectMonth: (year: Int, monthZeroBased: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Thống kê & phân tích",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        item {
            MonthSelector(
                selectedYear = uiState.selectedYear,
                selectedMonthZeroBased = uiState.selectedMonth,
                onSelectMonth = onSelectMonth
            )
        }

        // Tóm tắt nhanh tháng đang chọn
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MetricBox(
                    label = "Tổng thu",
                    value = Formatters.formatVnd(uiState.monthlyIncome),
                    valueColor = EmeraldPrimary,
                    modifier = Modifier.weight(1f)
                )
                MetricBox(
                    label = "Tổng chi",
                    value = Formatters.formatVnd(uiState.monthlyExpense),
                    valueColor = ExpenseRed,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Biểu đồ tròn tỷ lệ chi tiêu theo danh mục
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "Tỷ lệ chi tiêu theo danh mục",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    if (uiState.categorySummaries.isEmpty()) {
                        EmptyStateView(
                            title = "Chưa có khoản chi trong tháng",
                            description = "Chọn tháng khác hoặc thêm khoản chi tiêu để xem biểu đồ phân bổ."
                        )
                    } else {
                        ExpensePieChart(
                            summaries = uiState.categorySummaries,
                            totalExpense = uiState.monthlyExpense
                        )
                    }
                }
            }
        }

        // Biểu đồ cột thu nhập và chi tiêu 6 tháng gần nhất
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "Thu nhập & chi tiêu 6 tháng",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    MonthlyIncomeExpenseBarChart(points = uiState.monthlyTrend)
                }
            }
        }

        // Tổng hợp chi tiêu từng danh mục
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "Chi tiết theo danh mục",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (uiState.categorySummaries.isEmpty()) {
                        Text(
                            text = "Không có dữ liệu chi tiêu trong ${Formatters.formatMonthYear(uiState.selectedYear, uiState.selectedMonth)}.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        uiState.categorySummaries.forEach { summary ->
                            val color = Color(summary.category.colorHex)
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier
                                                .size(10.dp)
                                                .clip(RoundedCornerShape(3.dp))
                                                .background(color)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = summary.category.displayName,
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                    Text(
                                        text = "${Formatters.formatVnd(summary.amount)} (${String.format("%.1f%%", summary.percentage)})",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                CategoryProgressBar(
                                    color = color,
                                    fraction = summary.percentage / 100f
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MetricBox(
    label: String,
    value: String,
    valueColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = valueColor,
                maxLines = 1
            )
        }
    }
}
