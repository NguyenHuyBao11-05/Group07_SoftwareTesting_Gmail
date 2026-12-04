# Automation Test Plan – Nguyễn Khoa Đăng (23130041)

**Nhóm:** 07 · **Website:** Google Gmail — <https://mail.google.com/>  
**Chức năng phụ trách:** CN4 – Soạn và gửi thư; CN5 – Đính kèm và định dạng; CN6 – Thư nháp  
**Công cụ triển khai:** Katalon Studio 11.7.0, Groovy Custom Keywords, Java Selenium WebDriver 4.46.0  
**Môi trường thực thi đã ghi nhận:** Windows 11 64-bit, Chrome 158.0.8127.107, giao diện Gmail tiếng Việt  
**Phiên bản kế hoạch:** cập nhật theo mã nguồn và kết quả chạy ngày 03–04/12/2026.

> **Phạm vi số liệu:** File Excel cá nhân ban đầu có **46 test case thiết kế**; project Katalon Studio có **45 test case chức năng** (CN4: 16; CN5: 16; CN6: 13) và **01 test case thiết lập** `00_SETUP_GMAIL`. Đây là hai tập test có quan hệ đối chiếu *nhiều–nhiều*, không phải phép ánh xạ một-một. Trạng thái `Passed` của Katalon phản ánh những assertion đã được thực thi; các Expected Result cần kiểm chứng thủ công phải theo dõi riêng.

## 1. Phạm vi kiểm thử và mục tiêu automation

| Chức năng | Nội dung nghiệp vụ kiểm thử | Test case Katalon Studio | Kỹ thuật và tình huống đáng chú ý |
|---|---|:---:|---|
| **CN4 – Compose & Send** | Mở/thu nhỏ/phóng to khung soạn; trường To, Cc, Bcc; gửi thư; kiểm tra địa chỉ không hợp lệ; chống thao tác gửi trùng | **16** | Positive, negative, input validation, hành vi giao diện và kiểm thử tích hợp Sent/Inbox |
| **CN5 – Attachments & Formatting** | TXT/PDF/DOCX/PNG; nhiều tệp; gỡ/đính kèm lại; tệp dung lượng lớn; tên Unicode; Bold/Italic/Underline; giữ định dạng/tệp trong nháp | **16** | Positive, boundary, data integrity, alternative flow Google Drive, UI state |
| **CN6 – Draft Lifecycle** | Tự lưu; đóng/mở; chỉnh sửa; nhiều nháp độc lập; gửi/hủy nháp; refresh; thu nhỏ; nháp có file | **13** | State transition, persistence, recovery sau refresh, tác động của thao tác hủy |
| **Tổng** | Ba chức năng được giao | **45** | Chạy được riêng theo chức năng hoặc trong một suite tuần tự |

**Mục tiêu:** tự động hóa các thao tác lặp lại, xác minh hành vi có thể quan sát bằng DOM/Gmail search, phát hiện hồi quy, lưu screenshot/log và bảo đảm có thể chạy lại trên máy test được cấu hình phù hợp. Automation không thay thế hoàn toàn kiểm thử thủ công hay quá trình xác minh defect.

## 2. Tiêu chí lựa chọn Test Case để tự động hóa

| Nhóm được tự động hóa | Ví dụ trong CN4–CN6 | Tiêu chí lựa chọn |
|---|---|---|
| Luồng hợp lệ (positive) | Gửi To/Cc/Bcc; đính kèm TXT/PDF; lưu nháp | Đầu vào kiểm soát được, có thể kiểm tra trạng thái sau thao tác |
| Luồng không hợp lệ (negative/validation) | Không nhập người nhận; To/Cc/Bcc sai định dạng; trộn địa chỉ đúng/sai | Có thông báo lỗi hoặc dấu hiệu ngăn gửi cần kiểm chứng |
| Giá trị biên | Tệp 17 MiB và tổng hai tệp 28 MiB; tên file Unicode | Cần kiểm tra quy tắc dung lượng/upload/Drive theo hành vi thực tế của Gmail |
| Chuyển trạng thái | Thu nhỏ/khôi phục Compose; lưu–đóng–mở nháp; refresh; gửi/hủy nháp | Có thể so sánh dữ liệu và sự tồn tại của thư giữa các trạng thái |
| Luồng hồi quy | Gỡ một tệp, vẫn giữ tệp còn lại; gỡ rồi thêm lại; giữ format sau lưu nháp | Thường xuyên tái chạy và dễ bị ảnh hưởng bởi DOM động |

**Giữ bước kiểm chứng thủ công hoặc bán tự động** khi Expected Result không được script xác minh trọn vẹn:

- **CN4:** thư có thực sự đến từng Inbox To/Cc/Bcc; địa chỉ Bcc có bị lộ ở người nhận hay không; trường hợp nhấn Send hai lần có tạo bản sao tại người nhận không; cảnh báo thiếu Subject/Body tùy UI thực tế.
- **CN5:** người nhận mở được file và đúng nội dung; đợi hoàn tất upload tệp lớn và kiểm tra thay đổi sang Google Drive; định dạng thư có được giữ ở phía người nhận không.
- **CN6:** đếm số Drafts trước/sau khi đóng Compose trống; các xung đột nhiều tab hoặc mất mạng khi đang autosave.
- **Các kịch bản thiết kế chưa có automation tương ứng:** `SendNegative-3` (thiếu `@`), `SendNegative-8` (Send anyway), `Attachment-13` (màu chữ), `Attachment-14` (căn lề), `Attachment-15` (danh sách). Chúng cần được theo dõi như phần phạm vi còn thiếu, **không tính vào 45 script đã Passed**.

## 3. Công cụ, kiến trúc và môi trường

| Thành phần | Phiên bản / vai trò |
|---|---|
| **Katalon Studio** | **11.7.0**; tổ chức Test Cases, Test Suites, chạy, lưu báo cáo |
| **Groovy Custom Keywords** | Hiện thực hành vi kiểm thử trong `Keywords/gmail/GmailCases.groovy` và các hàm dùng chung |
| **Selenium WebDriver (Java API)** | **4.46.0** theo log; tương tác Gmail qua ChromeDriver/WebDriver |
| **Chrome** | **158.0.8127.107** theo Full Suite; Windows 11 64-bit |
| **Chrome Remote Debugging** | `127.0.0.1:9222`, gắn với một profile Chrome **riêng** đã đăng nhập Gmail test |
| **Katalon Built-in Keywords** | `WebUI.takeScreenshot()` và các API liên quan báo cáo |
| **Git/GitHub** | Version control theo branch thành viên; PR vào nhánh tích hợp của nhóm |

**Các thành phần nguồn chính:**

- `GmailConfig.groovy`: URL Gmail, email test A/B/C, `DATA_DIR`, timeout, cờ bảo vệ `ALLOW_SEND`, `ALLOW_DISCARD_TEST_DRAFTS`, `REQUIRE_FULL_VERIFICATION`.
- `GmailUi.groovy`: khởi tạo/truy cập WebDriver, locator, WebDriverWait, thao tác Compose/Send, quản lý Drafts, upload/remove file, định dạng, screenshot.
- `GmailCases.groovy`: 45 kịch bản theo Test Case ID, assertion, logic cleanup `try/catch/finally`; các case đã gửi thư hoặc hủy nháp được xử lý theo trạng thái thực tế.
- `00_SETUP_GMAIL`: kiểm tra kết nối vào Gmail trước khi chạy test chức năng.

> **An toàn môi trường:** Chỉ dùng tài khoản Gmail thử nghiệm do thành viên/nhóm kiểm soát; không lưu mật khẩu/cookie/profile trong repo. Cổng 9222 phải chỉ dùng tại `127.0.0.1`, không mở công khai. Chỉ bật quyền gửi hoặc hủy nháp sau khi xác nhận dữ liệu và tài khoản đích. Nút **Lưu và đóng** khác nút **Hủy nháp**; cleanup không được xóa thư cá nhân.

## 4. Tổ chức Test Scripts trong repository

```text
test-scripts/
└── 23130041_NguyenKhoaDang_TestScripts/
    └── Gmail45_KatalonStudio_JavaSelenium/
        ├── Gmail45_KatalonStudio_JavaSelenium.prj
        ├── README_HUONG_DAN.md
        ├── DANH_SACH_45_CASE.md
        ├── Keywords/gmail/
        │   ├── GmailConfig.groovy
        │   ├── GmailUi.groovy
        │   └── GmailCases.groovy
        ├── Test Cases/
        │   ├── 00_SETUP_GMAIL.tc
        │   ├── CN4_Compose_Send/               # CN4_TC01 ... CN4_TC16
        │   ├── CN5_Attachments_Formatting/     # CN5_TC01 ... CN5_TC16
        │   └── CN6_Drafts_Lifecycle/          # CN6_TC01 ... CN6_TC13
        ├── Scripts/                            # Script Groovy cho từng .tc
        └── Test Suites/
            ├── TS_CN4.ts
            ├── TS_CN5.ts
            ├── TS_CN6.ts
            ├── TS_GMAIL_45.ts
            └── TSC_Gmail_All.ts
```

- `TS_CN4`, `TS_CN5`, `TS_CN6`: mỗi suite có `00_SETUP_GMAIL` và các test của chức năng tương ứng; chạy riêng để xác định phạm vi lỗi.
- `TS_GMAIL_45`: chạy **01 setup + 45 test case**, tuần tự, dùng lại phiên Chrome trong cùng lượt chạy; là nguồn báo cáo toàn bộ cá nhân.
- `TSC_Gmail_All`: collection của ba suite độc lập, **không đồng nhất** với một lần chạy `TS_GMAIL_45` và có thể chạy lại setup ở mỗi suite.
- Logic test dùng subject có tiền tố Test Case ID và timestamp để hạn chế trùng dữ liệu. Cleanup ưu tiên **lưu/đóng đúng Compose do test tạo**, giữ trạng thái cho assertion và không thao tác tùy tiện trên nháp ngoài phạm vi.

## 5. Test Data và điều kiện đầu vào

**Nguồn dữ liệu trong repo:** `test-data/23130041_NguyenKhoaDang/GmailTesting/`; hướng dẫn nguồn: `test-scripts/23130041_NguyenKhoaDang_TestScripts/Gmail45_KatalonStudio_JavaSelenium/README_HUONG_DAN.md`.

| Dữ liệu | Mục đích | Chuẩn bị |
|---|---|---|
| `EMAIL_A`, `EMAIL_B`, `EMAIL_C` | Tài khoản nhận To/Cc/Bcc | Điền **tài khoản test do nhóm kiểm soát** trong `GmailConfig.groovy` |
| `test_a.txt` | Đính kèm TXT, gỡ/đính kèm lại, nháp có tệp | Cần tồn tại tại `DATA_DIR` |
| `test_b.pdf` | Đính kèm PDF, nhiều tệp | Là file PDF hợp lệ |
| `test_c.docx` | Đính kèm DOCX | Là file DOCX hợp lệ |
| `test_photo.png` | Đính kèm ảnh | Là file PNG hợp lệ |
| `tệp_thử_nghiệm.txt` | Kiểm tra tên tệp Unicode | Giữ nguyên dấu tiếng Việt |
| `file_17MiB.bin`, `file_11MiB.bin` | Kiểm thử dung lượng 17 MiB và tổng 28 MiB | Tạo lại bằng `TaoFileLon.ps1` nếu chưa có; có thể bị chính sách Gmail xử lý theo cách khác với tài liệu thông thường |
| Subject dạng `CNx_TCyy_<timestamp>` | Tìm Sent/Drafts, hạn chế đụng nhầm dữ liệu cũ | Script sinh trong quá trình chạy |

**Ví dụ chuẩn bị trên Windows** (PowerShell, tại máy có chứa bộ data):

```powershell
New-Item -ItemType Directory -Path 'C:\GmailTesting' -Force
# Sao chép các tệp test vào C:\GmailTesting rồi:
Set-Location 'C:\GmailTesting'
.\TaoFileLon.ps1
Get-Item .\file_17MiB.bin, .\file_11MiB.bin | Select-Object Name, Length
```

Kiểm tra kích thước mong đợi là **17 × 1.048.576 byte** và **11 × 1.048.576 byte**; không lấy việc file xuất hiện trên UI làm bằng chứng chắc chắn upload đã hoàn thành.

## 6. Quy trình chạy và kiểm tra kết quả

1. **Chuẩn bị môi trường:** cài Katalon Studio, mở Chrome test **riêng** bằng Remote Debugging cổng `9222`, đăng nhập Gmail test; không dùng profile cá nhân. Lệnh mẫu từ README project:

   ```powershell
   & "$env:ProgramFiles\Google\Chrome\Application\chrome.exe" `
     --remote-debugging-port=9222 `
     --remote-debugging-address=127.0.0.1 `
     --user-data-dir="C:\KatalonGmailProfile" `
     "https://mail.google.com/mail/u/0/#inbox"
   ```

2. **Cấu hình WebDriver:** trong Katalon Studio, cấu hình `goog:chromeOptions` chứa `debuggerAddress = 127.0.0.1:9222` theo `README_HUONG_DAN.md`; kiểm tra driver thực sự gắn vào Chrome test đã đăng nhập.
3. **Mở project:** `File → Open Project` → chọn `Gmail45_KatalonStudio_JavaSelenium.prj`.
4. **Sửa dữ liệu chạy:** trong `GmailConfig.groovy`, điền A/B/C, `DATA_DIR`, xác nhận quyền gửi/xóa đúng mục đích; kiểm tra file test có tồn tại. **Để `REQUIRE_FULL_VERIFICATION=true`** khi muốn chặn việc tự coi các bước chưa xác minh thủ công là hoàn tất; trong bản thực thi đã ghi nhận, cờ này là `false`.
5. **Smoke test:** chạy `00_SETUP_GMAIL`, tiếp theo `CN4_TC01` và một test CN5 đính kèm để kiểm tra Compose/locator/profile/data trước khi chạy dài.
6. **Chạy theo chức năng:** `TS_CN4` → `TS_CN5` → `TS_CN6`, **không chạy song song**; đọc Console/Log Viewer để xử lý lỗi thực thi và trạng thái Gmail bị tồn đọng.
7. **Chạy Full Suite cá nhân:** `TS_GMAIL_45`; kết quả mục tiêu của lượt chạy đã ghi nhận là **46 dòng (45 test + setup)**. Khi so sánh, dùng từng lượt chạy của chính suite, không cộng chồng các setup từ ba suite riêng.
8. **Đánh giá:** phân biệt (a) assertion Passed, (b) warning yêu cầu đối chiếu thủ công, (c) lỗi automation/locator/test data, và (d) hành vi Gmail thật sự khác Expected. Chỉ (d), sau khi lặp lại và có evidence, mới là ứng viên defect của Gmail.

**Tiêu chí Pass/Fail:** script đánh dấu Passed khi không có assertion/exception thất bại; `GmailUi.manual(...)` có thể chỉ ghi Warning khi `REQUIRE_FULL_VERIFICATION=false`. Vì vậy tổng Pass tự động **không đại diện** mức xác minh đầy đủ của toàn bộ case gốc trong Excel.

## 7. Thu thập Screenshot, Logs và Test Reports

| Loại bằng chứng | Cách tạo / nguồn | Vị trí lưu trong repo |
|---|---|---|
| **Screenshot theo test case** | `GmailUi.screenshot()` gọi `WebUI.takeScreenshot()`; chụp khi test đạt và/hoặc lỗi theo script; chọn ảnh đủ thể hiện Expected/Actual | `screenshots/23130041_NguyenKhoaDang/CN4/`, `CN5/`, `CN6/` |
| **Report HTML/PDF** | Katalon Studio → Results / Reports → Export | `reports/23130041_NguyenKhoaDang/Test Report - NguyenKhoaDang- CN4/`, `... CN5/`, `... CN6/`, `... All/` |
| **CSV Summary/Details** | Xuất từ mỗi lượt chạy suite | Cùng thư mục của từng report, không nhầm CSV Summary với chi tiết bước |
| **Execution Summary** | Tổng hợp số liệu đúng theo report gốc | `reports/23130041_NguyenKhoaDang/Execution_Summary.md` |
| **Defect evidence** | Ảnh/video/log tái hiện lỗi Gmail đã xác minh | `screenshots/23130041_NguyenKhoaDang/Defects/` và Google Drive chung (nếu nhóm quy định) |

Khi liên kết bằng chứng lên Google Sheets, cần dùng đường dẫn/URL truy cập được, thống nhất mã `CN4_TCxx`, `CN5_TCxx`, `CN6_TCxx`. Với test có bước thủ công, ghi rõ *Manual verification pending* nếu chưa có bằng chứng. Kiểm tra che thông tin riêng tư trước khi push ảnh hoặc công khai report.

## 8. Kết quả thực thi đã có (không phải dự đoán)

Số liệu đối chiếu từ các báo cáo PDF và `reports/23130041_NguyenKhoaDang/Execution_Summary.md`:

| Suite | Test chức năng | Setup | Passed | Failed / Error | Thời gian thực thi | Ngày chạy |
|---|:---:|:---:|:---:|:---:|---|---|
| `TS_CN4` | 16 | 1 | **17/17** | 0 / 0 | **14m 2.643s** | 03/12/2026 |
| `TS_CN5` | 16 | 1 | **17/17** | 0 / 0 | **13m 49.377s** | 03/12/2026 |
| `TS_CN6` | 13 | 1 | **14/14** | 0 / 0 | **16m 30.580s** | 03/12/2026 |
| **`TS_GMAIL_45`** | **45** | **1** | **46/46** | **0 / 0** | **44m 7.277s** | **23:18 ngày 03/12 – 00:02 ngày 04/12/2026** |

**Kết luận số liệu:** Full Suite đạt **100% Passed theo các bước automation hiện có**. Đây là **Full Suite cá nhân của CN4–CN6**, không phải một lượt chạy chung 12 chức năng của cả nhóm, và không khẳng định các bước thủ công hay 12 defect được xác minh.

**Các vấn đề automation từng gặp và đã xử lý trước lượt chạy thành công:** Compose/popup còn mở giữa test; chờ DOM biến đổi; `StaleElementReferenceException` khi gỡ tệp; kiểm tra sai bằng `getPageSource()`; thiếu Test Data và quyền xóa nháp. Các sự cố này cần phân loại là lỗi script/môi trường trước khi cân nhắc defect Gmail.

## 9. Rủi ro, giới hạn và kế hoạch cải thiện

| Rủi ro / thiếu sót | Ảnh hưởng | Biện pháp |
|---|---|---|
| DOM Gmail động, email có nhiều cửa sổ Compose | Stale element, click nhầm, test flaky | Locator ưu tiên `role`/`aria-label`, tìm phần tử hiển thị trong Compose hiện tại, explicit waits và cleanup theo Test Case ID |
| Upload lớn chưa hoàn tất, Gmail dùng Drive hoặc chặn loại tệp | Kết luận sai về rule dung lượng | Kiểm tra trạng thái upload và thông báo tại UI; giữ bước xác minh thủ công |
| Tái dùng browser giữa các test | Overlay, nháp cũ ảnh hưởng test sau | `try/catch/finally`, screenshot trước cleanup, xác định đúng thư do test tạo, tránh xóa nhầm |
| Cấu hình và test data cục bộ | Test khác máy có thể Blocked/Failed | README setup Chrome 9222, kiểm tra `DATA_DIR`, tài khoản nhận và cờ an toàn |
| `manual()` báo Warning nhưng suite vẫn Passed | Thổi phồng phạm vi đã kiểm chứng | Phân biệt Automated Passed / Partial / Manual Verified trong Excel; bổ sung evidence hộp thư nhận |
| Thiếu một số test case gốc | Chưa bao quát hết Test Design | Xây thêm ca thiếu `@`, Send anyway (nếu Gmail hiện cảnh báo), màu chữ/căn lề/danh sách; mở rộng kiểm thử một tệp >25 MB và nhiều tab |
| Hai runner trong nhóm | Katalon Recorder `.html/.side` không tự gộp chạy với suite Katalon Studio `.ts` | Thống nhất cách tích hợp với nhóm trưởng; ghi rõ kết quả từng runner, không gọi hai lượt chạy độc lập là một Full Suite chung |
| Nội dung report/screenshot chứa dữ liệu tài khoản | Rủi ro lộ thông tin | Dùng tài khoản test, không commit profile/cookie/password; che dữ liệu nhạy cảm trong evidence |

## 10. Đầu ra bàn giao và liên kết tài liệu

- **Automation source:** `test-scripts/23130041_NguyenKhoaDang_TestScripts/Gmail45_KatalonStudio_JavaSelenium/`.
- **Test Data:** `test-data/23130041_NguyenKhoaDang/` (có `GmailTesting/`, `TaoFileLon.ps1`).
- **Reports:** `reports/23130041_NguyenKhoaDang/`.
- **Evidence:** `screenshots/23130041_NguyenKhoaDang/CN4/`, `CN5/`, `CN6/`.
- **Test Cases / trạng thái:** Google Sheets `Group07_TestCases` của nhóm; dùng mã script đối chiếu mã Excel gốc và đánh dấu riêng phần chưa kiểm chứng thủ công.
- **Defects:** Google Sheets `Group07_Defects`; **chỉ ghi nhận lỗi đã tái hiện được**, có Actual Result và ảnh/log tương ứng; một script Failed do Selenium không đủ để kết luận Gmail bị lỗi.
- **GitHub:** thành viên commit/push vào `feature/23130041_NguyenKhoaDang`, tạo Pull Request đến nhánh tích hợp do nhóm thống nhất, để nhóm trưởng review. Chỉ sau khi tích hợp và chạy kiểm tra phạm vi nhóm mới cập nhật báo cáo Full Suite toàn nhóm.

**Nguyên tắc nghiệm thu cá nhân:** dự án mở được; có hướng dẫn setup; các suite độc lập và full suite chạy tuần tự; có report/evidence có thể tra cứu; có bảng ánh xạ test design–automation; mọi phần chưa kiểm chứng được ghi rõ; có commit và Pull Request thể hiện đóng góp của thành viên.
