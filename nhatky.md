# Nhật ký thực hiện Bài tập số 2 — Ứng dụng HanziFlash

- **Họ và tên:** Nguyễn Trung Kiên
- **MSSV:** K235480106037
- **Ngày sinh:** 14/04/2005
- **Lớp:** 59KMT (Lớp hành chính: K59KTP.K01)
- **Học phần:** TEE0419 — Phát triển ứng dụng di động
- **Tên sản phẩm:** HanziFlash
- **Link GitHub:** https://github.com/k235480106037-png/hanziflash-android
- **Ngày thực hiện:** 31/12/2026

---

## 1. Ý tưởng và yêu cầu bài toán
- **Bài toán đặt ra:** Xây dựng một ứng dụng Android chạy ngoại tuyến hỗ trợ tự học từ vựng tiếng Trung mọi lúc, giao diện tiếng Việt rõ ràng và dễ thao tác bằng một tay.
- **Yêu cầu cốt lõi của sản phẩm:**
  - Sử dụng Kotlin và Jetpack Compose (Material 3).
  - Tổ chức mã nguồn theo cấu trúc package rõ ràng (`model`, `data`, `ui/screens`, `ui/theme`).
  - Hoạt động offline 100%, lưu trữ từ vựng và tiến độ học trực tiếp trên máy bằng JSON.
  - Gồm 3 màn hình chính điều hướng qua thanh dưới cùng: **Thẻ học** (`FlashcardScreen`), **Trắc nghiệm** (`QuizScreen`) và **Kho từ** (`VocabListScreen`).
  - Hỗ trợ các thao tác: thêm/sửa/xóa từ vựng, khôi phục bộ từ mẫu, đánh dấu đã thuộc và đặt lại tiến độ học.

---

## 2. Quá trình trao đổi với AI và chốt prompt cuối cùng
- Sử dụng **Google AI Studio** (phiên *"Ứng Dụng Học Hán Tự"*, mô hình `Gemini Hydrogen` / `gemini-4-hydrogen`, mức suy luận `Extra High`, tổng ngữ cảnh `26 849 tokens`) để chốt kiến trúc ứng dụng và sinh toàn bộ mã nguồn dự án.
- **Tóm tắt nội dung prompt cuối cùng dùng để sinh mã nguồn:**
  - Xây dựng ứng dụng Android offline **HanziFlash** bằng Kotlin và Jetpack Compose với `package com.k235480106037.hanziflash`, `minSdk 24`.
  - Mô hình dữ liệu `VocabItem` gồm các trường: `id`, `hanzi`, `pinyin`, `meaning`, `exampleHanzi`, `examplePinyin`, `exampleMeaning`, `isLearned`.
  - Lớp `VocabRepository` đọc/ghi danh sách từ vựng cục bộ dưới dạng JSON (`org.json.JSONArray`, `org.json.JSONObject`) và hỗ trợ khôi phục dữ liệu mẫu.
  - Thiết kế 3 màn hình: `FlashcardScreen` (lật thẻ, xem ví dụ, đánh dấu đã thuộc), `QuizScreen` (kiểm tra trắc nghiệm), `VocabListScreen` (tìm kiếm, thêm, sửa, xóa từ vựng) cùng bộ màu `Theme.kt` (`CinnabarRed`, `CinnabarSoft`, `CreamBackground`, `CardWhite`, `TextMuted`).
  - Sinh đầy đủ các file Kotlin, `strings.xml`, `themes.xml` (`Theme.HanziFlash`, màu thanh trạng thái `#B91C1C`) và hướng dẫn trong `README.md`.

<img src="images/01-y-tuong-prompt.png" width="700" alt="Ý tưởng và prompt cuối cùng trên AI">

---

## 3. Quá trình sinh code, xử lý lỗi, build APK và đẩy lên GitHub

### 3.1. Sinh mã nguồn trên Google AI Studio
- Thu được bộ mã nguồn gồm 7 file Kotlin cốt lõi (`MainActivity.kt`, `VocabItem.kt`, `VocabRepository.kt`, `Theme.kt`, `FlashcardScreen.kt`, `QuizScreen.kt`, `VocabListScreen.kt`) cùng tài nguyên giao diện (`strings.xml`, `themes.xml`).

<img src="images/02-aistudio-sinh-code.png" width="700" alt="Sinh mã nguồn Kotlin trên Google AI Studio">

### 3.2. Thiết lập dự án trên Android Studio và khắc phục lỗi phát sinh
- **09:19 – 09:56:** Khởi tạo dự án **HanziFlash** (`Empty Activity` — Compose) trên **Android Studio Rabbit 3 | 2026.2.3 Patch 1** tại `D:\AndroidProjects\hanziflash-android` (`minSdk = 24`, `compileSdk = 37`, `targetSdk = 37`, Gradle `9.6.0`). Giữ nguyên toàn bộ file Gradle gốc do Android Studio tạo để đảm bảo tương thích phiên bản.
- **10:06 – 10:23:** Sau khi chép `MainActivity.kt`, Android Studio báo lỗi `Unresolved reference 'icons'` ở `Icons.Filled.MenuBook` và `Icons.Filled.Quiz`. Đã xử lý bằng cách thêm thư viện:
  ```kotlin
  implementation("androidx.compose.material:material-icons-extended")
  ```
  vào khối `dependencies` trong `app/build.gradle.kts` và chạy **Sync Project with Gradle Files**.
- **10:31:** Khi tạo và dán code cho `VocabItem.kt` và `VocabRepository.kt`, phát sinh lỗi `Expecting a top level declaration :1` do vô tình dán nhầm dòng đường dẫn tệp vào `VocabItem.kt`, kéo theo 144 lỗi tham chiếu dây chuyền ở `VocabRepository.kt`. Đã dán lại đúng nội dung Kotlin từ dòng `package com.k235480106037.hanziflash.model` và hết toàn bộ lỗi dây chuyền.
- **10:43 – 10:47:** Hoàn thiện đủ 7/7 file Kotlin (`MainActivity.kt` đạt **0 error**, chỉ còn 2 cảnh báo deprecation của thư viện không ảnh hưởng biên dịch) và xác nhận `app/src/main/res/values/strings.xml` có `<string name="app_name">HanziFlash</string>`.

### 3.3. Biên dịch (Build) ra file APK
- **10:53:** Thực hiện `Build → Generate App Bundles or APKs → Generate APKs`. Kết quả biên dịch thành công (`Gradle build finished in 2 m 50 s 827 ms`), xuất APK cho module `HanziFlash.app` mà không có lỗi đỏ.

<img src="images/04-android-studio-build.png" width="700" alt="Android Studio build APK thành công">

### 3.4. Đẩy mã nguồn lên GitHub (Public)
- Tạo repository chế độ **Public** tên `hanziflash-android` trên tài khoản `k235480106037-png` và đẩy toàn bộ mã nguồn, `README.md`, `nhatky.md` cùng thư mục `images/` lên nhánh `main`.

<img src="images/03-push-github.png" width="700" alt="Đẩy mã nguồn dự án HanziFlash lên GitHub">

---

## 4. Chạy thử ứng dụng thực tế và khắc phục sự cố máy ảo
- **10:55 (Sự cố dung lượng ổ C:):** Khi khởi chạy máy ảo `Medium Phone API 37.0`, Android Studio báo lỗi thiếu bộ nhớ để tạo phân vùng `userdata` (ổ `C:` chỉ còn `10319.31 MB`, trong khi máy ảo yêu cầu `12288.00 MB`).
- **11:06 – 11:07 (Cách khắc phục):** Tạo thư mục `D:\Android\avd`, cấu hình biến môi trường người dùng `ANDROID_AVD_HOME=D:\Android\avd` bằng lệnh `setx`, khởi động lại Android Studio, xóa máy ảo cũ trên ổ `C:` và tạo lại máy ảo **`Medium Phone`** (`API 37.0 "CinnamonBun"; Android 17.0`, `Google Play Intel x86_64 Atom System Image`, độ phân giải `1080 × 2400`) lưu sang ổ `D:`.
- **Kết quả kiểm thử chức năng:** Cài đặt và mở ứng dụng **HanziFlash** thành công, kiểm tra hoạt động ổn định trên cả 3 tab **Thẻ học**, **Trắc nghiệm** và **Kho từ** (lật thẻ, đánh dấu đã thuộc, tìm kiếm và thao tác dữ liệu offline bình thường).

<img src="images/05-app-chay-tren-dien-thoai.png" width="320" alt="Ứng dụng HanziFlash chạy thực tế">

---

## 5. Tổng kết
Hoàn thành đầy đủ yêu cầu Bài tập số 2 học phần TEE0419: xây dựng ứng dụng **HanziFlash** bằng Kotlin và Jetpack Compose, biên dịch thành công APK, kiểm thử trên máy ảo Android API 37.0, quản lý mã nguồn công khai trên GitHub kèm nhật ký thực hiện và đủ 5 ảnh minh họa.