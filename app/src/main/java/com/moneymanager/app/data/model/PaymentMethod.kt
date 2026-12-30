package com.moneymanager.app.data.model

enum class PaymentMethod(val displayName: String) {
    CASH("Tiền mặt"),
    BANK_TRANSFER("Chuyển khoản"),
    CREDIT_CARD("Thẻ tín dụng"),
    E_WALLET("Ví điện tử");

    companion object {
        fun fromNameOrDefault(name: String): PaymentMethod =
            entries.firstOrNull { it.name == name } ?: CASH
    }
}
