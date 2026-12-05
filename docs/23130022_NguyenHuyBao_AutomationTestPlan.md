# Automation Test Plan – Nguyễn Huy Bảo (23130022)

Nhóm 07 · Website: Google Gmail (`https://mail.google.com/`) · Chức năng: **CN10, CN11, CN12**

## 1. Phạm vi

| Chức năng | Mô tả | Số TC thiết kế | Số TC tự động hóa |
|---|---|:-:|:-:|
| CN10 – Star, Important, Snooze & Bulk Actions | Gắn sao, đánh dấu quan trọng, tạm ẩn, thao tác hàng loạt (đọc/chưa đọc, xóa, lưu trữ, gắn nhãn) | 25 | 25 (1 bước làm tay) |
| CN11 – Filters & Rules | Tạo / sửa / xóa bộ lọc, điều kiện (Từ, Tiêu đề, Có từ, Kích thước, Đính kèm), hành động (bỏ qua Hộp thư, gắn sao, gắn nhãn, xóa…) | 25 | 25 (1 bước làm tay) |
| CN12 – Spam, Trash & Recovery | Báo cáo spam / không phải spam, xóa, khôi phục, xóa vĩnh viễn, dọn Thư rác / Thùng rác | 25 (+1 SETUP) | 26 (2 bước làm tay) |
| **Tổng** | | **75** | **76** |

## 2. Tiêu chí chọn Test Case để tự động hóa

| Chọn tự động | Lý do |
|---|---|
| TC lặp lại nhiều lần mỗi đợt chạy (tạo/xóa bộ lọc, chuyển Spam/Trash, gắn sao) | Tiết kiệm thời gian hồi quy |
| TC có kết quả kiểm tra được bằng DOM (toast, số đếm, thư có/không có trong thư mục) | `assert`/`verify` được trong Katalon |
| TC validation có dữ liệu biên (Kích thước `0`, `-1`, `abc`; Snooze ngày quá khứ, giờ `99:99`) | Dễ tham số hóa |

| Giữ bước làm tay | Lý do |
|---|---|
| CN10 – NAV_03: ngắt / bật mạng | Katalon Recorder không điều khiển được mạng |
| CN11 – FUN_08: chọn tệp đính kèm | Katalon Recorder không mở được hộp thoại chọn tệp |
| CN12 – FUN_10, FUN_09: bấm OK xác nhận xóa vĩnh viễn | Gmail bỏ qua click/Enter giả lập ở hộp thoại này |
| Defect nhiều tab (DEF_09, DEF_10) | Katalon Recorder chỉ điều khiển một tab; kiểm thử thủ công + ảnh minh chứng |

## 3. Công cụ

| Công cụ | Lý do chọn |
|---|---|
| **Katalon Recorder** trên Chrome 156 | Chạy ngay trên phiên Gmail đã đăng nhập (không cần tự động đăng nhập → không lưu mật khẩu); ghi/sửa Selenese nhanh; xuất report HTML |
| Chrome DevTools | Dò locator ổn định (aria-label, thuộc tính `role`) |

## 4. Tổ chức Test Scripts

```text
test-scripts/23130022_NguyenHuyBao_TestScripts/
├── CN10_StarSnoozeBulk/23130022_NguyenHuyBao_ChucNang10_KatalonRecorder.html   # 1 suite, 25 TC
├── CN11_Filters/23130022_NguyenHuyBao_ChucNang11_KatalonRecorder.html          # 1 suite, 25 TC
├── CN12_SpamTrash/23130022_NguyenHuyBao_ChucNang12_KatalonRecorder.html        # 1 suite, SETUP + 25 TC
└── README.md
```

- Mỗi chức năng là **một test suite**; mỗi TC đặt tên đúng mã trong file Test Case: `TC_GMAIL_<CN>_<Loại>_<STT>` (VIS, VAL, FUN, NAV).
- Mỗi suite chạy độc lập được; CN12 phụ thuộc thứ tự (TC SETUP tạo dữ liệu trước).
- TC tự dọn dữ liệu của chính nó (CN11 xóa bộ lọc vừa tạo) để chạy lại không bị trùng.
- Locator: không dùng id tự sinh (`:2r`); lọc phần tử đang hiển thị bằng `[not(ancestor::*[contains(@style,'display: none')])]`; so phần chữ không dấu để chạy được cả giao diện Việt/Anh.

## 5. Test Data

Chi tiết: `test-data/23130022_NguyenHuyBao/test-data.md`.

| Loại | Ví dụ |
|---|---|
| Biến môi trường | `MY_EMAIL`, `ATTACH_FILE` (sửa đầu script) |
| Dữ liệu chuẩn bị | Nhãn `Work`, `Ưu tiên`; Inbox > 50 thư |
| Dữ liệu sinh bởi script | Thư `[Urgent] KR FUN01…`, `KR12-S1…S6`, `KR12-D1…D5` |
| Giá trị biên / không hợp lệ | Kích thước `0`, `-1`, `abc`; Snooze `01 thg 1, 2020`, `99:99` |

## 6. Cách chạy và kiểm tra kết quả

1. Đăng nhập Gmail test → mở Katalon Recorder → **Open test suite** → chọn file `.html`.
2. **Play suite**. Khi script dừng ở bước làm tay, làm theo hướng dẫn `echo` trong log.
3. Kết quả: TC xanh = Pass, đỏ = Fail. Lệnh kiểm tra dùng `assertElementPresent`, `verifyText`, `waitForElementPresent` trên toast, số đếm và thư mục `#spam`, `#trash`.
4. TC Fail được chạy lại ít nhất 1 lần và đối chiếu thủ công trên Gmail để loại flaky test trước khi ghi Defect.

## 7. Thu thập Screenshot, Logs, Reports

| Bằng chứng | Cách lấy | Nơi lưu |
|---|---|---|
| Log + report HTML | Katalon Recorder → Logs → **Export logs** | `reports/23130022_NguyenHuyBao/Test Report - NguyenHuyBao - CNxx - (ngày).html` |
| Ảnh kết quả cả suite | Chụp màn hình Katalon sau khi chạy | `screenshots/23130022_NguyenHuyBao/CNxx_TestSuite_KetQua.png` |
| Ảnh TC Fail / Defect | Chụp tại bước lỗi, đặt tên theo mã TC hoặc mã Defect | `screenshots/23130022_NguyenHuyBao/TC_GMAIL_…png`, `DEF_23130022_xx_n.png` |
| Bản trực tuyến | Upload ảnh Defect | Google Drive `Group07_Evidence/HuyBao/` |

## 8. Kết quả hiện tại

| Suite | Tổng | Pass | Fail | Thời gian |
|---|:-:|:-:|:-:|:-:|
| CN10 | 25 | 23 | 2 | 3,4 phút |
| CN11 | 25 | 22 | 3 | 19,9 phút |
| CN12 | 26 | 24 | 2 | 15,4 phút |
| **Tổng** | **76** | **69 (90,8%)** | **7** | **38,7 phút** |

7 TC Fail đã đối chiếu thủ công và ghi thành Defect DEF_23130022_01…05 (xem `reports/23130022_NguyenHuyBao/Test Report - NguyenHuyBao - TongHop.md`).

## 9. Rủi ro và hạn chế

- Gmail đổi DOM/aria-label → locator có thể hỏng; giảm rủi ro bằng locator theo chữ không dấu và `role`.
- Thời gian tải không ổn định → dùng `waitForElementPresent` thay `pause` cố định khi có thể.
- CN12 có bước xóa vĩnh viễn → chỉ chạy trên tài khoản test.
