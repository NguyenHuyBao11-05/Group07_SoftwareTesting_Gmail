# 📧 SOFTWARE TESTING PROJECT — GOOGLE GMAIL (GROUP 07)

## 1. Project Overview

Final Project môn **Kiểm thử Phần mềm (Software Testing)**: kiểm thử website **Google Gmail**, gồm phân tích chức năng, thiết kế Test Scenarios / Test Cases, kiểm thử thủ công, xây dựng Automation Test Scripts, ghi nhận Defects và tích hợp toàn bộ kết quả trong một repository chung.

Mọi liên kết tài liệu trực tuyến (Sheets, Slides, Drive) nằm trong [`group07.txt`](group07.txt).

## 2. Website được kiểm thử

| Mục | Giá trị |
|---|---|
| Website | Google Gmail – `https://mail.google.com/` |
| Giao diện | Tiếng Việt (script chạy được cả tiếng Anh) |
| Trình duyệt | Google Chrome / Microsoft Edge 156 trên Windows 10 |
| Tài khoản | Tài khoản Gmail test của từng thành viên (không dùng dữ liệu người khác) |

## 3. Danh sách thành viên

|STT|Thành viên|MSSV|GitHub|Chức năng phụ trách|Thư mục script|
|:-:|-|:-:|-|-|-|
|1|Nguyễn Huy Bảo (nhóm trưởng)|23130022|`NguyenHuyBao11-05`|CN10 Star/Important/Snooze & Bulk · CN11 Filters & Rules · CN12 Spam, Trash & Recovery|`test-scripts/23130022_NguyenHuyBao_TestScripts/`|
|2|Nguyễn Khoa Đăng|23130041|`KhoaDang0702`|CN4 Soạn/Gửi thư · CN5 Đính kèm & Định dạng · CN6 Thư nháp|`test-scripts/23130041_NguyenKhoaDang_TestScripts/`|
|3|Trương Trọng Nhân|23130217|`TrgTrongNhan`|CN7 Reply/Forward · CN8 Tìm kiếm nâng cao · CN9 Quản lý nhãn|`test-scripts/23130217_TruongTrongNhan_TestScripts/`|
|4|Trương Phúc Nên|23130203|`0836098040`|CN1 Tùy chỉnh Hộp thư · CN2 Chữ ký · CN3 Trả lời tự động & Mẫu thư|`test-scripts/23130203_TruongPhucNen_TestScripts/`|

## 4. Công nghệ và công cụ

| Công cụ | Dùng cho |
|---|---|
| **Katalon Recorder** (Chrome/Edge extension) | Toàn bộ Automation Test Scripts (Selenese – `.html` test suite / `.side`) |
| Google Sheets | Test Cases, Task & Progress, Defect List (`Group07_Defects`) |
| Google Drive | Test Reports, Screenshots, Logs, Evidence |
| Google Slides / PowerPoint | Final Presentation |
| Git + GitHub | Quản lý script, branch riêng từng thành viên, Pull Request về `dev` |

## 5. Cấu trúc thư mục

```text
Group07_SoftwareTesting_Gmail/
├── group07.txt                 # Link repo, Sheets, Slides, Drive, website, thành viên
├── README.md
├── .gitignore
│
├── test-scripts/               # Mỗi thành viên 1 thư mục MaSV_HoTen_TestScripts
│   ├── 23130022_NguyenHuyBao_TestScripts/
│   │   ├── CN10_StarSnoozeBulk/   23130022_NguyenHuyBao_ChucNang10_KatalonRecorder.html
│   │   ├── CN11_Filters/          23130022_NguyenHuyBao_ChucNang11_KatalonRecorder.html
│   │   ├── CN12_SpamTrash/        23130022_NguyenHuyBao_ChucNang12_KatalonRecorder.html
│   │   └── README.md              # Điều kiện chạy, bước làm tay, kỹ thuật locator
│   ├── 23130041_NguyenKhoaDang_TestScripts/   CN4/ CN5/ CN6/
│   ├── 23130217_TruongTrongNhan_TestScripts/  CN7/ CN8/ CN9/
│   └── 23130203_TruongPhucNen_TestScripts/    CN1/ CN2/ CN3/
│
├── test-data/<MaSV_HoTen>/     # Biến cần sửa, dữ liệu chuẩn bị, giá trị nhập
├── reports/<MaSV_HoTen>/       # Test Report xuất từ Katalon Recorder (.html) + tổng hợp
├── screenshots/<MaSV_HoTen>/   # Ảnh minh chứng TC / Defect
├── docs/                       # Automation Test Plan, Defect Analysis, Test Execution Report
└── individual_docs/            # File Test Case Excel của từng thành viên (ASM7)
```

> **Đang chuyển đổi:** các thư mục cũ `Automation Testing Project - Group 07/`, `Test Report - Group 07/`, `Envidence - Group 07/` (theo ASM8) sẽ được từng thành viên tự chuyển sang cấu trúc trên trong branch của mình.

## 6. Cài đặt và cấu hình

1. Cài **Google Chrome** (hoặc Edge) bản mới nhất.
2. Cài extension **Katalon Recorder** từ Chrome Web Store.
3. Đăng nhập sẵn **tài khoản Gmail test** trên trình duyệt (script không tự đăng nhập, không lưu mật khẩu).
4. Đọc `test-data/<MaSV_HoTen>/` của thành viên tương ứng và:
   - sửa biến `MY_EMAIL` (và các biến khác nếu có) trong lệnh `store` đầu script;
   - tạo trước dữ liệu cần thiết (nhãn, thư mẫu…).
5. Katalon Recorder → *Settings*: nên tăng *default timeout* lên 30 giây do Gmail tải chậm.

## 7. Chạy Test Scripts của từng thành viên

1. Mở Katalon Recorder → **Open test suite** (biểu tượng thư mục).
2. Chọn file script trong `test-scripts/<MaSV_HoTen>_TestScripts/<Chức năng>/`.
3. Chọn suite → **Play suite**. Chạy một TC: chọn TC → **Play**.
4. Bước làm tay (nếu có) được in ra bằng lệnh `echo` khi script tạm dừng; xem README trong thư mục script của từng thành viên.

| Thành viên | Ghi chú riêng |
|---|---|
| Bảo | CN12 chạy đúng thứ tự (SETUP tạo 11 thư `KR12-*`); 4 TC cuối **xóa vĩnh viễn** Spam/Trash – chỉ chạy trên tài khoản test |
| Đăng | *(Đăng bổ sung)* |
| Nhân | *(Nhân bổ sung)* |
| Nên | Katalon Recorder HTML; CN1 → CN2 → CN3, chạy All hoặc ba suite riêng. Đọc [hướng dẫn CN1–3](test-scripts/23130203_TruongPhucNen_TestScripts/README.md) trước khi chạy. |

## 8. Chạy toàn bộ Test Suite

1. Mở lần lượt tất cả file suite của 4 thành viên trong cùng một Katalon Recorder (mỗi file hiện thành một suite ở cột trái).
2. Bấm **Play all** để chạy tuần tự toàn bộ suite.
3. Thứ tự khuyến nghị: CN1–3 → CN4–6 → CN7–9 → CN10–12 (CN12 cuối cùng vì có bước xóa vĩnh viễn).
4. Sau khi chạy: *Logs* → **Export logs** → lưu vào `reports/<MaSV_HoTen>/` với tên `Test Report - TenNguoiChay - (ngày).html`.

## 9. Xem Test Reports và Screenshots

| Nội dung | Vị trí |
|---|---|
| Report Katalon Recorder (.html) | `reports/<MaSV_HoTen>/` – mở bằng trình duyệt |
| Bảng tổng hợp Pass/Fail từng thành viên | `reports/<MaSV_HoTen>/…TongHop.md` |
| Test Execution Report & Defect Analysis của nhóm | `docs/` |
| Ảnh minh chứng | `screenshots/<MaSV_HoTen>/` (tên ảnh = mã TC hoặc mã Defect) |
| Defect List | Google Sheets `Group07_Defects` (link trong `group07.txt`) |
| Bản sao Evidence trực tuyến | Google Drive `Group07_Evidence` |

## 10. Quy định Git Workflow

1. Mỗi thành viên làm trên branch riêng `feature/<MaSV>_<HoTen>`.
2. Chỉ commit vào thư mục của mình trong `test-scripts/`, `test-data/`, `reports/`, `screenshots/`.
3. Tạo Pull Request về `dev`, nhóm trưởng review rồi merge; `dev` ổn định thì merge vào `main`.
4. Không commit mật khẩu, cookie hay dữ liệu tài khoản (xem `.gitignore`).

## ASM10 — Trương Phúc Nên (23130203)

CN1 Inbox/Density/Reading pane; CN2 Signature/General; CN3 Vacation/Templates.

- [Script Katalon Recorder HTML](test-scripts/23130203_TruongPhucNen_TestScripts/README.md)
- [Test data, 75 test case và 17 kịch bản](test-data/23130203_TruongPhucNen/README.md)
- [Report và ảnh minh chứng](reports/23130203_TruongPhucNen/README.md)
- [Automation Test Plan](docs/23130203_TruongPhucNen_AutomationTestPlan.md)

Run 06/11/2026: 57 ca chạy, 50 Pass, 7 Fail; 18 ca Not Run. Suite đóng gói chưa được chạy lại. 10 báo cáo Lab 9 gồm 5 New chờ triage và 5 Deferred, không phải 10 lỗi Gmail đã xác nhận. Các thư mục tài sản cũ được giữ nguyên.


## Cập nhật run 04/12/2026

Suite CN1–3 đã chạy lại: **57 ca, 43 Pass, 14 Fail; 18/75 Not Run**. Các phát biểu “chưa chạy lại” ở phần đóng gói bên trên mô tả thời điểm trước run này. Report 06/11 giữ làm lịch sử. [Report mới](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/codex/23130203-lab10-cn123/reports/23130203_TruongPhucNen/2026-12-04/README.md) · [Ảnh kết quả](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/tree/codex/23130203-lab10-cn123/screenshots/23130203_TruongPhucNen/2026-12-04). Chưa kết luận các automation Fail là lỗi Gmail; chưa chạy tích hợp toàn nhóm.
