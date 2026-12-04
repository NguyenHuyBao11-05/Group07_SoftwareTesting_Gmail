# Hướng dẫn chạy Project Gmail Automation (80 Test Cases) trên Katalon Studio

Thư mục này (`katalon_studio`) là phiên bản chuyển đổi hoàn chỉnh từ bộ test `selenium_java` (**giữ nguyên 100% không sửa bất kỳ file nào trong `selenium_java`**) để cả nhóm (**Trọng Nhân, Khoa Đăng, Huy Bảo**) mở và chạy trực tiếp trên **Katalon Studio** (bản Free hoặc Enterprise đều dùng được, không dùng Katalon Recorder extension).

---

## 1. Cấu trúc Project Katalon Studio

- `Group07_Gmail_23130217.prj` — File mở project trong Katalon Studio.
- `Profiles/default.glbl` — Biến môi trường dùng chung:
  - `BASE_URL`: `https://mail.google.com/mail/u/0/#inbox`
  - `PRIMARY_EMAIL`: `nahnnhan04@gmail.com` (đổi nếu chạy trên Gmail khác)
  - `SECONDARY_EMAIL`: `23130217@st.hcmuaf.edu.vn`
  - `CHROME_DEBUG_PORT`: `9222`
- `Data Files/tailieu.pdf` — File PDF dùng tự động đính kèm cho `[Reply-4]`, `[ReplyAll-4]`, `[Forward-6]`.
- `Keywords/com/group07/gmail/`:
  - `GmailHelper.groovy` — Xử lý kết nối Chrome (port `9222` hoặc `.chrome_profile`), đính kèm `tailieu.pdf`, xử lý Material 3 AlertDialog, Gmail Closure menu, Advanced Search, Manage Labels.
  - `GmailKeywords.groovy` — Custom Keywords (`@Keyword`) hiển thị đầy đủ trên cả **Manual View** lẫn **Script View**.
- `Test Listeners/GmailTestListener.groovy` — Tự động kết nối Chrome trước Test Case, chụp ảnh lỗi vào thư mục `Screenshots/` và đóng dialog/thư nháp sau mỗi Test Case.
- `Test Cases/` & `Scripts/`:
  - `CN7_ReplyForward` (**23 Test Cases**: `Reply_01`..`Reply_09`, `ReplyAll_01`..`ReplyAll_06`, `Forward_01`..`Forward_08`)
  - `CN8_SearchMail` (**30 Test Cases**: `SearchMail_01`..`SearchMail_30`)
  - `CN9_ManageLabels` (**27 Test Cases**: `ManageLabels_01`..`ManageLabels_27`, trong đó `ManageLabels_27` kiểm chứng defect `DEF_23130217_09`)
- `Test Suites/`:
  - `TS_CN7_ReplyForward` (23 TCs)
  - `TS_CN8_SearchMail` (30 TCs)
  - `TS_CN9_ManageLabels` (27 TCs, có `@TearDown` dọn nhãn test)
  - `TSC_Full_80_TestCases` (Test Suite Collection chạy tuần tự đủ 80 TCs)

---

## 2. Cách mở và chạy trên Katalon Studio (trên máy bạn & máy thành viên khác)

### Bước 1: Mở Project trong Katalon Studio
1. Mở **Katalon Studio**.
2. Chọn **File -> Open Project...**
3. Trỏ tới thư mục: `Automation Testing Project - Group 07\katalon_studio` -> bấm **OK**.

### Bước 2: Cập nhật WebDriver Chrome (nếu cần)
- Vào menu **Tools -> Update WebDrivers -> Chrome** để Katalon tải `chromedriver` khớp với Chrome đang cài trên máy.

### Bước 3: Mở Chrome và đăng nhập Gmail sẵn (tránh Google chặn bot login)
- **Cách 1 (Khuyên dùng - giống IntelliJ/Maven):** Chạy file `start-chrome-gmail.bat` trong thư mục `katalon_studio\`. Cửa sổ Chrome mở ở port `9222` với profile riêng `.chrome_profile`. Đăng nhập tài khoản Gmail (đang đặt giao diện **Tiếng Việt** hoặc **Tiếng Anh**) 1 lần rồi giữ cửa sổ Chrome đó mở.
- **Cách 2 (Không cần bật bat):** Khi bạn bấm **Run** lần đầu trong Katalon, code sẽ tự mở Chrome bằng thư mục `.chrome_profile` cạnh project -> chỉ cần đăng nhập Gmail ở lần đầu tiên đó.

> **Lưu ý khi chạy từng Test Case lẻ:** Trong Katalon Studio, vào **Project -> Settings -> Execution -> WebUI**, bỏ tích **`Terminate drivers after each Test Case`** (nếu muốn giữ nguyên cửa sổ Chrome sau khi chạy xong 1 TC lẻ). Khi chạy **Test Suite**, các link đã bật sẵn `isReuseDriver = true`.

### Bước 4: Đổi email test (nếu chạy trên tài khoản Gmail khác của Khoa Đăng / Huy Bảo)
- Mở **Profiles -> default** trong Katalon Studio:
  - Sửa `PRIMARY_EMAIL` thành email chính đang đăng nhập trên Chrome.
  - Sửa `SECONDARY_EMAIL` thành email phụ dùng cho CC/BCC/Forward.

### Bước 5: Chạy kiểm thử
- **Chạy 1 Test Case bất kỳ:** Mở TC trong `Test Cases/...` -> bấm nút **Run (Chrome)** trên thanh công cụ.
- **Chạy theo chức năng (Test Suite):** Mở `TS_CN7_ReplyForward`, `TS_CN8_SearchMail` hoặc `TS_CN9_ManageLabels` -> bấm **Run (Chrome)**.
- **Chạy toàn bộ 80 Test Cases:** Mở `TSC_Full_80_TestCases` -> bấm **Execute**.
- Báo cáo HTML/CSV/PDF tự động nằm trong thư mục `Reports/` của Katalon Studio, ảnh chụp khi lỗi nằm trong `Screenshots/`.
