# Test Execution Report – CN4, CN5, CN6 (Nguyễn Khoa Đăng – 23130041)

**Website:** https://mail.google.com/ (Gmail)  
**Automation:** Katalon Studio 11.7.0 + Groovy Custom Keywords + Selenium WebDriver 4.46.0  
**Môi trường:** Windows 11 64-bit, Chrome 158.0.8127.107 (theo Full Suite PDF), Chrome Remote Debugging port 9222, profile đăng nhập được quản lý trong môi trường test.

## Kết quả theo báo cáo gốc

|Suite|Function TC|Setup TC|Passed|Failed|Error|Thời gian|Thời điểm chạy|
|-|-:|-:|-:|-:|-:|-|-|
|`TS\_CN4`|16|1|17/17|0|0|14m 2.643s|03/12/2026 20:33:17–20:47:20|
|`TS\_CN5`|16|1|17/17|0|0|13m 49.377s|03/12/2026 22:02:52–22:16:41|
|`TS\_CN6`|13|1|14/14|0|0|16m 30.580s|03/12/2026 22:59:45–23:16:16|
|**`TS\_GMAIL\_45`**|**45**|**1**|**46/46**|**0**|**0**|**44m 7.277s**|**03/12/2026 23:18:40–04/12/2026 00:02:47**|

**Tỷ lệ Passed của Full Suite: 100% theo các bước đã lập trình.** Không cộng số dòng setup lặp lại từ ba suite riêng vào số test chức năng; số test chức năng duy nhất là 16 + 16 + 13 = **45**. Full Suite chạy tuần tự dùng lại browser.

## Phạm vi \& kỹ thuật

* **CN4 – Compose/Send:** 16 case bao gồm cửa sổ, To/Cc/Bcc, gửi, trường sai định dạng và click Send liên tiếp.
* **CN5 – Attachments/Formatting:** 16 case TXT/PDF/DOCX/PNG, nhiều file, gỡ/thêm lại, tổng kích thước 28 MiB, Unicode, Bold/Italic/Underline và nháp có file.
* **CN6 – Draft Lifecycle:** 13 case tự lưu, đóng/mở, sửa nội dung, hai bản nháp độc lập, gửi/hủy, refresh, nháp có file.

## Truy vết sang Test Case Design của nhóm

Bản Excel nhóm được cập nhật thành **50 dòng phần Đăng: 45 automated Passed + 5 kịch bản thiết kế gốc chưa có automation (Not Run)**. Năm kịch bản này là: `SendNegative-3`, `SendNegative-8`, `Attachment-13`, `Attachment-14`, `Attachment-15`. Không được tính 5 Not Run vào số 45 testcase Passed của Full Suite.

## Hạn chế và đối chứng thủ công

Một số script gọi `GmailUi.manual(...)` trong khi cấu hình `REQUIRE\_FULL\_VERIFICATION=false`. Vì vậy trạng thái Passed **không chứng minh** các bước phải mở hộp thư nhận (To/Cc/Bcc, riêng tư Bcc, tải file tại Inbox, đếm thư double-click) đã được xác minh. Những bước này phải bổ sung ảnh/video và cập nhật `Manual Verified` trước khi ghi Fully Verified. Các case upload 17/28 MiB cần kiểm tra trạng thái upload/Drive; case CN6\_TC11 cần đối chiếu số Drafts.

## Lỗi của script đã khắc phục trong quá trình ổn định

* Overlay/pop-up chưa đóng; compose bị thu nhỏ khi chạy suite dẫn tới Timeout.
* `StaleElementReferenceException` sau khi Gmail cập nhật DOM tệp đính kèm.
* `getPageSource()` còn chuỗi tên file cũ gây false negative sau khi gỡ tệp.
* Validation guard chặn test nếu thiếu tệp hoặc chưa bật quyền hủy nháp thử nghiệm.

Các lỗi trên là **vấn đề automation/test environment**, không được mặc định ghi thành defect Gmail. Full Suite cuối cùng không có test thất bại.

## Evidence, file nguồn và liên kết

* Full report: `Test Report - NguyenKhoaDang- All.pdf`.
* Báo cáo riêng: `Test Report - NguyenKhoaDang- CN4.pdf`, `...- CN5.pdf`, `...- CN6.pdf`.
* Ảnh gốc/screenshot theo test ID: `screenshots/23130041\_NguyenKhoaDang/CN4|CN5|CN6/` (**cần bổ sung ảnh do thành viên chọn**).
* Excel testcase: `Group07\_TestCases` → `TC\_CN04-06\_Dang` và `TD\_CN04-06\_Dang`.
* Defect: `Group07\_Defects` → `23130041\_KhoaDang` và `23130041\_RaSoat\_12`.

## Đánh giá kết quả

45 case đã được thực thi đạt theo automation trong một Full Suite. Độ bao phủ còn thiếu kiểm thử 2 tab cùng chỉnh sửa một nháp, thời gian autosave khi mất mạng, tệp 0 byte, Subject chỉ chứa khoảng trắng, URL nội bộ và định dạng màu/căn lề/danh sách. Chưa thể xác nhận 12 defect cũ chỉ từ báo cáo Passed; cần tái hiện và minh chứng riêng.

## 

