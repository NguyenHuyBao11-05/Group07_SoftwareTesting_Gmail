# Retest CN1–3 — 04/12/2026

Trương Phúc Nên (23130203). Incremental retest, không phải một lần chạy lại toàn bộ suite.

**Snapshot chốt của 75 TC:** Pass: 61, Fail: 5, Blocked/Skipped: 9, Not Run: 0.

Report Recorder gốc 06:59–07:38 PST vẫn là **43 Pass / 14 Fail trên 57 ca**. Snapshot này giữ các kết quả chưa được retest và thay riêng các ca có quan sát mới. `Fail` theo test case không mặc nhiên là lỗi sản phẩm.

## Phương pháp và giới hạn

- Original Recorder execution remains 43 Pass / 14 Fail for 57 cases; 18 were outside original suite.
- Wide-viewport retest ran four original CN1 cases: 4 Pass. A separate editor diagnostic failed; it is not one of the 75 designed cases.
- Manual outcomes are not claimed as a successful automated rerun. Rich-text editor diagnostics failed, including a TrustedHTML error for editContent.
- Templates locator issue: INSERT TEMPLATE is a section heading, not an interactive menu item. Select saved template name directly.
- Image upload is blocked by non-targetable native Open dialog. No successful upload claimed.
- Current test fixture ASM7_Test remains; original LAB9-CONCURRENT-A2 retained. Vacation responder was saved Off, with future Dec9 date range retained. Signature default still ASM7_Test. Final cleanup not complete.
- New valid hyperlink edit is currently unsaved behind image picker; no completed valid-link/image case claimed.

## Retest Katalon Recorder

Bốn ca CN1 giữ nguyên assertion đã Pass ở viewport rộng: VIS_05, FUN_08, FUN_09, NAV_04. Diagnostic editor là ca riêng và Fail; không cộng vào mẫu 75 TC.

[Ảnh 4 Pass và 1 diagnostic Fail](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/Retest_CN1_4Pass_EditorDiag_1Fail.jpg) · [TrustedHTML error](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DIAG_EditContent_TrustedHTML_failure.jpg)

## Kết quả từng ca có cập nhật

### tc-gmail-01-vis-05

`TC_GMAIL_01_VIS_05` — **Pass** — Katalon Recorder retest

Unchanged assertion at wide viewport



### tc-gmail-01-fun-08

`TC_GMAIL_01_FUN_08` — **Pass** — Katalon Recorder retest

Setup case



### tc-gmail-01-fun-09

`TC_GMAIL_01_FUN_09` — **Pass** — Katalon Recorder retest

Unchanged assertion at wide viewport



### tc-gmail-01-nav-04

`TC_GMAIL_01_NAV_04` — **Pass** — Katalon Recorder retest

Unchanged assertion at wide viewport



### tc-gmail-03-fun-05

`TC_GMAIL_03_FUN_05` — **Pass** — Manual retest

Saved ASM7_Template inserted body ASM7 template body; blank subject filled as ASM7_Template; existing default signature retained.

[CN3_FUN05_template_inserted_fullscreen.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_FUN05_template_inserted_fullscreen.jpg)

### tc-gmail-03-fun-10

`TC_GMAIL_03_FUN_10` — **Pass** — Manual retest

Saved named template and successfully inserted into another compose.

[CN3_FUN10_template_name_before_save.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_FUN10_template_name_before_save.jpg) | [CN3_FUN05_template_inserted_fullscreen.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_FUN05_template_inserted_fullscreen.jpg)

### tc-gmail-03-nav-04

`TC_GMAIL_03_NAV_04` — **Pass** — Manual retest

Manual retest: template inserted successfully in full screen compose.

[CN3_VIS05_NAV04_templates_menu_fullscreen.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_VIS05_NAV04_templates_menu_fullscreen.jpg) | [CN3_FUN05_template_inserted_fullscreen.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_FUN05_template_inserted_fullscreen.jpg)

### tc-gmail-02-val-05

`TC_GMAIL_02_VAL_05` — **Pass** — Manual retest

Native input Nguyễn Văn A | Công ty ABC & Co. saved; reopening General retained exact text.

[CN2_VAL05_unicode_input.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_VAL05_unicode_input.jpg) | [CN2_VAL05_unicode_persisted.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_VAL05_unicode_persisted.jpg)

### tc-gmail-02-nav-04

`TC_GMAIL_02_NAV_04` — **Pass** — Manual retest

Reopening General retained new-mail default ASM7_Test; reply default remained No signature.

[CN2_NAV04_default_persisted.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_NAV04_default_persisted.jpg) | [CN2_VAL05_unicode_persisted.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_VAL05_unicode_persisted.jpg)

### tc-gmail-02-val-01

`TC_GMAIL_02_VAL_01` — **Fail** — Manual retest

10500 ASCII characters persisted; exceeds documented 10000. Lower boundaries not yet executed.

[CN2_VAL01_10500_before_save.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_VAL01_10500_before_save.jpg) | [CN2_VAL01_10500_persisted.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_VAL01_10500_persisted.jpg)

### tc-gmail-03-vis-02

`TC_GMAIL_03_VIS_02` — **Pass** — Manual retest

Calendar displayed December 2026 with day 4 highlighted; selecting day 10 updated First day.

[CN3_VIS02_first_day_calendar.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_VIS02_first_day_calendar.jpg) | [CN3_VIS02_first_day_selected.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_VIS02_first_day_selected.jpg)

### tc-gmail-03-val-01

`TC_GMAIL_03_VAL_01` — **Fail** — Manual retest

Against existing expected rejection: First Dec10, Last selected Dec9; UI automatically adjusted both to Dec9, no warning. Product oracle for rejecting rather than normalizing not established.

[CN3_VIS02_first_day_selected.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_VIS02_first_day_selected.jpg) | [DEF01_CN3_VAL01_last_before_first_result.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF01_CN3_VAL01_last_before_first_result.jpg)

### tc-gmail-03-val-04

`TC_GMAIL_03_VAL_04` — **Pass** — Manual retest

invalid-date reverted to previous valid December 9, 2026 on blur; invalid value not retained.

[CN3_VAL04_invalid_date_input.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_VAL04_invalid_date_input.jpg) | [CN3_VAL04_invalid_date_after_blur.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_VAL04_invalid_date_after_blur.jpg)

### tc-gmail-03-val-03

`TC_GMAIL_03_VAL_03` — **Fail** — Manual retest

Against existing expected rejection: responder On with future Dec9 and empty Message saved and retained. Mandatory Message requirement not established; not a confirmed product bug.

[CN3_VAL03_empty_message_before_save.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_VAL03_empty_message_before_save.jpg) | [CN3_VAL03_empty_message_persisted.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_VAL03_empty_message_persisted.jpg)

### tc-gmail-02-fun-05

`TC_GMAIL_02_FUN_05` — **Pass** — Manual retest

Switch from ASM7_Test to LAB9-CONCURRENT-A2 replaced old signature with LAB9 body A2, no duplicate.

[CN2_FUN05_before_switch.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_FUN05_before_switch.jpg) | [CN2_FUN05_switched_no_duplicate.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_FUN05_switched_no_duplicate.jpg)

### tc-gmail-02-nav-03

`TC_GMAIL_02_NAV_03` — **Pass** — Manual retest

Compose > Insert signature > Manage signatures opened General while keeping draft and body.

[CN2_NAV03_manage_keeps_draft.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_NAV03_manage_keeps_draft.jpg)

### tc-gmail-01-val-03

`TC_GMAIL_01_VAL_03` — **Pass** — Manual retest

Inbox type exposes six radio options, no editable free-text input; selected Important first and restored Default.

[CN1_VAL03_fixed_inbox_type_options.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN1_VAL03_fixed_inbox_type_options.jpg) | [CN1_VAL04_reading_pane_available.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN1_VAL04_reading_pane_available.jpg)

### tc-gmail-01-val-04

`TC_GMAIL_01_VAL_04` — **Blocked** — Manual retest

Required environment without Reading pane is unavailable: this account exposes No split / Right / Below. This is unmet precondition, not product failure.

[CN1_VAL04_reading_pane_available.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN1_VAL04_reading_pane_available.jpg)

### tc-gmail-02-fun-01

`TC_GMAIL_02_FUN_01` — **Pass** — Manual retest

Created ASM7_Test with nonempty signature body, saved and reopened successfully.

[CN2_signature_created_before_save.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_signature_created_before_save.jpg) | [CN2_signature_persisted_after_reload.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_signature_persisted_after_reload.jpg)

### tc-gmail-02-fun-02

`TC_GMAIL_02_FUN_02` — **Pass** — Manual retest

Native keyboard editing enabled Save Changes and persisted ASM7 edited signature into a new Compose.

[CN2_FUN02_native_edit_before_save.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_FUN02_native_edit_before_save.jpg) | [CN2_FUN02_FUN03_VIS02_signature_in_new_compose.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_FUN02_FUN03_VIS02_signature_in_new_compose.jpg)

### tc-gmail-02-fun-03

`TC_GMAIL_02_FUN_03` — **Pass** — Manual retest

ASM7_Test selected for new emails; saved signature inserted into new Compose.

[CN2_FUN02_FUN03_VIS02_signature_in_new_compose.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_FUN02_FUN03_VIS02_signature_in_new_compose.jpg)

### tc-gmail-02-vis-02

`TC_GMAIL_02_VIS_02` — **Pass** — Manual retest

New Compose displayed the configured default signature.

[CN2_FUN02_FUN03_VIS02_signature_in_new_compose.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_FUN02_FUN03_VIS02_signature_in_new_compose.jpg)

### tc-gmail-03-vis-05

`TC_GMAIL_03_VIS_05` — **Pass** — Manual retest

Templates submenu and saved template visible in full-screen Compose.

[CN3_VIS05_NAV04_templates_menu_fullscreen.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_VIS05_NAV04_templates_menu_fullscreen.jpg) | [CN3_FUN05_template_inserted_fullscreen.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_FUN05_template_inserted_fullscreen.jpg)

### tc-gmail-02-fun-07

`TC_GMAIL_02_FUN_07` — **Blocked** — Manual retest

Upload picker opened, but Windows Open dialog was not targetable by Computer Use. File-name entry had no effect; tool reported non-target window. Upload and saved-image verification not completed.

[CN2_FUN07_native_picker_blocked.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_FUN07_native_picker_blocked.jpg)

## Rà soát 10 báo cáo Lab 9

Đã đánh giá lại 10 báo cáo; **1 New tái hiện mất dữ liệu, 9 Deferred**. Deferred nghĩa là chưa đủ căn cứ xác nhận lỗi, không phải đã sửa. Ba báo cáo 02/04/07 được đánh giá từ bằng chứng cũ và yêu cầu hiện có, không giả nhận đã chạy mới.

### DEF_23130203_01

**Deferred** — Chọn ngày kết thúc sớm hơn làm Gmail tự đổi ngày bắt đầu

Against existing expected rejection: First Dec10, Last selected Dec9; UI automatically adjusted both to Dec9, no warning. Product oracle for rejecting rather than normalizing not established.

Oracle: Requires product specification or repeatable data-loss invariant; do not count as confirmed merely because expected differs from actual.

[CN3_VIS02_first_day_selected.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_VIS02_first_day_selected.jpg) | [DEF01_CN3_VAL01_last_before_first_result.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF01_CN3_VAL01_last_before_first_result.jpg)

### DEF_23130203_02

**Deferred** — Gmail chấp nhận tên chữ ký chỉ chứa ký tự vô hình

Reviewed existing pre-save evidence only. Zero-width name accepted visually; no verified requirement forbids such names, and persistence with nonempty body was not retested. Do not count as confirmed.

Oracle: Reviewed existing pre-save evidence only. Zero-width name accepted visually; no verified requirement forbids such names, and persistence with nonempty body was not retested. Do not count as confirmed.



### DEF_23130203_03

**Deferred** — Tích Last day tự chuyển Vacation responder từ Off sang On

Off changed to On upon checking Last day, before Save. Reproduced again. Auto-enable during edit may be intentional; requirement absent.

Oracle: Requires product specification or repeatable data-loss invariant; do not count as confirmed merely because expected differs from actual.

[DEF03_off_before_checkbox.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF03_off_before_checkbox.jpg) | [DEF03_after_checkbox_before_save.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF03_after_checkbox_before_save.jpg)

### DEF_23130203_04

**Deferred** — Hai tên chữ ký tương đương Unicode được tạo thành hai mục

Reviewed existing pre-save NFC/NFD evidence only. Visually equal names are different code-point sequences; no verified normalization/uniqueness requirement. Persistence not freshly retested.

Oracle: Reviewed existing pre-save NFC/NFD evidence only. Visually equal names are different code-point sequences; no verified normalization/uniqueness requirement. Persistence not freshly retested.



### DEF_23130203_05

**Deferred** — Hoàn tác chèn mẫu chỉ xóa phần nội dung và giữ tiêu đề

Reproduced with ASM7_Template: Ctrl+Z removes inserted body but retains template subject and pre-existing signature.

Oracle: Per-field undo behavior; requirement for transaction-wide subject/body undo not established.

[CN3_FUN05_template_inserted_fullscreen.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN3_FUN05_template_inserted_fullscreen.jpg) | [DEF05_undo_template_body_subject.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF05_undo_template_body_subject.jpg)

### DEF_23130203_06

**Deferred** — Bộ đếm Inbox đổi phạm vi khi chọn Important first

Repeated Important first: Inbox unread 572 to 56; Default restored to 572. No mailbox deletion observed. Official help says Important first splits Important and Everything else; invariant that sidebar must retain identical scope not established.

Oracle: Requires product specification or repeatable data-loss invariant; do not count as confirmed merely because expected differs from actual.

[DEF06_important_first_counter_retest.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF06_important_first_counter_retest.jpg) | [CN1_VAL04_reading_pane_available.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN1_VAL04_reading_pane_available.jpg)

### DEF_23130203_07

**Deferred** — Bật lại khung đọc làm mất thư đang xem

Reviewed previous two-toggle evidence: selection cleared when reading pane re-enabled. No verified requirement to retain selection across layout toggles; not freshly repeated in this retest.

Oracle: Reviewed previous two-toggle evidence: selection cleared when reading pane re-enabled. No verified requirement to retain selection across layout toggles; not freshly repeated in this retest.



### DEF_23130203_08

**Deferred** — Chấp nhận hyperlink https:// thiếu hostname trong chữ ký

https:// accepted in edit popup before Save; after Save new Compose signature remained bold/red but Go to link target was blank, so original claim https:// persists is not established.

Oracle: Pre-save acceptance reproduced; persisted target differs. Need valid-URL requirement and precise post-save anchor handling; do not report persisted https:// as confirmed.

[DEF08_invalid_link_before_apply.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF08_invalid_link_before_apply.jpg) | [DEF08_invalid_link_popup_before_save.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF08_invalid_link_popup_before_save.jpg) | [DEF08_after_save_new_compose_no_link.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF08_after_save_new_compose_no_link.jpg)

### DEF_23130203_09

**Deferred** — Chữ ký có tên nhưng nội dung rỗng biến mất sau Save Changes

Reproduced: LAB9-EMPTY-RETEST-1204 absent after saving and reopening; filled LAB9-RETEST-B-1204 retained.

Oracle: Named empty signature persistence is not specified in primary help; distinguish cleanup behavior from lost nonempty data.

[DEF09_empty_and_filled_before_save.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF09_empty_and_filled_before_save.jpg) | [DEF09_DEF10_B_after_reload.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF09_DEF10_B_after_reload.jpg)

### DEF_23130203_10

**New** — Lưu General từ tab cũ làm mất chữ ký đã lưu ở tab khác

Reproduced again with isolated fixtures: tab B saved LAB9-RETEST-B-1204 with nonempty body and reopened to confirm persistence. Stale tab A changed only ASM7_Test body and saved. Reload B: new B signature missing; original LAB9-CONCURRENT-A2 preserved. No conflict warning observed.

Oracle: Nonempty, already-saved signature lost through independent edit in stale tab; observable lost-update defect. Server implementation cause not established.

[DEF10_B_before_save.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF10_B_before_save.jpg) | [DEF09_DEF10_B_after_reload.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF09_DEF10_B_after_reload.jpg) | [DEF10_A_stale_before_save.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF10_A_stale_before_save.jpg) | [DEF10_A_edited_stale.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF10_A_edited_stale.jpg) | [DEF10_B_after_A_save_reload.jpg](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/DEF10_B_after_A_save_reload.jpg)

## Phát hiện bổ sung — DEF_23130203_11

**New** — Chữ ký 10.500 ký tự ASCII A được lưu và giữ nguyên sau mở lại General. Số 10.500 được đọc từ giá trị trường Signature qua accessibility; ảnh thể hiện nội dung trước/sau. Một lần thực thi, chưa kiểm tra hai biên dưới 5.000/10.000.

Yêu cầu nguồn: [Google Gmail Help — giới hạn 10.000 ký tự](https://support.google.com/mail/answer/8395?hl=en).

[Trước lưu](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_VAL01_10500_before_save.jpg) · [Sau mở lại](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/screenshots/23130203_TruongPhucNen/2026-12-04-retest/CN2_VAL01_10500_persisted.jpg)

## Ca còn thiếu / bị chặn

- `TC_GMAIL_01_VAL_04` — Blocked: Required environment without Reading pane is unavailable: this account exposes No split / Right / Below. This is unmet precondition, not product failure.
- `TC_GMAIL_02_FUN_04` — Pending: Có 2 chữ ký; Inbox có 1 email để trả lời.
- `TC_GMAIL_02_FUN_06` — Pending: Đã có chữ ký 'ASM7_Test'.
- `TC_GMAIL_02_FUN_07` — Blocked: Upload picker opened, but Windows Open dialog was not targetable by Computer Use. File-name entry had no effect; tool reported non-target window. Upload and saved-image verification not completed.
- `TC_GMAIL_02_EXC_01` — Pending: Đã sửa nội dung chữ ký nhưng chưa lưu.
- `TC_GMAIL_03_FUN_02` — Pending: Responder đang on; có tài khoản B chưa gửi thư cho A trong 4 ngày qua.
- `TC_GMAIL_03_FUN_03` — Pending: Tài khoản B đã nhận auto-reply từ A.
- `TC_GMAIL_03_FUN_04` — Pending: C có trong Contacts của A, D không có; responder đang on.
- `TC_GMAIL_03_EXC_01` — Pending: Đã nhập Subject và Message nhưng chưa lưu.

## Nguồn đánh giá

- https://support.google.com/mail/answer/8395?hl=en
- https://support.google.com/mail/answer/25922?hl=en
- https://support.google.com/mail/answer/18522?hl=en


## Chốt hồ sơ

**75 TC: 61 Pass, 5 Fail, 9 Blocked/Skipped, 0 Not Run.** Bảy ca chưa hoàn tất được bỏ qua theo yêu cầu, không nhận là đã thực thi. [Kết quả chốt](https://github.com/NguyenHuyBao11-05/Group07_SoftwareTesting_Gmail/blob/feature/23130203_TruongPhucNen/reports/23130203_TruongPhucNen/2026-12-04-retest/FINAL_SUMMARY.md). Các số 2 Blocked/7 Not Run phía trên là snapshot trước khi chốt.
