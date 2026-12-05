# Automation Test Plan — CN1–3

**Tác giả:** Trương Phúc Nên (23130203), 23130203@st.hcmuaf.edu.vn. **Phiên bản:** 1.0, 04/12/2026.

## Mục tiêu và phạm vi

Kiểm tra CN1 Inbox type / Density / Reading pane; CN2 Signature / General settings; CN3 Vacation responder / Templates trên Gmail bằng Katalon Recorder, Microsoft Edge. 75 ca thiết kế, 17 kịch bản; 57 ca có script (CN1=23, CN2=18, CN3=16), 18 ca manual/Not Run liệt kê trong report. Không bao gồm CN4–12 hay việc chạy tích hợp toàn nhóm.

## Tài sản và truy vết

- [Script HTML](../test-scripts/23130203_TruongPhucNen_TestScripts/README.md), TC ID khớp Sheet 1 và bản ASM7 gốc.
- [75 test case và 17 scenario](../test-data/23130203_TruongPhucNen/README.md), dữ liệu UTF-8 và precondition từng case.
- [Report / 7 ca Fail / 18 ca Not Run](../reports/23130203_TruongPhucNen/README.md).
- [Defect và ảnh trước–sau](../reports/23130203_TruongPhucNen/DefectEvidence.md).
- [Sheet 1](https://docs.google.com/spreadsheets/d/1pM-0IZnca__uhKEb8nrjPIXkC_q_9t1VSebCcljOaYY/edit), [Function Analysis](https://docs.google.com/document/d/1jnytW7UZjsCN0rr0M4PqzvrQEtEW1CeojRJ08teTfVY/edit), [Defects chung](https://docs.google.com/spreadsheets/d/1wmWB8tYODP51e1WdpFdwN6TeZJd7z30eOemS1JLfMDI/edit#gid=1097906916).

## Chiến lược lựa chọn và oracle

Ưu tiên control/luồng điều hướng và lưu cấu hình có locator ổn định; giữ Visual, Validation, Functionality, Navigation như ID thiết kế. Manual cho concurrency, Unicode, ngày tháng, quan sát bố cục hoặc tình huống tính năng không được cung cấp. Đối chiếu UI trước/sau, trạng thái sau reload, giá trị được lưu và assertion. Kỳ vọng UX chưa có đặc tả phải ghi giả thuyết, chờ triage. Timeout/element not found là tín hiệu cần điều tra script/môi trường, không tự coi là Gmail defect.

## Môi trường và điều kiện vào

Ghi phiên bản Edge/Katalon Recorder, tài khoản thử, ngôn ngữ, độ phân giải/zoom, thời điểm và run ID khi chạy mới. Đăng nhập thủ công trước vào Gmail; English (US); Inbox có email mẫu; các chức năng thuộc tài khoản khả dụng. Ghi baseline density, inbox type, pane, page size, Undo Send, chữ ký/default signature, vacation và Templates trước chạy. Dùng tài khoản thử, tránh dữ liệu thật. Script dùng tên `ASM7_Test`, `ASM7_Template` và dữ liệu literal; JSON/CSV hiện là tài liệu tra cứu, chưa tự nạp vào suite. Kiểm tra trạng thái nền và tránh trùng fixture trước khi bắt đầu.

## Quy trình chạy

1. Tạo run ID và ghi môi trường/baseline. Đọc precondition của từng case trong CSV.
2. Import `All_CN123.html` bằng chức năng import HTML suite của Katalon Recorder. Hoặc import riêng CN1/CN2/CN3, chạy đúng thứ tự gốc; không import thêm Original vào cùng lượt chạy.
3. Chạy tuần tự trên một tài khoản: CN1 → CN2 → CN3; không mở run song song thay đổi settings. Dùng thứ tự gốc để case tạo fixture chạy trước case sử dụng/xóa fixture.
4. Nếu setup/locator hỏng, ghi lỗi thực tế, dừng phần phụ thuộc, sửa và chạy lại có run ID mới; không đổi Fail thành Pass vì suy đoán. Với case không đủ điều kiện ghi Blocked hoặc Not Run kèm lý do trong report mới.
5. Export HTML report từ Recorder; lưu screenshot tên `<run-id>_<TC-ID>_<step>.png`, chụp trước/sau và sau reload khi cần kiểm tra persistence. Gắn link vào report/Sheet 1 và Defects nếu đã triage.
6. Khôi phục baseline và chỉ dọn fixture do run tạo sau khi đối chiếu ảnh; tránh xóa dữ liệu gốc. Ghi kết quả cleanup.

## Báo cáo, tiêu chí ra và trách nhiệm

Nên chịu trách nhiệm CN1–3; trưởng nhóm review PR vào dev và tích hợp. Báo cáo mới phải có tổng thiết kế/đã chạy/Pass/Fail/Blocked/Not Run, môi trường, run ID, nguyên nhân lỗi, evidence và tồn đọng. Đủ điều kiện hoàn tất chạy mới khi các ca trong scope đã có kết quả truy vết, failure được phân loại, settings phục hồi và bằng chứng review được. Không dùng số lượng defect để bỏ qua triage.

## Baseline hiện có và rủi ro

Run lịch sử 06/11/2026: 57 đã chạy, 50 Pass, 7 Fail; 18/75 chưa chạy. Đợt đóng gói này chỉ kiểm tra tĩnh, **chưa chạy lại** suite, chưa retest lỗi và chưa chạy toàn nhóm. Gmail có thể đổi DOM/nhãn theo tài khoản, ngôn ngữ và rollout; các locator XPath và pause cố định dễ gây timeout. Chuỗi trạng thái giữa case, template/chữ ký trùng tên và hai tab đồng thời có thể làm kết quả nhiễu. Cần kiểm tra trên tài khoản thử và phân biệt lỗi automation với lỗi sản phẩm. 10 báo cáo manual gồm 5 New chờ triage và 5 Deferred chưa xác nhận oracle.


## Cập nhật run 04/12/2026

Suite CN1–3 đã chạy lại: **57 ca, 43 Pass, 14 Fail; 18/75 Not Run**. Các phát biểu “chưa chạy lại” ở phần đóng gói bên trên mô tả thời điểm trước run này. Report 06/11 giữ làm lịch sử. [Report mới](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/reports/23130203_TruongPhucNen/2026-12-04/README.md) · [Ảnh kết quả](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/tree/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04). Chưa kết luận các automation Fail là lỗi Gmail; chưa chạy tích hợp toàn nhóm.


## Retest incremental 04/12/2026

[Report retest và ảnh mới](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/reports/23130203_TruongPhucNen/2026-12-04-retest/README.md). Pass: 61, Blocked: 2, Fail: 5, Not Run: 7. Manual và automation được phân biệt; 10 báo cáo Lab 9 được đánh giá lại thành 1 New/9 Deferred; thêm 1 phát hiện về giới hạn chữ ký. Công việc còn thiếu ghi trong report.


## Chốt hồ sơ

**75 TC: 61 Pass, 5 Fail, 9 Blocked/Skipped, 0 Not Run.** Bảy ca chưa hoàn tất được bỏ qua theo yêu cầu, không nhận là đã thực thi. [Kết quả chốt](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/reports/23130203_TruongPhucNen/2026-12-04-retest/FINAL_SUMMARY.md). Các số 2 Blocked/7 Not Run phía trên là snapshot trước khi chốt.
