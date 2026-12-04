# Test data — Trương Phúc Nên (23130203)

Phạm vi CN1–3. `TestCases.csv`: 75 test case, `Scenarios.csv`: 17 kịch bản trong Sheet 1. Cột actual/status là kết quả lịch sử hoặc Not Run; không phải kết quả chạy lại ngày đóng gói.

`automation-inputs.json` trích các lệnh nhập/chọn literal từ script để tra cứu. Script HTML vẫn dùng dữ liệu hardcode, không tự đọc CSV/JSON. `manual-data.json` chứa dữ liệu và oracle của 10 báo cáo Lab 9; `unicode-inputs.json` giữ đúng U+200B, NFC/NFD và chuỗi URL thiếu host. Dùng trình soạn thảo hỗ trợ Unicode để sao chép.

Đăng nhập trước trên Edge bằng tài khoản kiểm thử; giao diện English (US), có email mẫu và Templates khả dụng. Ghi baseline settings trước run. Chữ ký `ASM7_Test` và template `ASM7_Template` do các case trong suite tạo/sử dụng/xóa; chạy đúng thứ tự gốc. Không đổi tên dữ liệu nếu chưa sửa đồng bộ mọi locator/assertion. Khi chạy riêng case, chuẩn bị trạng thái mà case trước tạo ra. Không dùng dữ liệu thật làm fixture.

Chụp trạng thái trước/sau và khôi phục baseline sau chạy; không chạy song song hai suite thay đổi settings trên cùng tài khoản. Xem [Automation Test Plan](../../docs/23130203_TruongPhucNen_AutomationTestPlan.md).
