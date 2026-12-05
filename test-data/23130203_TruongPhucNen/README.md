# Test data — Trương Phúc Nên (23130203)

Phạm vi CN1–3. `TestCases.csv`: 75 test case, `Scenarios.csv`: 17 kịch bản trong Sheet 1. Cột actual/status là kết quả lịch sử hoặc Not Run; không phải kết quả chạy lại ngày đóng gói.

`automation-inputs.json` trích các lệnh nhập/chọn literal từ script để tra cứu. Script HTML vẫn dùng dữ liệu hardcode, không tự đọc CSV/JSON. `manual-data.json` chứa dữ liệu và oracle của 10 báo cáo Lab 9; `unicode-inputs.json` giữ đúng U+200B, NFC/NFD và chuỗi URL thiếu host. Dùng trình soạn thảo hỗ trợ Unicode để sao chép.

Đăng nhập trước trên Edge bằng tài khoản kiểm thử; giao diện English (US), có email mẫu và Templates khả dụng. Ghi baseline settings trước run. Chữ ký `ASM7_Test` và template `ASM7_Template` do các case trong suite tạo/sử dụng/xóa; chạy đúng thứ tự gốc. Không đổi tên dữ liệu nếu chưa sửa đồng bộ mọi locator/assertion. Khi chạy riêng case, chuẩn bị trạng thái mà case trước tạo ra. Không dùng dữ liệu thật làm fixture.

Chụp trạng thái trước/sau và khôi phục baseline sau chạy; không chạy song song hai suite thay đổi settings trên cùng tài khoản. Xem [Automation Test Plan](../../docs/23130203_TruongPhucNen_AutomationTestPlan.md).


## Cập nhật run 04/12/2026

Suite CN1–3 đã chạy lại: **57 ca, 43 Pass, 14 Fail; 18/75 Not Run**. Các phát biểu “chưa chạy lại” ở phần đóng gói bên trên mô tả thời điểm trước run này. Report 06/11 giữ làm lịch sử. [Report mới](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/reports/23130203_TruongPhucNen/2026-12-04/README.md) · [Ảnh kết quả](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/tree/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04). Chưa kết luận các automation Fail là lỗi Gmail; chưa chạy tích hợp toàn nhóm.

`TestCases_2026-12-04.csv` là bản kết quả mới; `TestCases.csv` giữ dữ liệu lịch sử 06/11.
