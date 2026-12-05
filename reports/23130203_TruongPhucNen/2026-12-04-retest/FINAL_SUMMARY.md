# Kết quả chốt CN1–3

Trương Phúc Nên (23130203). Chốt hồ sơ ngày 04/12/2026.

| Tổng TC | Pass | Fail | Blocked / Skipped | Not Run |
|---:|---:|---:|---:|---:|
|75|61|5|9|0|

66/75 ca có kết quả thực thi (88%). Tỷ lệ Pass trên 66 ca có kết quả: 92,4%. Blocked không được tính là đã chạy hay defect.

Report Recorder gốc giữ nguyên: 57 ca, 43 Pass / 14 Fail. Snapshot chốt có kết quả retest tự động và thủ công; không phải một lần chạy toàn bộ suite mới.

## Bảy ca bỏ qua theo yêu cầu

Skipped theo yêu cầu chốt hồ sơ: công cụ điều khiển Edge mất ổn định khi đặt focus và tự dừng vì không xác định chắc URL; chưa có kết quả hoàn chỉnh để kết luận Pass/Fail.

- `TC_GMAIL_02_FUN_04` — Kiểm tra dùng chữ ký riêng cho thư trả lời/chuyển tiếp
- `TC_GMAIL_02_FUN_06` — Kiểm tra định dạng chữ ký (đậm, màu chữ, hyperlink)
- `TC_GMAIL_02_EXC_01` — Kiểm tra ngoại lệ: mất kết nối mạng khi bấm Save Changes
- `TC_GMAIL_03_FUN_02` — Kiểm tra tự động trả lời người gửi lần đầu
- `TC_GMAIL_03_FUN_03` — Kiểm tra không trả lời lặp lại cho cùng người gửi
- `TC_GMAIL_03_FUN_04` — Kiểm tra chỉ trả lời người có trong Danh bạ (Contacts)
- `TC_GMAIL_03_EXC_01` — Kiểm tra ngoại lệ: mất kết nối mạng khi lưu Vacation responder

Hai ca Blocked đã có: tài khoản không đáp ứng điều kiện “không có Reading pane”; luồng upload ảnh bị chặn tại hộp Open. Các ca gửi thư tự động chưa hoàn tất gửi thư đối chứng và theo dõi phản hồi.

## Hồ sơ và minh chứng

- [Chi tiết retest và ảnh](README.md)
- [10 báo cáo defect dạng ngắn](Defects_Concise.md)
- [75 test case](../../../test-data/23130203_TruongPhucNen/TestCases_2026-12-04_retest.csv)
- [PR bổ sung #23](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/pull/26)

PR #19 đã merge trước đợt bổ sung. PR bổ sung không được tự merge. Demo và tích hợp toàn nhóm do nhóm chốt sau.

## Trạng thái môi trường kiểm thử

Chữ ký gốc LAB9-CONCURRENT-A2 đã được giữ lại. Lần lưu General cuối bị công cụ dừng và chưa xác minh hoàn tất; không khẳng định đã phục hồi toàn bộ cấu hình Gmail.
