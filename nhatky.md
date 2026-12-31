# Nhật ký thực hiện Bài tập số 2 — Ứng dụng HanziFlash

- **Họ và tên:** Nguyễn Trung Kiên
- **MSSV:** K235480106037
- **Ngày sinh:** 14/04/2005
- **Lớp:** 59KMT (Lớp hành chính: K59KTP.K01)
- **Học phần:** TEE0419 — Phát triển ứng dụng di động
- **Tên sản phẩm:** HanziFlash
- **Link GitHub:** https://github.com/k235480106037-png/hanziflash-android
- **Ngày thực hiện:** 30/12/2026 – 31/12/2026

---

## 1. Ý tưởng và yêu cầu bài toán
- **Bài toán đặt ra:** Xây dựng ứng dụng Android chạy ngoại tuyến hỗ trợ tự học từ vựng tiếng Trung mọi lúc, giao diện tiếng Việt rõ ràng và dễ thao tác bằng một tay.
- **Yêu cầu cốt lõi:**
  - Kotlin và Jetpack Compose (Material 3), cấu trúc package rõ ràng (`model`, `data`, `ui/screens`, `ui/theme`).
  - Hoạt động offline 100%, lưu trữ từ vựng và tiến độ học cục bộ bằng `SharedPreferences` kết hợp `org.json`.
  - Gồm 3 màn hình chính điều hướng ở thanh dưới cùng: **Thẻ học** (`FlashcardScreen`), **Trắc nghiệm** (`QuizScreen`) và **Kho từ** (`VocabListScreen`).
  - Tích hợp sẵn 20 từ vựng mẫu chia làm 3 chủ đề (*Chào hỏi*, *Số đếm & Thời gian*, *Đời sống*), hỗ trợ thêm/sửa/xóa, đặt lại tiến độ và khôi phục dữ liệu mẫu.

---

## 2. Quá trình trao đổi với AI và chốt prompt cuối cùng
- Trao đổi với AI tối **30/12/2026** (`21:24 – 21:31`) để chốt kiến trúc, cấu trúc 15 file dự án, bộ màu chủ đạo đỏ chu sa (`#B91C1C`) trên nền kem (`#FFFBF5`) và chi tiết prompt đầu vào cho việc sinh mã nguồn.
- Prompt ban đầu đặt mục tiêu `compileSdk = 35`, `targetSdk = 35`, `minSdk = 24`; khi tạo dự án thực tế trên **Android Studio Rabbit 3 | 2026.2.3 Patch 1**, cấu hình được nâng tương thích lên `compileSdk = 37`, `targetSdk = 37`, `minSdk = 24`, Gradle `9.6.0`.

<img src="images/01-y-tuong-prompt.png" width="700" alt="Tóm tắt ý tưởng đã chốt">
<img src="images/01-prompt-phan-1.png" width="700" alt="Prompt cuối - phần 1">
<img src="images/01-prompt-phan-2.png" width="700" alt="Prompt cuối - phần 2">
<img src="images/01-prompt-phan-3.png" width="700" alt="Prompt cuối - phần 3">
<img src="images/01-prompt-phan-4.png" width="700" alt="Prompt cuối - phần 4">

---

## 3. Quá trình sinh code, xử lý lỗi, build APK và đẩy lên GitHub

### 3.1. Sinh mã nguồn trên Google AI Studio
- Sinh đầy đủ bộ 7 file Kotlin cốt lõi (`MainActivity.kt`, `VocabItem.kt`, `VocabRepository.kt`, `Theme.kt`, `FlashcardScreen.kt`, `QuizScreen.kt`, `VocabListScreen.kt`) cùng tài nguyên giao diện (`strings.xml`, `themes.xml`).

*(Chưa có ảnh 02-aistudio-sinh-code.png trong thư mục images/)*

### 3.2. Thiết lập dự án trên Android Studio và khắc phục lỗi phát sinh
- **10:06 – 10:23:** Sau khi đưa `MainActivity.kt` và `Theme.kt` vào dự án, phát sinh lỗi `Unresolved reference 'icons'` ở `Icons.Filled.MenuBook` và `Icons.Filled.Quiz`. Khắc phục bằng cách bổ sung thư viện:
  ```kotlin
  implementation("androidx.compose.material:material-icons-extended")
  ```
  vào `app/build.gradle.kts` rồi chạy **Sync Project with Gradle Files**.
- **10:31:** Khi dán code cho `VocabItem.kt`, lỡ dán nhầm dòng đường dẫn tệp gây lỗi `Expecting a top level declaration :1` và 144 lỗi tham chiếu dây chuyền ở `VocabRepository.kt`. Đã xóa và dán lại đúng code Kotlin từ dòng `package com.k235480106037.hanziflash.model`.
- **10:43 – 10:47:** Hoàn tất đủ 7/7 file Kotlin (`MainActivity.kt` đạt **0 error**) và xác nhận `app/src/main/res/values/strings.xml` khai báo `<string name="app_name">HanziFlash</string>`.

<img src="images/02-androidstudio-code.png" width="700" alt="Mã nguồn MainActivity.kt trong Android Studio">

### 3.3. Biên dịch (Build) và đồng bộ Gradle
- **10:53:** Thực hiện `Build → Generate App Bundles or APKs → Generate APKs` thành công cho module `HanziFlash.app` (`Gradle build finished in 2 m 50 s 827 ms`), không còn lỗi đỏ (chỉ còn 2 cảnh báo deprecation không ảnh hưởng vận hành).
- **12:08:** Đồng bộ Gradle đạt trạng thái `BUILD SUCCESSFUL in 53s`.

<img src="images/04-android-studio-build.png" width="700" alt="Android Studio build thành công">

### 3.4. Đẩy mã nguồn lên GitHub (Public)
- **11:53:** Khi chạy `git add` gặp lỗi `fatal: not a git repository`, đã khởi tạo bằng `git init`, commit mã nguồn, đặt nhánh `main` và nối với repo công khai `https://github.com/k235480106037-png/hanziflash-android.git`.
- **12:01 – 12:09:** Xác nhận commit đầu (`884b279`) đã lên nhánh `main` ở chế độ **Public**.

<img src="images/03-push-github.png" width="700" alt="Đẩy mã nguồn dự án HanziFlash lên GitHub">

---

## 4. Chạy thử ứng dụng thực tế và khắc phục sự cố máy ảo
- **10:55 (Sự cố dung lượng ổ C:):** Máy ảo `Medium Phone API 37.0` báo thiếu bộ nhớ tạo phân vùng `userdata` (ổ `C:` còn `10319.31 MB`, yêu cầu `12288.00 MB`).
- **11:06 – 11:07 (Cách khắc phục):** Tạo thư mục `D:\Android\avd`, đặt biến môi trường `ANDROID_AVD_HOME=D:\Android\avd` qua `setx`, khởi động lại Android Studio, xóa AVD cũ trên ổ `C:` và tạo lại **`Medium Phone`** (`API 37.0 "CinnamonBun"; Android 17.0`, `Google Play Intel x86_64 Atom System Image`, `1080 × 2400`) trên ổ `D:`.
- **11:36 – 11:37 (Kết quả kiểm thử):** Ứng dụng **HanziFlash** chạy ổn định trên cả 3 tab **Thẻ học**, **Trắc nghiệm** và **Kho từ**.

<p>
  <img src="images/05-app-chay-tren-dien-thoai.png" width="260" alt="Màn hình Thẻ học">
  <img src="images/05-app-trac-nghiem.png" width="260" alt="Màn hình Trắc nghiệm">
  <img src="images/05-app-kho-tu.png" width="260" alt="Màn hình Kho từ">
</p>

---

## 5. Tổng kết
Hoàn thành đầy đủ yêu cầu Bài tập số 2 học phần TEE0419: xây dựng ứng dụng **HanziFlash** bằng Kotlin và Jetpack Compose, biên dịch thành công APK, kiểm thử trên máy ảo Android API 37.0, quản lý mã nguồn công khai trên GitHub kèm nhật ký thực hiện và bộ ảnh minh họa.