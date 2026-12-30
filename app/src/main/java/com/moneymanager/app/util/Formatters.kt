package com.moneymanager.app.util

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object Formatters {
    private val vietnameseLocale = Locale("vi", "VN")

    private val numberSymbols = DecimalFormatSymbols(vietnameseLocale).apply {
        groupingSeparator = '.'
        decimalSeparator = ','
    }

    private val vndFormatter = DecimalFormat("#,###", numberSymbols)

    fun formatVnd(amount: Long): String {
        val sign = if (amount < 0) "-" else ""
        return "$sign${vndFormatter.format(kotlin.math.abs(amount))} ₫"
    }

    fun formatSignedVnd(amount: Long, isIncome: Boolean): String {
        val sign = if (isIncome) "+" else "-"
        return "$sign${vndFormatter.format(kotlin.math.abs(amount))} ₫"
    }

    fun formatShortVnd(amount: Long): String {
        val abs = kotlin.math.abs(amount)
        return when {
            abs >= 1_000_000_000L -> String.format(vietnameseLocale, "%.1fTỷ", amount / 1_000_000_000.0)
            abs >= 1_000_000L -> String.format(vietnameseLocale, "%.1fTr", amount / 1_000_000.0)
            abs >= 1_000L -> String.format(vietnameseLocale, "%.0fK", amount / 1_000.0)
            else -> amount.toString()
        }
    }

    fun formatDate(timestamp: Long): String {
        val sdf = SimpleDateFormat("dd/MM/yyyy", vietnameseLocale)
        return sdf.format(Date(timestamp))
    }

    fun formatMonthYear(year: Int, monthZeroBased: Int): String {
        return "Tháng ${monthZeroBased + 1}/$year"
    }

    fun formatShortMonth(monthZeroBased: Int): String {
        return "T${monthZeroBased + 1}"
    }

    fun parsePositiveVndAmount(rawInput: String): Long? {
        val cleaned = rawInput.replace(".", "")
            .replace(",", "")
            .replace(" ", "")
            .replace("₫", "")
            .trim()
        if (cleaned.isEmpty() || !cleaned.all { it.isDigit() }) {
            return null
        }
        val value = cleaned.toLongOrNull() ?: return null
        return if (value > 0L) value else null
    }

    fun isInMonth(timestamp: Long, year: Int, monthZeroBased: Int): Boolean {
        val cal = Calendar.getInstance().apply { timeInMillis = timestamp }
        return cal.get(Calendar.YEAR) == year && cal.get(Calendar.MONTH) == monthZeroBased
    }
}
