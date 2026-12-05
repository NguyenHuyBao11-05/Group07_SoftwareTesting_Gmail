# Test Execution Report — CN1–3

Trương Phúc Nên · 23130203 · Katalon Recorder / Microsoft Edge. Đóng gói: 04/12/2026.

`SHA256SUMS.txt` tính trên nội dung Git blob (text chuẩn hóa LF), đường dẫn tính từ gốc repo, khoảng trắng trong tên ảnh được viết `%20`. Khi kiểm tra sau checkout Windows, dùng bytes từ `git show HEAD:<path>` để tránh khác biệt CRLF.

## Kết quả lịch sử ngày 06/11/2026

75 ca thiết kế, **57 ca đã chạy: 50 Pass, 7 Fail; 18 Not Run**. Pass rate trên số đã chạy: 87,72%; coverage thực thi trên số thiết kế: 76%. Suite đóng gói chưa được chạy lại. Không dùng các con số lịch sử để kết luận Gmail hiện tại.

| Chức năng | Thiết kế | Đã chạy | Pass | Fail | Not Run |
|---|---:|---:|---:|---:|---:|
| CN1 | 25 | 23 | 23 | 0 | 2 |
| CN2 | 25 | 18 | 14 | 4 | 7 |
| CN3 | 25 | 16 | 13 | 3 | 9 |

[HTML report gốc](2026-11-06_original.html) · [Dữ liệu trích xuất](execution_2026-11-06.json) · [57 ảnh thực thi](../../screenshots/23130203_TruongPhucNen/2026-11-06)

## 7 ca Fail cần phân tích

Không chuyển lỗi timeout/locator/assertion thành lỗi sản phẩm khi chưa tái hiện thủ công. Danh sách lỗi nguyên văn nằm trong JSON.

- `TC_GMAIL_02_FUN_01`: [error] Timed out after 30000ms; [error] did not match
- `TC_GMAIL_02_FUN_02`: [error] did not match
- `TC_GMAIL_02_VAL_05`: [error] did not match
- `TC_GMAIL_02_FUN_10`: [error] Cannot find element; [error] Element xpath=(//*[@aria-label='Delete' or @data-tooltip='Delete' or @title='Delete' or @alt='Delete' or (normalize-space(text())='Delete' and not(self::button) and not(self::option))])[1] not found; [error] Element xpath=(//button[normalize-space(.)='Delete' or normalize-space(.)='OK'])[last()] not found; [error] did not match
- `TC_GMAIL_03_FUN_10`: [error] Timed out after 30000ms; [error] Cannot find element; [error] Element xpath=(//*[@role='menuitem'][contains(.,'Save as new template')] | //*[contains(normalize-space(.),'Save as new template') and not(*[contains(normalize-space(.),'Save as new template')])])[1] not found; [error] Element xpath=(//button[normalize-space(.)='Save'])[last()] not found
- `TC_GMAIL_03_VIS_05`: [error] did not match
- `TC_GMAIL_03_FUN_05`: [error] Timed out after 30000ms; [error] Cannot find element; [error] Element xpath=(//*[@role='menuitem'][contains(.,'Insert template')] | //*[contains(normalize-space(.),'Insert template') and not(*[contains(normalize-space(.),'Insert template')])])[1] not found; [error] Element xpath=//*[@role='menuitem'][contains(.,'ASM7_Template')] not found; [error] did not match

## 18 ca chưa chạy

`TC_GMAIL_01_VAL_03`, `TC_GMAIL_01_VAL_04`, `TC_GMAIL_02_VAL_01`, `TC_GMAIL_02_FUN_04`, `TC_GMAIL_02_FUN_05`, `TC_GMAIL_02_FUN_06`, `TC_GMAIL_02_FUN_07`, `TC_GMAIL_02_NAV_03`, `TC_GMAIL_02_EXC_01`, `TC_GMAIL_03_VIS_02`, `TC_GMAIL_03_VAL_01`, `TC_GMAIL_03_VAL_03`, `TC_GMAIL_03_VAL_04`, `TC_GMAIL_03_FUN_02`, `TC_GMAIL_03_FUN_03`, `TC_GMAIL_03_FUN_04`, `TC_GMAIL_03_NAV_04`, `TC_GMAIL_03_EXC_01`

## Lab 9 và giới hạn

[10 báo cáo / 27 ảnh trước–sau](DefectEvidence.md), gồm 5 New và 5 Deferred. New đang chờ triage; Deferred có kỳ vọng UX/business rule chưa được đặc tả chứng minh. Không kết luận có 10 lỗi Gmail đã xác nhận. Các quan sát manual tháng 12 độc lập với run automation tháng 11. Chưa chạy lại suite đóng gói, chưa xác nhận sửa lỗi và chưa chạy suite của toàn nhóm.


## Cập nhật run 04/12/2026

Suite CN1–3 đã chạy lại: **57 ca, 43 Pass, 14 Fail; 18/75 Not Run**. Các phát biểu “chưa chạy lại” ở phần đóng gói bên trên mô tả thời điểm trước run này. Report 06/11 giữ làm lịch sử. [Report mới](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/reports/23130203_TruongPhucNen/2026-12-04/README.md) · [Ảnh kết quả](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/tree/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04). Chưa kết luận các automation Fail là lỗi Gmail; chưa chạy tích hợp toàn nhóm.


## Retest incremental 04/12/2026

[Report retest và ảnh mới](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/reports/23130203_TruongPhucNen/2026-12-04-retest/README.md). Pass: 61, Blocked: 2, Fail: 5, Not Run: 7. Manual và automation được phân biệt; 10 báo cáo Lab 9 được đánh giá lại thành 1 New/9 Deferred; thêm 1 phát hiện về giới hạn chữ ký. Công việc còn thiếu ghi trong report.


## Chốt hồ sơ

**75 TC: 61 Pass, 5 Fail, 9 Blocked/Skipped, 0 Not Run.** Bảy ca chưa hoàn tất được bỏ qua theo yêu cầu, không nhận là đã thực thi. [Kết quả chốt](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/reports/23130203_TruongPhucNen/2026-12-04-retest/FINAL_SUMMARY.md). Các số 2 Blocked/7 Not Run phía trên là snapshot trước khi chốt.
