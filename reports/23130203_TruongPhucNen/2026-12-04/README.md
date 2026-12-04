# Katalon rerun — CN1–3 — 04/12/2026

Trương Phúc Nên (23130203). Run ID `2026-12-04_065924_PST`.

**57 ca chạy: 43 Pass, 14 Fail; 18/75 Not Run.** Pass rate 75,44% trên số đã chạy; coverage 76% trên số thiết kế. Bắt đầu 06:59:24, kết thúc 07:38:08 PST (America/Los_Angeles), 38 phút 44 giây. Recorder 7.1.0, Edge Chromium 158.0; OS Windows 10 theo log Recorder. Gmail `/u/0`, tài khoản thử cá nhân, giao diện English (US). Tài liệu Google được chỉnh bằng email sinh viên.

Suite `All_CN123.html` từ PR #19; chạy tuần tự đúng thứ tự gốc, không sửa lệnh để đổi kết quả. Report được người dùng lưu từ chức năng Save logs của Recorder rồi sao chép nguyên bytes từ Downloads. Đây là run mới; report 06/11/2026 được giữ riêng.

| Phạm vi | Đã chạy | Pass | Fail | Not Run trong 25 ca thiết kế |
|---|---:|---:|---:|---:|
| CN1 | 23 | 20 | 3 | 2 |
| CN2 | 18 | 10 | 8 | 7 |
| CN3 | 16 | 13 | 3 | 9 |

## Bằng chứng và dữ liệu

[HTML report gốc](Execution_2026-12-04_original.html) · [Kết quả JSON](execution_2026-12-04.json) · [75 TC sau run](../../../test-data/23130203_TruongPhucNen/TestCases_2026-12-04.csv).

- [Recorder_CN1_results.png](../../../screenshots/23130203_TruongPhucNen/2026-12-04/Recorder_CN1_results.png)
- [Recorder_CN2_failures.png](../../../screenshots/23130203_TruongPhucNen/2026-12-04/Recorder_CN2_failures.png)
- [Recorder_completed.png](../../../screenshots/23130203_TruongPhucNen/2026-12-04/Recorder_completed.png)
- [Recorder_summary_43Pass_14Fail.png](../../../screenshots/23130203_TruongPhucNen/2026-12-04/Recorder_summary_43Pass_14Fail.png)
- [TC_GMAIL_02_FUN_03_09.png](../../../screenshots/23130203_TruongPhucNen/2026-12-04/TC_GMAIL_02_FUN_03_09.png)

Ảnh `Recorder_*` chụp sau khi chạy xong, minh chứng trạng thái kết quả, không phải ảnh tại từng bước khi đang chạy. Ảnh `TC_GMAIL_02_FUN_03_09.png` trích từ ảnh base64 có sẵn trong HTML report của Recorder, giữ nguyên bytes; Recorder chỉ xuất một ảnh lỗi trong run này. Không tạo ảnh thay thế cho 13 ca Fail còn lại.

## Phân tích sơ bộ

CN1 có 3 assertion Fail; VIS_05 ghi Right=344, Below=344 tại viewport hẹp. Đây có thể là ảnh hưởng kích thước cửa sổ/giả định oracle; cần kiểm tra lại trên viewport chuẩn trước khi kết luận lỗi bố cục. CN2 tạo chữ ký ASM7_Test không đạt kỳ vọng, sau đó nhiều ca phụ thuộc không tìm được fixture/option hoặc timeout. CN3 có lỗi tương tác và menu Templates không tìm thấy. Đây là phân loại sơ bộ từ log, chưa chứng minh nguyên nhân gốc và không được tính thêm 14 Gmail defect.

## Kết quả từng ca

### TC-GMAIL-01-VIS-01

`TC_GMAIL_01_VIS_01` — **Pass** — Kiem tra cac lua chon Density hien thi trong Quick settings

Recorder ghi `Test case passed`.

### TC-GMAIL-01-VIS-02

`TC_GMAIL_01_VIS_02` — **Pass** — Kiem tra giao dien lua chon Inbox type

Recorder ghi `Test case passed`.

### TC-GMAIL-01-VIS-03

`TC_GMAIL_01_VIS_03` — **Pass** — Kiem tra khu vuc Reading pane trong Quick settings

Recorder ghi `Test case passed`.

### TC-GMAIL-01-VIS-04

`TC_GMAIL_01_VIS_04` — **Pass** — Kiem tra bo cuc danh sach thu sau khi doi Density

Recorder ghi `Test case passed`.

### TC-GMAIL-01-VIS-05

`TC_GMAIL_01_VIS_05` — **Fail** — Kiem tra bo cuc Reading pane ben phai va phia duoi

- `[error] Actual value 'false' did not match 'true'`

### TC-GMAIL-01-VAL-01

`TC_GMAIL_01_VAL_01` — **Pass** — Kiem tra cac muc Density hop le (phan vung tuong duong)

Recorder ghi `Test case passed`.

### TC-GMAIL-01-VAL-02

`TC_GMAIL_01_VAL_02` — **Pass** — Kiem tra bien giua mat do thua nhat va day nhat

Recorder ghi `Test case passed`.

### TC-GMAIL-01-VAL-05

`TC_GMAIL_01_VAL_05` — **Pass** — Kiem tra trang thai don nhat cua Density sau khi doi nhieu lan

Recorder ghi `Test case passed`.

### TC-GMAIL-01-FUN-01

`TC_GMAIL_01_FUN_01` — **Pass** — Doi Density sang Default

Recorder ghi `Test case passed`.

### TC-GMAIL-01-FUN-02

`TC_GMAIL_01_FUN_02` — **Pass** — Doi Density sang Comfortable

Recorder ghi `Test case passed`.

### TC-GMAIL-01-FUN-03

`TC_GMAIL_01_FUN_03` — **Pass** — Doi Density sang Compact

Recorder ghi `Test case passed`.

### TC-GMAIL-01-FUN-04

`TC_GMAIL_01_FUN_04` — **Pass** — Chuyen Inbox type sang Unread first

Recorder ghi `Test case passed`.

### TC-GMAIL-01-FUN-05

`TC_GMAIL_01_FUN_05` — **Pass** — Chuyen Inbox type sang Important first

Recorder ghi `Test case passed`.

### TC-GMAIL-01-FUN-06

`TC_GMAIL_01_FUN_06` — **Pass** — Chuyen Inbox type sang Starred first

Recorder ghi `Test case passed`.

### TC-GMAIL-01-FUN-07

`TC_GMAIL_01_FUN_07` — **Pass** — Chuyen Inbox type ve Default

Recorder ghi `Test case passed`.

### TC-GMAIL-01-FUN-08

`TC_GMAIL_01_FUN_08` — **Pass** — Bat Reading pane o ben phai

Recorder ghi `Test case passed`.

### TC-GMAIL-01-FUN-09

`TC_GMAIL_01_FUN_09` — **Fail** — Doi Reading pane tu ben phai xuong phia duoi

- `[error] Actual value 'false' did not match 'true'`

### TC-GMAIL-01-FUN-10

`TC_GMAIL_01_FUN_10` — **Pass** — Tat Reading pane (No split)

Recorder ghi `Test case passed`.

### TC-GMAIL-01-NAV-01

`TC_GMAIL_01_NAV_01` — **Pass** — Kiem tra cau hinh Density duoc giu sau khi tai lai trang

Recorder ghi `Test case passed`.

### TC-GMAIL-01-NAV-02

`TC_GMAIL_01_NAV_02` — **Pass** — Kiem tra Inbox type duoc giu sau khi tai lai trang

Recorder ghi `Test case passed`.

### TC-GMAIL-01-NAV-03

`TC_GMAIL_01_NAV_03` — **Pass** — Kiem tra Reading pane duoc giu sau khi tai lai trang

Recorder ghi `Test case passed`.

### TC-GMAIL-01-NAV-04

`TC_GMAIL_01_NAV_04` — **Fail** — Kiem tra cau hinh sau khi roi Gmail va mo lai

- `[error] Actual value 'false' did not match 'true'`

### TC-GMAIL-01-EXC-01

`TC_GMAIL_01_EXC_01` — **Pass** — Kiem tra tiep tuc dung Inbox sau khi thay doi nhieu cai dat lien tiep

Recorder ghi `Test case passed`.

### TC-GMAIL-02-VIS-03

`TC_GMAIL_02_VIS_03` — **Pass** — Kiem tra giao dien cac muc chinh trong tab General

Recorder ghi `Test case passed`.

### TC-GMAIL-02-VIS-04

`TC_GMAIL_02_VIS_04` — **Pass** — Kiem tra khung xem truoc Default text style

Recorder ghi `Test case passed`.

### TC-GMAIL-02-VIS-05

`TC_GMAIL_02_VIS_05` — **Pass** — Kiem tra nut Save Changes va Cancel o cuoi trang Settings

Recorder ghi `Test case passed`.

### TC-GMAIL-02-VAL-02

`TC_GMAIL_02_VAL_02` — **Pass** — Kiem tra tao chu ky voi ten rong

Recorder ghi `Test case passed`.

### TC-GMAIL-02-VAL-03

`TC_GMAIL_02_VAL_03` — **Pass** — Kiem tra danh sach gia tri cua Maximum page size

Recorder ghi `Test case passed`.

### TC-GMAIL-02-VAL-04

`TC_GMAIL_02_VAL_04` — **Pass** — Kiem tra danh sach gia tri cua Undo Send cancellation period

Recorder ghi `Test case passed`.

### TC-GMAIL-02-FUN-01

`TC_GMAIL_02_FUN_01` — **Fail** — Tao chu ky moi ASM7_Test

- `[error] did not match`
- `[error] did not match`

### TC-GMAIL-02-VIS-01

`TC_GMAIL_02_VIS_01` — **Pass** — Kiem tra giao dien muc Signature trong Settings &gt; General

Recorder ghi `Test case passed`.

### TC-GMAIL-02-FUN-02

`TC_GMAIL_02_FUN_02` — **Fail** — Chinh sua noi dung chu ky da tao

- `[error] Cannot find element`
- `[error] Element xpath=(//*[not(self::option) and contains(normalize-space(.),'ASM7_Test') and not(*[contains(normalize-space(.),'ASM7_Test')])])[1] not found`
- `[error] Cannot find element`
- `[error] Element xpath=(//*[not(self::option) and contains(normalize-space(.),'ASM7_Test') and not(*[contains(normalize-space(.),'ASM7_Test')])])[1] not found`
- `[error] did not match`

### TC-GMAIL-02-FUN-03

`TC_GMAIL_02_FUN_03` — **Fail** — Dat chu ky mac dinh cho thu moi

- `[error] Option with label 'ASM7_Test' not found`
- `[error] Timed out after 30000ms`
- `[error] did not match`

### TC-GMAIL-02-VIS-02

`TC_GMAIL_02_VIS_02` — **Fail** — Kiem tra hien thi chu ky trong cua so soan thu

- `[error] Timed out after 30000ms`
- `[error] did not match`
- `[error] did not match`

### TC-GMAIL-02-VAL-05

`TC_GMAIL_02_VAL_05` — **Fail** — Kiem tra chu ky chua tieng Viet co dau va ky tu dac biet

- `[error] Cannot find element`
- `[error] Element xpath=(//*[not(self::option) and contains(normalize-space(.),'ASM7_Test') and not(*[contains(normalize-space(.),'ASM7_Test')])])[1] not found`
- `[error] Cannot find element`
- `[error] Element xpath=(//*[not(self::option) and contains(normalize-space(.),'ASM7_Test') and not(*[contains(normalize-space(.),'ASM7_Test')])])[1] not found`
- `[error] did not match`
- `[error] did not match`

### TC-GMAIL-02-NAV-04

`TC_GMAIL_02_NAV_04` — **Fail** — Kiem tra cau hinh chu ky duoc giu sau khi tai lai trang

- `[error] did not match`

### TC-GMAIL-02-NAV-02

`TC_GMAIL_02_NAV_02` — **Fail** — Kiem tra bam Cancel khi dang sua chu ky (chua luu)

- `[error] Cannot find element`
- `[error] Element xpath=(//*[not(self::option) and contains(normalize-space(.),'ASM7_Test') and not(*[contains(normalize-space(.),'ASM7_Test')])])[1] not found`
- `[error] Cannot find element`
- `[error] Element xpath=(//*[not(self::option) and contains(normalize-space(.),'ASM7_Test') and not(*[contains(normalize-space(.),'ASM7_Test')])])[1] not found`

### TC-GMAIL-02-FUN-08

`TC_GMAIL_02_FUN_08` — **Pass** — Doi Maximum page size sang 25

Recorder ghi `Test case passed`.

### TC-GMAIL-02-FUN-09

`TC_GMAIL_02_FUN_09` — **Pass** — Bat Undo Send voi thoi gian huy 30 giay

Recorder ghi `Test case passed`.

### TC-GMAIL-02-NAV-01

`TC_GMAIL_02_NAV_01` — **Pass** — Kiem tra truy cap truc tiep Settings &gt; General bang URL

Recorder ghi `Test case passed`.

### TC-GMAIL-02-FUN-10

`TC_GMAIL_02_FUN_10` — **Fail** — Xoa chu ky ASM7_Test

- `[error] Cannot find element`
- `[error] Element xpath=(//*[not(self::option) and contains(normalize-space(.),'ASM7_Test') and not(*[contains(normalize-space(.),'ASM7_Test')])])[1] not found`
- `[error] Cannot find element`
- `[error] Element xpath=(//*[@aria-label='Delete' or @data-tooltip='Delete' or @title='Delete' or @alt='Delete' or (normalize-space(text())='Delete' and not(self::button) and not(self::option))])[1] not found`
- `[error] Cannot find element`
- `[error] Element xpath=(//button[normalize-space(.)='Delete' or normalize-space(.)='OK'])[last()] not found`

### TC-GMAIL-03-VIS-01

`TC_GMAIL_03_VIS_01` — **Pass** — Kiem tra giao dien muc Vacation responder

Recorder ghi `Test case passed`.

### TC-GMAIL-03-VIS-04

`TC_GMAIL_03_VIS_04` — **Pass** — Kiem tra giao dien muc Templates trong tab Advanced

Recorder ghi `Test case passed`.

### TC-GMAIL-03-FUN-01

`TC_GMAIL_03_FUN_01` — **Pass** — Bat Vacation responder voi day du thong tin

Recorder ghi `Test case passed`.

### TC-GMAIL-03-VIS-03

`TC_GMAIL_03_VIS_03` — **Pass** — Kiem tra banner thong bao khi Vacation responder dang bat

Recorder ghi `Test case passed`.

### TC-GMAIL-03-VAL-02

`TC_GMAIL_03_VAL_02` — **Pass** — Kiem tra bo trong Last day (truong tuy chon)

Recorder ghi `Test case passed`.

### TC-GMAIL-03-VAL-05

`TC_GMAIL_03_VAL_05` — **Pass** — Kiem tra Subject chua tieng Viet co dau va emoji

Recorder ghi `Test case passed`.

### TC-GMAIL-03-FUN-08

`TC_GMAIL_03_FUN_08` — **Pass** — Chinh sua Subject khi responder dang bat

Recorder ghi `Test case passed`.

### TC-GMAIL-03-NAV-02

`TC_GMAIL_03_NAV_02` — **Pass** — Kiem tra cau hinh Vacation responder duoc giu sau khi tai lai trang

Recorder ghi `Test case passed`.

### TC-GMAIL-03-NAV-01

`TC_GMAIL_03_NAV_01` — **Pass** — Kiem tra dieu huong giua tab General va tab Advanced

Recorder ghi `Test case passed`.

### TC-GMAIL-03-FUN-09

`TC_GMAIL_03_FUN_09` — **Pass** — Bat tinh nang Templates

Recorder ghi `Test case passed`.

### TC-GMAIL-03-FUN-10

`TC_GMAIL_03_FUN_10` — **Fail** — Luu thu nhap thanh template moi

- `[error] Element is not currently interactable and may not be manipulated`
- `[error] Timed out after 30000ms`
- `[error] Cannot find element`
- `[error] Element xpath=(//*[@role='menuitem'][contains(.,'Save as new template')] | //*[contains(normalize-space(.),'Save as new template') and not(*[contains(normalize-space(.),'Save as new template')])])[1] not found`
- `[error] Element is not currently interactable and may not be manipulated`
- `[error] Cannot find element`
- `[error] Element xpath=(//button[normalize-space(.)='Save'])[last()] not found`

### TC-GMAIL-03-VIS-05

`TC_GMAIL_03_VIS_05` — **Fail** — Kiem tra menu Templates trong cua so Compose khi da bat

- `[error] did not match`

### TC-GMAIL-03-FUN-05

`TC_GMAIL_03_FUN_05` — **Fail** — Chen template vao thu moi

- `[error] Timed out after 30000ms`
- `[error] Cannot find element`
- `[error] Element xpath=(//*[@role='menuitem'][contains(.,'Insert template')] | //*[contains(normalize-space(.),'Insert template') and not(*[contains(normalize-space(.),'Insert template')])])[1] not found`
- `[error] Cannot find element`
- `[error] Element xpath=(//*[@role='menuitem'][contains(.,'Insert template')] | //*[contains(normalize-space(.),'Insert template') and not(*[contains(normalize-space(.),'Insert template')])])[1] not found`
- `[error] Timed out after 30000ms`
- `[error] Cannot find element`
- `[error] Element xpath=//*[@role='menuitem'][contains(.,'ASM7_Template')] not found`
- `[error] did not match`

### TC-GMAIL-03-NAV-03

`TC_GMAIL_03_NAV_03` — **Pass** — Kiem tra tat roi bat lai Templates

Recorder ghi `Test case passed`.

### TC-GMAIL-03-FUN-07

`TC_GMAIL_03_FUN_07` — **Pass** — Ket thuc responder bang lien ket End now tren banner

Recorder ghi `Test case passed`.

### TC-GMAIL-03-FUN-06

`TC_GMAIL_03_FUN_06` — **Pass** — Tat Vacation responder trong Settings

Recorder ghi `Test case passed`.

## Tồn đọng

18 ca chưa chạy; cần xử lý fixture/locator và kiểm tra oracle của 14 Fail rồi retest có run ID khác. Chưa chạy tích hợp CN1–12. Kết quả Lab 9 5 New/5 Deferred giữ nguyên, chưa xác nhận thêm lỗi sản phẩm. Run kết thúc bằng ca tắt Vacation responder; việc phục hồi toàn bộ baseline cần kiểm tra độc lập sau run.

## Hậu kiểm và cleanup

Đã đọc lại General: 50 thư/trang, Undo Send 30 giây; chữ ký LAB9-CONCURRENT-A2 vẫn có body LAB9 body A2; mặc định thư mới và trả lời đều No signature. Đã phục hồi Subject Vacation thành ASM7 date test, đặt Vacation responder off, Save Changes rồi mở lại General để kiểm tra. Ảnh dưới đây xác nhận radio off, Subject cũ và nút Save Changes đã vô hiệu hóa sau reload.

Trong lúc sửa Subject để phục hồi baseline, giao diện hiển thị responder on. Quan sát này xảy ra sau khi sửa trường nên chưa đủ căn cứ kết luận ca automation cuối đã lưu sai, vì sửa Subject có thể ảnh hưởng trạng thái biểu mẫu. Giữ nguyên 43 Pass/14 Fail theo report gốc; cần kiểm tra riêng persistence của responder nếu retest.

[Ảnh cleanup sau reload](../../../screenshots/23130203_TruongPhucNen/2026-12-04/Cleanup_Vacation_off_after_reload.png). Đây là ảnh thứ 6 trong thư mục, bổ sung sau 5 ảnh kết quả run; chưa khẳng định đã phục hồi mọi tùy chọn ngoài những mục đã kiểm tra ở trên.
