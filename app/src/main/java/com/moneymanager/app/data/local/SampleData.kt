package com.moneymanager.app.data.local

import com.moneymanager.app.data.model.Category
import com.moneymanager.app.data.model.PaymentMethod
import com.moneymanager.app.data.model.TransactionType
import java.util.Calendar

object SampleData {
    private fun dateMillis(monthOffset: Int, dayOfMonth: Int, hour: Int = 12): Long {
        val cal = Calendar.getInstance()
        cal.set(Calendar.DAY_OF_MONTH, 1)
        cal.add(Calendar.MONTH, monthOffset)
        val maxDay = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
        cal.set(Calendar.DAY_OF_MONTH, dayOfMonth.coerceIn(1, maxDay))
        cal.set(Calendar.HOUR_OF_DAY, hour)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }

    fun initialTransactions(): List<TransactionEntity> = listOf(
        // Tháng hiện tại
        TransactionEntity(
            amount = 18_500_000L,
            title = "Lương tháng hiện tại",
            type = TransactionType.INCOME,
            category = Category.SALARY,
            paymentMethod = PaymentMethod.BANK_TRANSFER,
            timestamp = dateMillis(0, 1, 9),
            isSample = true
        ),
        TransactionEntity(
            amount = 2_500_000L,
            title = "Thưởng hoàn thành dự án",
            type = TransactionType.INCOME,
            category = Category.BONUS,
            paymentMethod = PaymentMethod.BANK_TRANSFER,
            timestamp = dateMillis(0, 10, 14),
            isSample = true
        ),
        TransactionEntity(
            amount = 1_200_000L,
            title = "Thu nhập làm thêm cuối tuần",
            type = TransactionType.INCOME,
            category = Category.OTHER_INCOME,
            paymentMethod = PaymentMethod.E_WALLET,
            timestamp = dateMillis(0, 18, 17),
            isSample = true
        ),
        TransactionEntity(
            amount = 4_200_000L,
            title = "Tiền thuê nhà và phí dịch vụ",
            type = TransactionType.EXPENSE,
            category = Category.BILLS,
            paymentMethod = PaymentMethod.BANK_TRANSFER,
            timestamp = dateMillis(0, 3, 10),
            isSample = true
        ),
        TransactionEntity(
            amount = 1_850_000L,
            title = "Đi siêu thị thực phẩm tuần",
            type = TransactionType.EXPENSE,
            category = Category.FOOD,
            paymentMethod = PaymentMethod.CREDIT_CARD,
            timestamp = dateMillis(0, 5, 19),
            isSample = true
        ),
        TransactionEntity(
            amount = 650_000L,
            title = "Khóa học Kotlin Compose nâng cao",
            type = TransactionType.EXPENSE,
            category = Category.EDUCATION,
            paymentMethod = PaymentMethod.BANK_TRANSFER,
            timestamp = dateMillis(0, 7, 20),
            isSample = true
        ),
        TransactionEntity(
            amount = 480_000L,
            title = "Xăng xe và gửi xe tháng",
            type = TransactionType.EXPENSE,
            category = Category.TRANSPORT,
            paymentMethod = PaymentMethod.E_WALLET,
            timestamp = dateMillis(0, 9, 8),
            isSample = true
        ),
        TransactionEntity(
            amount = 1_450_000L,
            title = "Mua áo sơ mi và giày thể thao",
            type = TransactionType.EXPENSE,
            category = Category.SHOPPING,
            paymentMethod = PaymentMethod.CREDIT_CARD,
            timestamp = dateMillis(0, 12, 16),
            isSample = true
        ),
        TransactionEntity(
            amount = 420_000L,
            title = "Xem phim và cà phê cuối tuần",
            type = TransactionType.EXPENSE,
            category = Category.ENTERTAINMENT,
            paymentMethod = PaymentMethod.E_WALLET,
            timestamp = dateMillis(0, 14, 19),
            isSample = true
        ),
        TransactionEntity(
            amount = 590_000L,
            title = "Khám sức khỏe định kỳ & vitamin",
            type = TransactionType.EXPENSE,
            category = Category.HEALTH,
            paymentMethod = PaymentMethod.CASH,
            timestamp = dateMillis(0, 16, 9),
            isSample = true
        ),
        TransactionEntity(
            amount = 145_000L,
            title = "Cơm trưa văn phòng & trà đào",
            type = TransactionType.EXPENSE,
            category = Category.FOOD,
            paymentMethod = PaymentMethod.CASH,
            timestamp = dateMillis(0, 20, 12),
            isSample = true
        ),

        // 1 tháng trước
        TransactionEntity(
            amount = 18_500_000L,
            title = "Lương tháng trước",
            type = TransactionType.INCOME,
            category = Category.SALARY,
            paymentMethod = PaymentMethod.BANK_TRANSFER,
            timestamp = dateMillis(-1, 1, 9),
            isSample = true
        ),
        TransactionEntity(
            amount = 4_100_000L,
            title = "Tiền nhà, điện nước và internet",
            type = TransactionType.EXPENSE,
            category = Category.BILLS,
            paymentMethod = PaymentMethod.BANK_TRANSFER,
            timestamp = dateMillis(-1, 4, 11),
            isSample = true
        ),
        TransactionEntity(
            amount = 3_150_000L,
            title = "Ăn uống sinh hoạt trong tháng",
            type = TransactionType.EXPENSE,
            category = Category.FOOD,
            paymentMethod = PaymentMethod.CASH,
            timestamp = dateMillis(-1, 14, 18),
            isSample = true
        ),
        TransactionEntity(
            amount = 2_200_000L,
            title = "Mua sách chuyên ngành & tai nghe",
            type = TransactionType.EXPENSE,
            category = Category.SHOPPING,
            paymentMethod = PaymentMethod.CREDIT_CARD,
            timestamp = dateMillis(-1, 20, 15),
            isSample = true
        ),

        // 2 tháng trước
        TransactionEntity(
            amount = 17_800_000L,
            title = "Lương tháng",
            type = TransactionType.INCOME,
            category = Category.SALARY,
            paymentMethod = PaymentMethod.BANK_TRANSFER,
            timestamp = dateMillis(-2, 1, 9),
            isSample = true
        ),
        TransactionEntity(
            amount = 1_500_000L,
            title = "Thưởng hiệu suất quý",
            type = TransactionType.INCOME,
            category = Category.BONUS,
            paymentMethod = PaymentMethod.BANK_TRANSFER,
            timestamp = dateMillis(-2, 15, 16),
            isSample = true
        ),
        TransactionEntity(
            amount = 4_050_000L,
            title = "Hóa đơn cố định hàng tháng",
            type = TransactionType.EXPENSE,
            category = Category.BILLS,
            paymentMethod = PaymentMethod.BANK_TRANSFER,
            timestamp = dateMillis(-2, 5, 10),
            isSample = true
        ),
        TransactionEntity(
            amount = 2_800_000L,
            title = "Chi phí ăn uống",
            type = TransactionType.EXPENSE,
            category = Category.FOOD,
            paymentMethod = PaymentMethod.E_WALLET,
            timestamp = dateMillis(-2, 18, 12),
            isSample = true
        ),
        TransactionEntity(
            amount = 980_000L,
            title = "Di chuyển và bảo dưỡng xe",
            type = TransactionType.EXPENSE,
            category = Category.TRANSPORT,
            paymentMethod = PaymentMethod.CASH,
            timestamp = dateMillis(-2, 22, 14),
            isSample = true
        ),

        // 3 tháng trước
        TransactionEntity(
            amount = 17_800_000L,
            title = "Lương tháng",
            type = TransactionType.INCOME,
            category = Category.SALARY,
            paymentMethod = PaymentMethod.BANK_TRANSFER,
            timestamp = dateMillis(-3, 1, 9),
            isSample = true
        ),
        TransactionEntity(
            amount = 4_000_000L,
            title = "Tiền thuê nhà và điện nước",
            type = TransactionType.EXPENSE,
            category = Category.BILLS,
            paymentMethod = PaymentMethod.BANK_TRANSFER,
            timestamp = dateMillis(-3, 3, 11),
            isSample = true
        ),
        TransactionEntity(
            amount = 3_400_000L,
            title = "Ăn uống & gặp gỡ bạn bè",
            type = TransactionType.EXPENSE,
            category = Category.FOOD,
            paymentMethod = PaymentMethod.CASH,
            timestamp = dateMillis(-3, 19, 19),
            isSample = true
        ),
        TransactionEntity(
            amount = 1_100_000L,
            title = "Tài liệu học tập tiếng Anh",
            type = TransactionType.EXPENSE,
            category = Category.EDUCATION,
            paymentMethod = PaymentMethod.E_WALLET,
            timestamp = dateMillis(-3, 24, 15),
            isSample = true
        )
    )
}
