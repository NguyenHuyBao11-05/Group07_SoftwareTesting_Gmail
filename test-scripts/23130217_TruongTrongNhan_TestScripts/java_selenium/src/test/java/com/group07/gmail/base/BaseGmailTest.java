package com.group07.gmail.base;

import com.group07.gmail.listeners.HtmlReportListener;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;

import java.io.File;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Lop co so cho toan bo test suite Gmail (CN7, CN8, CN9) cua Truong Trong Nhan (23130217).
 * Ho tro ket noi trinh duyet Chrome dang mo debug port 9222 hoac tu khoi chay profile rieng.
 */
@Listeners(HtmlReportListener.class)
public abstract class BaseGmailTest {

    protected static WebDriver driver;
    protected static WebDriverWait wait;
    protected static boolean attachedToDebugBrowser = false;

    protected static final String BASE_URL = "https://mail.google.com/mail/u/0/#inbox";
    protected static final String PRIMARY_EMAIL = prop("test.email.primary", "nahnnhan04@gmail.com");
    protected static final String SECONDARY_EMAIL = prop("test.email.secondary", "23130217@st.hcmuaf.edu.vn");
    protected static final int DEBUG_PORT = intProp("chrome.debug.port", 9222);

    private static String prop(String key, String def) {
        String v = System.getProperty(key);
        return (v == null || v.isBlank() || v.startsWith("${")) ? def : v.trim();
    }

    private static int intProp(String key, int def) {
        try {
            return Integer.parseInt(prop(key, String.valueOf(def)));
        } catch (NumberFormatException e) {
            return def;
        }
    }

    @BeforeClass(alwaysRun = true)
    public void setUpClass() {
        ensureDriverInitialized();
        ensureLoggedInGmail();
    }

    @AfterMethod(alwaysRun = true)
    public void afterEachTest(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE && driver != null) {
            captureScreenshot("FAIL_" + result.getMethod().getMethodName());
        }
        dismissAlertDialogIfPresent();
        discardDraftIfPresent();
    }

    @AfterClass(alwaysRun = true)
    public void tearDownClass() {
        if (driver != null && !attachedToDebugBrowser) {
            driver.quit();
            driver = null;
        }
    }

    private synchronized void ensureDriverInitialized() {
        if (driver != null) {
            return;
        }
        ChromeOptions options = new ChromeOptions();
        if (isPortOpen("127.0.0.1", DEBUG_PORT)) {
            options.setExperimentalOption("debuggerAddress", "127.0.0.1:" + DEBUG_PORT);
            attachedToDebugBrowser = true;
            driver = new ChromeDriver(options);
        } else {
            Path profileDir = Paths.get(System.getProperty("user.dir"), ".chrome_profile").toAbsolutePath();
            try {
                Files.createDirectories(profileDir);
            } catch (IOException ignored) {
            }
            options.addArguments("--user-data-dir=" + profileDir);
            options.addArguments("--start-maximized");
            options.addArguments("--disable-blink-features=AutomationControlled");
            options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
            attachedToDebugBrowser = false;
            driver = new ChromeDriver(options);
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(400));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private boolean isPortOpen(String host, int port) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, port), 500);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    protected void ensureLoggedInGmail() {
        driver.get(BASE_URL);
        pause(2000);
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl != null && (currentUrl.contains("accounts.google.com") || currentUrl.contains("workspace.google.com"))) {
            throw new IllegalStateException(
                    "Gmail chua dang nhap! Hay chay start-chrome-gmail.bat va dang nhap Gmail 1 lan trong cua so Chrome do truoc khi chay mvn test.");
        }
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[@name='q' or @aria-label='Tìm kiếm trong thư' or contains(@aria-label,'Search')]")));
        dismissDesktopNotificationBanner();
    }

    protected void dismissDesktopNotificationBanner() {
        By noThanks = By.xpath("//span[normalize-space(.)='Không, cảm ơn' or normalize-space(.)='No thanks']");
        if (isVisibleNow(noThanks)) {
            try {
                clickSafe(driver.findElement(noThanks));
                pause(300);
            } catch (Exception ignored) {
            }
        }
    }

    protected void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected boolean isPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    protected boolean isVisibleNow(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        for (WebElement el : elements) {
            try {
                if (el.isDisplayed()) {
                    return true;
                }
            } catch (StaleElementReferenceException ignored) {
            }
        }
        return false;
    }

    protected void clickSafe(WebElement element) {
        try {
            element.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    protected void hover(WebElement element) {
        new Actions(driver).moveToElement(element).perform();
        pause(350);
    }

    public static WebDriver getDriver() {
        return driver;
    }

    public static String captureScreenshot(String name) {
        if (driver == null) {
            return null;
        }
        try {
            Path folder = Paths.get("..", "..", "Envidence - Group 07", "TrongNhan", "Selenium_Screenshots")
                    .toAbsolutePath().normalize();
            Files.createDirectories(folder);
            String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String safeName = name.replaceAll("[^a-zA-Z0-9_-]", "_");
            Path dest = folder.resolve(safeName + "_" + stamp + ".png");
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
            return dest.toString();
        } catch (Exception e) {
            return null;
        }
    }

    // ==================== INBOX & COMPOSE HELPERS (CN7) ====================

    protected void openInbox() {
        dismissAlertDialogIfPresent();
        driver.get(BASE_URL);
        pause(1500);
        waitVisible(By.xpath("//div[@role='main']"));
    }

    protected void openFirstEmail() {
        openInbox();
        By threadHeader = By.xpath("//div[@role='main']//h2[@data-thread-perm-id or contains(@class,'hP')]");
        By subjectOrRow = By.xpath(
                "(//div[@role='main']//tr[contains(@class,'zA')]//td[contains(@class,'xY') and .//span[@data-thread-id]])[1]");
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                WebElement target = findLastVisible(
                        subjectOrRow,
                        By.xpath("(//div[@role='main']//tr[contains(@class,'zA')]//span[@data-thread-id])[1]"),
                        By.xpath("(//div[@role='main']//tr[contains(@class,'zA')])[1]"));
                try {
                    target.click();
                } catch (StaleElementReferenceException e) {
                    pause(500);
                } catch (Exception e) {
                    clickSafe(target);
                }
            } catch (StaleElementReferenceException ignored) {
            }
            pause(2000);
            if (isVisibleNow(threadHeader) || (driver.getCurrentUrl() != null && !driver.getCurrentUrl().endsWith("#inbox"))) {
                break;
            }
        }
        waitVisible(threadHeader);
        discardDraftIfPresent();
    }

    protected boolean openEmailMatchingQuery(String query) {
        searchQuery(query);
        pause(1500);
        List<WebElement> rows = driver.findElements(By.xpath("//div[@role='main']//tr[contains(@class,'zA')]"));
        if (rows.isEmpty()) {
            return false;
        }
        clickSafe(rows.get(0));
        pause(1500);
        return true;
    }

    private void clickComposeTrigger(By... locators) {
        By composeBox = By.xpath("(//div[@role='textbox' and @g_editable='true'] | //div[@role='textbox'])[last()]");
        for (By locator : locators) {
            List<WebElement> els = driver.findElements(locator);
            for (int i = els.size() - 1; i >= 0; i--) {
                WebElement btn = els.get(i);
                try {
                    if (!btn.isDisplayed()) {
                        continue;
                    }
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
                    pause(350);
                    try {
                        btn.click();
                    } catch (Exception e) {
                        new Actions(driver).moveToElement(btn).click().perform();
                    }
                    pause(1200);
                    if (isVisibleNow(composeBox)) {
                        return;
                    }
                    // Thu kich hoat mousedown/mouseup/click cho Gmail Closure link
                    ((JavascriptExecutor) driver).executeScript(
                            "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                            btn);
                    pause(1200);
                    if (isVisibleNow(composeBox)) {
                        return;
                    }
                } catch (Exception ignored) {
                }
            }
        }
        waitVisible(composeBox);
    }

    protected void clickReply() {
        clickComposeTrigger(
                By.xpath("//span[@role='link' and (normalize-space(.)='Trả lời' or normalize-space(.)='Reply')]"),
                By.xpath("//div[@role='button' and (@data-tooltip='Trả lời' or @aria-label='Trả lời' or @data-tooltip='Reply' or @aria-label='Reply')]"));
    }

    protected boolean clickReplyAllOrFallback() {
        By replyAllSpan = By.xpath("//span[@role='link' and (contains(normalize-space(.),'Trả lời tất cả') or contains(normalize-space(.),'Reply all'))]");
        By replyAllBtn = By.xpath("//div[@role='button' and (contains(@aria-label,'Trả lời tất cả') or contains(@data-tooltip,'Trả lời tất cả') or contains(@aria-label,'Reply all') or contains(@data-tooltip,'Reply all') or contains(@aria-label,'Reply to all') or contains(@data-tooltip,'Reply to all'))]");
        if (isVisibleNow(replyAllSpan) || isVisibleNow(replyAllBtn)) {
            clickComposeTrigger(replyAllSpan, replyAllBtn);
            return true;
        }
        clickReply();
        return false;
    }

    protected void clickForward() {
        clickComposeTrigger(
                By.xpath("//span[@role='link' and (normalize-space(.)='Chuyển tiếp' or normalize-space(.)='Forward')]"),
                By.xpath("//div[@role='button' and (@data-tooltip='Chuyển tiếp' or @aria-label='Chuyển tiếp' or @data-tooltip='Forward' or @aria-label='Forward')]"));
    }

    protected WebElement getComposeTextbox() {
        return waitVisible(By.xpath("(//div[@role='textbox' and @g_editable='true'] | //div[@role='textbox'])[last()]"));
    }

    protected void typeBody(String text) {
        WebElement box = getComposeTextbox();
        clickSafe(box);
        pause(300);
        int chunkSize = 500;
        for (int i = 0; i < text.length(); i += chunkSize) {
            box.sendKeys(text.substring(i, Math.min(text.length(), i + chunkSize)));
        }
        pause(400);
    }

    protected WebElement findLastVisible(By... locators) {
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(0));
        try {
            long deadline = System.currentTimeMillis() + 15000;
            while (System.currentTimeMillis() < deadline) {
                for (By loc : locators) {
                    List<WebElement> els = driver.findElements(loc);
                    for (int i = els.size() - 1; i >= 0; i--) {
                        try {
                            WebElement el = els.get(i);
                            if (el.isDisplayed()) {
                                return el;
                            }
                        } catch (StaleElementReferenceException ignored) {
                        }
                    }
                }
                pause(200);
            }
            throw new TimeoutException("Khong tim thay phan tu hien thi nao khop voi locator.");
        } finally {
            driver.manage().timeouts().implicitlyWait(Duration.ofMillis(400));
        }
    }

    protected void expandReplyRecipientsIfCollapsed() {
        By ccAlreadyOpen = By.xpath("//div[contains(@class,'M9')]//span[normalize-space(.)='Cc' or normalize-space(.)='Bcc']");
        if (isVisibleNow(ccAlreadyOpen)) {
            return;
        }
        By hlLoc = By.xpath("//div[contains(@class,'M9')]//div[contains(@class,'aoD') and contains(@class,'hl')]");
        List<WebElement> list = driver.findElements(hlLoc);
        for (int i = list.size() - 1; i >= 0; i--) {
            try {
                WebElement el = list.get(i);
                if (el.isDisplayed()) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].focus();", el);
                    pause(200);
                    int offset = Math.min(180, Math.max(40, el.getSize().getWidth() / 4));
                    new Actions(driver).moveToElement(el, offset, 0).click().perform();
                    pause(600);
                    if (isVisibleNow(ccAlreadyOpen) || isVisibleNow(By.xpath("//div[contains(@class,'M9')]//input[@peoplekit-id]"))) {
                        return;
                    }
                }
            } catch (Exception ignored) {
            }
        }
    }

    protected void addRecipient(String field, String email) {
        expandReplyRecipientsIfCollapsed();
        if ("Cc".equalsIgnoreCase(field) || "Bcc".equalsIgnoreCase(field)) {
            WebElement toggleLink = findLastVisible(
                    By.xpath("//span[normalize-space(.)='" + field + "' or normalize-space(.)='" + field.toUpperCase() + "']"),
                    By.xpath("//span[contains(@aria-label,'" + field + "') or contains(@data-tooltip,'" + field + "')]"));
            clickSafe(toggleLink);
            pause(500);
        }
        WebElement input = switch (field.toLowerCase()) {
            case "cc" -> findLastVisible(
                    By.xpath("//tr[.//*[normalize-space(.)='Cc']]//input"),
                    By.xpath("//div[contains(@aria-label,'Cc')]//input"),
                    By.xpath("//input[contains(@aria-label,'Cc')]"));
            case "bcc" -> findLastVisible(
                    By.xpath("//tr[.//*[normalize-space(.)='Bcc']]//input"),
                    By.xpath("//div[contains(@aria-label,'Bcc')]//input"),
                    By.xpath("//input[contains(@aria-label,'Bcc')]"));
            default -> findLastVisible(
                    By.xpath("//tr[.//*[normalize-space(.)='Đến' or normalize-space(.)='To']]//input"),
                    By.xpath("//input[@peoplekit-id='BbVjBd' or contains(@aria-label,'Tới') or contains(@aria-label,'Đến') or contains(@aria-label,'To') or contains(@aria-label,'Người nhận') or @peoplekit-id]"));
        };
        clickSafe(input);
        input.sendKeys(email);
        pause(300);
        input.sendKeys(Keys.ENTER);
        pause(400);
    }

    protected String resolveTestFilePath() {
        Path p1 = Paths.get("src", "test", "resources", "tailieu.pdf").toAbsolutePath().normalize();
        if (Files.exists(p1)) {
            return p1.toString();
        }
        Path p2 = Paths.get("..", "..", "tailieu.pdf").toAbsolutePath().normalize();
        if (Files.exists(p2)) {
            return p2.toString();
        }
        throw new IllegalStateException("Khong tim thay file tailieu.pdf de dinh kem.");
    }

    protected void attachTestPdf() {
        String path = resolveTestFilePath();
        // Khong click nut dinh kem de tranh bat hop thoai Windows Explorer; day thang vao <input type='file'>
        WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("(//input[@type='file' and @name='Filedata'] | //input[@type='file'])[last()]")));
        fileInput.sendKeys(path);
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(.,'tailieu.pdf')]")));
        pause(1200);
    }

    protected void clickSend() {
        WebElement sendBtn = waitClickable(By.xpath(
                "(//div[@role='button' and (normalize-space(.)='Gửi' or normalize-space(.)='Send' or starts-with(@data-tooltip,'Gửi') or starts-with(@data-tooltip,'Send'))])[last()]"));
        clickSafe(sendBtn);
        pause(1500);
    }

    protected void verifySentToast() {
        WebElement toast = waitVisible(By.xpath(
                "//*[contains(text(),'Đã gửi') or contains(text(),'Message sent') or contains(text(),'Đang gửi') or contains(text(),'Sending')]"));
        if (!toast.isDisplayed()) {
            throw new AssertionError("Khong thay thong bao da gui thu.");
        }
        pause(1200);
    }

    protected void dismissAlertDialogIfPresent() {
        By dialogLoc = By.xpath("//div[@role='dialog' or @role='alertdialog'] | //*[normalize-space(.)='Lỗi' or normalize-space(.)='Error' or contains(text(),'ít nhất một người nhận') or contains(text(),'nhận dạng')]");
        if (!isVisibleNow(dialogLoc)) {
            return;
        }
        By[] okLocators = new By[]{
                By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='cancel' or @name='cancel' or normalize-space(.)='Huỷ' or normalize-space(.)='Hủy' or normalize-space(.)='Cancel' or @data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='OK']"),
                By.xpath("//button[@name='ok' or normalize-space(.)='OK' or @name='cancel' or normalize-space(.)='Huỷ' or normalize-space(.)='Hủy' or normalize-space(.)='Cancel']"),
                By.xpath("//*[@role='button' and (normalize-space(.)='OK' or normalize-space(.)='Không, cảm ơn' or normalize-space(.)='Huỷ' or normalize-space(.)='Hủy' or normalize-space(.)='Cancel')]"),
                By.xpath("//span[normalize-space(.)='OK']/ancestor::button[1] | //span[normalize-space(.)='OK']/ancestor::*[@role='button'][1] | //span[normalize-space(.)='OK']")
        };
        for (int pass = 0; pass < 2; pass++) {
            for (By loc : okLocators) {
                List<WebElement> els = driver.findElements(loc);
                for (int i = els.size() - 1; i >= 0; i--) {
                    try {
                        WebElement el = els.get(i);
                        if (el.isDisplayed()) {
                            try {
                                new Actions(driver).moveToElement(el).click().perform();
                            } catch (Exception e) {
                                clickSafe(el);
                            }
                            pause(500);
                            if (!isVisibleNow(dialogLoc)) {
                                return;
                            }
                        }
                    } catch (Exception ignored) {
                    }
                }
            }
            if (isVisibleNow(dialogLoc)) {
                try {
                    new Actions(driver).sendKeys(Keys.ESCAPE).pause(Duration.ofMillis(300)).perform();
                    pause(500);
                } catch (Exception ignored) {
                }
            }
            if (!isVisibleNow(dialogLoc)) {
                return;
            }
        }
        if (isVisibleNow(dialogLoc)) {
            driver.navigate().refresh();
            pause(2500);
        }
    }

    protected void discardDraftIfPresent() {
        By explicitTrash = By.xpath(
                "(//div[@role='button' and (contains(@aria-label,'Xóa bản nháp') or contains(@data-tooltip,'Xóa bản nháp') or contains(@aria-label,'Hủy thư nháp') or contains(@data-tooltip,'Hủy thư nháp') or contains(@aria-label,'Discard draft') or contains(@data-tooltip,'Discard draft'))])[last()]");
        By toolbarTrash = By.xpath(
                "(//tr[.//div[@role='button' and (normalize-space(.)='Gửi' or normalize-space(.)='Send' or starts-with(@data-tooltip,'Gửi') or starts-with(@data-tooltip,'Send'))]]//div[@role='button'])[last()]");
        for (int attempt = 0; attempt < 2; attempt++) {
            By target = isVisibleNow(explicitTrash) ? explicitTrash : (isVisibleNow(toolbarTrash) ? toolbarTrash : null);
            if (target == null) {
                break;
            }
            try {
                clickSafe(driver.findElement(target));
                pause(800);
            } catch (Exception ignored) {
                break;
            }
        }
    }

    // ==================== SEARCH HELPERS (CN8) ====================

    protected WebElement getSearchInput() {
        return waitVisible(By.xpath(
                "//input[@name='q' or @aria-label='Tìm kiếm trong thư' or contains(@aria-label,'Search mail') or contains(@placeholder,'Tìm kiếm')]"));
    }

    protected void clearSearch() {
        By clearBtn = By.xpath("//button[@aria-label='Xóa nội dung tìm kiếm' or @aria-label='Xóa tìm kiếm' or @aria-label='Clear search' or contains(@data-tooltip,'Xóa nội dung') or contains(@data-tooltip,'Xóa tìm kiếm')]");
        if (isVisibleNow(clearBtn)) {
            WebElement btn = driver.findElement(clearBtn);
            try {
                btn.click();
            } catch (Exception e) {
                clickSafe(btn);
            }
            pause(300);
            WebElement input = getSearchInput();
            String val = input.getAttribute("value");
            if (val != null && !val.isEmpty()) {
                ((JavascriptExecutor) driver).executeScript(
                        "var b=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){b.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                        btn);
                pause(300);
            }
        } else {
            WebElement input = getSearchInput();
            clickSafe(input);
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].focus(); document.execCommand('selectAll', false, null); document.execCommand('delete', false, null); arguments[0].value=''; arguments[0].dispatchEvent(new Event('input',{bubbles:true}));",
                    input);
            pause(300);
        }
    }

    protected void typeInSearchInput(String query) {
        WebElement input = waitClickable(By.xpath("//input[@name='q']"));
        setInputTextReliable(input, query);
    }

    protected void setInputTextReliable(WebElement input, String value) {
        try {
            new Actions(driver).moveToElement(input).click()
                    .keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL)
                    .sendKeys(Keys.BACK_SPACE)
                    .pause(Duration.ofMillis(100))
                    .sendKeys(value).perform();
        } catch (Exception e) {
            clickSafe(input);
            try {
                input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE, value);
            } catch (Exception ignored) {
            }
        }
        pause(250);
        String val = input.getAttribute("value");
        if (val == null || !value.equals(val)) {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].focus(); document.execCommand('selectAll', false, null); document.execCommand('insertText', false, arguments[1]);"
                            + "if(arguments[0].value!==arguments[1]){arguments[0].value=arguments[1]; arguments[0].dispatchEvent(new Event('input',{bubbles:true})); arguments[0].dispatchEvent(new Event('change',{bubbles:true}));}",
                    input, value);
            pause(300);
        }
    }

    protected void searchQuery(String query) {
        openInbox();
        pause(600);
        clearSearch();
        typeInSearchInput(query);
        pause(300);
        WebElement input = getSearchInput();
        try {
            new Actions(driver).moveToElement(input).click().sendKeys(Keys.ENTER).perform();
        } catch (Exception e) {
            input.sendKeys(Keys.ENTER);
        }
        pause(1200);
        if (!driver.getCurrentUrl().contains("#search")) {
            By searchSubmit = By.xpath("//button[@aria-label='Tìm kiếm trong thư' or @aria-label='Search mail']");
            if (isVisibleNow(searchSubmit)) {
                try {
                    new Actions(driver).moveToElement(driver.findElement(searchSubmit)).click().perform();
                } catch (Exception e) {
                    clickSafe(driver.findElement(searchSubmit));
                }
                pause(1200);
            }
        }
        if (!driver.getCurrentUrl().contains("#search")) {
            ((JavascriptExecutor) driver).executeScript(
                    "var el=arguments[0]; el.dispatchEvent(new KeyboardEvent('keydown',{key:'Enter',code:'Enter',keyCode:13,which:13,bubbles:true}));"
                            + "el.dispatchEvent(new KeyboardEvent('keypress',{key:'Enter',code:'Enter',keyCode:13,which:13,bubbles:true}));"
                            + "el.dispatchEvent(new KeyboardEvent('keyup',{key:'Enter',code:'Enter',keyCode:13,which:13,bubbles:true}));",
                    input);
            pause(1200);
        }
    }

    protected WebElement getActiveAdvancedSearchDialog() {
        return findLastVisible(By.xpath("//div[contains(@class,'ZF-Av') and .//input]"));
    }

    protected void openAdvancedSearch() {
        openInbox();
        pause(900);
        By optionsBtn = By.xpath("//button[@gh='sda' or @aria-label='Tùy chọn tìm kiếm nâng cao' or @aria-label='Hiển thị tùy chọn tìm kiếm' or @aria-label='Show search options']");
        By advReady = By.xpath("//div[contains(@class,'ZF-Av') and .//input]");
        for (int attempt = 0; attempt < 3; attempt++) {
            WebElement btn = waitClickable(optionsBtn);
            try {
                if (attempt == 0) {
                    btn.click();
                } else if (attempt == 1) {
                    new Actions(driver).moveToElement(btn).click().perform();
                } else {
                    ((JavascriptExecutor) driver).executeScript(
                            "var r=arguments[0]; ['pointerdown','mousedown','pointerup','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                            btn);
                }
            } catch (Exception e) {
                clickSafe(btn);
            }
            pause(1000);
            if (isVisibleNow(advReady)) {
                return;
            }
        }
        findLastVisible(advReady);
    }

    protected void clickAdvancedSearchSubmit() {
        By advDialog = By.xpath("//div[contains(@class,'ZF-Av') and .//input]");
        By submitBtn = By.xpath(
                "//div[contains(@class,'ZF-Av')]//button[@aria-label='Tìm kiếm Thư' or @aria-label='Search Mail' or normalize-space(.)='Tìm kiếm' or normalize-space(.)='Search']");
        for (int attempt = 0; attempt < 3; attempt++) {
            if (!isVisibleNow(advDialog)) {
                break;
            }
            WebElement btn = findLastVisible(submitBtn,
                    By.xpath("(//div[@role='button' and (normalize-space(.)='Tìm kiếm' or normalize-space(.)='Search')])[last()]"));
            try {
                if (attempt == 0) {
                    btn.click();
                } else if (attempt == 1) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
                } else {
                    ((JavascriptExecutor) driver).executeScript(
                            "var r=arguments[0]; ['pointerdown','mousedown','pointerup','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                            btn);
                }
            } catch (Exception e) {
                clickSafe(btn);
            }
            pause(1200);
            if (!isVisibleNow(advDialog)) {
                break;
            }
        }
        pause(800);
    }

    // ==================== LABEL HELPERS (CN9) ====================

    protected WebElement findLabelRow(String labelName) {
        By expandCollapsed = By.xpath("//div[@role='navigation']//div[@role='link' and contains(@title,'Mở rộng nhãn')]");
        for (WebElement arrow : driver.findElements(expandCollapsed)) {
            try {
                if (arrow.isDisplayed()) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", arrow);
                    pause(200);
                }
            } catch (Exception ignored) {
            }
        }
        By loc = By.xpath(
                "//div[@role='navigation']//a[contains(@title,'" + labelName + "') or normalize-space(.)='" + labelName + "' or @aria-label='" + labelName + "' or starts-with(@aria-label,'" + labelName + " ')]/ancestor::div[contains(@class,'aim')][1]"
                        + " | //div[@role='navigation']//div[@data-label-name='" + labelName + "']/ancestor::div[contains(@class,'aim')][1]");
        List<WebElement> list = driver.findElements(loc);
        for (WebElement row : list) {
            try {
                if (row.isDisplayed()) {
                    return row;
                }
            } catch (Exception ignored) {
            }
        }
        return list.isEmpty() ? null : list.get(0);
    }

    protected boolean isRectDisplayed(WebElement el) {
        try {
            if (el.isDisplayed()) {
                return true;
            }
            Object res = ((JavascriptExecutor) driver).executeScript(
                    "var e=arguments[0], r=e.getBoundingClientRect(), es=getComputedStyle(e);"
                            + "if(r.width<=0 || r.height<=0 || es.display==='none') return false;"
                            + "while(e && e.nodeType===1){if(getComputedStyle(e).display==='none') return false; e=e.parentElement;} return true;",
                    el);
            return Boolean.TRUE.equals(res);
        } catch (Exception e) {
            return false;
        }
    }

    protected WebElement findLastDialogElement(By locator) {
        long deadline = System.currentTimeMillis() + 15000;
        while (System.currentTimeMillis() < deadline) {
            List<WebElement> els = driver.findElements(locator);
            for (int i = els.size() - 1; i >= 0; i--) {
                WebElement el = els.get(i);
                if (isRectDisplayed(el)) {
                    return el;
                }
            }
            pause(200);
        }
        throw new TimeoutException("Khong tim thay phan tu hop thoai hien thi: " + locator);
    }

    protected boolean isDialogElementVisibleNow(By locator) {
        for (WebElement el : driver.findElements(locator)) {
            if (isRectDisplayed(el)) {
                return true;
            }
        }
        return false;
    }

    protected void openCreateLabelDialog() {
        openInbox();
        pause(500);
        By plusBtn = By.xpath(
                "//div[@role='button' and (@aria-label='Tạo nhãn mới' or @data-tooltip='Tạo nhãn mới' or @aria-label='Create new label' or @data-tooltip='Create new label')]");
        By dlgInput = By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='text']");
        int beforeCount = driver.findElements(dlgInput).size();
        for (int attempt = 0; attempt < 3; attempt++) {
            WebElement btn = waitClickable(plusBtn);
            if (attempt == 0) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
            } else {
                clickSafe(btn);
            }
            long waitEnd = System.currentTimeMillis() + 3000;
            while (System.currentTimeMillis() < waitEnd) {
                List<WebElement> now = driver.findElements(dlgInput);
                if (now.size() > beforeCount && isRectDisplayed(now.get(now.size() - 1))) {
                    return;
                }
                pause(200);
            }
            if (driver.findElements(dlgInput).size() > beforeCount) {
                return;
            }
        }
        findLastDialogElement(dlgInput);
    }

    protected void createLabel(String name, String parentName) {
        openCreateLabelDialog();
        WebElement nameInput = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='text']"));
        setInputTextReliable(nameInput, name);
        if (parentName != null && !parentName.isEmpty()) {
            WebElement nestCb = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='checkbox']"));
            if (!nestCb.isSelected()) {
                List<WebElement> lbls = driver.findElements(By.xpath("//div[@role='dialog' or @role='alertdialog']//label[contains(.,'Nhãn xếp lồng') or contains(.,'Nest label')]"));
                if (!lbls.isEmpty()) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", lbls.get(lbls.size() - 1));
                } else {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", nestCb);
                }
                pause(450);
            }
            List<WebElement> combos = driver.findElements(By.xpath("//div[@role='dialog' or @role='alertdialog']//*[@role='combobox']"));
            if (!combos.isEmpty()) {
                WebElement combo = combos.get(combos.size() - 1);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", combo);
                pause(600);
                By optLoc = By.xpath("//div[@role='dialog' or @role='alertdialog']//li[@role='option' and (contains(normalize-space(.),'" + parentName + "') or @data-value='" + parentName + "' or contains(@data-value,'/" + parentName + "'))]");
                WebElement opt = findLastDialogElement(optLoc);
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'nearest'});", opt);
                pause(200);
                for (int oTry = 0; oTry < 3; oTry++) {
                    try {
                        if (oTry == 0) {
                            new Actions(driver).moveToElement(opt).click().perform();
                        } else if (oTry == 1) {
                            ((JavascriptExecutor) driver).executeScript(
                                    "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                                    opt);
                        } else {
                            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", opt);
                        }
                    } catch (Exception ignored) {
                    }
                    pause(350);
                    if (!"true".equals(combo.getAttribute("aria-expanded"))) {
                        break;
                    }
                }
                pause(350);
            } else {
                WebElement select = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//select"));
                clickSafe(select);
                for (WebElement opt : select.findElements(By.tagName("option"))) {
                    if (opt.getText().contains(parentName)) {
                        opt.click();
                        break;
                    }
                }
            }
        }
        WebElement createBtn = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='Tạo' or normalize-space(.)='Create']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", createBtn);
        long waitEnd = System.currentTimeMillis() + 5000;
        while (System.currentTimeMillis() < waitEnd) {
            if (findLabelRow(name) != null) {
                pause(400);
                return;
            }
            pause(250);
        }
        pause(600);
    }

    protected void openLabelOptionsMenu(String labelName) {
        By dotsLoc = By.xpath("//div[@role='navigation']//div[@data-label-name='" + labelName + "'] | //div[@role='navigation']//a[normalize-space(.)='" + labelName + "' or starts-with(@aria-label,'" + labelName + " ')]/ancestor::div[contains(@class,'aim')][1]//div[@role='button' or @aria-haspopup='menu']");
        By menuItemLoc = By.xpath("//div[@role='menuitem']");
        for (int attempt = 0; attempt < 3; attempt++) {
            WebElement row = findLabelRow(labelName);
            if (row == null) {
                throw new NoSuchElementException("Khong tim thay nhan: " + labelName);
            }
            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", row);
                hover(row);
            } catch (StaleElementReferenceException ignored) {
            }
            try {
                WebElement dotsBtn = findLastVisible(dotsLoc);
                if (attempt == 0) {
                    dotsBtn.click();
                } else if (attempt == 1) {
                    ((JavascriptExecutor) driver).executeScript(
                            "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                            dotsBtn);
                } else {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dotsBtn);
                }
            } catch (Exception e) {
                try {
                    clickSafe(findLastVisible(dotsLoc));
                } catch (Exception ignored) {
                }
            }
            pause(600);
            if (isVisibleNow(menuItemLoc)) {
                return;
            }
        }
        findLastVisible(menuItemLoc);
    }

    protected void deleteLabelIfExists(String labelName) {
        try {
            if (findLabelRow(labelName) == null) {
                return;
            }
            openLabelOptionsMenu(labelName);
            By removeItem = By.xpath("//div[@role='menuitem'][contains(normalize-space(.),'Xóa nhãn') or contains(normalize-space(.),'Remove label') or contains(normalize-space(.),'Delete label')]");
            WebElement rm = findLastVisible(removeItem);
            try {
                rm.click();
            } catch (Exception ignored) {
            }
            pause(400);
            By confirmDelete = By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='Xóa' or normalize-space(.)='Delete']");
            if (!isDialogElementVisibleNow(confirmDelete)) {
                ((JavascriptExecutor) driver).executeScript(
                        "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                        rm);
                pause(400);
            }
            WebElement btn = findLastDialogElement(confirmDelete);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
            pause(1000);
        } catch (Exception ignored) {
            dismissAlertDialogIfPresent();
        }
    }
}
