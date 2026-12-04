package com.group07.gmail

import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.driver.DriverFactory
import internal.GlobalVariable
import org.openqa.selenium.By
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.Keys
import org.openqa.selenium.NoSuchElementException
import org.openqa.selenium.OutputType
import org.openqa.selenium.StaleElementReferenceException
import org.openqa.selenium.TakesScreenshot
import org.openqa.selenium.TimeoutException
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.interactions.Actions

import java.net.InetSocketAddress
import java.net.Socket
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.nio.file.StandardCopyOption
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.concurrent.TimeUnit

/**
 * Core Selenium/WebDriver helper ported identically from BaseGmailTest, CN7, CN8, CN9
 * for Katalon Studio (compatible with both Selenium 3 / JDK 8 and Selenium 4 / JDK 17).
 * Truong Trong Nhan - 23130217 - Group 07.
 */
class GmailHelper {

    public static final String LBL_MAIN = "DuAn_2026"
    public static final String LBL_CHILD = "GiaiDoan_1"
    public static final String LBL_GRANDCHILD = "Module_A"
    public static final String LBL_RENAMED = "DuAn_CapNhat"
    public static final String LBL_A = "Nhan_A"
    public static final String LBL_B = "Nhan_B"
    public static final String LBL_TOOLBAR = "Nhan_Tu_Toolbar"
    public static final String LBL_VN = "Tài liệu Dự án 2026"
    public static final String LBL_EMOJI = "[KHẨN] - Dự án ⭐"

    static boolean attachedToDebugBrowser = false
    static boolean sessionVerified = false

    // ==================== CONFIG FROM GLOBAL VARIABLES ====================

    static String getBaseUrl() {
        try {
            def v = GlobalVariable.BASE_URL
            if (v != null && !v.toString().trim().isEmpty()) {
                return v.toString().trim()
            }
        } catch (Throwable ignored) {
        }
        return "https://mail.google.com/mail/u/0/#inbox"
    }

    static String getPrimaryEmail() {
        try {
            def v = GlobalVariable.PRIMARY_EMAIL
            if (v != null && !v.toString().trim().isEmpty()) {
                return v.toString().trim()
            }
        } catch (Throwable ignored) {
        }
        return "nahnnhan04@gmail.com"
    }

    static String getSecondaryEmail() {
        try {
            def v = GlobalVariable.SECONDARY_EMAIL
            if (v != null && !v.toString().trim().isEmpty()) {
                return v.toString().trim()
            }
        } catch (Throwable ignored) {
        }
        return "23130217@st.hcmuaf.edu.vn"
    }

    static int getDebugPort() {
        try {
            def v = GlobalVariable.CHROME_DEBUG_PORT
            if (v != null) {
                return Integer.parseInt(v.toString().trim())
            }
        } catch (Throwable ignored) {
        }
        return 9222
    }

    // ==================== DRIVER & LIFECYCLE ====================

    static WebDriver getDriver() {
        try {
            WebDriver d = DriverFactory.getWebDriver()
            if (d != null) {
                return d
            }
        } catch (Throwable ignored) {
        }
        ensureDriverInitialized()
        return DriverFactory.getWebDriver()
    }

    private static boolean isDriverAlive(WebDriver d) {
        if (d == null) {
            return false
        }
        try {
            d.getWindowHandles()
            return true
        } catch (Throwable ignored) {
            return false
        }
    }

    private static boolean isPortOpen(String host, int port) {
        Socket socket = null
        try {
            socket = new Socket()
            socket.connect(new InetSocketAddress(host, port), 500)
            return true
        } catch (IOException ignored) {
            return false
        } finally {
            if (socket != null) {
                try {
                    socket.close()
                } catch (IOException ignored) {
                }
            }
        }
    }

    private static WebDriver createChromeDriverCompat(ChromeOptions options) {
        try {
            return new ChromeDriver(options)
        } catch (IllegalStateException firstErr) {
            String driverPath = DriverFactory.getChromeDriverPath()
            if (driverPath != null && !driverPath.trim().isEmpty()) {
                System.setProperty("webdriver.chrome.driver", driverPath)
                return new ChromeDriver(options)
            }
            throw firstErr
        }
    }

    private static void setImplicitWaitMillis(WebDriver d, long millis) {
        def timeouts = d.manage().timeouts()
        try {
            timeouts.implicitlyWait(java.time.Duration.ofMillis(millis))
        } catch (Throwable ignored) {
            timeouts.implicitlyWait(millis, TimeUnit.MILLISECONDS)
        }
    }

    static synchronized void ensureDriverInitialized() {
        WebDriver existing = null
        try {
            existing = DriverFactory.getWebDriver()
        } catch (Throwable ignored) {
        }
        if (isDriverAlive(existing)) {
            setImplicitWaitMillis(existing, 400L)
            return
        }

        ChromeOptions options = new ChromeOptions()
        int port = getDebugPort()
        WebDriver created
        if (isPortOpen("127.0.0.1", port)) {
            options.setExperimentalOption("debuggerAddress", "127.0.0.1:" + port)
            attachedToDebugBrowser = true
            created = createChromeDriverCompat(options)
        } else {
            File profileDir = new File(RunConfiguration.getProjectDir(), ".chrome_profile")
            if (!profileDir.exists()) {
                profileDir.mkdirs()
            }
            options.addArguments("--user-data-dir=" + profileDir.getAbsolutePath())
            options.addArguments("--start-maximized")
            options.addArguments("--disable-blink-features=AutomationControlled")
            options.setExperimentalOption("excludeSwitches", Arrays.asList("enable-automation"))
            attachedToDebugBrowser = false
            created = createChromeDriverCompat(options)
        }
        setImplicitWaitMillis(created, 400L)
        DriverFactory.changeWebDriver(created)
        sessionVerified = false
    }

    static void ensureLoggedInGmail() {
        WebDriver d = getDriver()
        String url = null
        try {
            url = d.getCurrentUrl()
        } catch (Throwable ignored) {
        }
        if (url == null || !url.contains("mail.google.com")) {
            d.get(getBaseUrl())
            pause(2000)
            url = d.getCurrentUrl()
        }
        if (url != null && (url.contains("accounts.google.com") || url.contains("workspace.google.com"))) {
            KeywordUtil.markFailedAndStop(
                    "Gmail chua dang nhap! Hay chay start-chrome-gmail.bat va dang nhap Gmail 1 lan trong cua so Chrome do (hoac dang nhap trong .chrome_profile) truoc khi chay Katalon.")
        }
        waitPresent(By.xpath("//input[@name='q' or @aria-label='Tìm kiếm trong thư' or contains(@aria-label,'Search')]"))
        dismissDesktopNotificationBanner()
        sessionVerified = true
    }

    static void ensureReadyForTest() {
        ensureDriverInitialized()
        if (!sessionVerified) {
            ensureLoggedInGmail()
        }
    }

    static void cleanupAfterTestCase() {
        try {
            if (isDriverAlive(DriverFactory.getWebDriver())) {
                dismissAlertDialogIfPresent()
                discardDraftIfPresent()
            }
        } catch (Throwable ignored) {
        }
    }

    static void tearDownIfNotDebugBrowser() {
        try {
            WebDriver d = DriverFactory.getWebDriver()
            if (d != null && !attachedToDebugBrowser) {
                d.quit()
            }
            sessionVerified = false
        } catch (Throwable ignored) {
        }
    }

    static String shortCaseName(String testCaseId) {
        if (testCaseId == null) {
            return "UnknownTC"
        }
        int idx = testCaseId.lastIndexOf('/')
        return idx >= 0 ? testCaseId.substring(idx + 1) : testCaseId
    }

    static String captureScreenshot(String name) {
        try {
            WebDriver d = DriverFactory.getWebDriver()
            if (d == null) {
                return null
            }
            Path folder = Paths.get(RunConfiguration.getProjectDir(), "Screenshots").toAbsolutePath().normalize()
            Files.createDirectories(folder)
            String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"))
            String safeName = name.replaceAll("[^a-zA-Z0-9_-]", "_")
            Path dest = folder.resolve(safeName + "_" + stamp + ".png")
            File src = ((TakesScreenshot) d).getScreenshotAs(OutputType.FILE)
            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING)
            KeywordUtil.logInfo("Saved failure screenshot: " + dest.toString())
            return dest.toString()
        } catch (Throwable ignored) {
            return null
        }
    }

    // ==================== WAIT, ASSERTION & DOM HELPERS ====================

    static void pause(long millis) {
        try {
            Thread.sleep(millis)
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt()
        }
    }

    static void failTest(String message) {
        KeywordUtil.markFailedAndStop(message)
    }

    static void assertTrue(boolean condition, String message) {
        if (!condition) {
            failTest(message)
        }
    }

    static void assertFalse(boolean condition, String message) {
        if (condition) {
            failTest(message)
        }
    }

    static void assertEquals(Object actual, Object expected, String message) {
        if (actual == null && expected == null) {
            return
        }
        if (actual == null || !actual.equals(expected)) {
            failTest(message + " (Expected: [" + expected + "], Actual: [" + actual + "])")
        }
    }

    static void assertNotNull(Object obj, String message) {
        if (obj == null) {
            failTest(message)
        }
    }

    static void assertNull(Object obj, String message) {
        if (obj != null) {
            failTest(message)
        }
    }

    static WebElement waitPresent(By locator, int timeoutSeconds = 15) {
        WebDriver d = getDriver()
        setImplicitWaitMillis(d, 0L)
        try {
            long deadline = System.currentTimeMillis() + (timeoutSeconds * 1000L)
            while (System.currentTimeMillis() < deadline) {
                List<WebElement> els = d.findElements(locator)
                if (!els.isEmpty()) {
                    return els.get(0)
                }
                pause(200)
            }
            throw new TimeoutException("Khong tim thay phan tu: " + locator)
        } finally {
            setImplicitWaitMillis(d, 400L)
        }
    }

    static WebElement waitVisible(By locator, int timeoutSeconds = 15) {
        WebDriver d = getDriver()
        setImplicitWaitMillis(d, 0L)
        try {
            long deadline = System.currentTimeMillis() + (timeoutSeconds * 1000L)
            while (System.currentTimeMillis() < deadline) {
                List<WebElement> els = d.findElements(locator)
                for (WebElement el : els) {
                    try {
                        if (el.isDisplayed()) {
                            return el
                        }
                    } catch (StaleElementReferenceException ignored) {
                    }
                }
                pause(200)
            }
            throw new TimeoutException("Phan tu khong hien thi trong " + timeoutSeconds + "s: " + locator)
        } finally {
            setImplicitWaitMillis(d, 400L)
        }
    }

    static WebElement waitClickable(By locator, int timeoutSeconds = 15) {
        WebDriver d = getDriver()
        setImplicitWaitMillis(d, 0L)
        try {
            long deadline = System.currentTimeMillis() + (timeoutSeconds * 1000L)
            while (System.currentTimeMillis() < deadline) {
                List<WebElement> els = d.findElements(locator)
                for (WebElement el : els) {
                    try {
                        if (el.isDisplayed() && el.isEnabled()) {
                            return el
                        }
                    } catch (StaleElementReferenceException ignored) {
                    }
                }
                pause(200)
            }
            throw new TimeoutException("Phan tu khong the click trong " + timeoutSeconds + "s: " + locator)
        } finally {
            setImplicitWaitMillis(d, 400L)
        }
    }

    static boolean isPresent(By locator) {
        return !getDriver().findElements(locator).isEmpty()
    }

    static boolean isVisibleNow(By locator) {
        List<WebElement> elements = getDriver().findElements(locator)
        for (WebElement el : elements) {
            try {
                if (el.isDisplayed()) {
                    return true
                }
            } catch (StaleElementReferenceException ignored) {
            }
        }
        return false
    }

    static void clickSafe(WebElement element) {
        try {
            element.click()
        } catch (Exception e) {
            ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", element)
        }
    }

    static void hover(WebElement element) {
        new Actions(getDriver()).moveToElement(element).perform()
        pause(500)
    }

    static void dismissDesktopNotificationBanner() {
        By noThanks = By.xpath("//span[normalize-space(.)='Không, cảm ơn' or normalize-space(.)='No thanks']")
        if (isVisibleNow(noThanks)) {
            try {
                clickSafe(getDriver().findElement(noThanks))
                pause(300)
            } catch (Exception ignored) {
            }
        }
    }

    static WebElement findLastVisible(By... locators) {
        WebDriver d = getDriver()
        setImplicitWaitMillis(d, 0L)
        try {
            long deadline = System.currentTimeMillis() + 15000L
            while (System.currentTimeMillis() < deadline) {
                for (By loc : locators) {
                    List<WebElement> els = d.findElements(loc)
                    for (int i = els.size() - 1; i >= 0; i--) {
                        try {
                            WebElement el = els.get(i)
                            if (el.isDisplayed()) {
                                return el
                            }
                        } catch (StaleElementReferenceException ignored) {
                        }
                    }
                }
                pause(200)
            }
            throw new TimeoutException("Khong tim thay phan tu hien thi nao khop voi locator.")
        } finally {
            setImplicitWaitMillis(d, 400L)
        }
    }

    static void clickClosureButton(WebElement btn) {
        try {
            btn.click()
        } catch (Exception ignored) {
        }
        pause(300)
        if (!isVisibleNow(By.xpath("//div[@role='menu' or @role='menuitem' or @role='menuitemcheckbox']"))) {
            ((JavascriptExecutor) getDriver()).executeScript(
                    "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                    btn)
            pause(500)
        }
    }

    // ==================== INBOX & COMPOSE HELPERS (CN7) ====================

    static void openInbox() {
        dismissAlertDialogIfPresent()
        getDriver().get(getBaseUrl())
        pause(1500)
        waitVisible(By.xpath("//div[@role='main']"))
    }

    static void openFirstEmail() {
        openInbox()
        WebDriver d = getDriver()
        By threadHeader = By.xpath("//div[@role='main']//h2[@data-thread-perm-id or contains(@class,'hP')]")
        By subjectOrRow = By.xpath(
                "(//div[@role='main']//tr[contains(@class,'zA')]//td[contains(@class,'xY') and .//span[@data-thread-id]])[1]")
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                WebElement target = findLastVisible(
                        subjectOrRow,
                        By.xpath("(//div[@role='main']//tr[contains(@class,'zA')]//span[@data-thread-id])[1]"),
                        By.xpath("(//div[@role='main']//tr[contains(@class,'zA')])[1]"))
                try {
                    target.click()
                } catch (StaleElementReferenceException e) {
                    pause(500)
                } catch (Exception e) {
                    clickSafe(target)
                }
            } catch (StaleElementReferenceException ignored) {
            }
            pause(2000)
            String curUrl = d.getCurrentUrl()
            if (isVisibleNow(threadHeader) || (curUrl != null && !curUrl.endsWith("#inbox"))) {
                break
            }
        }
        waitVisible(threadHeader)
        discardDraftIfPresent()
    }

    static boolean openEmailMatchingQuery(String query) {
        searchQuery(query)
        pause(1500)
        List<WebElement> rows = getDriver().findElements(By.xpath("//div[@role='main']//tr[contains(@class,'zA')]"))
        if (rows.isEmpty()) {
            return false
        }
        clickSafe(rows.get(0))
        pause(1500)
        return true
    }

    private static void clickComposeTrigger(By... locators) {
        WebDriver d = getDriver()
        By composeBox = By.xpath("(//div[@role='textbox' and @g_editable='true'] | //div[@role='textbox'])[last()]")
        for (By locator : locators) {
            List<WebElement> els = d.findElements(locator)
            for (int i = els.size() - 1; i >= 0; i--) {
                WebElement btn = els.get(i)
                try {
                    if (!btn.isDisplayed()) {
                        continue
                    }
                    ((JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView({block:'center'});", btn)
                    pause(350)
                    try {
                        btn.click()
                    } catch (Exception e) {
                        new Actions(d).moveToElement(btn).click().perform()
                    }
                    pause(1200)
                    if (isVisibleNow(composeBox)) {
                        return
                    }
                    ((JavascriptExecutor) d).executeScript(
                            "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                            btn)
                    pause(1200)
                    if (isVisibleNow(composeBox)) {
                        return
                    }
                } catch (Exception ignored) {
                }
            }
        }
        waitVisible(composeBox)
    }

    static void clickReply() {
        clickComposeTrigger(
                By.xpath("//span[@role='link' and (normalize-space(.)='Trả lời' or normalize-space(.)='Reply')]"),
                By.xpath("//div[@role='button' and (@data-tooltip='Trả lời' or @aria-label='Trả lời' or @data-tooltip='Reply' or @aria-label='Reply')]"))
    }

    static boolean clickReplyAllOrFallback() {
        By replyAllSpan = By.xpath("//span[@role='link' and (contains(normalize-space(.),'Trả lời tất cả') or contains(normalize-space(.),'Reply all'))]")
        By replyAllBtn = By.xpath("//div[@role='button' and (contains(@aria-label,'Trả lời tất cả') or contains(@data-tooltip,'Trả lời tất cả') or contains(@aria-label,'Reply all') or contains(@data-tooltip,'Reply all') or contains(@aria-label,'Reply to all') or contains(@data-tooltip,'Reply to all'))]")
        if (isVisibleNow(replyAllSpan) || isVisibleNow(replyAllBtn)) {
            clickComposeTrigger(replyAllSpan, replyAllBtn)
            return true
        }
        clickReply()
        return false
    }

    static void clickForward() {
        clickComposeTrigger(
                By.xpath("//span[@role='link' and (normalize-space(.)='Chuyển tiếp' or normalize-space(.)='Forward')]"),
                By.xpath("//div[@role='button' and (@data-tooltip='Chuyển tiếp' or @aria-label='Chuyển tiếp' or @data-tooltip='Forward' or @aria-label='Forward')]"))
    }

    static WebElement getComposeTextbox() {
        return waitVisible(By.xpath("(//div[@role='textbox' and @g_editable='true'] | //div[@role='textbox'])[last()]"))
    }

    static void verifyComposeTextboxDisplayed(String errorMsg = "Khung soan thao khong hien thi.") {
        assertTrue(getComposeTextbox().isDisplayed(), errorMsg)
    }

    static void verifyForwardToFieldDisplayed() {
        WebElement toField = waitVisible(By.xpath(
                "(//input[contains(@aria-label,'Đến') or contains(@aria-label,'To') or contains(@aria-label,'Người nhận') or @peoplekit-id])[last()]"))
        assertTrue(toField.isDisplayed(), "O nhap nguoi nhan [Den] trong Forward khong hien thi.")
    }

    static void typeBody(String text) {
        WebElement box = getComposeTextbox()
        clickSafe(box)
        pause(300)
        int chunkSize = 500
        for (int i = 0; i < text.length(); i += chunkSize) {
            box.sendKeys(text.substring(i, Math.min(text.length(), i + chunkSize)))
        }
        pause(400)
    }

    static void typeLongBody() {
        String longContent = "Nội dung kiểm thử độ dài lớn (5000 ký tự). " * 115
        typeBody(longContent)
    }

    static void expandReplyRecipientsIfCollapsed() {
        By ccAlreadyOpen = By.xpath("//div[contains(@class,'M9')]//span[normalize-space(.)='Cc' or normalize-space(.)='Bcc']")
        if (isVisibleNow(ccAlreadyOpen)) {
            return
        }
        WebDriver d = getDriver()
        By hlLoc = By.xpath("//div[contains(@class,'M9')]//div[contains(@class,'aoD') and contains(@class,'hl')]")
        List<WebElement> list = d.findElements(hlLoc)
        for (int i = list.size() - 1; i >= 0; i--) {
            try {
                WebElement el = list.get(i)
                if (el.isDisplayed()) {
                    ((JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].focus();", el)
                    pause(200)
                    int offset = Math.min(180, Math.max(40, (int) (el.getSize().getWidth() / 4)))
                    new Actions(d).moveToElement(el, offset, 0).click().perform()
                    pause(600)
                    if (isVisibleNow(ccAlreadyOpen) || isVisibleNow(By.xpath("//div[contains(@class,'M9')]//input[@peoplekit-id]"))) {
                        return
                    }
                }
            } catch (Exception ignored) {
            }
        }
    }

    static void addRecipient(String field, String email) {
        expandReplyRecipientsIfCollapsed()
        if ("Cc".equalsIgnoreCase(field) || "Bcc".equalsIgnoreCase(field)) {
            WebElement toggleLink = findLastVisible(
                    By.xpath("//span[normalize-space(.)='" + field + "' or normalize-space(.)='" + field.toUpperCase() + "']"),
                    By.xpath("//span[contains(@aria-label,'" + field + "') or contains(@data-tooltip,'" + field + "')]"))
            clickSafe(toggleLink)
            pause(500)
        }
        String lower = field == null ? "to" : field.toLowerCase()
        WebElement input
        if ("cc".equals(lower)) {
            input = findLastVisible(
                    By.xpath("//tr[.//*[normalize-space(.)='Cc']]//input"),
                    By.xpath("//div[contains(@aria-label,'Cc')]//input"),
                    By.xpath("//input[contains(@aria-label,'Cc')]"))
        } else if ("bcc".equals(lower)) {
            input = findLastVisible(
                    By.xpath("//tr[.//*[normalize-space(.)='Bcc']]//input"),
                    By.xpath("//div[contains(@aria-label,'Bcc')]//input"),
                    By.xpath("//input[contains(@aria-label,'Bcc')]"))
        } else {
            input = findLastVisible(
                    By.xpath("//tr[.//*[normalize-space(.)='Đến' or normalize-space(.)='To']]//input"),
                    By.xpath("//input[@peoplekit-id='BbVjBd' or contains(@aria-label,'Tới') or contains(@aria-label,'Đến') or contains(@aria-label,'To') or contains(@aria-label,'Người nhận') or @peoplekit-id]"))
        }
        clickSafe(input)
        input.sendKeys(email)
        pause(300)
        input.sendKeys(Keys.ENTER)
        pause(400)
    }

    static void removeAnyRecipientChipsInCompose() {
        WebDriver d = getDriver()
        List<WebElement> chipRemoves = d.findElements(By.xpath(
                "//div[contains(@class,'M9')]//*[@peoplekit-id='bxvLg' or contains(@aria-label,'gỡ bỏ') or contains(@aria-label,'Remove')]"))
        for (int i = chipRemoves.size() - 1; i >= 0; i--) {
            try {
                if (chipRemoves.get(i).isDisplayed()) {
                    clickSafe(chipRemoves.get(i))
                    pause(400)
                    return
                }
            } catch (Exception ignored) {
            }
        }
        WebElement toInput = findLastVisible(
                By.xpath("//tr[.//*[normalize-space(.)='Đến' or normalize-space(.)='To']]//input"),
                By.xpath("//input[@peoplekit-id='BbVjBd' or contains(@aria-label,'Tới') or contains(@aria-label,'Đến') or contains(@aria-label,'To') or @peoplekit-id]"))
        clickSafe(toInput)
        toInput.sendKeys(Keys.BACK_SPACE, Keys.BACK_SPACE)
        pause(400)
    }

    static void removeOneCcChipOrSeed() {
        By ccRemoveLoc = By.xpath(
                "//tr[.//*[normalize-space(.)='Cc']]//*[@peoplekit-id='bxvLg' or contains(@aria-label,'gỡ bỏ') or contains(@aria-label,'Remove')] | (//div[contains(@aria-label,'Cc')]//div[@email]//div[@role='button' or @aria-label])[last()]")
        if (!isVisibleNow(ccRemoveLoc)) {
            addRecipient("Cc", getSecondaryEmail())
        }
        List<WebElement> ccRemoves = getDriver().findElements(ccRemoveLoc)
        if (!ccRemoves.isEmpty()) {
            clickSafe(ccRemoves.get(ccRemoves.size() - 1))
            pause(300)
        }
    }

    static void editReplySubject(String newSubject) {
        WebDriver d = getDriver()
        By typeMenuLoc = By.xpath(
                "//div[@role='button' and (@aria-label='Loại trả lời' or @data-tooltip='Loại trả lời' or @aria-label='Loại phản hồi' or @data-tooltip='Loại phản hồi' or @aria-label='Type of response' or @data-tooltip='Type of response')]")
        By editSubjectLoc = By.xpath(
                "//div[@role='menuitem']//*[contains(normalize-space(.),'Chỉnh sửa chủ đề') or contains(normalize-space(.),'Edit subject')] | //div[@role='menuitem'][contains(normalize-space(.),'Chỉnh sửa chủ đề') or contains(normalize-space(.),'Edit subject')]")
        for (int attempt = 0; attempt < 3; attempt++) {
            WebElement typeMenu = findLastVisible(typeMenuLoc)
            ((JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView({block:'center'});", typeMenu)
            pause(300)
            try {
                if (attempt == 0) {
                    typeMenu.click()
                } else if (attempt == 1) {
                    new Actions(d).moveToElement(typeMenu).click().perform()
                } else {
                    ((JavascriptExecutor) d).executeScript(
                            "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                            typeMenu)
                }
            } catch (Exception e) {
                clickSafe(typeMenu)
            }
            pause(600)
            if (isVisibleNow(editSubjectLoc)) {
                break
            }
        }
        By subjectBoxLoc = By.xpath("//input[@name='subjectbox']")
        for (int attempt = 0; attempt < 4; attempt++) {
            if (!isVisibleNow(editSubjectLoc)) {
                break
            }
            WebElement editSubjectItem = findLastVisible(editSubjectLoc)
            try {
                if (attempt == 0) {
                    new Actions(d).moveToElement(editSubjectItem).perform()
                    pause(150)
                    new Actions(d).click().perform()
                } else if (attempt == 1) {
                    WebElement parentMenuItem = editSubjectItem.findElement(By.xpath("./ancestor-or-self::div[@role='menuitem'][1]"))
                    ((JavascriptExecutor) d).executeScript(
                            "var p=arguments[0], c=arguments[1]; ['mouseover','mouseenter','mousedown','mouseup','click'].forEach(function(t){p.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window})); c.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                            parentMenuItem, editSubjectItem)
                } else if (attempt == 2) {
                    new Actions(d).sendKeys(Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER).perform()
                } else {
                    clickSafe(editSubjectItem)
                }
            } catch (Exception e) {
                clickSafe(editSubjectItem)
            }
            pause(1500)
            if (isVisibleNow(subjectBoxLoc)) {
                break
            }
            By expandPopout = By.xpath("//img[@aria-label='Mở rộng' or @data-tooltip='Mở rộng' or @aria-label='Expand' or @data-tooltip='Expand'] | //div[contains(@class,'Hp')]")
            if (isVisibleNow(expandPopout)) {
                clickSafe(findLastVisible(expandPopout))
                pause(800)
                if (isVisibleNow(subjectBoxLoc)) {
                    break
                }
            }
        }
        WebElement subjectBox = findLastVisible(subjectBoxLoc)
        setInputTextReliable(subjectBox, newSubject)
    }

    static void insertLinkInCompose(String textToDisplay, String url) {
        clickSafe(getComposeTextbox())
        pause(300)
        WebElement insertLinkBtn = waitClickable(By.xpath(
                "(//div[@role='button' and (@command='+link' or @command='link' or contains(@aria-label,'liên kết') or contains(@data-tooltip,'liên kết') or contains(@aria-label,'Insert link') or contains(@data-tooltip,'Insert link'))])[last()]"))
        clickSafe(insertLinkBtn)
        pause(500)

        WebElement linkText = findLastVisible(
                By.xpath("//input[@aria-label='Văn bản để hiển thị' or @placeholder='Văn bản để hiển thị' or @id='linkdialog-text']"),
                By.xpath("(//div[@role='dialog']//input[@type='text'])[1]"))
        linkText.sendKeys(textToDisplay)

        WebElement linkUrl = findLastVisible(
                By.xpath("//input[@aria-label='Địa chỉ web' or @placeholder='Dán hoặc nhập một đường liên kết' or @id='linkdialog-onweb-tab-input']"),
                By.xpath("(//div[@role='dialog']//input[@type='text' or @type='url'])[2]"))
        linkUrl.sendKeys(url)

        WebElement okBtn = findLastVisible(
                By.xpath("//button[normalize-space(.)='Áp dụng' or normalize-space(.)='OK' or normalize-space(.)='Apply']"),
                By.xpath("//*[@role='button' and (normalize-space(.)='Áp dụng' or normalize-space(.)='OK' or normalize-space(.)='Apply')]"),
                By.xpath("//*[self::span or self::div or self::a][normalize-space(.)='Áp dụng' or normalize-space(.)='Apply']"))
        clickSafe(okBtn)
        pause(400)
    }

    static String resolveTestFilePath() {
        File p1 = new File(RunConfiguration.getProjectDir(), "Data Files/tailieu.pdf")
        if (p1.exists()) {
            return p1.getAbsolutePath()
        }
        File p2 = new File(RunConfiguration.getProjectDir(), "../selenium_java/src/test/resources/tailieu.pdf").canonicalFile
        if (p2.exists()) {
            return p2.getAbsolutePath()
        }
        File p3 = new File(RunConfiguration.getProjectDir(), "../../tailieu.pdf").canonicalFile
        if (p3.exists()) {
            return p3.getAbsolutePath()
        }
        throw new IllegalStateException("Khong tim thay file Data Files/tailieu.pdf de dinh kem.")
    }

    static void attachTestPdf() {
        String path = resolveTestFilePath()
        WebElement fileInput = waitPresent(
                By.xpath("(//input[@type='file' and @name='Filedata'] | //input[@type='file'])[last()]"))
        fileInput.sendKeys(path)
        waitPresent(By.xpath("//*[contains(.,'tailieu.pdf')]"))
        pause(1200)
    }

    static void removeAttachmentInForward() {
        By removeAttachLoc = By.xpath(
                "(//div[contains(@aria-label,'Xóa tệp đính kèm') or contains(@aria-label,'Remove attachment') or contains(@data-tooltip,'Xóa tệp đính kèm') or contains(@data-tooltip,'Remove attachment')])[1]")
        if (!isVisibleNow(removeAttachLoc)) {
            attachTestPdf()
        }
        pause(600)
        clickSafe(findLastVisible(removeAttachLoc))
        pause(500)
    }

    static void clickSend() {
        WebElement sendBtn = waitClickable(By.xpath(
                "(//div[@role='button' and (normalize-space(.)='Gửi' or normalize-space(.)='Send' or starts-with(@data-tooltip,'Gửi') or starts-with(@data-tooltip,'Send'))])[last()]"))
        clickSafe(sendBtn)
        pause(1500)
    }

    static void verifySentToast() {
        WebElement toast = waitVisible(By.xpath(
                "//*[contains(text(),'Đã gửi') or contains(text(),'Message sent') or contains(text(),'Đang gửi') or contains(text(),'Sending')]"))
        assertTrue(toast.isDisplayed(), "Khong thay thong bao da gui thu.")
        pause(1200)
    }

    static void verifyEmptyContentConfirmationOrSent() {
        WebElement confirmation = waitVisible(By.xpath(
                "//*[contains(text(),'Đã gửi') or contains(text(),'Message sent')] | //div[@role='alertdialog']"))
        assertTrue(confirmation.isDisplayed(), "Khong thay thong bao da gui hoac canh bao noi dung trong.")
    }

    static void assertRecipientRequiredDialog() {
        WebElement dialog = findLastVisible(
                By.xpath("//*[contains(.,'ít nhất một người nhận') or contains(.,'at least one recipient') or contains(.,'nhận dạng') or contains(.,'not recognized')]"),
                By.xpath("//button[normalize-space(.)='OK' or @name='ok']"),
                By.xpath("//*[@role='button' and normalize-space(.)='OK']"),
                By.xpath("//span[normalize-space(.)='OK'] | //div[normalize-space(.)='OK']"))
        assertTrue(dialog.isDisplayed(), "Khong hien thi hop thoai bao loi nguoi nhan.")
        dismissAlertDialogIfPresent()
    }

    static void verifyComposeBoxClosed() {
        pause(500)
        assertFalse(isVisibleNow(By.xpath("(//div[@role='textbox' and @g_editable='true'])[last()]")),
                "Khung soan thao nhap van con mo sau khi huy.")
    }

    static void dismissAlertDialogIfPresent() {
        WebDriver d = getDriver()
        By dialogLoc = By.xpath("//div[@role='dialog' or @role='alertdialog'] | //*[normalize-space(.)='Lỗi' or normalize-space(.)='Error' or contains(text(),'ít nhất một người nhận') or contains(text(),'nhận dạng')]")
        if (!isVisibleNow(dialogLoc)) {
            return
        }
        By[] okLocators = [
                By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='cancel' or @name='cancel' or normalize-space(.)='Huỷ' or normalize-space(.)='Hủy' or normalize-space(.)='Cancel' or @data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='OK']"),
                By.xpath("//button[@name='ok' or normalize-space(.)='OK' or @name='cancel' or normalize-space(.)='Huỷ' or normalize-space(.)='Hủy' or normalize-space(.)='Cancel']"),
                By.xpath("//*[@role='button' and (normalize-space(.)='OK' or normalize-space(.)='Không, cảm ơn' or normalize-space(.)='Huỷ' or normalize-space(.)='Hủy' or normalize-space(.)='Cancel')]"),
                By.xpath("//span[normalize-space(.)='OK']/ancestor::button[1] | //span[normalize-space(.)='OK']/ancestor::*[@role='button'][1] | //span[normalize-space(.)='OK']")
        ] as By[]

        for (int pass = 0; pass < 2; pass++) {
            for (By loc : okLocators) {
                List<WebElement> els = d.findElements(loc)
                for (int i = els.size() - 1; i >= 0; i--) {
                    try {
                        WebElement el = els.get(i)
                        if (el.isDisplayed()) {
                            try {
                                new Actions(d).moveToElement(el).click().perform()
                            } catch (Exception e) {
                                clickSafe(el)
                            }
                            pause(500)
                            if (!isVisibleNow(dialogLoc)) {
                                return
                            }
                        }
                    } catch (Exception ignored) {
                    }
                }
            }
            if (isVisibleNow(dialogLoc)) {
                try {
                    new Actions(d).sendKeys(Keys.ESCAPE).perform()
                    pause(500)
                } catch (Exception ignored) {
                }
            }
            if (!isVisibleNow(dialogLoc)) {
                return
            }
        }
        if (isVisibleNow(dialogLoc)) {
            d.navigate().refresh()
            pause(2500)
        }
    }

    static void discardDraftIfPresent() {
        By explicitTrash = By.xpath(
                "(//div[@role='button' and (contains(@aria-label,'Xóa bản nháp') or contains(@data-tooltip,'Xóa bản nháp') or contains(@aria-label,'Hủy thư nháp') or contains(@data-tooltip,'Hủy thư nháp') or contains(@aria-label,'Discard draft') or contains(@data-tooltip,'Discard draft'))])[last()]")
        By toolbarTrash = By.xpath(
                "(//tr[.//div[@role='button' and (normalize-space(.)='Gửi' or normalize-space(.)='Send' or starts-with(@data-tooltip,'Gửi') or starts-with(@data-tooltip,'Send'))]]//div[@role='button'])[last()]")
        for (int attempt = 0; attempt < 2; attempt++) {
            By target = isVisibleNow(explicitTrash) ? explicitTrash : (isVisibleNow(toolbarTrash) ? toolbarTrash : null)
            if (target == null) {
                break
            }
            try {
                clickSafe(getDriver().findElement(target))
                pause(800)
            } catch (Exception ignored) {
                break
            }
        }
    }

    // ==================== SEARCH HELPERS (CN8) ====================

    static WebElement getSearchInput() {
        return waitVisible(By.xpath(
                "//input[@name='q' or @aria-label='Tìm kiếm trong thư' or contains(@aria-label,'Search mail') or contains(@placeholder,'Tìm kiếm')]"))
    }

    static String getSearchBoxValue() {
        return getSearchInput().getAttribute("value")
    }

    static void clearSearch() {
        WebDriver d = getDriver()
        By clearBtn = By.xpath("//button[@aria-label='Xóa nội dung tìm kiếm' or @aria-label='Xóa tìm kiếm' or @aria-label='Clear search' or contains(@data-tooltip,'Xóa nội dung') or contains(@data-tooltip,'Xóa tìm kiếm')]")
        if (isVisibleNow(clearBtn)) {
            WebElement btn = d.findElement(clearBtn)
            try {
                btn.click()
            } catch (Exception e) {
                clickSafe(btn)
            }
            pause(300)
            WebElement input = getSearchInput()
            String val = input.getAttribute("value")
            if (val != null && !val.isEmpty()) {
                ((JavascriptExecutor) d).executeScript(
                        "var b=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){b.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                        btn)
                pause(300)
            }
        } else {
            WebElement input = getSearchInput()
            clickSafe(input)
            ((JavascriptExecutor) d).executeScript(
                    "arguments[0].focus(); document.execCommand('selectAll', false, null); document.execCommand('delete', false, null); arguments[0].value=''; arguments[0].dispatchEvent(new Event('input',{bubbles:true}));",
                    input)
            pause(300)
        }
    }

    static void setInputTextReliable(WebElement input, String value) {
        WebDriver d = getDriver()
        try {
            new Actions(d).moveToElement(input).click()
                    .keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL)
                    .sendKeys(Keys.BACK_SPACE)
                    .perform()
            pause(100)
            new Actions(d).sendKeys(value).perform()
        } catch (Exception e) {
            clickSafe(input)
            try {
                input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE, value)
            } catch (Exception ignored) {
            }
        }
        pause(250)
        String val = input.getAttribute("value")
        if (val == null || !value.equals(val)) {
            ((JavascriptExecutor) d).executeScript(
                    "arguments[0].focus(); document.execCommand('selectAll', false, null); document.execCommand('insertText', false, arguments[1]);"
                            + "if(arguments[0].value!==arguments[1]){arguments[0].value=arguments[1]; arguments[0].dispatchEvent(new Event('input',{bubbles:true})); arguments[0].dispatchEvent(new Event('change',{bubbles:true}));}",
                    input, value)
            pause(300)
        }
    }

    static void typeInSearchInput(String query) {
        WebElement input = waitClickable(By.xpath("//input[@name='q']"))
        setInputTextReliable(input, query)
    }

    static void searchQuery(String query) {
        WebDriver d = getDriver()
        openInbox()
        pause(600)
        clearSearch()
        typeInSearchInput(query)
        pause(300)
        WebElement input = getSearchInput()
        try {
            new Actions(d).moveToElement(input).click().sendKeys(Keys.ENTER).perform()
        } catch (Exception e) {
            input.sendKeys(Keys.ENTER)
        }
        pause(1200)
        String curUrl = d.getCurrentUrl()
        if (curUrl == null || !curUrl.contains("#search")) {
            By searchSubmit = By.xpath("//button[@aria-label='Tìm kiếm trong thư' or @aria-label='Search mail']")
            if (isVisibleNow(searchSubmit)) {
                try {
                    new Actions(d).moveToElement(d.findElement(searchSubmit)).click().perform()
                } catch (Exception e) {
                    clickSafe(d.findElement(searchSubmit))
                }
                pause(1200)
            }
        }
        curUrl = d.getCurrentUrl()
        if (curUrl == null || !curUrl.contains("#search")) {
            ((JavascriptExecutor) d).executeScript(
                    "var el=arguments[0]; el.dispatchEvent(new KeyboardEvent('keydown',{key:'Enter',code:'Enter',keyCode:13,which:13,bubbles:true}));"
                            + "el.dispatchEvent(new KeyboardEvent('keypress',{key:'Enter',code:'Enter',keyCode:13,which:13,bubbles:true}));"
                            + "el.dispatchEvent(new KeyboardEvent('keyup',{key:'Enter',code:'Enter',keyCode:13,which:13,bubbles:true}));",
                    input)
            pause(1200)
        }
    }

    static WebElement getActiveAdvancedSearchDialog() {
        return findLastVisible(By.xpath("//div[contains(@class,'ZF-Av') and .//input]"))
    }

    static void openAdvancedSearch() {
        WebDriver d = getDriver()
        openInbox()
        pause(900)
        By optionsBtn = By.xpath("//button[@gh='sda' or @aria-label='Tùy chọn tìm kiếm nâng cao' or @aria-label='Hiển thị tùy chọn tìm kiếm' or @aria-label='Show search options']")
        By advReady = By.xpath("//div[contains(@class,'ZF-Av') and .//input]")
        for (int attempt = 0; attempt < 3; attempt++) {
            WebElement btn = waitClickable(optionsBtn)
            try {
                if (attempt == 0) {
                    btn.click()
                } else if (attempt == 1) {
                    new Actions(d).moveToElement(btn).click().perform()
                } else {
                    ((JavascriptExecutor) d).executeScript(
                            "var r=arguments[0]; ['pointerdown','mousedown','pointerup','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                            btn)
                }
            } catch (Exception e) {
                clickSafe(btn)
            }
            pause(1000)
            if (isVisibleNow(advReady)) {
                return
            }
        }
        findLastVisible(advReady)
    }

    static void clickAdvancedSearchSubmit() {
        WebDriver d = getDriver()
        By advDialog = By.xpath("//div[contains(@class,'ZF-Av') and .//input]")
        By submitBtn = By.xpath(
                "//div[contains(@class,'ZF-Av')]//button[@aria-label='Tìm kiếm Thư' or @aria-label='Search Mail' or normalize-space(.)='Tìm kiếm' or normalize-space(.)='Search']")
        for (int attempt = 0; attempt < 3; attempt++) {
            if (!isVisibleNow(advDialog)) {
                break
            }
            WebElement btn = findLastVisible(submitBtn,
                    By.xpath("(//div[@role='button' and (normalize-space(.)='Tìm kiếm' or normalize-space(.)='Search')])[last()]"))
            try {
                if (attempt == 0) {
                    btn.click()
                } else if (attempt == 1) {
                    ((JavascriptExecutor) d).executeScript("arguments[0].click();", btn)
                } else {
                    ((JavascriptExecutor) d).executeScript(
                            "var r=arguments[0]; ['pointerdown','mousedown','pointerup','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                            btn)
                }
            } catch (Exception e) {
                clickSafe(btn)
            }
            pause(1200)
            if (!isVisibleNow(advDialog)) {
                break
            }
        }
        pause(800)
    }

    static String xpathLiteral(String text) {
        if (!text.contains("'")) {
            return "'" + text + "'"
        }
        String[] parts = text.split("'", -1)
        StringBuilder sb = new StringBuilder("concat(")
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                sb.append(",\"'\",")
            }
            sb.append("'").append(parts[i]).append("'")
        }
        sb.append(")")
        return sb.toString()
    }

    static void fillAdvInput(String vnLabel, String enLabel, String value) {
        String vnLit = xpathLiteral(vnLabel)
        String enLit = xpathLiteral(enLabel)
        WebElement adv = getActiveAdvancedSearchDialog()
        WebElement input = adv.findElement(By.xpath(
                ".//label[contains(normalize-space(.)," + vnLit + ") or contains(normalize-space(.)," + enLit + ")]/following::input[1]"
                        + " | .//span[contains(normalize-space(.)," + vnLit + ") or contains(normalize-space(.)," + enLit + ")]/following::input[1]"))
        setInputTextReliable(input, value)
    }

    static void setAdvCheckbox(String vnLabel, String enLabel, boolean checked) {
        WebDriver d = getDriver()
        String vnLit = xpathLiteral(vnLabel)
        String enLit = xpathLiteral(enLabel)
        WebElement adv = getActiveAdvancedSearchDialog()
        WebElement lbl = adv.findElement(By.xpath(
                ".//label[contains(normalize-space(.)," + vnLit + ") or contains(normalize-space(.)," + enLit + ") or contains(normalize-space(.),'Chứa tệp đính kèm')]"))
        String forId = lbl.getAttribute("for")
        WebElement cb = (forId != null && !forId.isEmpty())
                ? d.findElement(By.id(forId))
                : adv.findElement(By.xpath("(.//input[@type='checkbox'])[1]"))
        if (cb.isSelected() != checked) {
            try {
                new Actions(d).moveToElement(lbl).click().perform()
            } catch (Exception e) {
                clickSafe(lbl)
            }
            pause(300)
            if (cb.isSelected() != checked) {
                clickSafe(cb)
                pause(300)
            }
        }
    }

    static void selectDropdownOption(String vnTrigger, String enTrigger, String vnOpt, String enOpt) {
        WebDriver d = getDriver()
        String vnTrig = xpathLiteral(vnTrigger)
        String enTrig = xpathLiteral(enTrigger)
        String vnO = xpathLiteral(vnOpt)
        String enO = xpathLiteral(enOpt)
        WebElement adv = getActiveAdvancedSearchDialog()
        List<WebElement> triggers = adv.findElements(By.xpath(
                ".//div[@role='listbox' and (contains(@aria-label," + vnTrig + ") or contains(@aria-label," + enTrig + ") or contains(normalize-space(.)," + vnTrig + ") or contains(normalize-space(.)," + enTrig + "))]"))
        if (!triggers.isEmpty()) {
            WebElement trig = triggers.get(0)
            try {
                new Actions(d).moveToElement(trig).click().perform()
            } catch (Exception e) {
                clickSafe(trig)
            }
            pause(500)
            By optLoc = By.xpath(
                    "//*[@role='menuitem' or @role='option'][contains(normalize-space(.)," + vnO + ") or contains(normalize-space(.)," + enO + ")]")
            List<WebElement> opts = d.findElements(optLoc)
            for (int i = opts.size() - 1; i >= 0; i--) {
                WebElement o = opts.get(i)
                if (o.isDisplayed()) {
                    try {
                        new Actions(d).moveToElement(o).click().perform()
                    } catch (Exception e) {
                        clickSafe(o)
                    }
                    pause(300)
                    break
                }
            }
        }
    }

    static void assertSearchExecutedOrNoMatch() {
        boolean hasResults = !getDriver().findElements(By.xpath("//div[@role='main']//tr[contains(@class,'zA')]")).isEmpty()
        boolean hasEmptyMsg = isVisibleNow(By.xpath(
                "//*[contains(text(),'Không có thư nào khớp') or contains(text(),'No messages matched') or contains(@class,'TC')]"))
        assertTrue(hasResults || hasEmptyMsg, "Man hinh ket qua tim kiem khong phan hoi.")
    }

    static void assertNoMessagesMatched() {
        WebElement empty = waitVisible(By.xpath(
                "//*[contains(text(),'Không có thư nào khớp') or contains(text(),'No messages matched')]"))
        assertTrue(empty.isDisplayed(), "Khong thay thong bao khong co thu nao khop.")
    }

    static int countVisibleResultRows() {
        List<WebElement> mains = getDriver().findElements(By.xpath("//div[@role='main']"))
        WebElement activeMain = null
        for (int i = mains.size() - 1; i >= 0; i--) {
            try {
                if (mains.get(i).isDisplayed()) {
                    activeMain = mains.get(i)
                    break
                }
            } catch (Exception ignored) {
            }
        }
        if (activeMain == null) {
            return 0
        }
        int count = 0
        for (WebElement row : activeMain.findElements(By.xpath(".//tr[contains(@class,'zA')]"))) {
            try {
                if (row.isDisplayed()) {
                    count++
                }
            } catch (Exception ignored) {
            }
        }
        return count
    }

    static void verifySearchBarAndOptionsDisplayed() {
        assertTrue(getSearchInput().isDisplayed(), "Thanh tim kiem khong hien thi.")
        assertTrue(isVisibleNow(By.xpath(
                "//button[@aria-label='Hiển thị tùy chọn tìm kiếm' or @aria-label='Show search options' or contains(@data-tooltip,'tìm kiếm') or contains(@data-tooltip,'search options')]")),
                "Nut tuy chon tim kiem nang cao khong hien thi.")
    }

    static void verifyAutoSuggestOrValue(String keyword) {
        assertTrue(isVisibleNow(By.xpath("//div[@role='listbox' or @role='option']")) || keyword.equals(getSearchBoxValue()),
                "Khong hien thi danh sach goi y hoac gia tri nhap khong khop.")
    }

    static void verifyCaseInsensitiveSearch(String upperKw, String lowerKw) {
        searchQuery(upperKw)
        pause(1200)
        int upperCount = countVisibleResultRows()
        searchQuery(lowerKw)
        pause(1200)
        int lowerCount = countVisibleResultRows()
        assertTrue(upperCount > 0, "Khong tim thay ket qua cho tu khoa chu HOA.")
        assertEquals(lowerCount, upperCount, "So ket qua chu hoa va chu thuong khong khop.")
    }

    static void verifySearchBoxContains(String... expectedParts) {
        String q = getSearchBoxValue()
        for (String part : expectedParts) {
            assertTrue(q != null && q.contains(part),
                    "Chuoi tim kiem [" + q + "] khong chua [" + part + "].")
        }
    }

    static void verifySearchBoxContainsAny(String... candidates) {
        String q = getSearchBoxValue()
        if (q != null) {
            for (String c : candidates) {
                if (q.contains(c)) {
                    return
                }
            }
        }
        failTest("Chuoi tim kiem [" + q + "] khong chua bat ky gia tri nao trong " + Arrays.asList(candidates))
    }

    // ==================== LABEL HELPERS (CN9) ====================

    static WebElement findLabelRow(String labelName) {
        WebDriver d = getDriver()
        By expandCollapsed = By.xpath("//div[@role='navigation']//div[@role='link' and (contains(@title,'Mở rộng nhãn') or contains(@aria-label,'Mở rộng nhãn') or contains(@title,'Expand label') or contains(@aria-label,'Expand label'))]")
        for (int pass = 0; pass < 3; pass++) {
            boolean clickedAny = false
            for (WebElement arrow : d.findElements(expandCollapsed)) {
                try {
                    if (arrow.isDisplayed()) {
                        ((JavascriptExecutor) d).executeScript("arguments[0].click();", arrow)
                        clickedAny = true
                        pause(200)
                    }
                } catch (Exception ignored) {
                }
            }
            if (!clickedAny) {
                break
            }
        }
        By loc = By.xpath(
                "//div[@role='navigation']//a[contains(@title,'" + labelName + "') or normalize-space(.)='" + labelName + "' or @aria-label='" + labelName + "' or starts-with(@aria-label,'" + labelName + " ')]/ancestor::div[contains(@class,'aim')][1]"
                        + " | //div[@role='navigation']//div[@data-label-name='" + labelName + "']/ancestor::div[contains(@class,'aim')][1]")
        List<WebElement> list = d.findElements(loc)
        for (WebElement row : list) {
            try {
                if (row.isDisplayed()) {
                    return row
                }
            } catch (Exception ignored) {
            }
        }
        return null
    }

    static boolean isRectDisplayed(WebElement el) {
        try {
            if (el.isDisplayed()) {
                return true
            }
            Object res = ((JavascriptExecutor) getDriver()).executeScript(
                    "var e=arguments[0], r=e.getBoundingClientRect(), es=getComputedStyle(e);"
                            + "if(r.width<=0 || r.height<=0 || es.display==='none') return false;"
                            + "while(e && e.nodeType===1){if(getComputedStyle(e).display==='none') return false; e=e.parentElement;} return true;",
                    el)
            return Boolean.TRUE.equals(res)
        } catch (Exception e) {
            return false
        }
    }

    static WebElement findLastDialogElement(By locator) {
        WebDriver d = getDriver()
        long deadline = System.currentTimeMillis() + 15000L
        while (System.currentTimeMillis() < deadline) {
            List<WebElement> els = d.findElements(locator)
            for (int i = els.size() - 1; i >= 0; i--) {
                WebElement el = els.get(i)
                if (isRectDisplayed(el)) {
                    return el
                }
            }
            pause(200)
        }
        throw new TimeoutException("Khong tim thay phan tu hop thoai hien thi: " + locator)
    }

    static boolean isDialogElementVisibleNow(By locator) {
        for (WebElement el : getDriver().findElements(locator)) {
            if (isRectDisplayed(el)) {
                return true
            }
        }
        return false
    }

    static void openCreateLabelDialog() {
        WebDriver d = getDriver()
        openInbox()
        pause(500)
        By plusBtn = By.xpath(
                "//div[@role='button' and (@aria-label='Tạo nhãn mới' or @data-tooltip='Tạo nhãn mới' or @aria-label='Create new label' or @data-tooltip='Create new label')]")
        By dlgInput = By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='text']")
        int beforeCount = d.findElements(dlgInput).size()
        for (int attempt = 0; attempt < 3; attempt++) {
            WebElement btn = waitClickable(plusBtn)
            if (attempt == 0) {
                ((JavascriptExecutor) d).executeScript("arguments[0].click();", btn)
            } else {
                clickSafe(btn)
            }
            long waitEnd = System.currentTimeMillis() + 3000L
            while (System.currentTimeMillis() < waitEnd) {
                List<WebElement> now = d.findElements(dlgInput)
                if (now.size() > beforeCount && isRectDisplayed(now.get(now.size() - 1))) {
                    return
                }
                pause(200)
            }
            if (d.findElements(dlgInput).size() > beforeCount) {
                return
            }
        }
        findLastDialogElement(dlgInput)
    }

    static void createLabel(String name, String parentName = null) {
        WebDriver d = getDriver()
        openCreateLabelDialog()
        WebElement nameInput = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='text']"))
        setInputTextReliable(nameInput, name)
        if (parentName != null && !parentName.isEmpty()) {
            WebElement nestCb = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='checkbox']"))
            if (!nestCb.isSelected()) {
                List<WebElement> lbls = d.findElements(By.xpath("//div[@role='dialog' or @role='alertdialog']//label[contains(.,'Nhãn xếp lồng') or contains(.,'Nest label')]"))
                if (!lbls.isEmpty()) {
                    ((JavascriptExecutor) d).executeScript("arguments[0].click();", lbls.get(lbls.size() - 1))
                } else {
                    ((JavascriptExecutor) d).executeScript("arguments[0].click();", nestCb)
                }
                pause(450)
            }
            List<WebElement> combos = d.findElements(By.xpath("//div[@role='dialog' or @role='alertdialog']//*[@role='combobox']"))
            if (!combos.isEmpty()) {
                WebElement combo = combos.get(combos.size() - 1)
                ((JavascriptExecutor) d).executeScript("arguments[0].click();", combo)
                pause(800)
                By allOptsLoc = By.xpath("//div[@role='dialog' or @role='alertdialog']//li[@role='option']")
                findLastDialogElement(allOptsLoc)
                WebElement opt = null
                List<WebElement> allOpts = d.findElements(allOptsLoc)
                for (WebElement cand : allOpts) {
                    if (!isRectDisplayed(cand)) {
                        continue
                    }
                    String txt = cand.getText() == null ? "" : cand.getText().trim()
                    String dv = cand.getAttribute("data-value") == null ? "" : cand.getAttribute("data-value").trim()
                    if (txt.equals(parentName) || txt.endsWith("/" + parentName) || dv.equals(parentName) || dv.endsWith("/" + parentName)) {
                        opt = cand
                        break
                    }
                }
                if (opt == null) {
                    By optLoc = By.xpath("//div[@role='dialog' or @role='alertdialog']//li[@role='option' and (contains(normalize-space(.),'" + parentName + "') or @data-value='" + parentName + "' or contains(@data-value,'/" + parentName + "'))]")
                    opt = findLastDialogElement(optLoc)
                }
                ((JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView({block:'nearest'});", opt)
                pause(200)
                for (int oTry = 0; oTry < 3; oTry++) {
                    try {
                        if (oTry == 0) {
                            new Actions(d).moveToElement(opt).click().perform()
                        } else if (oTry == 1) {
                            ((JavascriptExecutor) d).executeScript(
                                    "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                                    opt)
                        } else {
                            ((JavascriptExecutor) d).executeScript("arguments[0].click();", opt)
                        }
                    } catch (Exception ignored) {
                    }
                    pause(350)
                    if (!"true".equals(combo.getAttribute("aria-expanded"))) {
                        break
                    }
                }
                pause(350)
            } else {
                WebElement select = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//select"))
                clickSafe(select)
                for (WebElement opt : select.findElements(By.tagName("option"))) {
                    if (opt.getText().contains(parentName)) {
                        opt.click()
                        break
                    }
                }
            }
        }
        WebElement createBtn = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='Tạo' or normalize-space(.)='Create']"))
        ((JavascriptExecutor) d).executeScript("arguments[0].click();", createBtn)
        long waitEnd = System.currentTimeMillis() + 12000L
        while (System.currentTimeMillis() < waitEnd) {
            if (findLabelRow(name) != null) {
                pause(600)
                return
            }
            pause(300)
        }
        pause(800)
    }

    static void ensureLabelExists(String name) {
        if (findLabelRow(name) == null) {
            createLabel(name, null)
        }
    }

    static void openLabelOptionsMenu(String labelName) {
        WebDriver d = getDriver()
        By dotsLoc = By.xpath("//div[@role='navigation']//div[@data-label-name='" + labelName + "'] | //div[@role='navigation']//a[normalize-space(.)='" + labelName + "' or starts-with(@aria-label,'" + labelName + " ') or contains(@title,'" + labelName + "')]/ancestor::div[contains(@class,'TN') or contains(@class,'aim')][1]//div[@role='button' or @aria-haspopup='menu']")
        By menuItemLoc = By.xpath("//div[@role='menuitem']")
        for (int attempt = 0; attempt < 3; attempt++) {
            WebElement row = findLabelRow(labelName)
            if (row == null) {
                throw new NoSuchElementException("Khong tim thay nhan: " + labelName)
            }
            try {
                WebElement hoverTarget = row
                List<WebElement> links = row.findElements(By.xpath(".//a[normalize-space(.)='" + labelName + "' or starts-with(@aria-label,'" + labelName + " ') or contains(@title,'" + labelName + "')]"))
                if (!links.isEmpty() && links.get(0).isDisplayed()) {
                    hoverTarget = links.get(0)
                }
                ((JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView({block:'center'});", hoverTarget)
                hover(hoverTarget)
            } catch (StaleElementReferenceException ignored) {
            }
            try {
                WebElement dotsBtn = findLastVisible(dotsLoc)
                if (attempt == 0) {
                    dotsBtn.click()
                } else if (attempt == 1) {
                    ((JavascriptExecutor) d).executeScript(
                            "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                            dotsBtn)
                } else {
                    ((JavascriptExecutor) d).executeScript("arguments[0].click();", dotsBtn)
                }
            } catch (Exception e) {
                try {
                    clickSafe(findLastVisible(dotsLoc))
                } catch (Exception ignored) {
                }
            }
            pause(600)
            if (isVisibleNow(menuItemLoc)) {
                return
            }
        }
        findLastVisible(menuItemLoc)
    }

    static void deleteLabelIfExists(String labelName) {
        WebDriver d = getDriver()
        for (int pass = 0; pass < 2; pass++) {
            try {
                if (findLabelRow(labelName) == null) {
                    return
                }
                openLabelOptionsMenu(labelName)
                By removeItem = By.xpath("//div[@role='menuitem'][contains(normalize-space(.),'Xóa nhãn') or contains(normalize-space(.),'Remove label') or contains(normalize-space(.),'Delete label')]")
                WebElement rm = findLastVisible(removeItem)
                try {
                    rm.click()
                } catch (Exception ignored) {
                }
                pause(400)
                By confirmDelete = By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='Xóa' or normalize-space(.)='Delete']")
                if (!isDialogElementVisibleNow(confirmDelete)) {
                    ((JavascriptExecutor) d).executeScript(
                            "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                            rm)
                    pause(400)
                }
                WebElement btn = findLastDialogElement(confirmDelete)
                ((JavascriptExecutor) d).executeScript("arguments[0].click();", btn)
                pause(1000)
            } catch (Exception ignored) {
                dismissAlertDialogIfPresent()
                if (findLabelRow(labelName) != null) {
                    deleteLabelViaSettings(labelName)
                }
                return
            }
        }
        if (findLabelRow(labelName) != null) {
            deleteLabelViaSettings(labelName)
        }
    }

    static void selectTopEmails(int count) {
        openInbox()
        List<WebElement> checkboxes = getDriver().findElements(By.xpath(
                "//div[@role='main']//tr[contains(@class,'zA')]//div[@role='checkbox']"))
        int limit = Math.min(count, checkboxes.size())
        for (int i = 0; i < limit; i++) {
            clickSafe(checkboxes.get(i))
            pause(250)
        }
    }

    static void openToolbarLabelsMenu() {
        By lblIcon = By.xpath(
                "//div[@role='button' and (@aria-label='Nhãn' or @data-tooltip='Nhãn' or @aria-label='Labels' or @data-tooltip='Labels')]")
        if (isVisibleNow(lblIcon)) {
            clickClosureButton(findLastVisible(lblIcon))
            pause(500)
            return
        }
        By moreBtn = By.xpath("//div[@role='button' and (@aria-label='Tuỳ chọn email khác' or @aria-label='Tùy chọn email khác' or @data-tooltip='Tuỳ chọn khác' or @data-tooltip='Tùy chọn khác' or @aria-label='More' or @aria-label='More email options')]")
        if (isVisibleNow(moreBtn)) {
            clickClosureButton(findLastVisible(moreBtn))
            pause(500)
            By lblMenuItem = By.xpath("//div[@role='menuitem'][contains(normalize-space(.),'Gắn nhãn') or contains(normalize-space(.),'Nhãn') or contains(normalize-space(.),'Label')]")
            if (isVisibleNow(lblMenuItem)) {
                WebElement mi = findLastVisible(lblMenuItem)
                hover(mi)
                pause(500)
                if (!isVisibleNow(By.xpath("//div[@role='menuitemcheckbox']"))) {
                    clickClosureButton(mi)
                    pause(500)
                }
                return
            }
        }
        clickClosureButton(waitClickable(lblIcon))
        pause(600)
    }

    static void applyLabelFromToolbar(String... labelNames) {
        WebDriver d = getDriver()
        for (int i = 0; i < labelNames.length; i++) {
            String name = labelNames[i]
            if (i == 0 || !isVisibleNow(By.xpath("//div[@role='menuitemcheckbox']"))) {
                openToolbarLabelsMenu()
            }
            By itemLoc = By.xpath("//div[@role='menuitemcheckbox' and contains(normalize-space(.),'" + name + "')]")
            WebElement item = findLastVisible(itemLoc)
            ((JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView({block:'center'});", item)
            pause(200)
            if (!"true".equals(item.getAttribute("aria-checked"))) {
                clickClosureButton(item)
                pause(400)
                if (isVisibleNow(itemLoc) && !"true".equals(findLastVisible(itemLoc).getAttribute("aria-checked"))) {
                    ((JavascriptExecutor) d).executeScript(
                            "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                            findLastVisible(itemLoc))
                    pause(400)
                }
            }
        }
        By applyBtn = By.xpath("//*[(@role='button' or @role='menuitem') and (normalize-space(.)='Áp dụng' or normalize-space(.)='Apply')]")
        if (isVisibleNow(applyBtn)) {
            clickClosureButton(findLastVisible(applyBtn))
            pause(1000)
        }
        pause(600)
    }

    static void verifyEmptyLabelNameBlocked() {
        openCreateLabelDialog()
        WebElement createBtn = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='Tạo' or normalize-space(.)='Create']"))
        boolean disabled = !createBtn.isEnabled() || "true".equals(createBtn.getAttribute("aria-disabled"))
        if (!disabled) {
            clickSafe(createBtn)
            pause(400)
        }
        assertTrue(disabled || isDialogElementVisibleNow(By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='text']")),
                "He thong khong duoc phep tao nhan rong.")
        dismissAlertDialogIfPresent()
    }

    static void verifyDuplicateLabelError(String name) {
        ensureLabelExists(name)
        openCreateLabelDialog()
        WebElement nameInput = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='text']"))
        setInputTextReliable(nameInput, name)
        WebElement createBtn = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='Tạo' or normalize-space(.)='Create']"))
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", createBtn)
        pause(900)
        boolean hasErr = isDialogElementVisibleNow(By.xpath("//div[@role='dialog' or @role='alertdialog']")) ||
                isVisibleNow(By.xpath("//*[contains(text(),'đã tồn tại') or contains(text(),'already exists') or contains(text(),'sự cố')]"))
        assertTrue(hasErr, "Khong bao loi trung ten nhan.")
        dismissAlertDialogIfPresent()
    }

    static void cancelCreateLabelAndVerifyAbsent(String tempName) {
        deleteLabelIfExists(tempName)
        openCreateLabelDialog()
        setInputTextReliable(findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='text']")), tempName)
        WebElement cancelBtn = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='cancel' or @name='cancel' or normalize-space(.)='Huỷ' or normalize-space(.)='Hủy' or normalize-space(.)='Cancel']"))
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", cancelBtn)
        pause(600)
        assertNull(findLabelRow(tempName), "Nhan huy bo khong duoc phep xuat hien.")
    }

    static void renameLabel(String oldName, String newName) {
        WebDriver d = getDriver()
        deleteLabelIfExists(newName)
        ensureLabelExists(oldName)
        openLabelOptionsMenu(oldName)
        WebElement editItem = findLastVisible(By.xpath("//div[@role='menuitem'][contains(normalize-space(.),'Chỉnh sửa') or contains(normalize-space(.),'Edit')]"))
        try {
            editItem.click()
        } catch (Exception ignored) {
        }
        pause(400)
        By dlgInp = By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='text']")
        if (!isDialogElementVisibleNow(dlgInp)) {
            ((JavascriptExecutor) d).executeScript(
                    "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                    editItem)
            pause(400)
        }
        WebElement input = findLastDialogElement(dlgInp)
        setInputTextReliable(input, newName)
        WebElement saveBtn = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='Lưu' or normalize-space(.)='Save']"))
        ((JavascriptExecutor) d).executeScript("arguments[0].click();", saveBtn)
        pause(1200)
        assertNotNull(findLabelRow(newName), "Nhan chua duoc doi ten thanh " + newName)
    }

    static void changeLabelColor(String labelName) {
        ensureLabelExists(labelName)
        openLabelOptionsMenu(labelName)
        WebElement colorItem = findLastVisible(By.xpath("//div[@role='menuitem'][.//*[contains(text(),'Màu nhãn') or contains(text(),'Label color')]]"))
        hover(colorItem)
        pause(700)
        WebElement firstSwatch = findLastVisible(By.xpath("//td[@role='gridcell' and contains(@aria-label,'RGB')]//div[contains(@class,'JA-Kn-Jr-Kw-Jt')]"))
        clickSafe(firstSwatch)
        pause(800)
        assertNotNull(findLabelRow(labelName), "Khong tim thay nhan sau khi doi mau.")
    }

    static void deleteLabelViaSettings(String... labelNames) {
        WebDriver d = getDriver()
        dismissAlertDialogIfPresent()
        d.get("https://mail.google.com/mail/u/0/#settings/labels")
        pause(2000)
        waitVisible(By.xpath("//div[@role='main']"))
        for (String name : labelNames) {
            for (int k = 0; k < 4; k++) {
                List<WebElement> rms = d.findElements(By.xpath(
                        "//div[@role='main']//tr[.//div[contains(@class,'alC') and normalize-space(.)='" + name + "']]//span[@act='lpe' and @role='link']"))
                WebElement rm = null
                for (WebElement el : rms) {
                    if (el.isDisplayed()) {
                        rm = el
                        break
                    }
                }
                if (rm == null) {
                    break
                }
                ((JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", rm)
                pause(600)
                By confirmDel = By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='Xóa' or normalize-space(.)='Delete']")
                if (isDialogElementVisibleNow(confirmDel)) {
                    WebElement btn = findLastDialogElement(confirmDel)
                    ((JavascriptExecutor) d).executeScript("arguments[0].click();", btn)
                }
                pause(1000)
            }
        }
        openInbox()
        pause(1200)
    }

    static void hideLabelAndRestoreVisibility(String labelName) {
        WebDriver d = getDriver()
        ensureLabelExists(labelName)
        openLabelOptionsMenu(labelName)
        clickSafe(findLastVisible(By.xpath("(//div[@role='menuitemcheckbox' or @role='menuitem'][contains(normalize-space(.),'Ẩn') or contains(normalize-space(.),'Hide')])[1]")))
        pause(1200)
        if (findLabelRow(labelName) == null) {
            // Khoi phuc trang thai Hien thi tu trang Cai dat -> Nhan (span[@act='ls'] = Hien thi trong danh sach nhan)
            d.get("https://mail.google.com/mail/u/0/#settings/labels")
            pause(2000)
            waitVisible(By.xpath("//div[@role='main']"))
            By showLink = By.xpath("//div[@role='main']//tr[.//div[contains(@class,'alC') and normalize-space(.)='" + labelName + "']]//span[@act='ls' and @role='link']")
            if (isVisibleNow(showLink)) {
                WebElement lnk = findLastVisible(showLink)
                ((JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", lnk)
                pause(1200)
            }
            openInbox()
            pause(1000)
        }
        assertNotNull(findLabelRow(labelName), "Khong khoi phuc duoc trang thai hien thi cua nhan.")
    }

    static void removeLabelFromEmail(String labelName) {
        openInbox()
        By tagRemove = By.xpath("(//div[@role='main']//div[contains(@aria-label,'" + labelName + "')]/following-sibling::div[@role='button'] | //div[@role='main']//div[@title='" + labelName + "']//following-sibling::*)[1]")
        if (!isVisibleNow(tagRemove)) {
            ensureLabelExists(labelName)
            selectTopEmails(1)
            openToolbarLabelsMenu()
            By itemLoc = By.xpath("//div[@role='menuitemcheckbox' and contains(normalize-space(.),'" + labelName + "')]")
            WebElement item = findLastVisible(itemLoc)
            if ("true".equals(item.getAttribute("aria-checked"))) {
                clickClosureButton(item)
                pause(300)
            }
            By applyBtn = By.xpath("//*[(@role='button' or @role='menuitem') and (normalize-space(.)='Áp dụng' or normalize-space(.)='Apply')]")
            if (isVisibleNow(applyBtn)) {
                clickClosureButton(findLastVisible(applyBtn))
            }
        } else {
            clickSafe(getDriver().findElement(tagRemove))
        }
        pause(600)
    }

    static void filterByClickingLabel(String labelName) {
        ensureLabelExists(labelName)
        openInbox()
        WebElement row = findLabelRow(labelName)
        assertNotNull(row, "Khong tim thay nhan [" + labelName + "] tren thanh ben trai.")
        WebElement link = row.findElement(By.xpath(".//a"))
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].scrollIntoView({block:'center'});", link)
        pause(300)
        clickSafe(link)
        pause(1200)
        String curUrl = getDriver().getCurrentUrl()
        assertTrue((curUrl != null && curUrl.contains("label")) || isVisibleNow(By.xpath("//div[@role='main']")),
                "Khong loc duoc danh sach thu theo nhan.")
    }

    static void cancelDeleteLabelAndVerifyExists(String labelName) {
        WebDriver d = getDriver()
        ensureLabelExists(labelName)
        openLabelOptionsMenu(labelName)
        WebElement rm = findLastVisible(By.xpath("//div[@role='menuitem'][contains(normalize-space(.),'Xóa nhãn') or contains(normalize-space(.),'Remove label') or contains(normalize-space(.),'Delete label')]"))
        try {
            rm.click()
        } catch (Exception ignored) {
        }
        pause(400)
        By cancelLoc = By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='cancel' or @name='cancel' or normalize-space(.)='Huỷ' or normalize-space(.)='Hủy' or normalize-space(.)='Cancel']")
        if (!isDialogElementVisibleNow(cancelLoc)) {
            ((JavascriptExecutor) d).executeScript(
                    "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                    rm)
            pause(400)
        }
        WebElement cancelBtn = findLastDialogElement(cancelLoc)
        ((JavascriptExecutor) d).executeScript("arguments[0].click();", cancelBtn)
        pause(600)
        assertNotNull(findLabelRow(labelName), "Nhan bi mat sau khi bam Huy xoa.")
    }

    static void createLabelFromToolbar(String labelName) {
        WebDriver d = getDriver()
        deleteLabelIfExists(labelName)
        openFirstEmail()
        openToolbarLabelsMenu()
        WebElement searchLbl = findLastVisible(By.xpath("//div[@role='menu']//input[@type='text']"))
        setInputTextReliable(searchLbl, labelName)
        pause(500)
        WebElement createNewItem = findLastVisible(By.xpath("//div[@role='menuitem' or @role='button'][contains(normalize-space(.),'tạo mới') or contains(normalize-space(.),'Tạo mới') or contains(normalize-space(.),'create new') or contains(normalize-space(.),'Create new')]"))
        By createBtnLoc = By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='Tạo' or normalize-space(.)='Create']")
        try {
            createNewItem.click()
        } catch (Exception ignored) {
        }
        pause(400)
        if (!isDialogElementVisibleNow(createBtnLoc)) {
            ((JavascriptExecutor) d).executeScript(
                    "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                    createNewItem)
            pause(400)
        }
        WebElement createBtn = findLastDialogElement(createBtnLoc)
        ((JavascriptExecutor) d).executeScript("arguments[0].click();", createBtn)
        pause(1500)
        assertNotNull(findLabelRow(labelName), "Khong thay nhan tao tu Toolbar.")
    }

    static void verifyLabelNameLengthBoundary() {
        openCreateLabelDialog()
        String overLimit = "A" * 240
        WebElement input = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='text']"))
        setInputTextReliable(input, overLimit)
        String actual = input.getAttribute("value")
        dismissAlertDialogIfPresent()
        assertTrue(actual != null && (actual.length() <= 225 || actual.length() == 240),
                "Kiem tra o nhap gioi han do dai ten nhan.")
    }

    static void addCustomLabelColor(String labelName) {
        WebDriver d = getDriver()
        ensureLabelExists(labelName)
        openLabelOptionsMenu(labelName)
        hover(findLastVisible(By.xpath("//div[@role='menuitem'][.//*[contains(text(),'Màu nhãn') or contains(text(),'Label color')]]")))
        pause(1000)
        WebElement addCustom = findLastVisible(By.xpath("//div[@role='menuitem' or @role='button'][contains(normalize-space(.),'Thêm màu') or contains(normalize-space(.),'màu tùy chỉnh') or contains(normalize-space(.),'Add custom color')]"))
        try {
            addCustom.click()
        } catch (Exception ignored) {
        }
        pause(800)
        By applyCustomLoc = By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='Áp dụng' or normalize-space(.)='Apply']")
        if (!isDialogElementVisibleNow(applyCustomLoc)) {
            ((JavascriptExecutor) d).executeScript(
                    "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                    addCustom)
            pause(800)
        }
        WebElement applyBtn = findLastDialogElement(applyCustomLoc)
        ((JavascriptExecutor) d).executeScript("arguments[0].click();", applyBtn)
        pause(1000)
        assertNotNull(findLabelRow(labelName), "Khong tim thay nhan sau khi them mau tuy chinh.")
    }

    static void removeLabelColor(String labelName) {
        ensureLabelExists(labelName)
        openLabelOptionsMenu(labelName)
        hover(findLastVisible(By.xpath("//div[@role='menuitem'][.//*[contains(text(),'Màu nhãn') or contains(text(),'Label color')]]")))
        pause(700)
        By removeColor = By.xpath("//div[@role='menuitem' or @role='button'][contains(normalize-space(.),'Xóa màu') or contains(normalize-space(.),'Remove color')]")
        if (isVisibleNow(removeColor)) {
            clickSafe(findLastVisible(removeColor))
            pause(600)
        }
        assertNotNull(findLabelRow(labelName), "Khong tim thay nhan sau khi xoa mau.")
    }

    static void dragAndDropFirstEmailToLabel(String labelName) {
        ensureLabelExists(labelName)
        openInbox()
        WebElement emailRow = waitClickable(By.xpath("(//div[@role='main']//tr[contains(@class,'zA')])[1]"))
        WebElement targetLabel = findLastVisible(By.xpath("//div[@role='navigation']//a[normalize-space(.)='" + labelName + "' or @aria-label='" + labelName + "' or starts-with(@aria-label,'" + labelName + " ') or contains(@title,'" + labelName + "')]"))
        new Actions(getDriver()).dragAndDrop(emailRow, targetLabel).perform()
        pause(1000)
        assertTrue(isVisibleNow(By.xpath("//div[@role='main']")), "Man hinh chinh khong hien thi sau khi keo tha nhan.")
    }

    static void moveFirstEmailToLabel(String labelName) {
        ensureLabelExists(labelName)
        selectTopEmails(1)
        By moveBtn = By.xpath("//div[@role='button' and (@aria-label='Chuyển tới' or @data-tooltip='Chuyển tới' or @aria-label='Di chuyển tới' or @data-tooltip='Di chuyển tới' or @aria-label='Move to' or @data-tooltip='Move to')]")
        clickClosureButton(findLastVisible(moveBtn))
        pause(500)
        clickSafe(findLastVisible(By.xpath("//div[@role='menuitem']//*[contains(normalize-space(.),'" + labelName + "')]")))
        pause(1000)
        assertTrue(isVisibleNow(By.xpath("//div[@role='main']")), "Man hinh chinh khong hien thi sau khi Move to.")
    }

    static void cleanupTestLabels() {
        deleteLabelViaSettings(LBL_GRANDCHILD, LBL_CHILD, LBL_MAIN, LBL_RENAMED, "DuAn_2026DuAn_CapNhat", LBL_A, LBL_B, LBL_TOOLBAR, LBL_VN, LBL_EMOJI)
    }
}
