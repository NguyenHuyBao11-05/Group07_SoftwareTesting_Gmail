# Defect CN1–3 — Expected, Actual và minh chứng

Trương Phúc Nên (23130203). Giữ đúng phạm vi quan sát trước/sau lưu trong Actual.

## DEF_23130203_01 — Chọn ngày kết thúc sớm hơn làm Gmail tự đổi ngày bắt đầu

**Các bước:** 1. Bật Vacation responder on.  2. First day = 03/12/2026, bật Last day (10/12/2026).  3. Chọn 02/12/2026 trong lịch Last day.  4. Quan sát cả hai ngày rồi tải lại để bỏ thay đổi.

**Expected:** Giữ First day đã chọn và báo khoảng ngày không hợp lệ, hoặc yêu cầu xác nhận trước khi tự đổi.

**Actual:** Kiểm tra lại 04/12: First day = 10/12/2026; chọn Last day = 09/12/2026 khiến cả hai ngày thành 09/12/2026, không hiện cảnh báo. Cặp ngày này còn sau lưu và mở lại.

**Minh chứng:** https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_VIS02_first_day_selected.jpg | https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF01_CN3_VAL01_last_before_first_result.jpg

## DEF_23130203_02 — Gmail chấp nhận tên chữ ký chỉ chứa ký tự vô hình

**Các bước:** 1. Chọn Create new. 2. Dán một ký tự U+200B (zero-width space). 3. Bấm Create. 4. Quan sát danh sách chữ ký trước khi lưu.

**Expected:** Hiện thông báo yêu cầu tên có ký tự hiển thị và giữ hộp thoại mở.

**Actual:** Bằng chứng 03/12: tên chỉ chứa U+200B tạo dòng chữ ký nhìn trống trước lưu. Chưa chạy lại kiểm tra lưu bền với nội dung không rỗng trong đợt này.

**Minh chứng:** DEF02_input.png: https://drive.google.com/file/d/12gTswJFmSTlE526_EiHYj4B6awrAsYSS/view?usp=drivesdk | DEF02_after.png: https://drive.google.com/file/d/1u2OCcHQc9rqbKUyzJjtPlxTwpnAGsWk7/view?usp=drivesdk

## DEF_23130203_03 — Tích Last day tự chuyển Vacation responder từ Off sang On

**Các bước:** Cuộn đến Vacation responder. Giữ Off. Chỉ tích Last day. Quan sát hai nút Off/On trước khi lưu.

**Expected:** Giữ Off khi chỉnh ngày, hoặc yêu cầu bật trước khi cho chọn ngày.

**Actual:** Kiểm tra lại 04/12: đang Off, tích Last day làm On tự được chọn và điền 11/12/2026. Đây là quan sát trước Save Changes.

**Minh chứng:** https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF03_off_before_checkbox.jpg | https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF03_after_checkbox_before_save.jpg

## DEF_23130203_04 — Hai tên chữ ký tương đương Unicode được tạo thành hai mục

**Các bước:** Tạo chữ ký Lab9 Échantillon với É dạng NFC. Bấm Create new lần nữa và tạo tên giống hệt nhưng dùng E và dấu sắc kết hợp. Quan sát danh sách trước Save Changes.

**Expected:** Báo trùng tên hoặc yêu cầu chọn tên khác có thể phân biệt.

**Actual:** Bằng chứng 03/12: hai chuỗi NFC/NFD nhìn giống nhau được tạo thành hai mục trước lưu. Chưa kiểm tra lại sau lưu trong đợt này.

**Minh chứng:** DEF04_input.png: https://drive.google.com/file/d/1Uw85kRvHim9Ewcwl3j6R-4yu6iVI8IFH/view?usp=drivesdk | DEF04_after.png: https://drive.google.com/file/d/1jk6EVygtpZboCP1gxB-o0BCuJb5rsM0P/view?usp=drivesdk

## DEF_23130203_05 — Hoàn tác chèn mẫu chỉ xóa phần nội dung và giữ tiêu đề

**Các bước:** Mở Compose trống. Chèn mẫu từ More options > Templates. Bấm vào ô Subject rồi nhấn Ctrl+Z. Quan sát Subject và Message Body.

**Expected:** Hoàn tác thao tác chèn mẫu đưa cả hai trường về giá trị trước khi chèn (kỳ vọng của bài kiểm thử).

**Actual:** Kiểm tra lại 04/12: sau chèn ASM7_Template, Ctrl+Z ở thân thư bỏ nội dung mẫu, giữ Subject ASM7_Template và chữ ký đã có trước đó.

**Minh chứng:** https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_FUN05_template_inserted_fullscreen.jpg | https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF05_undo_template_body_subject.jpg

## DEF_23130203_06 — Bộ đếm Inbox đổi phạm vi khi chọn Important first

**Các bước:** Mở Inbox Default và ghi số chưa đọc. Mở Quick settings, chọn Important first, chờ tải xong rồi đọc lại số ở liên kết Inbox. Chọn Default và đối chiếu.

**Expected:** Nếu số đếm chỉ một nhóm, Gmail cần ghi rõ phạm vi cạnh Inbox hoặc trong nhãn trợ năng.

**Actual:** Kiểm tra lại 04/12: Inbox 572 → 56 khi chọn Important first, rồi trở về 572 khi chọn Default. Chưa thấy mất thư.

**Minh chứng:** https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF06_important_first_counter_retest.jpg | https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN1_VAL04_reading_pane_available.jpg

## DEF_23130203_07 — Bật lại khung đọc làm mất thư đang xem

**Các bước:** Tìm thư đã đọc ASM7 reply all test. Mở trong pane bên phải. Bấm Toggle split pane mode để tắt, bấm lần nữa để bật. Quan sát không còn thư được chọn.

**Expected:** Kỳ vọng của ca kiểm thử: bật lại khung đọc trong cùng Inbox sẽ hiển thị thư vừa xem.

**Actual:** Bằng chứng 03/12 ghi khung đọc bật lại hiện No conversations selected. Chưa lặp lại luồng này trong đợt retest 04/12.

**Minh chứng:** DEF07_before.png: https://drive.google.com/file/d/1M8IqqjQbeL29d7VVYgeCyMNVn5DQWHLK/view?usp=drivesdk | DEF07_after.png: https://drive.google.com/file/d/1B5GHPr6Ud7WqjqvozMGEORGR6MhHkKLn/view?usp=drivesdk

## DEF_23130203_08 — Chấp nhận hyperlink https:// thiếu hostname trong chữ ký

**Các bước:** 1. Chọn chữ ký thử.  2. Chèn liên kết, nhập Text = LAB9 URL và Web address = https://.  3. Bấm OK.  4. Bấm liên kết vừa tạo, quan sát Go to link.

**Expected:** Từ chối URL thiếu hostname hoặc yêu cầu sửa địa chỉ trước khi tạo liên kết.

**Actual:** Kiểm tra lại 04/12: trước lưu popup nhận https://. Sau lưu, thư mới có chữ ký nhưng Go to link hiển thị đích trống; chưa chứng minh https:// còn nguyên sau lưu.

**Minh chứng:** https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF08_invalid_link_before_apply.jpg | https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF08_invalid_link_popup_before_save.jpg | https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF08_after_save_new_compose_no_link.jpg

## DEF_23130203_09 — Chữ ký có tên nhưng nội dung rỗng biến mất sau Save Changes

**Các bước:** 1. Create new, tên LAB9-EMPTY-VERIFY, để nội dung rỗng.  2. Giữ chữ ký LAB9-CONCURRENT-B có nội dung LAB9 body B làm đối chứng.  3. Save Changes.  4. Mở lại General > Signature.

**Expected:** Giữ mục đã tạo hoặc thông báo nội dung rỗng không được lưu trước khi bỏ mục.

**Actual:** Kiểm tra lại 04/12: LAB9-EMPTY-RETEST-1204 rỗng biến mất sau Save Changes và mở lại. LAB9-RETEST-B-1204 có nội dung vẫn tồn tại ở bước đối chứng.

**Minh chứng:** https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF09_empty_and_filled_before_save.jpg | https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF09_DEF10_B_after_reload.jpg

## DEF_23130203_10 — Lưu General từ tab cũ làm mất chữ ký đã lưu ở tab khác

**Các bước:** 1. Giữ tab A mở ở trạng thái không có chữ ký.  2. Tab B tạo LAB9-CONCURRENT-B, body LAB9 body B, lưu và mở lại xác nhận.  3. Tab A không tải lại, tạo LAB9-CONCURRENT-A2, body LAB9 body A2 rồi Save Changes.  4. Mở lại General ở A. Tải lại B để kiểm tra độc lập.

**Expected:** Giữ cả chữ ký mới hoặc phát hiện dữ liệu đã thay đổi và yêu cầu tải lại/xác nhận xung đột.

**Actual:** Kiểm tra lại 04/12: tab B tạo LAB9-RETEST-B-1204 có nội dung, lưu và mở lại còn nguyên. Tab A đã mở từ trước chỉ sửa ASM7_Test rồi lưu. Tải lại B: chữ ký mới B biến mất; chữ ký gốc LAB9-CONCURRENT-A2 vẫn còn. Không thấy cảnh báo xung đột.

**Minh chứng:** https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF10_B_before_save.jpg | https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF09_DEF10_B_after_reload.jpg | https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF10_A_stale_before_save.jpg | https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF10_A_edited_stale.jpg | https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF10_B_after_A_save_reload.jpg

## Phát hiện bổ sung: DEF_23130203_11

**Expected:** Từ chối hoặc giới hạn nội dung vượt 10.000 ký tự.

**Actual:** Lưu thành công; Signature Value sau mở lại có độ dài 10.500 ký tự.

**Minh chứng:** https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_VAL01_10500_before_save.jpg | https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_VAL01_10500_persisted.jpg

Nguồn giới hạn: https://support.google.com/mail/answer/8395?hl=en
