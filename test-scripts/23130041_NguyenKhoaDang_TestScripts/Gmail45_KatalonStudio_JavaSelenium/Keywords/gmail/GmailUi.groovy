package gmail

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.util.KeywordUtil
import org.openqa.selenium.*
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.WebDriverWait
import org.openqa.selenium.support.ui.ExpectedConditions
import java.time.Duration
import java.io.File

/**
 * Ho tro Selenium WebDriver cho Katalon Studio 11.x. Chi thao tac UI (KHONG su dung innerHTML).
 * Khong tu dong xoa mail/nhap co san cua nguoi dung.
 * Locator can duoc kiem chung tren Gmail tieng Viet thuc te; vi Gmail co DOM dong.
 */
class GmailUi {
	static final By COMPOSE = By.xpath("//div[@role='button' and (@gh='cm' or normalize-space(.)='Soạn thư' or normalize-space(.)='Compose' or contains(@aria-label,'Soạn thư') or contains(@aria-label,'Compose'))]")
	static final By SUBJECT = By.cssSelector("input[name='subjectbox']")
	static final By BODY = By.cssSelector("div.Am.Al.editable[contenteditable='true']")
	static final By SEARCH = By.cssSelector("input[name='q']")
	static final By MINIMIZE = By.xpath("//*[contains(@aria-label,'Minimize') or contains(@data-tooltip,'Minimize') or contains(@aria-label,'Thu nhỏ') or contains(@data-tooltip,'Thu nhỏ')]")
	static final By MAXIMIZE = By.xpath("//*[contains(@aria-label,'Full screen') or contains(@data-tooltip,'Full screen') or contains(@aria-label,'Toàn màn hình') or contains(@data-tooltip,'Toàn màn hình') or contains(@aria-label,'Phóng to')]")
	static final By EXIT_FULLSCREEN = By.xpath("//*[contains(@aria-label,'Exit full screen') or contains(@data-tooltip,'Exit full screen') or contains(@aria-label,'Thoát chế độ toàn màn hình')]")
	static final By SEND = By.xpath("//div[@role='button' and (normalize-space(.)='Gửi' or normalize-space(.)='Send' or contains(@data-tooltip,'Send') or contains(@data-tooltip,'Gửi'))]")

	static WebDriver session() {
		WebDriver d = null
		try {
			d = DriverFactory.getWebDriver()
			if (d != null) {
				d.getWindowHandle(); return d
			}
		} catch (Exception ignored) { }
		// WebUI.openBrowser su dung Chrome capabilities da cau hinh trong Katalon Studio.
		// Khi debug port 9222 duoc khai bao dung, WebDriver ket noi den Chrome da mo.
		WebUI.openBrowser('')
		d = DriverFactory.getWebDriver()
		check(d != null, 'Khong tao duoc WebDriver. Kiem tra Project Settings > Desired Capabilities > Chrome.')
		return d
	}

	static WebDriver ready() {
		WebDriver d = session()
		d.navigate().to(GmailConfig.GMAIL_URL)
		WebDriverWait loginWait = new WebDriverWait(d, Duration.ofSeconds(GmailConfig.LOGIN_WAIT_SECONDS))
		loginWait.until(ExpectedConditions.visibilityOfElementLocated(COMPOSE))
		check(d.getCurrentUrl().contains('mail.google.com'), 'Chua o trang Gmail.')
		return d
	}

	static WebDriverWait wait(WebDriver d, int sec = GmailConfig.WAIT_SECONDS) {
		return new WebDriverWait(d, Duration.ofSeconds(sec))
	}

	static void check(boolean ok, String message) {
		if (!ok) throw new AssertionError(message)
	}

	static void requireSend() {
		check(GmailConfig.ALLOW_SEND, 'BLOCKED - ALLOW_SEND=false. Sua GmailConfig.groovy sau khi xac nhan tai khoan nhan cua ban.')
	}

	static void requireDiscard() {
		check(GmailConfig.ALLOW_DISCARD_TEST_DRAFTS, 'BLOCKED - chua bat ALLOW_DISCARD_TEST_DRAFTS trong GmailConfig.groovy.')
	}

	static String email(String which) {
		String e = which == 'A' ? GmailConfig.EMAIL_A : (which == 'B' ? GmailConfig.EMAIL_B : GmailConfig.EMAIL_C)
		check(e != null && e.contains('@') && !e.startsWith('THAY_') && !e.contains(' '), 'BLOCKED - chua cai EMAIL_' + which + ' trong GmailConfig.groovy')
		return e
	}

	static String dataFile(String name) {
		File f = new File(GmailConfig.DATA_DIR, name)
		check(f.exists() && f.isFile(), 'BLOCKED - khong tim thay tep: ' + f.getAbsolutePath())
		return f.getAbsolutePath()
	}

	static WebElement lastVisible(WebDriver d, By selector) {
		List<WebElement> all = d.findElements(selector)
		for (int i = all.size() - 1; i >= 0; i--) {
			try {
				if (all.get(i).isDisplayed()) return all.get(i)
			} catch (StaleElementReferenceException ignored) { }
		}
		throw new org.openqa.selenium.NoSuchElementException('Khong tim thay phan tu dang hien: ' + selector)
	}

	static WebElement visible(WebDriver d, By selector) {
		return wait(d).until(ExpectedConditions.visibilityOfElementLocated(selector))
	}

	static WebElement clickable(WebDriver d, By selector) {
		return wait(d).until(ExpectedConditions.elementToBeClickable(selector))
	}

	static WebElement clickLast(WebDriver d, By selector) {
		wait(d).until({ WebDriver x ->
			x.findElements(selector).any {
				it.isDisplayed() && it.isEnabled()
			}
		})
		WebElement e = lastVisible(d, selector)
		e.click()
		return e
	}

	static void compose(WebDriver d) {
		int n = d.findElements(SUBJECT).count {
			try {
				it.isDisplayed()
			} catch(Exception x) {
				false
			}
		}
		clickable(d, COMPOSE).click()
		wait(d).until({ WebDriver x ->
			x.findElements(SUBJECT).count {
				try {
					it.isDisplayed()
				} catch(Exception ex) {
					false
				}
			} > n
		})
	}

	static void putSubject(WebDriver d, String value) {
		WebElement el = lastVisible(d, SUBJECT)
		el.click()
		el.clear()
		el.sendKeys(value)
		check(el.getAttribute('value') == value, 'Subject chua nhap dung: ' + value)
	}

	static void putBody(WebDriver d, String value) {
		WebElement el = lastVisible(d, BODY)
		el.click()
		// Selenium WebDriver sendKeys la thao tac ban phim, khong gan innerHTML.
		el.sendKeys(value)
		wait(d).until({ WebDriver x ->
			lastVisible(x, BODY).getText().contains(value)
		})
		check(lastVisible(d, BODY).getText().contains(value), 'Body khong co noi dung can nhap')
	}

	static void appendBody(WebDriver d, String more) {
		WebElement el = lastVisible(d, BODY)
		el.click()
		el.sendKeys(Keys.END)
		el.sendKeys(more)
		check(el.getText().contains(more), 'Khong ghi duoc noi dung bo sung')
	}

	static void assertContent(WebDriver d, String subject, String body) {
		check(lastVisible(d, SUBJECT).getAttribute('value') == subject, 'Subject bi thay doi sau thao tac')
		check(lastVisible(d, BODY).getText().contains(body), 'Body bi mat/khac sau thao tac')
	}

	static void minimize(WebDriver d, String subject) {
		// Gmail co the rut gon subject khi thu nho; khong kiem tra bang text() == subject.
		clickLast(d, MINIMIZE)
		wait(d).until({ WebDriver x ->
			x.findElements(SUBJECT).every { WebElement e ->
				try {
					!e.isDisplayed()
				} catch (StaleElementReferenceException ignored) {
					true
				}
			}
		})
		println('INFO: Khung soan da thu nho (o Subject khong con hien thi).')
	}

	static void restore(WebDriver d, String subject) {
		// Tieu de rut gon tren thanh thu nho thuong van giu tien to ma test.
		String prefix = subject.substring(0, Math.min(subject.length(), 9))
		String literal = prefix.replace("'", "")
		By shortTitle = By.xpath("//*[contains(normalize-space(.),'${literal}')]" +
				"[not(.//*[contains(normalize-space(.),'${literal}')])]")

		WebElement bar = wait(d, 25).until({ WebDriver x ->
			int screenHeight = x.manage().window().getSize().height
			List<WebElement> found = x.findElements(shortTitle).findAll { WebElement e ->
				try {
					org.openqa.selenium.Rectangle r = e.getRect()
					e.isDisplayed() && r.height> 0 && r.height <= 100 &&
							r.y> screenHeight / 2
				} catch (Exception ignored) {
					false
				}
			}
			return found.isEmpty() ? null : found.last()
		})
		bar.click()
		wait(d).until(ExpectedConditions.visibilityOfElementLocated(SUBJECT))
		check(lastVisible(d, SUBJECT).getAttribute('value') == subject,
				'Da mo lai khung soan nhung Subject khac voi truoc khi thu nho')
		println('INFO: Da mo lai dung nhap ' + subject)
	}

	/** Tim khung soan thu (khong tim nut tren toan trang Gmail). */
	static WebElement composeDialog(WebDriver d) {
		WebElement subject = lastVisible(d, SUBJECT)
		return subject.findElement(By.xpath("./ancestor::*[@role='dialog'][1]"))
	}

	/** Nut hai chieu phong to / khoi phuc trong tieu de compose.
	 * Gmail thuong dung img.Hq; co phuong an tim theo aria-label/tooltip.
	 */
	static WebElement resizeToggle(WebDriver d) {
		WebElement dialog = composeDialog(d)
		List<WebElement> candidates = dialog.findElements(By.cssSelector('img.Hq'))
		if (candidates.isEmpty()) {
			candidates = dialog.findElements(By.xpath(
							".//*[contains(@aria-label,'Full screen') or contains(@aria-label,'full screen')" +
							" or contains(@aria-label,'Normal size') or contains(@aria-label,'Toàn màn hình')" +
							" or contains(@aria-label,'toàn màn hình') or contains(@aria-label,'Khôi phục')" +
							" or contains(@data-tooltip,'Full screen') or contains(@data-tooltip,'Exit full screen')" +
							" or contains(@title,'Full screen') or contains(@title,'Exit full screen')]"
					))
		}
		for (WebElement el : candidates) {
			try {
				if (el.isDisplayed() && el.isEnabled()) return el
			}
			catch (StaleElementReferenceException ignored) { }
		}
		throw new org.openqa.selenium.NoSuchElementException(
		'Khong thay nut thay doi kich thuoc TRONG khung soan. Kiem tra HTML/aria-label cua Gmail.')
	}

	static void maximize(WebDriver d) {
		int before = composeDialog(d).getRect().getWidth()
		WebElement button = resizeToggle(d)
		println('INFO: Phong to compose, aria-label=' + button.getAttribute('aria-label'))
		button.click()
		wait(d, 15).until({ WebDriver x ->
			composeDialog(x).getRect().getWidth() > before + 60
		})
	}

	static void restoreSize(WebDriver d) {
		int before = composeDialog(d).getRect().getWidth()
		WebElement button = resizeToggle(d)
		println('INFO: Khoi phuc kich thuoc compose, aria-label=' + button.getAttribute('aria-label'))
		button.click()
		wait(d, 15).until({ WebDriver x ->
			composeDialog(x).getRect().getWidth() <before - 60
		})
	}

	/** Mo Cc/Bcc khi can; Gmail dung cac o nhap dong theo trang thai focus. */
	static void showRecipientField(WebDriver d, String role) {
		String r = role.toLowerCase()
		if (r == 'to') return
			check(r == 'cc' || r == 'bcc', 'Vai tro nguoi nhan khong hop le: ' + role)

		WebElement dialog = composeDialog(d)
		// Neu o Cc/Bcc da hien thi, dung bam toggle lan nua.
		// Gmail tieng Viet: "CC người nhận" / "BCC người nhận".
		By opened = By.cssSelector("input[aria-label^='${r}' i], textarea[aria-label^='${r}' i]")
		if (dialog.findElements(opened).any { WebElement e ->
					try {
						e.isDisplayed()
					} catch (Exception ignored) {
						false
					}
				}) return

			String label = r == 'cc' ? 'Cc' : 'Bcc'
		By toggle = By.xpath(".//*[normalize-space(text())='${label}' and (self::span or self::div)]")
		List<WebElement> buttons = dialog.findElements(toggle).findAll { WebElement e ->
			try {
				e.isDisplayed() && e.isEnabled()
			} catch (Exception ignored) {
				false
			}
		}
		if (!buttons.isEmpty()) buttons.last().click()
		// Neu da mo Cc/Bcc truoc do thi khong can nhan lan nua.
	}

	/**
	 * Gmail (giao dien VI) hien "Nguoi nhan" de kich hoat o nhap To.
	 * Khi chua focus, input[name=to] co the dang an/khong ton tai; mot so
	 * giao dien su dung textarea[name=to], khong phai input.
	 */
	static void recipient(WebDriver d, String role, String addr) {
		String r = role.toLowerCase()
		check(['to', 'cc', 'bcc'].contains(r), 'Vai tro nguoi nhan khong hop le: ' + role)
		showRecipientField(d, r)

		Closure<WebElement> findInput = { WebDriver x ->
			WebElement dialog = composeDialog(x)
			List<By> locators = [
				By.cssSelector("textarea[name='${r}']"),
				By.cssSelector("input[name='${r}']"),
				By.cssSelector("textarea[aria-label='${r == 'to' ? 'To' : r == 'cc' ? 'Cc' : 'Bcc'}']"),
				By.cssSelector("input[aria-label='${r == 'to' ? 'To' : r == 'cc' ? 'Cc' : 'Bcc'}']")
			]
			// Gmail moi thuong dat aria-label la "Cc recipients" / "Bcc recipients"
			// thay vi "Cc" / "Bcc". Giữ locator riêng theo role de
			// KHONG nhap nham email Cc/Bcc vao truong To.
			String enRole = r == 'to' ? 'To' : (r == 'cc' ? 'Cc' : 'Bcc')
			// Debug Gmail VI 03/12: input role=combobox aria-label="CC người nhận".
			// Match CC / Cc, BCC / Bcc ma khong nhap nham vao To.
			if (r == 'cc' || r == 'bcc') {
				String viLabel = r == 'cc' ? 'CC người nhận' : 'BCC người nhận'
				locators.add(0, By.cssSelector("input[role='combobox'][aria-label='${viLabel}']"))
				locators.add(By.cssSelector("input[aria-label^='${enRole}' i]"))
				locators.add(By.cssSelector("textarea[aria-label^='${enRole}' i]"))
				locators.add(By.cssSelector("[role='combobox'][aria-label^='${enRole}' i]"))
			}
			locators.add(By.cssSelector("input[aria-label='${enRole} recipients']"))
			locators.add(By.cssSelector("textarea[aria-label='${enRole} recipients']"))
			locators.add(By.cssSelector("[role='combobox'][aria-label='${enRole} recipients']"))
			locators.add(By.cssSelector("[role='textbox'][aria-label='${enRole} recipients']"))
			locators.add(By.cssSelector("input[aria-label^='${enRole}']"))
			locators.add(By.cssSelector("textarea[aria-label^='${enRole}']"))
			if (r == 'to') {
				// Fallback nay chi ap dung cho To: input[peoplekit-id] khong
				// xac dinh role, khong duoc dung de dien dia chi Cc/Bcc.
				locators.add(By.cssSelector("input[peoplekit-id]"))
			}
			for (By selector : locators) {
				for (WebElement e : dialog.findElements(selector)) {
					try {
						if (e.isDisplayed() && e.isEnabled()) return e
					} catch (StaleElementReferenceException ignored) { }
				}
			}
			return null
		}

		WebElement input = findInput(d)
		if (input == null && r == 'to') {
			// Nhan vao dong 'Nguoi nhan' de Gmail tao/hien o nhap.
			WebElement dialog = composeDialog(d)
			By placeholder = By.xpath(".//*[normalize-space(text())='Người nhận' or normalize-space(text())='Recipients']")
			List<WebElement> labels = dialog.findElements(placeholder).findAll { WebElement e ->
				try {
					e.isDisplayed()
				} catch (Exception ignored) {
					false
				}
			}
			if (!labels.isEmpty()) {
				// Bao quanh placeholder la vung co the click/focus.
				WebElement target = labels.last()
				try {
					target.findElement(By.xpath('..')).click()
				}
				catch (Exception ignored) {
					target.click()
				}
			} else {
				// Gmail co the an nhan nhung van giu vung kich hoat.
				List<WebElement> rows = dialog.findElements(By.cssSelector('div.aoD[tabindex]'))
				if (!rows.isEmpty()) rows.last().click()
			}
		}

		try {
			input = wait(d, 15).until({ WebDriver x -> findInput(x) })
		} catch (org.openqa.selenium.TimeoutException timeout) {
			// In metadata (KHONG in value/email) de inspect locator khi Gmail doi DOM.
			WebElement dialog = composeDialog(d)
			List<WebElement> fields = dialog.findElements(
					By.cssSelector('input, textarea, [role="combobox"], [contenteditable="true"]'))
			println('DEBUG: Khong tim thay o ' + r + '. Cac field trong compose:')
			fields.each { WebElement e ->
				try {
					println('DEBUG: tag=' + e.getTagName() +
							', name=' + e.getAttribute('name') +
							', aria-label=' + e.getAttribute('aria-label') +
							', role=' + e.getAttribute('role') +
							', visible=' + e.isDisplayed())
				} catch (Exception ignored) { }
			}
			throw timeout
		}
		input.click()
		input.sendKeys(addr)
		input.sendKeys(Keys.ENTER)
		println("INFO: Da nhap nguoi nhan ${r} bang ${input.getTagName()} (${input.getAttribute('name') ?: input.getAttribute('aria-label')})")
	}

	static boolean composeOpen(WebDriver d) {
		return d.findElements(SUBJECT).any {
			try {
				it.isDisplayed()
			} catch(Exception e) {
				false
			}
		}
	}

	static void send(WebDriver d) {
		requireSend()
		clickLast(d, SEND)
		// Dong khung soan sau khi Send; khong tu dong suy ra thu da den nguoi nhan.
		wait(d, 35).until({ WebDriver x ->
			!composeOpen(x) || x.getPageSource().contains('Message sent') || x.getPageSource().contains('Đã gửi thư')
		})
	}

	static void attemptSendAndAssertStillOpen(WebDriver d) {
		requireSend()
		clickLast(d, SEND)
		// Gmail co the hien popup canh bao, nhung thu khong duoc gui va khung soan con.
		wait(d, 12).until({ WebDriver x -> composeOpen(x) })
		check(composeOpen(d), 'Thu da dong khung soan khi du lieu bat hop le; can kiem tra Sent')
	}

	static void search(WebDriver d, String query) {
		d.navigate().to(GmailConfig.GMAIL_URL)
		WebElement q = visible(d, SEARCH)
		q.click()
		q.sendKeys(Keys.chord(Keys.CONTROL, 'a'))
		q.sendKeys(query)
		q.sendKeys(Keys.ENTER)
		// wait ket qua tim kiem/chuyen URL, khong su dung pause lanh lung.
		wait(d).until({ WebDriver x ->
			x.getCurrentUrl().contains('#search/') || x.getCurrentUrl().contains('#search?')
		})
	}

	static boolean hasSubjectResult(WebDriver d, String subject) {
		return d.findElements(By.xpath("//span[normalize-space(.)='${subject}']")).any {
			try {
				it.isDisplayed()
			} catch(Exception e) {
				false
			}
		}
	}

	static void openDraft(WebDriver d, String subject) {
		search(d, 'in:drafts subject:' + subject)
		wait(d).until({ WebDriver x -> hasSubjectResult(x, subject) })
		clickLast(d, By.xpath("//span[normalize-space(.)='${subject}']"))
		wait(d).until(ExpectedConditions.visibilityOfElementLocated(SUBJECT))
		check(lastVisible(d, SUBJECT).getAttribute('value') == subject, 'Mo sai thu nhap')
	}

	static void closeSave(WebDriver d) {
		// Nut X top-right LUu va DONG, khong phai icon thung rac.
		List<By> options = [
			By.cssSelector("img[alt='Close']"),
			By.xpath("//*[contains(@aria-label,'Save & close') or contains(@data-tooltip,'Save & close') or contains(@aria-label,'Lưu và đóng') or contains(@data-tooltip,'Đóng')]")
		]
		boolean done = false
		for (By b : options) {
			try {
				clickLast(d, b); done = true; break
			} catch(Exception ignored) { }
		}
		check(done, 'Khong tim duoc nut luu va dong nhap. Can inspect Gmail thuc te.')
		wait(d).until({ WebDriver x -> !composeOpen(x) })
	}

	static void discardOnlyOwnDraft(WebDriver d, String subjectPrefix) {
		requireDiscard()
		String current = lastVisible(d, SUBJECT).getAttribute('value')
		check(current.startsWith(subjectPrefix), 'TU CHOI XOA: khung soan khong thuoc test: ' + current)
		// Tim icon duoc Gmail su dung (anh DevTools: .og.T-I-J3; background delete_base).
		List<WebElement> icons = d.findElements(By.cssSelector('div.og.T-I-J3'))
		WebElement chosen = null
		JavascriptExecutor js = (JavascriptExecutor)d
		for (WebElement e : icons) {
			try {
				String bg = String.valueOf(js.executeScript('return getComputedStyle(arguments[0]).backgroundImage', e))
				if (e.isDisplayed() && bg.contains('delete')) {
					chosen = e; break
				}
			} catch(Exception ignored) {}
		}
		if (chosen == null) {
			// Fallback: locator co semantic label, neu Gmail cung cap
			By b = By.xpath("//*[contains(@aria-label,'Discard draft') or contains(@data-tooltip,'Discard draft') or contains(@aria-label,'Hủy thư nháp') or contains(@data-tooltip,'Hủy thư nháp')]")
			chosen = lastVisible(d, b)
		}
		// Click icon/cha bang Selenium Actions, khong thay doi DOM.
		new Actions(d).moveToElement(chosen).click().perform()
		wait(d).until({ WebDriver x -> !composeOpen(x) })
	}

	static void attach(WebDriver d, String name) {
		String filePath = dataFile(name)
		WebElement input = d.findElements(By.cssSelector("input[type='file']")).last()
		input.sendKeys(filePath)
		wait(d, 40).until({ WebDriver x -> x.getPageSource().contains(name) })
		check(d.getPageSource().contains(name), 'File khong hien trong compose: ' + name)
	}


	static void assertAttachmentVisible(WebDriver d, String name) {

		check(!name.contains("'"),
				'Ten file co dau nhay don, can escape XPath')

		By label = By.xpath(
				".//*[normalize-space(text())='${name}']"
		)

		boolean found = wait(d, 20).until({ WebDriver x ->
			try {
				WebElement dialog = composeDialog(x)

				return dialog.findElements(label).any { WebElement e ->
					e.isDisplayed()
				}
			} catch (StaleElementReferenceException ignored) {
				return false
			}
		})

		check(found,
				'Khong thay file dinh kem trong compose: ' + name)
	}


	/**
	 * Gmail thay DOM khi upload/xoa file. Luon tim lai WebElement sau moi lan poll
	 * thay vi giu reference cu (tranh StaleElementReferenceException).
	 * Chi click nut Go/Remove gan nhan TEN TEP, khong click nut xoa draft.
	 */
	static void removeAttachment(WebDriver d, String filename) {
		// Cac test data file dung ham nay khong co dau nhay don trong ten.
		check(!filename.contains("'"), 'Ten tep co dau nhay don: can escape XPath truoc khi dung')
		By fileLabel = By.xpath(".//*[normalize-space(text())='${filename}']")
		By removeButton = By.xpath(
				".//*[contains(@aria-label,'Remove') or contains(@aria-label,'remove')" +
				" or contains(@aria-label,'Xóa') or contains(@aria-label,'Gỡ')" +
				" or contains(@data-tooltip,'Remove') or contains(@data-tooltip,'remove')" +
				" or contains(@data-tooltip,'Xóa') or contains(@data-tooltip,'Gỡ')" +
				" or contains(@title,'Remove') or contains(@title,'Xóa') or contains(@title,'Gỡ')]"
		)

		boolean clicked = false
		WebDriverWait w = wait(d, 40)
		w.pollingEvery(Duration.ofMillis(500))
		w.ignoring(StaleElementReferenceException.class)
		w.ignoring(org.openqa.selenium.NoSuchElementException.class)

		boolean gone = w.until({ WebDriver x ->
			// Lay lai DOM MOI moi lan poll: KHONG su dung label/container cu.
			WebElement dialog = composeDialog(x)

			List<WebElement> names = dialog.findElements(fileLabel).findAll { WebElement e ->
				try {
					e.isDisplayed()
				} catch (StaleElementReferenceException ignored) {
					false
				}
			}

			if (clicked) return names.isEmpty()
			if (names.isEmpty()) return false // Chua thay file, khong coi la da xoa

			for (WebElement label : names) {
				WebElement parent = label
				// Di tu node gan ten tep len cac ancestor gan nhat; khong tim nut tren ca trang.
				for (int level = 0; level < 6; level++) {
					parent = parent.findElement(By.xpath('..'))
					List<WebElement> buttons = parent.findElements(removeButton)
					for (WebElement btn : buttons) {
						if (btn.isDisplayed() && btn.isEnabled()) {
							btn.click()
							clicked = true
							println('INFO: Da click nut go file ' + filename)
							return false // Cho ten tep BIEN MAT tren UI moi coi la hoan tat
						}
					}
				}
			}
			return false
		})

		check(gone, 'Khong xac nhan duoc tep da duoc go: ' + filename)
		println('INFO: Da go tep dinh kem ' + filename)
	}

	static void formatSelectedBody(WebDriver d, String chord) {
		WebElement body = lastVisible(d, BODY)
		body.click()
		body.sendKeys(Keys.chord(Keys.CONTROL, 'a'))
		body.sendKeys(Keys.chord(Keys.CONTROL, chord))
	}

	static void assertFormatting(WebDriver d, String kind) {
		String html = lastVisible(d, BODY).getAttribute('innerHTML').toLowerCase()
		boolean ok = kind == 'bold' ? (html.contains('<b') || html.contains('<strong') || html.contains('font-weight')) :
				kind == 'italic' ? (html.contains('<i') || html.contains('<em') || html.contains('font-style')) :
				kind == 'underline' ? (html.contains('<u') || html.contains('text-decoration')) : false
		check(ok, 'Khong thay markup dinh dang ' + kind + ' trong Body; can doi chieu style thuc te: '+html)
	}

	static void manual(String what) {
		String msg = 'CAN DOI CHIEU THU CONG: ' + what
		KeywordUtil.markWarning(msg)
		if (GmailConfig.REQUIRE_FULL_VERIFICATION) throw new UnsupportedOperationException(msg)
	}

	static void screenshot() {
		try {
			WebUI.takeScreenshot()
		} catch (Exception e) {
			println('Khong chup duoc anh: '+e.getMessage())
		}
	}
}
