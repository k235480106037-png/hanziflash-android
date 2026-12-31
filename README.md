# HanziFlash — Ứng dụng học từ vựng tiếng Trung ngoại tuyến

**HanziFlash** là ứng dụng Android học từ vựng tiếng Trung hoạt động hoàn toàn ngoại tuyến (offline), được xây dựng bằng **Kotlin** và **Jetpack Compose** theo phong cách giao diện Material 3.

## Thông tin sinh viên
- **Họ và tên:** Nguyễn Trung Kiên
- **Mã số sinh viên:** K235480106037
- **Ngày sinh:** 14/04/2005
- **Lớp học phần:** 59KMT (Lớp hành chính: K59KTP.K01)
- **Ngành / Trường:** Kỹ thuật máy tính — Đại học Thái Nguyên
- **Học phần:** TEE0419 — Phát triển ứng dụng di động (Bài tập số 2)
- **Repository:** https://github.com/k235480106037-png/hanziflash-android

## Ý tưởng và mục tiêu
Trong quá trình tự học tiếng Trung, việc ôn tập nhanh chữ Hán kèm Pinyin, nghĩa tiếng Việt và câu ví dụ ngay trên điện thoại mà không phụ thuộc vào kết nối mạng rất tiện lợi. **HanziFlash** ra đời nhằm cung cấp một công cụ gọn nhẹ, trực quan gồm ba chế độ: học qua thẻ ghi nhớ (Flashcard), làm bài trắc nghiệm (Quiz) và tự quản lý kho từ vựng cá nhân.

## Chức năng chính
- **Thẻ học (Flashcard):**
  - Hiển thị chữ Hán, Pinyin, nghĩa tiếng Việt và câu ví dụ kèm Pinyin/nghĩa.
  - Hỗ trợ tương tác lật thẻ, đánh dấu trạng thái **Đã thuộc / Chưa thuộc** và đặt lại tiến độ học.
- **Trắc nghiệm (Quiz):**
  - Ôn tập, kiểm tra khả năng nhận diện chữ Hán và nghĩa từ bộ từ vựng hiện có trong kho từ.
- **Kho từ (Vocabulary List):**
  - Tìm kiếm từ vựng nhanh ngay trên máy.
  - Thêm mới, chỉnh sửa, xóa từ vựng theo nhu cầu học tập cá nhân.
  - Khôi phục bộ dữ liệu từ vựng mẫu khi cần.
- **Lưu trữ ngoại tuyến (Offline):**
  - Toàn bộ danh sách từ vựng và tiến độ học được lưu cục bộ dưới dạng JSON (`org.json`) ngay trên thiết bị qua `VocabRepository`, không cần tài khoản đăng nhập hay kết nối Internet.

## Công nghệ và cấu hình kỹ thuật
- **Ngôn ngữ & UI:** Kotlin, Jetpack Compose, Material 3 (`material-icons-extended`)
- **IDE:** Android Studio (`Rabbit 3 | 2026.2.3 Patch 1`)
- **Hỗ trợ AI sinh mã nguồn:** Google AI Studio (`Gemini Hydrogen` / `gemini-4-hydrogen`)
- **Package Name:** `com.k235480106037.hanziflash`
- **Gradle:** 9.6.0
- **SDK:** `minSdk = 24`, `compileSdk = 37`, `targetSdk = 37`, Java 11
- **Giao diện chủ đạo:** Tông đỏ chu sa (`#B91C1C`) kết hợp nền kem sáng (`CreamBackground`, `CardWhite`).

## Cấu trúc thư mục chính
```text
hanziflash-android/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/k235480106037/hanziflash/
│       │   ├── MainActivity.kt
│       │   ├── data/
│       │   │   └── VocabRepository.kt
│       │   ├── model/
│       │   │   └── VocabItem.kt
│       │   └── ui/
│       │       ├── screens/
│       │       │   ├── FlashcardScreen.kt
│       │       │   ├── QuizScreen.kt
│       │       │   └── VocabListScreen.kt
│       │       └── theme/
│       │           ├── Color.kt
│       │           ├── Theme.kt
│       │           └── Type.kt
│       └── res/values/
│           ├── strings.xml
│           └── themes.xml
├── images/
│   ├── 01-y-tuong-prompt.png
│   ├── 02-aistudio-sinh-code.png
│   ├── 03-push-github.png
│   ├── 04-android-studio-build.png
│   └── 05-app-chay-tren-dien-thoai.png
├── nhatky.md
└── README.md
```

## Cách mở và chạy ứng dụng
1. Clone repository về máy:
   ```bash
   git clone [https://github.com/k235480106037-png/hanziflash-android.git](https://github.com/k235480106037-png/hanziflash-android.git)
   ```
2. Mở thư mục `hanziflash-android` bằng **Android Studio**.
3. Chờ **Gradle Sync** hoàn tất.
4. Chọn thiết bị Android thật (đã bật *USB debugging*) hoặc máy ảo (**AVD API 37.0**), nhấn **Run** (`Shift + F10`) để cài đặt và trải nghiệm ứng dụng.

## Tài liệu kèm theo
Xem chi tiết quá trình hình thành ý tưởng, sinh mã nguồn, biên dịch, xử lý lỗi kỹ thuật và ảnh minh họa trong file [`nhatky.md`](nhatky.md).