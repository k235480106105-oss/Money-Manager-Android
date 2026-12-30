package com.moneymanager.app.data.model

enum class Category(
    val displayName: String,
    val type: TransactionType,
    val colorHex: Long
) {
    // 7 danh mục chi tiêu
    FOOD("Ăn uống", TransactionType.EXPENSE, 0xFFEA580C),
    SHOPPING("Mua sắm", TransactionType.EXPENSE, 0xFF0284C7),
    TRANSPORT("Đi lại", TransactionType.EXPENSE, 0xFF0D9488),
    EDUCATION("Học tập", TransactionType.EXPENSE, 0xFF4F46E5),
    ENTERTAINMENT("Giải trí", TransactionType.EXPENSE, 0xFFDB2777),
    BILLS("Hóa đơn", TransactionType.EXPENSE, 0xFFD97706),
    HEALTH("Sức khỏe", TransactionType.EXPENSE, 0xFFDC2626),

    // 3 danh mục thu nhập
    SALARY("Lương", TransactionType.INCOME, 0xFF059669),
    BONUS("Thưởng", TransactionType.INCOME, 0xFF10B981),
    OTHER_INCOME("Thu nhập khác", TransactionType.INCOME, 0xFF0F766E);

    companion object {
        fun expenseCategories(): List<Category> =
            entries.filter { it.type == TransactionType.EXPENSE }

        fun incomeCategories(): List<Category> =
            entries.filter { it.type == TransactionType.INCOME }

        fun forType(type: TransactionType): List<Category> =
            entries.filter { it.type == type }

        fun fromNameOrDefault(name: String): Category =
            entries.firstOrNull { it.name == name } ?: FOOD
    }
}
