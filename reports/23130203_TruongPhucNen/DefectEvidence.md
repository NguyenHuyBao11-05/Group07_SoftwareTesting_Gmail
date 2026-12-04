# Lab 9 — 10 báo cáo và 27 ảnh gốc

Ảnh chụp ngày 03/12/2026; bản gốc được giữ nguyên. New cần triage độc lập; Deferred chưa xác nhận oracle. Không coi cả 10 là lỗi Gmail đã xác nhận. Link Drive giữ như Sheet Defects chung.

## DEF_23130203_01 — Chọn ngày kết thúc sớm hơn làm Gmail tự đổi ngày bắt đầu

- Chức năng: CN3 – Vacation responder
- Trạng thái: **Deferred**
- Môi trường: Edge, Gmail > Settings > General, Vacation responder đang bật.
- Thao tác: 1. Bật Vacation responder on.  2. First day = 03/12/2026, bật Last day (10/12/2026).  3. Chọn 02/12/2026 trong lịch Last day.  4. Quan sát cả hai ngày rồi tải lại để bỏ thay đổi.
- Dữ liệu: First = 03/12/2026. Chọn Last = 02/12/2026.
- Mong đợi: Giữ First day đã chọn và báo khoảng ngày không hợp lệ, hoặc yêu cầu xác nhận trước khi tự đổi.
- Thực tế: First day và Last day cùng thành 02/12/2026, không thấy cảnh báo. Đã có cặp ảnh tái hiện ngày 03/12.
- Đánh giá: Tái hiện ghi nhận: Always (2/2 lần). Kiểm tra trên giao diện trước khi lưu. Tải lại để bỏ thay đổi. Kết quả mong đợi là giả thuyết UX, chưa có đặc tả chứng minh hành vi này sai. Không tính là defect đã xác nhận. Severity/Priority tạm tính, cần triage.

- [DEF01_before.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/DEF01_before.png) · [Drive](https://drive.google.com/file/d/1AEyhxqift-FqQOJwp5RtSzWyVSeaCJLj/view?usp=drivesdk)
- [DEF01_after.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/DEF01_after.png) · [Drive](https://drive.google.com/file/d/1vypRHz9Co-FT_jDNgnkkA0vH3Id19AVD/view?usp=drivesdk)

## DEF_23130203_02 — Gmail chấp nhận tên chữ ký chỉ chứa ký tự vô hình

- Chức năng: CN2 – Signature
- Trạng thái: **New**
- Môi trường: Gmail trên Edge, Settings > General > Signature.
- Thao tác: 1. Chọn Create new. 2. Dán một ký tự U+200B (zero-width space). 3. Bấm Create. 4. Quan sát danh sách chữ ký trước khi lưu.
- Dữ liệu: Một ký tự Unicode U+200B.
- Mong đợi: Hiện thông báo yêu cầu tên có ký tự hiển thị và giữ hộp thoại mở.
- Thực tế: Hộp thoại đóng. Một dòng chữ ký trông trống xuất hiện với nút Edit signature name và Delete signature. Save Changes khả dụng.
- Đánh giá: Tái hiện ghi nhận: Quan sát 1/1 lần. Đã tải lại để bỏ thay đổi. Chưa kiểm tra sau Save Changes. Mới quan sát trước Save Changes. Severity/Priority tạm tính, cần triage. Cần xác minh quy tắc tên có ký tự vô hình; chưa phải lỗi sản phẩm đã xác nhận.

- [DEF02_input.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/DEF02_input.png) · [Drive](https://drive.google.com/file/d/12gTswJFmSTlE526_EiHYj4B6awrAsYSS/view?usp=drivesdk)
- [DEF02_after.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/DEF02_after.png) · [Drive](https://drive.google.com/file/d/1u2OCcHQc9rqbKUyzJjtPlxTwpnAGsWk7/view?usp=drivesdk)

## DEF_23130203_03 — Tích Last day tự chuyển Vacation responder từ Off sang On

- Chức năng: CN3 – Vacation responder
- Trạng thái: **Deferred**
- Môi trường: Gmail Settings > General, Vacation responder off, Last day bỏ chọn.
- Thao tác: Cuộn đến Vacation responder. Giữ Off. Chỉ tích Last day. Quan sát hai nút Off/On trước khi lưu.
- Dữ liệu: First day 03/12/2026, Last day chưa chọn (theo ảnh).
- Mong đợi: Giữ Off khi chỉnh ngày, hoặc yêu cầu bật trước khi cho chọn ngày.
- Thực tế: On được chọn tự động; Last day điền 10/12/2026 và Save Changes khả dụng. Quan sát trước khi lưu, theo ảnh DEF03_before/after.
- Đánh giá: Tái hiện ghi nhận: 2/2 lần. Quan sát trước khi lưu. Tải lại để bỏ thay đổi. Kết quả mong đợi là giả thuyết UX, chưa có đặc tả chứng minh hành vi này sai. Không tính là defect đã xác nhận. Severity/Priority tạm tính, cần triage.

- [DEF03_before.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/DEF03_before.png) · [Drive](https://drive.google.com/file/d/1Rfv9Azd2641tx-2LrtdMb4MHTknORAl2/view?usp=drivesdk)
- [DEF03_after.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/DEF03_after.png) · [Drive](https://drive.google.com/file/d/1-c4YcPcohLtSK-PtkiYoNVq8Vn-9wRQe/view?usp=drivesdk)

## DEF_23130203_04 — Hai tên chữ ký tương đương Unicode được tạo thành hai mục

- Chức năng: CN2 – Signature
- Trạng thái: **New**
- Môi trường: Gmail trên Edge, Settings > General > Signature.
- Thao tác: Tạo chữ ký Lab9 Échantillon với É dạng NFC. Bấm Create new lần nữa và tạo tên giống hệt nhưng dùng E và dấu sắc kết hợp. Quan sát danh sách trước Save Changes.
- Dữ liệu: Lab9 Échantillon, U+00C9 so với U+0045 U+0301.
- Mong đợi: Báo trùng tên hoặc yêu cầu chọn tên khác có thể phân biệt.
- Thực tế: Gmail thêm hai mục chữ ký có cùng tên hiển thị. Save Changes khả dụng.
- Đánh giá: Tái hiện ghi nhận: Quan sát 1/1 lần. Chỉ quan sát trước khi lưu. Tải lại để bỏ dữ liệu thử. Mới quan sát trước Save Changes. Severity/Priority tạm tính, cần triage. Cần xác minh yêu cầu chuẩn hóa Unicode/tên trùng; chưa phải lỗi sản phẩm đã xác nhận.

- [DEF04_input.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/DEF04_input.png) · [Drive](https://drive.google.com/file/d/1Uw85kRvHim9Ewcwl3j6R-4yu6iVI8IFH/view?usp=drivesdk)
- [DEF04_after.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/DEF04_after.png) · [Drive](https://drive.google.com/file/d/1jk6EVygtpZboCP1gxB-o0BCuJb5rsM0P/view?usp=drivesdk)

## DEF_23130203_05 — Hoàn tác chèn mẫu chỉ xóa phần nội dung và giữ tiêu đề

- Chức năng: CN3 – Templates
- Trạng thái: **Deferred**
- Môi trường: Gmail web trên Edge, Templates bật, có mẫu với tiêu đề và nội dung.
- Thao tác: Mở Compose trống. Chèn mẫu từ More options > Templates. Bấm vào ô Subject rồi nhấn Ctrl+Z. Quan sát Subject và Message Body.
- Dữ liệu: LAB9-EMPTY-TEMPLATE; body LAB9 OVERWRITE VERIFY V2.
- Mong đợi: Hoàn tác thao tác chèn mẫu đưa cả hai trường về giá trị trước khi chèn (kỳ vọng của bài kiểm thử).
- Thực tế: Message Body trống nhưng Subject vẫn là LAB9-EMPTY-TEMPLATE. Kết quả tương tự khi con trỏ ở phần nội dung.
- Đánh giá: Tái hiện ghi nhận: 2 lần chèn độc lập. Quan sát đã xác minh. Chưa có đặc tả về phạm vi Ctrl+Z. Kết quả mong đợi là giả thuyết UX, chưa có đặc tả chứng minh hành vi này sai. Không tính là defect đã xác nhận. Severity/Priority tạm tính, cần triage.

- [DEF05_before.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/DEF05_before.png) · [Drive](https://drive.google.com/file/d/1AqFlRiHGbURokI7hBA59D0m_-dncMSmt/view?usp=drivesdk)
- [DEF05_after.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/DEF05_after.png) · [Drive](https://drive.google.com/file/d/13aFnJYkDfJFWhTY0HkvxSS3kfv9Xtcw5/view?usp=drivesdk)

## DEF_23130203_06 — Bộ đếm Inbox đổi phạm vi khi chọn Important first

- Chức năng: CN1 – Inbox type
- Trạng thái: **Deferred**
- Môi trường: Gmail web trên Edge, Inbox Default có thư chưa đọc.
- Thao tác: Mở Inbox Default và ghi số chưa đọc. Mở Quick settings, chọn Important first, chờ tải xong rồi đọc lại số ở liên kết Inbox. Chọn Default và đối chiếu.
- Dữ liệu: Tái hiện 03/12: Default 572, Important first 56, trở về Default 572.
- Mong đợi: Nếu số đếm chỉ một nhóm, Gmail cần ghi rõ phạm vi cạnh Inbox hoặc trong nhãn trợ năng.
- Thực tế: Counter đổi 572 → 56 → 572 khi đổi Inbox type. Có ảnh trước/sau/phục hồi. Chưa xác nhận ý nghĩa counter ở từng loại Inbox.
- Đánh giá: Tái hiện ghi nhận: 2/2 lần. Báo cáo về nhãn bộ đếm. Chưa xác định quy tắc đếm của từng bố cục. Kết quả mong đợi là giả thuyết UX, chưa có đặc tả chứng minh hành vi này sai. Không tính là defect đã xác nhận. Severity/Priority tạm tính, cần triage.

- [DEF06_before.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/DEF06_before.png) · [Drive](https://drive.google.com/file/d/1pcLJpSL3-gWUUhYFC0no2iZ3Jek38_Qv/view?usp=drivesdk)
- [DEF06_after.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/DEF06_after.png) · [Drive](https://drive.google.com/file/d/1NoWdxkFkh_eMte_AH62TIoCDEFTAZbwL/view?usp=drivesdk)
- [DEF06_restored.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/DEF06_restored.png) · [Drive](https://drive.google.com/file/d/120mZgl62iS-fRRJa-ADcvQVkHG1SeECG/view?usp=drivesdk)

## DEF_23130203_07 — Bật lại khung đọc làm mất thư đang xem

- Chức năng: CN1 – Reading pane
- Trạng thái: **Deferred**
- Môi trường: Edge, Gmail Inbox Primary, Vertical split, có thư thử đã đọc.
- Thao tác: Tìm thư đã đọc ASM7 reply all test. Mở trong pane bên phải. Bấm Toggle split pane mode để tắt, bấm lần nữa để bật. Quan sát không còn thư được chọn.
- Dữ liệu: ASM7 reply all test.
- Mong đợi: Kỳ vọng của ca kiểm thử: bật lại khung đọc trong cùng Inbox sẽ hiển thị thư vừa xem.
- Thực tế: Khung dọc trở lại nhưng hiện No conversations selected. Phải chọn lại thư.
- Đánh giá: Tái hiện ghi nhận: 2/2 lần. Kỳ vọng giữ thư đang chọn là giả định UX. Kết quả mong đợi là giả thuyết UX, chưa có đặc tả chứng minh hành vi này sai. Không tính là defect đã xác nhận. Severity/Priority tạm tính, cần triage.

- [DEF07_before.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/DEF07_before.png) · [Drive](https://drive.google.com/file/d/1M8IqqjQbeL29d7VVYgeCyMNVn5DQWHLK/view?usp=drivesdk)
- [DEF07_after.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/DEF07_after.png) · [Drive](https://drive.google.com/file/d/1B5GHPr6Ud7WqjqvozMGEORGR6MhHkKLn/view?usp=drivesdk)

## DEF_23130203_08 — Chấp nhận hyperlink https:// thiếu hostname trong chữ ký

- Chức năng: CN2 – Signature
- Trạng thái: **New**
- Môi trường: Đăng nhập Gmail trên Edge. General > Signature.
- Thao tác: 1. Chọn chữ ký thử.  2. Chèn liên kết, nhập Text = LAB9 URL và Web address = https://.  3. Bấm OK.  4. Bấm liên kết vừa tạo, quan sát Go to link.
- Dữ liệu: Web address: https://
- Mong đợi: Từ chối URL thiếu hostname hoặc yêu cầu sửa địa chỉ trước khi tạo liên kết.
- Thực tế: Hộp thoại đóng và liên kết được tạo. Popup hiển thị Go to link: https://. Quan sát lặp lại 2 lần.
- Đánh giá: Tái hiện ghi nhận: 2/2 lần trước khi lưu. Chưa thử lưu và gửi. Không suy luận đích truy cập hoặc lỗi bảo mật. Severity/Priority tạm tính, cần triage.

- [Candidate_Link_input.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/Candidate_Link_input.png) · [Drive](https://drive.google.com/file/d/1VJQSf_x0-BiJltHplgJ4pS-vIVLS3LgR/view?usp=drivesdk)
- [Candidate_Link_target.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/Candidate_Link_target.png) · [Drive](https://drive.google.com/file/d/1Q52PgZJf7lSuSLhucFBcMjCWpAN7qDKL/view?usp=drivesdk)
- [Candidate_Link_repeat_input.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/Candidate_Link_repeat_input.png) · [Drive](https://drive.google.com/file/d/1q02GqOxoq2sIOWPplGX0mExvabuEAB8x/view?usp=drivesdk)
- [Candidate_Link_repeat_target.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/Candidate_Link_repeat_target.png) · [Drive](https://drive.google.com/file/d/1vHA_mMxUSQfmC79gusFg7f-S_uNiwxGh/view?usp=drivesdk)

## DEF_23130203_09 — Chữ ký có tên nhưng nội dung rỗng biến mất sau Save Changes

- Chức năng: CN2 – Signature
- Trạng thái: **New**
- Môi trường: General > Signature. Có thể có chữ ký đối chứng có nội dung.
- Thao tác: 1. Create new, tên LAB9-EMPTY-VERIFY, để nội dung rỗng.  2. Giữ chữ ký LAB9-CONCURRENT-B có nội dung LAB9 body B làm đối chứng.  3. Save Changes.  4. Mở lại General > Signature.
- Dữ liệu: Tên LAB9-EMPTY-VERIFY. Body rỗng.
- Mong đợi: Giữ mục đã tạo hoặc thông báo nội dung rỗng không được lưu trước khi bỏ mục.
- Thực tế: LAB9-EMPTY-VERIFY không còn. LAB9-CONCURRENT-B có nội dung vẫn tồn tại. Trước đó cũng quan sát chữ ký rỗng LAB9-CONCURRENT-A biến mất.
- Đánh giá: Tái hiện ghi nhận: 2 chữ ký rỗng trong 2 lượt lưu. Cần đối chiếu quy tắc Gmail về chữ ký rỗng. Không khẳng định lỗi lưu dữ liệu mọi trường hợp. Severity/Priority tạm tính, cần triage.

- [EmptySignature_before_save.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/EmptySignature_before_save.png) · [Drive](https://drive.google.com/file/d/1JRTabmhv7Yj0VWdgCCJ-3grnToe0on4m/view?usp=drivesdk)
- [EmptySignature_after_save.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/EmptySignature_after_save.png) · [Drive](https://drive.google.com/file/d/1rLRXUGbZ6YNJDBqBv8eHHM6wnlQjYHVO/view?usp=drivesdk)
- [Concurrent_A_pending.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/Concurrent_A_pending.png) · [Drive](https://drive.google.com/file/d/1uReBMSzjVFsW0O3dNWm20eF2zPhbBydC/view?usp=drivesdk)
- [Concurrent_A_saved.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/Concurrent_A_saved.png) · [Drive](https://drive.google.com/file/d/1qQaMY6bo-_gfZIccNKujMwGB7M0S7s0I/view?usp=drivesdk)

## DEF_23130203_10 — Lưu General từ tab cũ làm mất chữ ký đã lưu ở tab khác

- Chức năng: CN2 – Signature
- Trạng thái: **New**
- Môi trường: Hai tab General cùng tài khoản. Ban đầu không có chữ ký. Chỉ dùng dữ liệu thử LAB9.
- Thao tác: 1. Giữ tab A mở ở trạng thái không có chữ ký.  2. Tab B tạo LAB9-CONCURRENT-B, body LAB9 body B, lưu và mở lại xác nhận.  3. Tab A không tải lại, tạo LAB9-CONCURRENT-A2, body LAB9 body A2 rồi Save Changes.  4. Mở lại General ở A. Tải lại B để kiểm tra độc lập.
- Dữ liệu: Tab B: LAB9-CONCURRENT-B / LAB9 body B.  Tab A cũ: LAB9-CONCURRENT-A2 / LAB9 body A2.
- Mong đợi: Giữ cả chữ ký mới hoặc phát hiện dữ liệu đã thay đổi và yêu cầu tải lại/xác nhận xung đột.
- Thực tế: Sau lưu tab A, chỉ còn LAB9-CONCURRENT-A2. LAB9-CONCURRENT-B biến mất cả ở tab B sau tải lại. Không thấy cảnh báo xung đột.
- Đánh giá: Tái hiện ghi nhận: Quan sát 1 chuỗi cập nhật đồng thời. Ứng viên mạnh nhất. Nguyên nhân lost update là suy luận từ hành vi, chưa có kiểm chứng phía server. Severity/Priority tạm tính, cần triage.

- [Concurrent_B_saved.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/Concurrent_B_saved.png) · [Drive](https://drive.google.com/file/d/1K9kVu9O7Qcf0wHBy4LBXvpsgzXmPngIY/view?usp=drivesdk)
- [StaleTab_A2_before_save.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/StaleTab_A2_before_save.png) · [Drive](https://drive.google.com/file/d/1qm2VIGJDYVTXjEAOC6__S-rcea79l3GK/view?usp=drivesdk)
- [StaleTab_after_save.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/StaleTab_after_save.png) · [Drive](https://drive.google.com/file/d/1Rz46yE23L5lVYzUkZMON5Q0_4pPAEb3U/view?usp=drivesdk)
- [StaleTab_B_reload.png](../../screenshots/23130203_TruongPhucNen/2026-12-03/StaleTab_B_reload.png) · [Drive](https://drive.google.com/file/d/1UWOkCPHn-4SoPxbc0RbKrNU_xeYpaF3f/view?usp=drivesdk)
