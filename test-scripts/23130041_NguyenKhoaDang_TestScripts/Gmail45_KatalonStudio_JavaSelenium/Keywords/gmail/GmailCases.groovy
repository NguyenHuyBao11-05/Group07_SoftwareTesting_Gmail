package gmail

import org.openqa.selenium.*
import org.openqa.selenium.interactions.Actions
import com.kms.katalon.core.util.KeywordUtil

/** 45 kich ban doc lap duoc chuyen tu 3 file .side da cung cap. */
class GmailCases {
	private static void check(boolean ok, String msg) {
		GmailUi.check(ok, msg)
	}
	private static String tag(String id) {
		return id + '_' + System.currentTimeMillis()
	}

	private static String newMessage(WebDriver d, String id, String bodyText = 'Noi dung test') {
		String s = tag(id)
		GmailUi.compose(d)
		GmailUi.putSubject(d, s)
		if (bodyText != null && bodyText.length() > 0) GmailUi.putBody(d, bodyText)
		return s
	}

	private static String newRecipientMessage(WebDriver d, String id, String bodyText, String toRole = 'to', String toAccount = 'A') {
		String s = newMessage(d, id, bodyText)
		GmailUi.recipient(d, toRole, GmailUi.email(toAccount))
		return s
	}

	private static void sendAndCheckSent(WebDriver d, String subject) {
		GmailUi.send(d)
		GmailUi.search(d, 'in:sent subject:' + subject)
		GmailUi.wait(d, 20).until({ WebDriver x ->
			GmailUi.hasSubjectResult(x, subject)
		})
		check(GmailUi.hasSubjectResult(d, subject), 'Khong tim thay Subject trong Sent: ' + subject)
	}


	private static void checkInvalidBlocked(WebDriver d) {

		By errorMessage = By.xpath(
				"//*[contains(normalize-space(text())," +
				"'Không nhận dạng được địa chỉ')]"
		)

		By okButton = By.xpath(
				"//*[normalize-space(.)='OK' and " +
				"(self::button or @role='button')]"
		)

		try {
			// Thu gui dia chi khong hop le
			GmailUi.attemptSendAndAssertStillOpen(d)

			// Xac minh Gmail hien thong bao loi
			GmailUi.wait(d, 10).until({ WebDriver x ->
				x.findElements(errorMessage).any {
					try {
						it.isDisplayed()
					}
					catch (Exception e) {
						false
					}
				}
			})

			check(GmailUi.composeOpen(d),
					'Khung soan da dong khi dia chi khong hop le')

			// Chup bang chung truoc khi dong popup
			GmailUi.screenshot()
		} finally {
			// Dong thong bao loi
			List<WebElement> buttons = d.findElements(okButton)
					.findAll {
						try {
							it.isDisplayed() && it.isEnabled()
						} catch (Exception e) {
							false
						}
					}

			if (!buttons.isEmpty()) {
				buttons.last().click()
			}

			// Kiem tra popup da bien mat
			GmailUi.wait(d, 10).until({ WebDriver x ->
				x.findElements(errorMessage).every {
					try {
						!it.isDisplayed()
					}
					catch (Exception e) {
						true
					}
				}
			})

			// Luu va dong thu nhap do test tao
			if (GmailUi.composeOpen(d)) {
				GmailUi.closeSave(d)
			}
		}
	}


	private static void closeAndCheckDraft(WebDriver d, String subject) {
		GmailUi.closeSave(d)
		GmailUi.openDraft(d, subject)
	}

	private static void discard(WebDriver d, String id) {
		GmailUi.discardOnlyOwnDraft(d, id)
	}

	private static void formatTest(WebDriver d, String id, String text, String key, String kind) {
		String s = newMessage(d, id, text)
		GmailUi.formatSelectedBody(d, key)
		GmailUi.assertFormatting(d, kind)
		check(GmailUi.lastVisible(d, GmailUi.BODY).getText().contains(text), 'Bi mat chu sau format')
		GmailUi.screenshot()
		KeywordUtil.logInfo('Khong huy nhap ' + s + ' de co the doi chieu truc quan.')
	}

	private static void cleanupTestCompose(
			WebDriver d, String testId) {

		// Lay cac compose dang hien thi
		List<WebElement> opened = d.findElements(GmailUi.SUBJECT)
				.findAll { WebElement e ->
					try {
						e.isDisplayed()
					} catch (Exception ignored) {
						false
					}
				}

		// Test da gui, huy, hoac dong nhap
		if (opened.isEmpty()) {
			println("CLEANUP ${testId}: Khong co compose dang mo")
			return
		}

		// Khong dong bua neu nhieu compose
		if (opened.size() != 1) {
			throw new IllegalStateException(
			"CLEANUP ${testId}: Phat hien " +
			"${opened.size()} compose dang mo. " +
			"Can kiem tra thu cong."
			)
		}

		String subject = opened.first()
				.getAttribute('value') ?: ''

		// Chi thao tac voi nhap co Subject do test tao
		if (!subject.startsWith(testId + '_')) {
			throw new IllegalStateException(
			"CLEANUP ${testId}: Tu choi dong " +
			"compose khong thuoc test: ${subject}"
			)
		}

		// Luu va dong, tuyet doi khong discard
		GmailUi.closeSave(d)

		println(
				"CLEANUP ${testId}: Da luu va dong ${subject}"
		)
	}

	void execute(String id) {
		println('\n===== START '+id+' =====')
		WebDriver d = GmailUi.ready()
		// Khong tu dong xoa moi mail/nhap co san. Chi can mo Gmail va co ket noi.
		String s
		Throwable testError = null

		try {

			switch (id) {
				// =========================================
				// CN4 – COMPOSE AND SEND (16 case)
				// =========================================

				case 'CN4_TC01':
					GmailUi.compose(d)

					check(GmailUi.lastVisible(d, GmailUi.SUBJECT).isDisplayed(),
							'Thieu Subject')

					check(GmailUi.lastVisible(d, GmailUi.BODY).isDisplayed(),
							'Thieu Body')

					check(d.getPageSource().contains('To') ||
							d.getPageSource().contains('Đến'),
							'Khong thay nhan To/Den')

				// Luu bang chung truoc khi dong
					GmailUi.screenshot()

				// Dong cua so soan, khong xoa draft
					GmailUi.closeSave(d)

					break

				case 'CN4_TC02':
					s = newMessage(d, id,'Lưu nội dung khi thu nhỏ')
					GmailUi.assertContent(d, s,'Lưu nội dung khi thu nhỏ')
					GmailUi.minimize(d, s)
					GmailUi.restore(d, s)
					GmailUi.assertContent(d, s,'Lưu nội dung khi thu nhỏ')
					GmailUi.screenshot()
					GmailUi.closeSave(d)
					break
				case 'CN4_TC03':
					s = newMessage(d, id,'Kiểm tra resize')
					GmailUi.maximize(d)
					GmailUi.restoreSize(d)
					GmailUi.assertContent(d, s,'Kiểm tra resize')
					GmailUi.screenshot()
					GmailUi.closeSave(d)
					break
				case 'CN4_TC04':
					GmailUi.requireSend()
					s = newRecipientMessage(d, id,'Body thử gửi')
					sendAndCheckSent(d, s)
					break
				case 'CN4_TC05':
					GmailUi.requireSend()
					s = newRecipientMessage(d, id,'Thử trường CC')
					GmailUi.recipient(d,'cc', GmailUi.email('B'))
					sendAndCheckSent(d, s)
					GmailUi.manual('To va CC phai xac nhan nhan thu tai cac hop thu A va B')
					break
				case 'CN4_TC06':
					GmailUi.requireSend()
					s = newRecipientMessage(d, id,'Kiểm tra quyền riêng tư BCC')
					GmailUi.recipient(d,'bcc', GmailUi.email('C'))
					sendAndCheckSent(d, s)
					GmailUi.manual('Tai tai khoan To kiem tra khong thay BCC; tai tai khoan BCC kiem tra van nhan duoc thu')
					break
				case 'CN4_TC07':
					GmailUi.requireSend()
					s = newRecipientMessage(d, id,'Kiểm thử To Cc Bcc')
					GmailUi.recipient(d,'cc', GmailUi.email('B'))
					GmailUi.recipient(d,'bcc', GmailUi.email('C'))
					sendAndCheckSent(d, s)
					GmailUi.manual('Doi chieu 3 hop thu To/Cc/Bcc va quyen rieng tu')
					break
				case 'CN4_TC08':
					GmailUi.requireSend()
					s = newRecipientMessage(d, id,'Nhiều người nhận To')
					GmailUi.recipient(d,'to', GmailUi.email('B'))
					sendAndCheckSent(d, s)
					GmailUi.manual('Kiem tra ca hai hop thu A, B nhan dung mot thu')
					break

				case 'CN4_TC09':
					s = newMessage(d, id, 'Không có người nhận')

					GmailUi.clickLast(d, GmailUi.SEND)

				// Kiem tra Gmail hien thong bao loi dung
					By errorMsg = By.xpath(
							"//*[contains(text(),'Hãy chỉ định ít nhất một người nhận')]"
					)

					try {
						GmailUi.wait(d, 10).until({ WebDriver x ->
							x.findElements(errorMsg).any {
								it.isDisplayed()
							}
						})

						check(GmailUi.composeOpen(d),
								'Khung soan da dong khi chua co nguoi nhan')

						// Luu bang chung TRUOC khi dong popup
						GmailUi.screenshot()
					} finally {
						// Dong popup Gmail
						By okButton = By.xpath(
								"//*[self::button or @role='button'][normalize-space(.)='OK']"
						)

						List<WebElement> buttons = d.findElements(okButton)
								.findAll {
									try {
										it.isDisplayed() && it.isEnabled()
									} catch (Exception e) {
										false
									}
								}

						if (!buttons.isEmpty()) {
							buttons.last().click()

							GmailUi.wait(d, 10).until({ WebDriver x ->
								x.findElements(okButton).every {
									!it.isDisplayed()
								}
							})
						}

						// Luu va dong thu nhap do test tao ra
						if (GmailUi.composeOpen(d)) {
							GmailUi.closeSave(d)
						}
					}
					break
				case 'CN4_TC10':
					s = newMessage(d, id,'Không gửi địa chỉ sai')
					GmailUi.recipient(d,'to','abc@gmail..com')
					checkInvalidBlocked(d)
					break
				case 'CN4_TC11':
					s = newRecipientMessage(d, id,'Kiểm thử CC')
					GmailUi.recipient(d,'cc','abc@gmail..com')
					checkInvalidBlocked(d)
					break
				case 'CN4_TC12':
					s = newRecipientMessage(d, id,'Kiểm thử BCC')
					GmailUi.recipient(d,'bcc','abc@gmail..com')
					checkInvalidBlocked(d)
					break
				case 'CN4_TC13':
				// File cu ky vong popup Cancel cho missing subject; Gmail thuc te CO THE cho gui.
				// Case nay kiem tra xu ly email khong co Subject, khong mac dinh la defect.
					GmailUi.requireSend()
					GmailUi.compose(d)
					GmailUi.recipient(d,'to', GmailUi.email('A'))
					GmailUi.putBody(d,'NO_SUBJECT_' + System.currentTimeMillis())
					GmailUi.clickLast(d, GmailUi.SEND)
					if (GmailUi.composeOpen(d)) {
						GmailUi.manual('Co canh bao thieu Subject. Bam Cancel THU CONG, kiem tra Body duoc giu nguyen')
					} else {
						KeywordUtil.markWarning('Gmail cho gui khong Subject. Day la hanh vi hop le, khong phai defect. Doi chieu voi hop thu nhan.')
						GmailUi.manual('Xac minh thu khong Subject da toi hop thu A')
					}
					break
				case 'CN4_TC14':
					GmailUi.requireSend()
					GmailUi.compose(d)
					GmailUi.recipient(d,'to', GmailUi.email('A'))
					s = tag(id)
					GmailUi.putSubject(d, s)
				// Body rong la hop le voi Gmail. Kiem tra chi tiet duoc gui hoac popup.
					GmailUi.clickLast(d, GmailUi.SEND)
					if (GmailUi.composeOpen(d)) {
						GmailUi.manual('Popup canh bao Body rong. Xac nhan Cancel giu Subject')
					} else {
						GmailUi.search(d,'in:sent subject:'+s)
						GmailUi.wait(d).until({ WebDriver x ->
							GmailUi.hasSubjectResult(x, s)
						})
						check(GmailUi.hasSubjectResult(d, s), 'Khong tim thay email Body rong trong Sent')
					}
					break
				case 'CN4_TC15':
					s = newRecipientMessage(d, id,'Hợp lệ và sai định dạng')
					GmailUi.recipient(d,'to','abc@gmail..com')
					checkInvalidBlocked(d)
					break
				case 'CN4_TC16':
					GmailUi.requireSend()
					s = newRecipientMessage(d, id,'Double click kiểm thử')
					WebElement sendButton = GmailUi.lastVisible(d, GmailUi.SEND)
					new Actions(d).moveToElement(sendButton).doubleClick().perform()
					GmailUi.search(d,'in:sent subject:'+s)
					GmailUi.wait(d).until({ WebDriver x ->
						GmailUi.hasSubjectResult(x, s)
					})
					GmailUi.manual('Cung Subject trong Sent co the gop thread; kiem tra hop thu nhan co bao nhieu ban sao')
					break

				// =========================================
				// CN5 – ATTACHMENTS AND FORMATTING (16)
				// =========================================
				case 'CN5_TC01':
					s = newMessage(d, id,'')
					GmailUi.attach(d,'test_a.txt')
					GmailUi.assertAttachmentVisible(d,'test_a.txt')
					break
				case 'CN5_TC02':
					s = newMessage(d, id,'')
					GmailUi.attach(d,'test_b.pdf')
					GmailUi.assertAttachmentVisible(d,'test_b.pdf')
					break
				case 'CN5_TC03':
					s = newMessage(d, id,'')
					GmailUi.attach(d,'test_c.docx')
					GmailUi.assertAttachmentVisible(d,'test_c.docx')
					break
				case 'CN5_TC04':
					s = newMessage(d, id,'')
					GmailUi.attach(d,'test_photo.png')
					GmailUi.assertAttachmentVisible(d,'test_photo.png')
					break
				case 'CN5_TC05':
					s = newMessage(d, id,'')
					GmailUi.attach(d,'test_a.txt')
					GmailUi.attach(d,'test_b.pdf')
					GmailUi.assertAttachmentVisible(d,'test_a.txt')
					GmailUi.assertAttachmentVisible(d,'test_b.pdf')
					break

				case 'CN5_TC06':
					s = newMessage(d, id, '')

				// Dinh kem 2 file
					GmailUi.attach(d, 'test_a.txt')
					GmailUi.attach(d, 'test_b.pdf')

				// Kiem tra ca 2 file da xuat hien
					GmailUi.assertAttachmentVisible(d, 'test_a.txt')
					GmailUi.assertAttachmentVisible(d, 'test_b.pdf')

				// Go file B
				// Ham removeAttachment da cho xac nhan
				// file B bien mat khoi giao dien
					GmailUi.removeAttachment(d, 'test_b.pdf')

				// Dam bao file A van con
					GmailUi.assertAttachmentVisible(d, 'test_a.txt')

				// Chup evidence
					GmailUi.screenshot()

					break
				case 'CN5_TC07':
					s = newMessage(d, id,'')
					GmailUi.attach(d,'test_a.txt')
					GmailUi.removeAttachment(d,'test_a.txt')
					GmailUi.attach(d,'test_a.txt')
					GmailUi.assertAttachmentVisible(d,'test_a.txt')
					break
				case 'CN5_TC08':
					GmailUi.requireSend()
					s = newRecipientMessage(d, id,'Thư có tệp thử')
					GmailUi.attach(d,'test_a.txt')
					sendAndCheckSent(d, s)
					GmailUi.manual('Tai hop thu A: kiem tra thu nhan co tep test_a.txt va noi dung dung')
					break
				case 'CN5_TC09':
					s = newMessage(d, id,'')
					GmailUi.attach(d,'file_17MiB.bin')
					GmailUi.assertAttachmentVisible(d,'file_17MiB.bin')
					GmailUi.manual('Cho upload hoan toan; doi chieu dung luong/Drive rule tai UI')
					break
				case 'CN5_TC10':
					s = newMessage(d, id,'')
					GmailUi.attach(d,'file_17MiB.bin')
					GmailUi.attach(d,'file_11MiB.bin')
					GmailUi.manual('Tong 28 MiB: doi chieu UI chuyen Google Drive hoac chan tep theo chinh sach tai khoan, KHONG coi Drive la loi')
					break
				case 'CN5_TC11':
					formatTest(d, id,'CHU_DAM','b','bold')
					break
				case 'CN5_TC12':
					formatTest(d, id,'CHU_NGHIENG','i','italic')
					break
				case 'CN5_TC13':
					formatTest(d, id,'GACH_CHAN','u','underline')
					break
				case 'CN5_TC14':
					s = newMessage(d, id,'DINH_DANG_KET_HOP')
					GmailUi.formatSelectedBody(d,'b')
					GmailUi.formatSelectedBody(d,'i')
					GmailUi.formatSelectedBody(d,'u')
					GmailUi.assertFormatting(d,'bold')
					GmailUi.assertFormatting(d,'italic')
					GmailUi.assertFormatting(d,'underline')
					closeAndCheckDraft(d, s)
					GmailUi.assertContent(d, s,'DINH_DANG_KET_HOP')
					GmailUi.assertFormatting(d,'bold')
					GmailUi.assertFormatting(d,'italic')
					GmailUi.assertFormatting(d,'underline')
					break
				case 'CN5_TC15':
					s = newMessage(d, id,'')
					GmailUi.attach(d,'tệp_thử_nghiệm.txt')
					GmailUi.assertAttachmentVisible(d,'tệp_thử_nghiệm.txt')
					break
				case 'CN5_TC16':
					s = newMessage(d, id,'')
					GmailUi.attach(d,'test_a.txt')
					closeAndCheckDraft(d, s)
					GmailUi.assertAttachmentVisible(d,'test_a.txt')
					break

				// =========================================
				// CN6 – DRAFT LIFECYCLE (13)
				// =========================================
				case 'CN6_TC01':
					s = newMessage(d, id,'Nội dung tự lưu')
					closeAndCheckDraft(d, s)
					GmailUi.assertContent(d, s,'Nội dung tự lưu')
					break
				case 'CN6_TC02':
					s = newRecipientMessage(d, id,'NOI_DUNG_NHAP_02')
					closeAndCheckDraft(d, s)
					GmailUi.assertContent(d, s,'NOI_DUNG_NHAP_02')
					break
				case 'CN6_TC03':
					s = newMessage(d, id,'')
					closeAndCheckDraft(d, s)
					check(GmailUi.lastVisible(d, GmailUi.SUBJECT).getAttribute('value') == s, 'Mat Subject sau khi mo nhap')
					break
				case 'CN6_TC04':
					s = newMessage(d, id,'PHIEN_BAN_1')
					closeAndCheckDraft(d, s)
					GmailUi.appendBody(d,' PHIEN_BAN_2')
					closeAndCheckDraft(d, s)
					GmailUi.assertContent(d, s,'PHIEN_BAN_1 PHIEN_BAN_2')
					break
				case 'CN6_TC05':
					String draftA = newMessage(d, id+'_A','AAA')
					GmailUi.closeSave(d)
					String draftB = newMessage(d, id+'_B','BBB')
					GmailUi.closeSave(d)
					GmailUi.openDraft(d, draftA)
					GmailUi.assertContent(d, draftA,'AAA')
					GmailUi.closeSave(d)
					GmailUi.openDraft(d, draftB)
					GmailUi.assertContent(d, draftB,'BBB')
					break
				case 'CN6_TC06':
					GmailUi.requireSend()
					s = newRecipientMessage(d, id,'Nội dung sẵn trong nháp')
					closeAndCheckDraft(d, s)
					GmailUi.assertContent(d, s,'Nội dung sẵn trong nháp')
					sendAndCheckSent(d, s)
					break
				case 'CN6_TC07':
					GmailUi.requireSend()
					s = newRecipientMessage(d, id,'body')
					closeAndCheckDraft(d, s)
					sendAndCheckSent(d, s)
					GmailUi.search(d,'in:drafts subject:'+s)
					check(!GmailUi.hasSubjectResult(d, s), 'Ban nhap van con trong Drafts sau khi gui')
					break
				case 'CN6_TC08':
					GmailUi.requireDiscard()
					s = newMessage(d, id,'nháp cần hủy')
					discard(d, id)
					GmailUi.search(d,'in:drafts subject:'+s)
					check(!GmailUi.hasSubjectResult(d, s),'Nhap da huy van xuat hien trong Drafts')
					break
				case 'CN6_TC09':
					GmailUi.requireDiscard()
					s = newMessage(d, id,'nháp sẽ bị loại bỏ')
					closeAndCheckDraft(d, s)
					discard(d, id)
					GmailUi.search(d,'in:drafts subject:'+s)
					d.navigate().refresh()
					check(!GmailUi.hasSubjectResult(d, s),'Nhap bi huy tai xuat hien sau refresh')
					break
				case 'CN6_TC10':
					s = newRecipientMessage(d, id,'NOI_DUNG_10')
					GmailUi.closeSave(d)
					d.navigate().refresh()
					GmailUi.openDraft(d, s)
					GmailUi.assertContent(d, s,'NOI_DUNG_10')
					break
				case 'CN6_TC11':
					GmailUi.compose(d)
					GmailUi.closeSave(d)
					GmailUi.manual('Doi chieu muc Drafts truoc/sau: khong sinh nhap rong, khong xoa nhap cu')
					break
				case 'CN6_TC12':
					s = newMessage(d, id,'NOI_DUNG_12')
					GmailUi.minimize(d, s)
					GmailUi.restore(d, s)
					GmailUi.assertContent(d, s,'NOI_DUNG_12')
					closeAndCheckDraft(d, s)
					GmailUi.assertContent(d, s,'NOI_DUNG_12')
					break
				case 'CN6_TC13':
					s = newMessage(d, id,'Nháp có tệp')
					GmailUi.attach(d,'test_a.txt')
					closeAndCheckDraft(d, s)
					GmailUi.assertContent(d, s,'Nháp có tệp')
					GmailUi.assertAttachmentVisible(d,'test_a.txt')
					break
				default:
					throw new IllegalArgumentException('Unknown test case ' + id)
			}
			GmailUi.screenshot()
			println('===== AUTO CHECK COMPLETED '+id+' =====')
		}catch (Throwable e) {

			testError = e

			// Chup evidence khi test bi loi
			GmailUi.screenshot()

			throw e
		} finally {

			boolean needCleanup =
					id.startsWith('CN5_') ||
					id.startsWith('CN6_')

			if (needCleanup) {

				try {

					cleanupTestCompose(d, id)
				} catch (Throwable cleanupError) {

					if (testError == null) {
						// Test thanh cong nhung cleanup that bai
						throw cleanupError
					}

					// Test da that bai truoc do
					// Giu nguyen loi goc
					println(
							"WARN: Cleanup ${id} that bai: " +
							cleanupError.getMessage()
					)
				}
			}
		}
	}
}
