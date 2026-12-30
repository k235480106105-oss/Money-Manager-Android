package com.moneymanager.app.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.AttachMoney
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.CreditCard
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Receipt
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.ui.graphics.vector.ImageVector
import com.moneymanager.app.data.model.Category
import com.moneymanager.app.data.model.PaymentMethod

fun Category.iconVector(): ImageVector = when (this) {
    Category.FOOD -> Icons.Rounded.Restaurant
    Category.SHOPPING -> Icons.Rounded.ShoppingBag
    Category.TRANSPORT -> Icons.Rounded.DirectionsCar
    Category.EDUCATION -> Icons.Rounded.School
    Category.ENTERTAINMENT -> Icons.Rounded.SportsEsports
    Category.BILLS -> Icons.Rounded.Receipt
    Category.HEALTH -> Icons.Rounded.Favorite
    Category.SALARY -> Icons.Rounded.AccountBalanceWallet
    Category.BONUS -> Icons.Rounded.CardGiftcard
    Category.OTHER_INCOME -> Icons.Rounded.AttachMoney
}

fun PaymentMethod.iconVector(): ImageVector = when (this) {
    PaymentMethod.CASH -> Icons.Rounded.Payments
    PaymentMethod.BANK_TRANSFER -> Icons.Rounded.AccountBalance
    PaymentMethod.CREDIT_CARD -> Icons.Rounded.CreditCard
    PaymentMethod.E_WALLET -> Icons.Rounded.PhoneAndroid
}
