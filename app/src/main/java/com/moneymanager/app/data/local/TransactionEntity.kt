package com.moneymanager.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.moneymanager.app.data.model.Category
import com.moneymanager.app.data.model.PaymentMethod
import com.moneymanager.app.data.model.TransactionType

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val amount: Long,
    val title: String,
    val type: TransactionType,
    val category: Category,
    val paymentMethod: PaymentMethod,
    val timestamp: Long,
    val isSample: Boolean = false
)
