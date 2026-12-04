# Test Execution Report & Defect Analysis – Group 07 (Google Gmail)

> Bản nháp do nhóm trưởng tổng hợp ngày 26/11/2026 từ các file trong repo và Google Sheets `Group07_Defects`.
> Các ô *(cập nhật)* chờ thành viên bổ sung sau lần chạy Full Test Suite.

## 1. Test Execution Report

### 1.1 Số Test Case thiết kế

| Thành viên | Chức năng | TC thiết kế | Nguồn |
|---|---|:-:|---|
| Trương Phúc Nên | CN1–3 | 75 | `individual_docs/Group07_23130203_TruongPhucNen.xlsx` |
| Nguyễn Khoa Đăng | CN4–6 | 46 | `individual_docs/Group07_23130041_NguyenKhoaDang.xlsx` |
| Trương Trọng Nhân | CN7–9 | 80 | `individual_docs/Group07_23130217_TruongTrongNhan.xlsx` |
| Nguyễn Huy Bảo | CN10–12 | 75 (+1 SETUP) | `individual_docs/Group07_23130022_NguyenHuyBao.xlsx` |
| **Tổng** | 12 chức năng | **276** | |

### 1.2 Kết quả chạy Automation (theo log Katalon Recorder đã có trong repo)

| Thành viên | Phạm vi đã chạy | Đã chạy | Pass | Fail | Tỷ lệ Pass | Thời gian |
|---|---|:-:|:-:|:-:|:-:|:-:|
| Nên | CN1–3 | 57 | 50 | 7 | 87,7% | *(cập nhật)* |
| Đăng | CN4 (ComposeWindow) | 4 | 4 | 0 | 100% | *(cập nhật)* |
| Nhân | CN7 (Reply/Reply All/Forward) | 23 | 23 | 0 | 100% | *(cập nhật)* |
| Bảo | CN10–12 | 76 | 69 | 7 | 90,8% | 38,7 phút |
| **Tổng** | | **160** | **146** | **14** | **91,3%** | |

- Chưa thực thi tự động: Đăng CN5–6 và phần còn lại CN4; Nhân CN8–9. Số này phải được chạy hoặc ghi rõ lý do *Skipped* trong lần chạy Full Test Suite.
- Full Test Suite (cả 4 thành viên trong một lần **Play all**): *(chưa chạy – cập nhật tổng thời gian, ảnh và report tại `reports/`)*.

### 1.3 TC thất bại tiêu biểu và nguyên nhân (CN10–12)

| TC | Nguyên nhân | Kết luận |
|---|---|---|
| TC_GMAIL_10_NAV_03 | Xóa hàng loạt khi mất mạng vẫn báo thành công | Defect DEF_23130022_04 |
| TC_GMAIL_10_NAV_04 | Không có "Chọn tất cả N cuộc hội thoại" | Defect DEF_23130022_03 |
| TC_GMAIL_11_VAL_01 | Nút "Tạo bộ lọc" bị vô hiệu vẫn nhận click | Defect DEF_23130022_02 |
| TC_GMAIL_11_VAL_03 / VAL_04 | Ô Kích thước nhận `abc`, `-1` | Defect DEF_23130022_01 |
| TC_GMAIL_12_VIS_02 / FUN_06 | Thùng rác không có nút "Chuyển tới Hộp thư đến" | Defect DEF_23130022_05 |

*(Nên bổ sung 7 TC Fail của CN1–3.)*

### 1.4 Flaky test đã xử lý
- Cửa sổ soạn thư mở chậm → đổi sang URL soạn thư toàn màn hình `?view=cm&fs=1`.
- Kết quả tìm kiếm `in:spam` cập nhật chậm → kiểm tra trực tiếp thư mục `#spam`.
- Toolbar chưa sẵn sàng → mở/đóng menu 3 chấm trước và thêm `waitForElementPresent`.

## 2. Defect Analysis

### 2.1 Tổng quan

| Thành viên | Số Defect | High | Medium | Low |
|---|:-:|:-:|:-:|:-:|
| Nguyễn Huy Bảo | 10 | 0 | 5 | 5 |
| Nguyễn Khoa Đăng | 12 | 1 | 7 | 4 |
| Trương Trọng Nhân | 12 | 2 | 7 | 3 |
| Trương Phúc Nên | 7 *(đang bổ sung)* | 0 | 2 | 5 |
| **Tổng** | **41** | **3** | **21** | **17** |

Reproducibility: 34/41 *Always*; còn lại ghi theo số lần tái hiện (2/2, 1/1).

### 2.2 Theo chức năng

| CN | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 | 12 |
|---|--|--|--|--|--|--|--|--|--|--|--|--|
| Defect | 2 | 2 | 3 | 4 | 4 | 4 | 4 | 4 | 4 | 3 | 5 | 2 |

### 2.3 Theo nhóm lỗi (loại chính)

| Nhóm lỗi | Số lượng |
|---|:-:|
| Input Validation | 14 |
| Functional | 9 |
| State Management | 8 |
| Business Logic | 6 |
| Boundary Value | 2 |
| Integration | 2 |
| Authentication & Authorization | 0 – chức năng được giao không có phân quyền nhiều vai trò |

### 2.4 Defect tiêu biểu

| # | Defect | Severity | Mô tả ngắn | Nguyên nhân có thể | Ảnh hưởng | Đề xuất khắc phục |
|---|---|:-:|---|---|---|---|
| 1 | DEF_23130041_09 | High | Mở cùng thư nháp ở 2 tab: lần lưu ở tab cũ ghi đè nội dung mới của tab kia, không cảnh báo | Autosave ghi theo kiểu "last write wins", không kiểm tra phiên bản | Mất dữ liệu người dùng đã thấy "Đã lưu" | Gắn version/ETag cho bản nháp; báo xung đột hoặc đồng bộ khi phát hiện bản mới hơn |
| 2 | DEF_23130217_04 | High | Chuyển tiếp ở cuối luồng nhiều thư làm mất tệp đính kèm của thư gốc | Forward chỉ lấy thư cuối của luồng | Người nhận thiếu tài liệu, người gửi không biết | Hỏi có kèm tệp của luồng không, hoặc hiển thị cảnh báo khi luồng có tệp |
| 3 | DEF_23130217_09 | High | Xóa nhãn cha xóa dây chuyền toàn bộ nhãn con | Xóa theo cây nhãn, không có tùy chọn giữ nhãn con | Mất phân loại thư hàng loạt, không hoàn tác được | Cho chọn "đưa nhãn con lên cấp gốc"; thêm Hoàn tác |
| 4 | DEF_23130022_07 | Medium | Xóa nhãn đang được bộ lọc dùng: bộ lọc còn lại hành động rỗng, không cảnh báo | Bộ lọc tham chiếu nhãn theo id, không kiểm tra ràng buộc khi xóa | Thư mới không còn được phân loại mà người dùng không biết | Cảnh báo bộ lọc phụ thuộc trước khi xóa nhãn; đánh dấu bộ lọc lỗi |
| 5 | DEF_23130022_06 | Medium | Kích thước `999999999999 MB` được lưu thành `smaller:-727379969M` | Tràn số nguyên 32-bit khi đổi đơn vị, không kiểm tra giới hạn | Bộ lọc có điều kiện sai, lọc nhầm/không lọc | Kiểm tra miền giá trị phía client và server, giới hạn tối đa hợp lý |

### 2.5 Phân tích chung
- **Input Validation (34%)** là nhóm lỗi nhiều nhất: Gmail ưu tiên "không chặn người dùng", nhưng thiếu kiểm tra ở các ô số / ngày / tên dẫn tới dữ liệu sai được lưu âm thầm.
- **State Management nhiều tab** xuất hiện ở 3 thành viên (thư nháp, Spam/Trash, đọc/chưa đọc, Vacation responder): đây là nguyên nhân gốc chung – tab không tự đồng bộ và không phát hiện xung đột.
- **Ràng buộc giữa các chức năng** (nhãn ↔ bộ lọc, luồng ↔ chuyển tiếp) chưa được bảo vệ.

### 2.6 Rủi ro còn tồn tại
- Chưa chạy Full Test Suite cả nhóm trong một lần; một số chức năng (CN5, CN6, CN8, CN9) mới kiểm thử thủ công.
- Script phụ thuộc DOM Gmail, có thể hỏng khi Google cập nhật giao diện.
- Defect nhiều tab chỉ tái hiện được thủ công, tỷ lệ tái hiện "Sometimes".
- Nên chưa đủ 10 Defect; cần bổ sung các kịch bản đã gợi ý (stale tab ghi đè Vacation responder, mẫu thư mất tệp đính kèm, …) và chỉ ghi khi tái hiện được.
