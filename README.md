# 📧 SOFTWARE TESTING PROJECT — GOOGLE GMAIL (GROUP 07)

## 1. Project Overview

Final Project môn **Kiểm thử Phần mềm (Software Testing)**: kiểm thử website **Google Gmail**, gồm phân tích chức năng, thiết kế Test Scenarios / Test Cases, kiểm thử thủ công, xây dựng Automation Test Scripts, ghi nhận Defects và tích hợp toàn bộ kết quả trong một repository chung.

Mọi liên kết tài liệu trực tuyến (Sheets, Slides, Drive) nằm trong [`group07.txt`](group07.txt).

## 2. Website được kiểm thử

| Mục | Giá trị |
|---|---|
| Website | Google Gmail – `https://mail.google.com/` |
| Giao diện | Tiếng Việt (script chạy được cả tiếng Anh) |
| Trình duyệt | Google Chrome (bản mới nhất) trên Windows 10/11 |
| Tài khoản | Tài khoản Gmail test của từng thành viên (không dùng dữ liệu người khác) |

## 3. Danh sách thành viên

|STT|Thành viên|MSSV|GitHub|Chức năng phụ trách|Thư mục script|
|:-:|-|:-:|-|-|-|
|1|Nguyễn Huy Bảo (nhóm trưởng)|23130022|`NguyenHuyBao11-05`|CN10 Star/Important/Snooze & Bulk · CN11 Filters & Rules · CN12 Spam, Trash & Recovery|`test-scripts/23130022_NguyenHuyBao_TestScripts/`|
|2|Nguyễn Khoa Đăng|23130041|`KhoaDang0702`|CN4 Soạn/Gửi thư · CN5 Đính kèm & Định dạng · CN6 Thư nháp|`test-scripts/23130041_NguyenKhoaDang_TestScripts/`|
|3|Trương Trọng Nhân|23130217|`TrgTrongNhan`|CN7 Reply/Forward · CN8 Tìm kiếm nâng cao · CN9 Quản lý nhãn|`test-scripts/23130217_TruongTrongNhan_TestScripts/` *(đang chuyển từ `Automation Testing Project - Group 07/katalon_studio/TrongNhan/`)*|
|4|Trương Phúc Nên|23130203|`0836098040`|CN1 Tùy chỉnh Hộp thư · CN2 Chữ ký · CN3 Trả lời tự động & Mẫu thư|`test-scripts/23130203_TruongPhucNen_TestScripts/`|

## 4. Công nghệ và công cụ

Nhóm dùng **2 công cụ automation**. Đề cho phép chọn bất kỳ công cụ nào phù hợp.

| Công cụ | Thành viên | Dạng script | Lý do chọn |
|---|---|---|---|
| **Katalon Recorder** (extension Chrome/Edge) | Bảo (CN10–12), Nên (CN1–3) | Selenese – test suite `.html` | Nhẹ, chạy ngay trên Chrome đã đăng nhập Gmail (Google chặn đăng nhập tự động), xuất log/report HTML |
| **Katalon Studio 11.7** (Groovy + Selenium WebDriver 4) | Đăng (CN4–6), Nhân (CN7–9) | Project Katalon (`.prj`, Test Cases, Test Suites, Custom Keywords Groovy) | Recorder không xử lý được một số thao tác: upload file đính kèm, nhiều cửa sổ, chờ theo điều kiện phức tạp, tái sử dụng code |

| Công cụ khác | Dùng cho |
|---|---|
| Google Sheets | Test Cases, Task & Progress, Defect List (`Group07_Defects`) |
| Google Drive | Test Reports, Screenshots, Logs, Evidence |
| Google Slides | Final Presentation |
| Git + GitHub | Branch riêng từng thành viên, Pull Request về `dev`, merge `dev` → `main` |

**Cách cả hai công cụ dùng chung một phiên Gmail:** script không tự đăng nhập và không lưu mật khẩu.
- Recorder chạy trên Chrome thường, đã đăng nhập sẵn tài khoản test.
- Katalon Studio **gắn vào** một cửa sổ Chrome riêng (cổng Remote Debugging `9222`, profile riêng) đã đăng nhập sẵn tài khoản test.

## 5. Cấu trúc thư mục

```text
Group07_SoftwareTesting_Gmail/
├── group07.txt                 # Link repo, Sheets, Slides, Drive, website, thành viên
├── README.md
├── .gitignore
│
├── test-scripts/               # Mỗi thành viên 1 thư mục MaSV_HoTen_TestScripts
│   ├── 23130022_NguyenHuyBao_TestScripts/          # Katalon Recorder
│   │   ├── CN10_StarSnoozeBulk/   23130022_NguyenHuyBao_ChucNang10_KatalonRecorder.html
│   │   ├── CN11_Filters/          23130022_NguyenHuyBao_ChucNang11_KatalonRecorder.html
│   │   ├── CN12_SpamTrash/        23130022_NguyenHuyBao_ChucNang12_KatalonRecorder.html
│   │   └── README.md
│   ├── 23130203_TruongPhucNen_TestScripts/         # Katalon Recorder
│   │   ├── CN1.html  CN2.html  CN3.html  All_CN123.html
│   │   └── README.md
│   ├── 23130041_NguyenKhoaDang_TestScripts/        # Katalon Studio
│   │   └── Gmail45_KatalonStudio_JavaSelenium/
│   │       ├── Gmail45_KatalonStudio_JavaSelenium.prj
│   │       ├── Keywords/gmail/    GmailConfig · GmailUi · GmailCases (.groovy)
│   │       ├── Test Cases/  Scripts/   CN4_… CN5_… CN6_… (45 TC + 00_SETUP_GMAIL)
│   │       ├── Test Suites/       TS_CN4 · TS_CN5 · TS_CN6 · TS_GMAIL_45 · TSC_Gmail_All
│   │       └── README_HUONG_DAN.md
│   └── 23130217_TruongTrongNhan_TestScripts/       # Katalon Studio (đang chuyển vào)
│       └── Group07_Gmail_23130217.prj, Keywords/, Test Cases/, Test Suites/
│           (TS_CN7_ReplyForward · TS_CN8_SearchMail · TS_CN9_ManageLabels · TSC_Full_80_TestCases)
│
├── test-data/<MaSV_HoTen>/     # Biến cần sửa, dữ liệu chuẩn bị, file mẫu
├── reports/<MaSV_HoTen>/       # Report Recorder (.html) / Katalon Studio (.html, .csv, .pdf) + tổng hợp
├── screenshots/<MaSV_HoTen>/   # Ảnh minh chứng TC / Defect
├── docs/                       # Automation Test Plan từng người, Test Execution Report & Defect Analysis
└── individual_docs/            # File Excel Test Case / Defect của từng thành viên
```

> **Thư mục cũ (ASM8), đang chuyển dần sang cấu trúc trên:** `Automation Testing Project - Group 07/` (project Studio + Java/TestNG của Nhân, file ASM7), `Test Report - Group 07/` (report cũ), `Envidence - Group 07/` (ảnh của Đăng, Nên, Nhân). Thành viên tự chuyển file của mình trong branch riêng.

## 6. Cài đặt và cấu hình

### 6.1 Chung
1. Cài **Google Chrome** bản mới nhất.
2. Chuẩn bị **tài khoản Gmail test**. Không chạy trên hộp thư cá nhân vì có script xóa thư.
3. Đọc `test-data/<MaSV_HoTen>/` của thành viên cần chạy và tạo trước dữ liệu (nhãn, thư mẫu, file đính kèm…).

### 6.2 Katalon Recorder (script của Bảo, Nên)
1. Cài extension **Katalon Recorder** từ Chrome Web Store.
2. Đăng nhập sẵn tài khoản Gmail test trên Chrome.
3. Sửa biến `MY_EMAIL` (và các biến khác nếu có) trong lệnh `store` đầu script.
4. Katalon Recorder → *Settings*: tăng *default timeout* lên 30 giây vì Gmail tải chậm.

### 6.3 Katalon Studio (script của Đăng, Nhân)
1. Tải **Katalon Studio 11.x** từ katalon.com (bản miễn phí) và đăng nhập tài khoản Katalon.
2. **Tools → Update WebDrivers → Chrome** để có chromedriver khớp với Chrome.
3. Mở Chrome riêng ở cổng `9222` rồi **đăng nhập Gmail test trong cửa sổ đó, giữ cửa sổ mở**:
   - Nhân: chạy `start-chrome-gmail.bat` trong thư mục project.
   - Đăng: chạy lệnh PowerShell trong `README_HUONG_DAN.md` (profile `C:\KatalonGmailProfile`), rồi đặt `debuggerAddress = 127.0.0.1:9222` trong *Project → Settings → Desired Capabilities → WebUI → Chrome* như hướng dẫn.
4. **File → Open Project…** → chọn file `.prj` của thành viên.
5. Sửa cấu hình dữ liệu test:
   - Đăng: `Keywords/gmail/GmailConfig.groovy` (`EMAIL_A/B/C`, `DATA_DIR`, `ALLOW_SEND`…).
   - Nhân: *Profiles → default* (`PRIMARY_EMAIL`, `SECONDARY_EMAIL`).

## 7. Chạy Test Scripts của từng thành viên

**Katalon Recorder (Bảo, Nên):**
1. Mở Katalon Recorder → **Open test suite** (biểu tượng thư mục).
2. Chọn file `.html` trong `test-scripts/<MaSV_HoTen>_TestScripts/`.
3. Chọn suite → **Play suite**. Chạy một TC: chọn TC → **Play**.
4. Bước làm tay (nếu có) được in ra bằng lệnh `echo` khi script tạm dừng.

**Katalon Studio (Đăng, Nhân):**
1. Chrome cổng 9222 đã đăng nhập (mục 6.3).
2. Chạy 1 TC: mở TC trong `Test Cases/` → **Run** (Chrome).
3. Chạy theo chức năng: mở Test Suite tương ứng → **Run**. Chạy cả phần của mình: mở Test Suite Collection → **Execute**.
4. Không chạy song song (Parallel).

| Thành viên | Công cụ | Chạy | Hướng dẫn chi tiết |
|---|---|---|---|
| Nên | Recorder | `CN1.html` → `CN2.html` → `CN3.html`, hoặc `All_CN123.html` | [README CN1–3](test-scripts/23130203_TruongPhucNen_TestScripts/README.md) |
| Đăng | Studio | `TS_CN4`, `TS_CN5`, `TS_CN6`; cả 45 TC: `TS_GMAIL_45` hoặc `TSC_Gmail_All` | [README_HUONG_DAN](test-scripts/23130041_NguyenKhoaDang_TestScripts/Gmail45_KatalonStudio_JavaSelenium/README_HUONG_DAN.md) |
| Nhân | Studio | `TS_CN7_ReplyForward`, `TS_CN8_SearchMail`, `TS_CN9_ManageLabels`; cả 80 TC: `TSC_Full_80_TestCases` | [README_KATALON_STUDIO](Automation%20Testing%20Project%20-%20Group%2007/katalon_studio/TrongNhan/README_KATALON_STUDIO.md) |
| Bảo | Recorder | `ChucNang10` → `ChucNang11` → `ChucNang12`. CN12 chạy đúng thứ tự (SETUP tạo 11 thư `KR12-*`); 4 TC cuối **xóa vĩnh viễn** Spam/Trash, chỉ chạy trên tài khoản test | [README CN10–12](test-scripts/23130022_NguyenHuyBao_TestScripts/README.md) |

## 8. Chạy toàn bộ Test Suite

Chạy tuần tự trên **cùng một tài khoản Gmail test**, cùng một máy có cả 2 công cụ:

| Bước | Công cụ | Nội dung | Lưu report vào |
|:-:|---|---|---|
| 1 | Katalon Recorder | Mở `All_CN123.html` (Nên) → **Play suite** | `reports/23130203_TruongPhucNen/<ngày>/` |
| 2 | Katalon Studio | Project của Đăng → **Execute** `TSC_Gmail_All` (CN4–6) | `reports/23130041_NguyenKhoaDang/` |
| 3 | Katalon Studio | Project của Nhân → **Execute** `TSC_Full_80_TestCases` (CN7–9) | `reports/23130217_TruongTrongNhan/` |
| 4 | Katalon Recorder | Mở 3 file CN10, CN11, CN12 của Bảo → **Play all**. CN12 để cuối vì có bước xóa vĩnh viễn | `reports/23130022_NguyenHuyBao/` |

Thu kết quả:
- **Recorder:** *Logs* → **Export logs** → lưu `.html`.
- **Studio:** thư mục `Reports/<thời gian>/` của project chứa HTML/CSV/PDF và ảnh. Copy bản cần nộp sang `reports/<MaSV_HoTen>/`, **không commit** thư mục `Reports/` của project.
- Tổng hợp số TC, Pass, Fail, Not Run/Blocked, thời gian chạy và phân tích TC Fail vào [`docs/Group07_TestExecution_DefectAnalysis.md`](docs/Group07_TestExecution_DefectAnalysis.md).

> Fail do script (locator đổi, timeout, chưa chờ trang tải) phải được kiểm tra lại bằng tay. Chỉ ghi là Defect khi làm tay vẫn sai.

## 9. Xem Test Reports và Screenshots

| Nội dung | Vị trí |
|---|---|
| Report Katalon Recorder (.html) | `reports/23130022_NguyenHuyBao/`, `reports/23130203_TruongPhucNen/` (run mới nhất: [`2026-12-04/`](reports/23130203_TruongPhucNen/2026-12-04/README.md)) – mở bằng trình duyệt |
| Report Katalon Studio (.html, .csv, .pdf) | `reports/23130041_NguyenKhoaDang/` (tóm tắt: [`Execution_Summary.md`](reports/23130041_NguyenKhoaDang/Execution_Summary.md)); Nhân: `Test Report - Group 07/` *(đang chuyển sang `reports/23130217_TruongTrongNhan/`)* |
| Bảng tổng hợp Pass/Fail từng thành viên | `reports/<MaSV_HoTen>/` |
| Automation Test Plan | `docs/<MaSV_HoTen>_AutomationTestPlan.md` |
| Test Execution Report & Defect Analysis của nhóm | [`docs/Group07_TestExecution_DefectAnalysis.md`](docs/Group07_TestExecution_DefectAnalysis.md) |
| Ảnh minh chứng | `screenshots/<MaSV_HoTen>/` (tên ảnh = mã TC hoặc mã Defect); Nhân: `Envidence - Group 07/TrongNhan/` *(đang chuyển)* |
| Defect List | Google Sheets `Group07_Defects` (link trong `group07.txt`) |
| Bản sao Evidence trực tuyến | Google Drive `Group07_Evidence` |

### Ghi chú kết quả của từng thành viên
- **Nên (CN1–3):** run 06/11/2026: 57 ca chạy, 50 Pass, 7 Fail, 18 Not Run. Chạy lại 04/12/2026: **57 ca, 43 Pass, 14 Fail; 18/75 Not Run**; report 06/11 giữ làm lịch sử. Chưa kết luận các automation Fail là lỗi Gmail. 10 báo cáo Lab 9 gồm 5 New chờ triage và 5 Deferred, không phải 10 lỗi Gmail đã xác nhận. Xem [test data, 75 TC, 17 kịch bản](test-data/23130203_TruongPhucNen/README.md), [report & ảnh](reports/23130203_TruongPhucNen/README.md), [ảnh run 04/12](screenshots/23130203_TruongPhucNen/2026-12-04/), [Automation Test Plan](docs/23130203_TruongPhucNen_AutomationTestPlan.md).

## 10. Quy định Git Workflow

1. Mỗi thành viên làm trên branch riêng `feature/<MaSV>_<HoTen>`.
2. Chỉ commit vào thư mục của mình trong `test-scripts/`, `test-data/`, `reports/`, `screenshots/`, `docs/`.
3. Tạo Pull Request về `dev`, nhóm trưởng review rồi merge; `dev` ổn định thì merge vào `main`.
4. Không commit mật khẩu, cookie, profile Chrome hay dữ liệu tài khoản; không commit thư mục Katalon Studio tự sinh (xem `.gitignore`).


## Kết quả chốt CN1–3 — 23130203

75 TC: **61 Pass, 5 Fail, 9 Blocked/Skipped, 0 Not Run**. Bảy ca chưa hoàn tất được bỏ qua theo yêu cầu, có ghi lý do. [Report chốt](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/codex/23130203-lab10-cn123/reports/23130203_TruongPhucNen/2026-12-04-retest/FINAL_SUMMARY.md) · [Defect Expected/Actual và ảnh](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/codex/23130203-lab10-cn123/reports/23130203_TruongPhucNen/2026-12-04-retest/Defects_Concise.md).
