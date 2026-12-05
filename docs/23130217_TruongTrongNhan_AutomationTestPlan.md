# Automation Test Plan – Trương Trọng Nhân (23130217)

## 1. Thông tin chung
- **Thành viên:** Trương Trọng Nhân (`23130217`)
- **Chức năng phụ trách:**
  - **CN7:** Trả lời, Trả lời tất cả & Chuyển tiếp (`Reply`, `Reply All`, `Forward`) – 23 Test Cases
  - **CN8:** Tìm kiếm cơ bản & Tìm kiếm nâng cao (`Basic & Advanced Search`) – 30 Test Cases
  - **CN9:** Quản lý nhãn (`Manage Labels`) – 27 Test Cases
- **Tổng số Test Cases:** `80` Test Cases (tự động hóa 100%).

## 2. Công cụ & Môi trường Automation
- **Công cụ chính:**
  - **Katalon Studio** (`test-scripts/23130217_TruongTrongNhan_TestScripts/`)
  - **Java Selenium + TestNG + Maven** (`test-scripts/23130217_TruongTrongNhan_TestScripts/java_selenium/`)
- **Trình duyệt:** Google Chrome (kết nối qua Remote Debugging cổng `9222` với Chrome Profile đã đăng nhập sẵn Gmail, chạy `start-chrome-gmail.bat` trước khi chạy test).

## 3. Tổ chức thư mục
- `test-scripts/23130217_TruongTrongNhan_TestScripts/`: Chứa toàn bộ Katalon Studio project (`Test Cases/`, `Scripts/`, `Test Suites/`, `Keywords/`) và `java_selenium/`.
- `test-data/23130217_TruongTrongNhan/`: Chứa `tailieu.pdf` dùng cho các TC đính kèm tệp.
- `reports/23130217_TruongTrongNhan/`: Chứa `Test Report - TruongTrongNhan - CN 7-8-9 - Selenium.html`.
- `screenshots/23130217_TruongTrongNhan/`: Chứa 80 ảnh chụp kết quả chạy automation và `01_Defects_23130217/` (20 ảnh defect).

## 4. Cách chạy & Kiểm tra kết quả
1. Chạy `start-chrome-gmail.bat` để mở Chrome đã đăng nhập Gmail ở cổng `9222`.
2. Chạy từng Test Suite trên Katalon Studio (`TS_CN7_ReplyForward`, `TS_CN8_SearchMail`, `TS_CN9_ManageLabels`) hoặc chạy `run-tests.bat` (Maven TestNG).
3. Kết quả thực tế: **79/80 Pass (`98,75%`)**, **1 Fail** (`ManageLabels_27_DeleteParentLabelKeepsChild` – bắt đúng lỗi nghiệp vụ Gmail `DEF_23130217_09`).
