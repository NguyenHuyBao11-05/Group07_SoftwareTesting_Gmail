# Katalon Recorder — CN1–3

Trương Phúc Nên (23130203). Import **HTML test suite** vào Katalon Recorder trên Edge, không đổi đuôi thành `.side`.

| File | Số ca | Số lệnh |
|---|---:|---:|
| All_CN123.html | 57 | 1249 |
| CN1.html | 23 | 749 |
| CN2.html | 18 | 222 |
| CN3.html | 16 | 278 |

`Original_ASM7.html` sao chép nguyên bản từ đường dẫn cũ trên dev. `All_CN123.html` giữ thứ tự 57 ca gốc; CN1/CN2/CN3 tách theo chức năng. Từng bảng lệnh được đối chiếu với bản gốc, không thay locator/assertion. Chạy All **hoặc** từng CN theo thứ tự CN1 → CN2 → CN3, không chạy cả hai cách nối tiếp để tránh chạy lặp. Case phụ thuộc trạng thái trước; không chọn ca ngẫu nhiên khi thiếu fixture.

Report 06/11/2026 là lịch sử; các file đóng gói chưa chạy lại. Xem [test data](../../test-data/23130203_TruongPhucNen/README.md), [report](../../reports/23130203_TruongPhucNen/README.md) và [Automation Test Plan](../../docs/23130203_TruongPhucNen_AutomationTestPlan.md).


## Cập nhật run 04/12/2026

Suite CN1–3 đã chạy lại: **57 ca, 43 Pass, 14 Fail; 18/75 Not Run**. Các phát biểu “chưa chạy lại” ở phần đóng gói bên trên mô tả thời điểm trước run này. Report 06/11 giữ làm lịch sử. [Report mới](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/reports/23130203_TruongPhucNen/2026-12-04/README.md) · [Ảnh kết quả](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/tree/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04). Chưa kết luận các automation Fail là lỗi Gmail; chưa chạy tích hợp toàn nhóm.
