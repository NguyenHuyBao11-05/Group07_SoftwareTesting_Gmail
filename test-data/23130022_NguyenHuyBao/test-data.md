# Test Data – Nguyễn Huy Bảo (23130022) – CN10, CN11, CN12

Dữ liệu dưới đây lấy từ các lệnh `store` / `type` trong 3 test suite ở
`test-scripts/23130022_NguyenHuyBao_TestScripts/`. Khi chạy trên tài khoản khác, chỉ cần sửa các biến ở mục 1.

## 1. Biến cần sửa trước khi chạy

| Biến | Giá trị mẫu | Dùng ở | Ghi chú |
|---|---|---|---|
| `MY_EMAIL` | địa chỉ Gmail test đang đăng nhập | CN11 (FUN), CN12 (`TC_GMAIL_12_SETUP`) | Gửi thư cho chính mình để bộ lọc / spam có dữ liệu |
| `ATTACH_FILE` | đường dẫn 1 file `.txt` nhỏ | CN11 – FUN_08 | Bước đính kèm làm tay |

## 2. Dữ liệu chuẩn bị sẵn trên tài khoản

| Dữ liệu | Dùng ở |
|---|---|
| Nhãn **Work** | CN10 – FUN_12 |
| Nhãn **Ưu tiên** (và tên trùng **Ưu tiên 2** để kiểm tra trùng tên) | CN11 – FUN_03, FUN_04, FUN_08 |
| 2 thư đầu Inbox chưa đọc, thư đầu chưa đánh dấu Quan trọng, Inbox > 50 thư | CN10 |
| Menu trái đang thu gọn (thấy "Hiện thêm") | CN12 – NAV_01 |

## 3. Dữ liệu nhập trong script

| Chức năng | Loại | Giá trị |
|---|---|---|
| CN10 | Snooze – ngày/giờ không hợp lệ | `01 thg 1, 2020` (ngày quá khứ), `99:99` (giờ sai) |
| CN11 | Tiêu đề thư khớp bộ lọc | `[Urgent] KR FUN01` … `[Urgent] KR FUN04`, `[Urgent] VAL02`, `[Urgent] VAL05` |
| CN11 | Thư cũ (áp dụng bộ lọc cho thư có sẵn) | `[Urgent] KR OLD`, `[Gap] KR OLD` |
| CN11 | Điều kiện Has the words / Doesn't have | `baocao`, `nhap`, `baocao tuan`, `baocao nhap` |
| CN11 | Bỏ qua Hộp thư / đính kèm | `KRSKIP`, `KRSKIP FUN07`, `KRATT co tep`, `KRATT khong tep` |
| CN11 | Kích thước – biên / không hợp lệ | `0`, `-1`, `abc` |
| CN12 | Thư tạo bởi SETUP | Spam: `KR12-S1` … `KR12-S6`; Trash: `KR12-D1` … `KR12-D5` |

## 4. Lưu ý an toàn
- CN12 – FUN_10, VAL_03, FUN_09, VAL_02 **xóa vĩnh viễn toàn bộ Thư rác và Thùng rác**. Chỉ chạy trên tài khoản test.
- CN11 tự xóa bộ lọc vừa tạo sau mỗi TC.
