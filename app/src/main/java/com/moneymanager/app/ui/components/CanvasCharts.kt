package com.moneymanager.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.moneymanager.app.ui.theme.EmeraldLight
import com.moneymanager.app.ui.theme.EmeraldPrimary
import com.moneymanager.app.ui.theme.ExpenseRed
import com.moneymanager.app.ui.viewmodel.CategoryExpenseSummary
import com.moneymanager.app.ui.viewmodel.MonthlyBarPoint
import com.moneymanager.app.util.Formatters

@Composable
fun IncomeExpenseComparisonBar(
    income: Long,
    expense: Long,
    modifier: Modifier = Modifier
) {
    val maxVal = maxOf(income, expense, 1L).toFloat()
    val incomeColor = EmeraldLight
    val expenseColor = ExpenseRed
    val trackColor = MaterialTheme.colorScheme.surfaceVariant

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Thu nhập",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = Formatters.formatVnd(income),
                style = MaterialTheme.typography.labelLarge,
                color = EmeraldPrimary
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
        ) {
            val radius = CornerRadius(size.height / 2f, size.height / 2f)
            drawRoundRect(color = trackColor, size = size, cornerRadius = radius)
            val width = (income / maxVal) * size.width
            if (width > 0f) {
                drawRoundRect(
                    color = incomeColor,
                    size = Size(width.coerceAtLeast(10f), size.height),
                    cornerRadius = radius
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Chi tiêu",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = Formatters.formatVnd(expense),
                style = MaterialTheme.typography.labelLarge,
                color = expenseColor
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
        ) {
            val radius = CornerRadius(size.height / 2f, size.height / 2f)
            drawRoundRect(color = trackColor, size = size, cornerRadius = radius)
            val width = (expense / maxVal) * size.width
            if (width > 0f) {
                drawRoundRect(
                    color = expenseColor,
                    size = Size(width.coerceAtLeast(10f), size.height),
                    cornerRadius = radius
                )
            }
        }
    }
}

@Composable
fun ExpensePieChart(
    summaries: List<CategoryExpenseSummary>,
    totalExpense: Long,
    modifier: Modifier = Modifier,
    chartSize: Dp = 200.dp
) {
    val ringBg = MaterialTheme.colorScheme.surfaceVariant
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier.size(chartSize),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.size(chartSize)) {
                val strokeWidth = 28.dp.toPx()
                val diameter = size.minDimension - strokeWidth
                val topLeft = Offset(strokeWidth / 2f, strokeWidth / 2f)
                val arcSize = Size(diameter, diameter)

                if (summaries.isEmpty() || totalExpense <= 0L) {
                    drawArc(
                        color = ringBg,
                        startAngle = 0f,
                        sweepAngle = 360f,
                        useCenter = false,
                        topLeft = topLeft,
                        size = arcSize,
                        style = Stroke(width = strokeWidth)
                    )
                } else {
                    var startAngle = -90f
                    val gap = if (summaries.size > 1) 2.5f else 0f
                    summaries.forEach { item ->
                        val rawSweep = (item.amount.toFloat() / totalExpense.toFloat()) * 360f
                        val sweep = (rawSweep - gap).coerceAtLeast(1f)
                        drawArc(
                            color = Color(item.category.colorHex),
                            startAngle = startAngle,
                            sweepAngle = sweep,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
                        )
                        startAngle += rawSweep
                    }
                }
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Tổng chi",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = Formatters.formatShortVnd(totalExpense),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
fun MonthlyIncomeExpenseBarChart(
    points: List<MonthlyBarPoint>,
    modifier: Modifier = Modifier
) {
    val maxVal = points.maxOfOrNull { maxOf(it.income, it.expense) }?.coerceAtLeast(1L) ?: 1L
    val gridColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
    val incomeColor = EmeraldLight
    val expenseColor = ExpenseRed

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            LegendItem(color = incomeColor, label = "Thu nhập")
            LegendItem(color = expenseColor, label = "Chi tiêu")
        }

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
        ) {
            val topPadding = 8.dp.toPx()
            val chartHeight = size.height - topPadding
            val steps = 3
            for (i in 0..steps) {
                val y = topPadding + (chartHeight / steps) * i
                drawLine(
                    color = gridColor,
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 1.dp.toPx()
                )
            }

            if (points.isNotEmpty()) {
                val groupWidth = size.width / points.size
                val barWidth = (groupWidth * 0.28f).coerceAtMost(20.dp.toPx())
                val gap = 4.dp.toPx()

                points.forEachIndexed { index, point ->
                    val centerX = groupWidth * index + groupWidth / 2f

                    val incomeHeight = (point.income.toFloat() / maxVal.toFloat()) * chartHeight
                    if (incomeHeight > 0f) {
                        val h = incomeHeight.coerceAtLeast(4.dp.toPx())
                        drawRoundRect(
                            color = incomeColor,
                            topLeft = Offset(centerX - barWidth - gap / 2f, size.height - h),
                            size = Size(barWidth, h),
                            cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
                        )
                    }

                    val expenseHeight = (point.expense.toFloat() / maxVal.toFloat()) * chartHeight
                    if (expenseHeight > 0f) {
                        val h = expenseHeight.coerceAtLeast(4.dp.toPx())
                        drawRoundRect(
                            color = expenseColor,
                            topLeft = Offset(centerX + gap / 2f, size.height - h),
                            size = Size(barWidth, h),
                            cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            points.forEach { point ->
                Text(
                    text = point.label,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun LegendItem(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(color)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun CategoryProgressBar(
    color: Color,
    fraction: Float,
    modifier: Modifier = Modifier
) {
    val trackColor = MaterialTheme.colorScheme.surfaceVariant
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(8.dp)
            .clip(RoundedCornerShape(4.dp))
    ) {
        drawRect(color = trackColor, size = size)
        val clamped = fraction.coerceIn(0f, 1f)
        if (clamped > 0f) {
            drawRect(color = color, size = Size(size.width * clamped, size.height))
        }
    }
}
