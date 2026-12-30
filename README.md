# Money Manager – Quản lý chi tiêu cá nhân

## 1. Giới thiệu dự án

**Money Manager** là ứng dụng Android native hỗ trợ quản lý thu chi cá nhân hoạt động hoàn toàn ngoại tuyến (offline-first). Dữ liệu giao dịch được lưu trữ trực tiếp trên thiết bị bằng **Room Database**, cấu hình người dùng và ngân sách lưu bằng **Jetpack DataStore**, không yêu cầu đăng nhập và không cần kết nối máy chủ.

Giao diện ứng dụng sử dụng **Jetpack Compose + Material 3**, toàn bộ bằng tiếng Việt với bảng màu chủ đạo **xanh lá (Emerald), trắng và xanh navy**, hỗ trợ cả **chế độ sáng và chế độ tối**.

## 2. Mục tiêu xây dựng

- Giúp người dùng ghi chép nhanh chóng các khoản thu nhập và chi tiêu hàng ngày.
- Cung cấp bức tranh trực quan về dòng tiền, số dư hiện tại và tỷ lệ chi tiêu theo từng danh mục.
- Hỗ trợ thiết lập ngân sách hàng tháng và cảnh báo ngay khi chi tiêu vượt hạn mức.
- Áp dụng chuẩn kiến trúc **MVVM** rõ ràng, dễ bảo trì và mở rộng trên nền tảng Android hiện đại.

## 3. Các chức năng chính

### Tổng quan
- Hiển thị tổng số dư hiện tại (tính trên toàn bộ giao dịch).
- Tổng thu nhập và tổng chi tiêu trong tháng đang chọn.
- Biểu đồ so sánh thu nhập và chi tiêu bằng **Jetpack Compose Canvas**.
- Cảnh báo tự động khi tổng chi tiêu vượt ngân sách tháng.
- Danh sách **5 giao dịch gần nhất** và nút **Thêm nhanh** giao dịch.

### Giao dịch
- Thêm khoản thu nhập hoặc chi tiêu mới (Bottom Sheet).
- Kiểm tra chặt chẽ dữ liệu đầu vào: không cho phép số tiền trống, không hợp lệ, bằng 0 hoặc nhỏ hơn 0.
- Nhập số tiền (định dạng tiền tệ Việt Nam **VNĐ**), nội dung giao dịch, chọn ngày (`DatePickerDialog`), chọn danh mục và phương thức thanh toán (`Tiền mặt`, `Chuyển khoản`, `Thẻ tín dụng`, `Ví điện tử`).
- Chỉnh sửa và xóa giao dịch kèm hộp thoại xác nhận.
- Tìm kiếm theo nội dung, danh mục, phương thức thanh toán và lọc theo loại/danh mục.
- Hiển thị trạng thái danh sách trống rõ ràng.

### Danh mục giao dịch (10 danh mục)
- **Chi tiêu (7):** Ăn uống, Mua sắm, Đi lại, Học tập, Giải trí, Hóa đơn, Sức khỏe.
- **Thu nhập (3):** Lương, Thưởng, Thu nhập khác.

### Thống kê
- Bộ chọn tháng để xem số liệu của từng tháng cụ thể.
- **Biểu đồ tròn (Donut Pie Chart)** vẽ bằng Jetpack Compose Canvas thể hiện tỷ lệ chi tiêu theo danh mục.
- **Biểu đồ cột (Bar Chart)** vẽ bằng Jetpack Compose Canvas so sánh thu nhập và chi tiêu trong 6 tháng liên tiếp.
- Bảng tổng hợp chi tiêu và phần trăm theo từng danh mục.

### Cá nhân
- Xem và chỉnh sửa thông tin người dùng (tên, email/ghi chú).
- Thiết lập ngân sách chi tiêu hàng tháng, thanh tiến độ và cảnh báo vượt ngân sách.
- Chuyển đổi **Chế độ sáng / tối**.
- Quản lý dữ liệu mẫu ban đầu: xóa riêng dữ liệu mẫu (giữ nguyên dữ liệu thật do người dùng nhập) hoặc tải lại dữ liệu mẫu minh họa khi danh sách trống.
- Xóa toàn bộ dữ liệu khi người dùng xác nhận.

## 4. Công nghệ sử dụng

| Thành phần | Công nghệ / Phiên bản |
| :--- | :--- |
| Ngôn ngữ | Kotlin `2.0.21` |
| Giao diện | Jetpack Compose BOM `2024.12.01`, Material 3 |
| Biểu đồ | Jetpack Compose Canvas |
| Kiến trúc | MVVM (`ViewModel`, `StateFlow`, `Repository`) |
| Điều hướng | Navigation Compose `2.8.5` |
| Cơ sở dữ liệu | Room Database `2.6.1` + KSP `2.0.21-1.0.27` |
| Lưu cấu hình | Jetpack DataStore Preferences `1.1.1` |
| Bất đồng bộ | Kotlin Coroutines `1.9.0` |
| Build tool | Android Gradle Plugin `8.7.3`, Gradle `8.9`, JDK `17` |
| Tương thích | `minSdk 26` (Android 8.0 Oreo trở lên), `targetSdk 35`, `compileSdk 35` |

## 5. Cấu trúc thư mục dự án Android (`android/`)

```text
android/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
│       └── gradle-wrapper.properties
└── app/
    ├── build.gradle.kts
    ├── proguard-rules.pro
    └── src/main/
        ├── AndroidManifest.xml
        ├── res/
        │   ├── drawable/          (Adaptive icon background & foreground)
        │   ├── mipmap-anydpi-v26/ (Launcher icons)
        │   └── values/            (colors.xml, strings.xml, themes.xml)
        └── java/com/moneymanager/app/
            ├── MoneyManagerApplication.kt
            ├── MainActivity.kt
            ├── data/
            │   ├── model/         (TransactionType, Category, PaymentMethod)
            │   ├── local/         (TransactionEntity, TransactionDao, AppDatabase, Converters, SampleData)
            │   ├── preferences/   (UserPreferencesRepository - DataStore)
            │   └── repository/    (TransactionRepository)
            ├── util/
            │   └── Formatters.kt  (Định dạng VNĐ, ngày tháng, kiểm tra số tiền)
            └── ui/
                ├── theme/         (Color.kt, Type.kt, Theme.kt)
                ├── components/    (CanvasCharts, TransactionRow, CategoryIcon, MonthSelector, EmptyStateView, TransactionFormSheet)
                ├── navigation/    (AppNavigation - 4 tab + FAB + BottomSheet)
                ├── viewmodel/     (MainUiState, MainViewModel)
                └── screens/       (OverviewScreen, TransactionsScreen, StatisticsScreen, ProfileScreen)
```

## 6. Hướng dẫn cài đặt và chạy ứng dụng

### Yêu cầu môi trường
- **Android Studio** phiên bản Ladybug (2024.2.1) hoặc mới hơn.
- **JDK 17** (Android Studio mặc định tích hợp sẵn JBR 17/21).
- Thiết bị Android thật hoặc máy ảo Emulator chạy **Android 8.0 (API 26) trở lên**.

### Các bước mở và chạy dự án
1. Tải toàn bộ thư mục dự án Android (hoặc nhấn nút **Tải dự án Android (.zip)** trong bản xem trước web rồi giải nén).
2. Mở **Android Studio** → chọn **Open** → trỏ đến thư mục `android/` (thư mục chứa `settings.gradle.kts`).
3. Chờ Android Studio tự động tải Gradle `8.9` và đồng bộ thư viện (**Gradle Sync**). Nếu cần kết nối mạng để tải dependency lần đầu, đảm bảo máy có Internet.
4. Chọn thiết bị thật (đã bật **USB Debugging**) hoặc máy ảo Emulator (API 26–35).
5. Nhấn nút **Run (Shift + F10)** để biên dịch và cài đặt ứng dụng lên thiết bị.

## 7. Hướng dẫn biên dịch file APK

### Cách 1: Bằng giao diện Android Studio (Khuyên dùng)
- **Debug APK (cài đặt thử nghiệm):**
  1. Vào menu **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
  2. Chờ quá trình hoàn tất, nhấn **locate** trên thông báo góc dưới phải.
  3. File APK nằm tại: `app/build/outputs/apk/debug/app-debug.apk`.
- **Signed Release APK (phát hành):**
  1. Vào menu **Build → Generate Signed Bundle / APK...** → chọn **APK**.
  2. Tạo hoặc chọn keystore có sẵn, chọn build variant **release**.
  3. Nhấn **Create** để xuất file APK đã ký.

### Cách 2: Bằng dòng lệnh (Terminal)
Nếu máy đã cài Gradle wrapper hoặc Gradle 8.9 cục bộ:
```bash
cd android
gradle wrapper --gradle-version 8.9
./gradlew assembleDebug
```
Trên Windows:
```cmd
cd android
gradlew.bat assembleDebug
```
File APK đầu ra nằm tại `android/app/build/outputs/apk/debug/app-debug.apk`.

## 8. Thông tin tác giả

- **Họ và tên:** Vũ Tuấn Đạt
- **MSSV:** K235480106105
- **Lớp:** 59KTP.K01
