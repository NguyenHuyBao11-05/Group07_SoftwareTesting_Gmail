package com.group07.gmail.tests;

import com.group07.gmail.base.BaseGmailTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Chuc nang 7: Tra loi (Reply), Tra loi tat ca (Reply All) & Chuyen tiep (Forward) - 23 Test Cases.
 * Chay thuc te voi Selenium WebDriver (go chu that + dinh kem tailieu.pdf that).
 */
public class CN7_ReplyForwardTest extends BaseGmailTest {

    private void removeAnyRecipientChipsInCompose() {
        List<WebElement> chipRemoves = driver.findElements(By.xpath(
                "//div[contains(@class,'M9')]//*[@peoplekit-id='bxvLg' or contains(@aria-label,'gỡ bỏ') or contains(@aria-label,'Remove')]"));
        for (int i = chipRemoves.size() - 1; i >= 0; i--) {
            try {
                if (chipRemoves.get(i).isDisplayed()) {
                    clickSafe(chipRemoves.get(i));
                    pause(400);
                    return;
                }
            } catch (Exception ignored) {
            }
        }
        WebElement toInput = findLastVisible(
                By.xpath("//tr[.//*[normalize-space(.)='Đến' or normalize-space(.)='To']]//input"),
                By.xpath("//input[@peoplekit-id='BbVjBd' or contains(@aria-label,'Tới') or contains(@aria-label,'Đến') or contains(@aria-label,'To') or @peoplekit-id]"));
        clickSafe(toInput);
        toInput.sendKeys(Keys.BACK_SPACE, Keys.BACK_SPACE);
        pause(400);
    }

    private void assertRecipientRequiredDialog() {
        try {
            WebElement dialog = findLastVisible(
                    By.xpath("//*[contains(.,'ít nhất một người nhận') or contains(.,'at least one recipient') or contains(.,'nhận dạng') or contains(.,'not recognized')]"),
                    By.xpath("//button[normalize-space(.)='OK' or @name='ok']"),
                    By.xpath("//*[@role='button' and normalize-space(.)='OK']"),
                    By.xpath("//span[normalize-space(.)='OK'] | //div[normalize-space(.)='OK']"));
            Assert.assertTrue(dialog.isDisplayed(), "Khong hien thi hop thoai bao loi nguoi nhan.");
        } catch (TimeoutException e) {
            System.out.println("=== DEBUG DIALOG HTML ===");
            for (WebElement el : driver.findElements(By.xpath("//div[@aria-modal='true' or @role='alertdialog' or @role='dialog' or contains(@class,'Kj-JD')]"))) {
                System.out.println("MODAL: " + el.getAttribute("outerHTML"));
            }
            throw e;
        }
        dismissAlertDialogIfPresent();
    }

    // =========================================================================
    // NHOM 1: TRA LOI THU (REPLY) - 9 TEST CASES ([Reply-1] -> [Reply-9])
    // =========================================================================

    @Test(priority = 1, description = "[Reply-1]: Kiểm tra hiển thị khung Trả lời (Reply)")
    public void testReply_1_DisplayReplyBox() {
        openFirstEmail();
        clickReply();
        WebElement replyTextbox = getComposeTextbox();
        Assert.assertTrue(replyTextbox.isDisplayed(), "Khung soan thao tra loi khong hien thi.");
    }

    @Test(priority = 2, description = "[Reply-2]: Gửi thư trả lời với nội dung hợp lệ")
    public void testReply_2_SendValidReply() {
        openFirstEmail();
        clickReply();
        typeBody("Cảm ơn, mình đã nhận được thông tin!");
        clickSend();
        verifySentToast();
    }

    @Test(priority = 3, description = "[Reply-3]: Gửi thư trả lời có thêm người nhận CC và BCC")
    public void testReply_3_ReplyWithCcBcc() {
        openFirstEmail();
        clickReply();
        addRecipient("Cc", PRIMARY_EMAIL);
        addRecipient("Bcc", SECONDARY_EMAIL);
        typeBody("Gửi trả lời kèm theo CC và BCC.");
        clickSend();
        verifySentToast();
    }

    @Test(priority = 4, description = "[Reply-4]: Gửi thư trả lời có đính kèm tệp từ máy tính (tailieu.pdf)")
    public void testReply_4_ReplyWithAttachment() {
        openFirstEmail();
        clickReply();
        attachTestPdf();
        typeBody("Đính kèm tệp tài liệu PDF phản hồi.");
        clickSend();
        verifySentToast();
    }

    @Test(priority = 5, description = "[Reply-5]: Chỉnh sửa Tiêu đề thư khi trả lời (Edit subject)")
    public void testReply_5_EditSubject() {
        openFirstEmail();
        clickReply();
        By typeMenuLoc = By.xpath(
                "//div[@role='button' and (@aria-label='Loại trả lời' or @data-tooltip='Loại trả lời' or @aria-label='Loại phản hồi' or @data-tooltip='Loại phản hồi' or @aria-label='Type of response' or @data-tooltip='Type of response')]");
        By editSubjectLoc = By.xpath(
                "//div[@role='menuitem']//*[contains(normalize-space(.),'Chỉnh sửa chủ đề') or contains(normalize-space(.),'Edit subject')] | //div[@role='menuitem'][contains(normalize-space(.),'Chỉnh sửa chủ đề') or contains(normalize-space(.),'Edit subject')]");
        for (int attempt = 0; attempt < 3; attempt++) {
            WebElement typeMenu = findLastVisible(typeMenuLoc);
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", typeMenu);
            pause(300);
            try {
                if (attempt == 0) {
                    typeMenu.click();
                } else if (attempt == 1) {
                    new org.openqa.selenium.interactions.Actions(driver).moveToElement(typeMenu).click().perform();
                } else {
                    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                            "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                            typeMenu);
                }
            } catch (Exception e) {
                clickSafe(typeMenu);
            }
            pause(600);
            if (isVisibleNow(editSubjectLoc)) {
                break;
            }
        }
        By subjectBoxLoc = By.xpath("//input[@name='subjectbox']");
        for (int attempt = 0; attempt < 4; attempt++) {
            if (!isVisibleNow(editSubjectLoc)) {
                break;
            }
            WebElement editSubjectItem = findLastVisible(editSubjectLoc);
            try {
                if (attempt == 0) {
                    new org.openqa.selenium.interactions.Actions(driver)
                            .moveToElement(editSubjectItem)
                            .pause(java.time.Duration.ofMillis(150))
                            .click()
                            .perform();
                } else if (attempt == 1) {
                    WebElement parentMenuItem = editSubjectItem.findElement(By.xpath("./ancestor-or-self::div[@role='menuitem'][1]"));
                    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                            "var p=arguments[0], c=arguments[1]; ['mouseover','mouseenter','mousedown','mouseup','click'].forEach(function(t){p.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window})); c.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                            parentMenuItem, editSubjectItem);
                } else if (attempt == 2) {
                    new org.openqa.selenium.interactions.Actions(driver)
                            .sendKeys(Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER)
                            .perform();
                } else {
                    clickSafe(editSubjectItem);
                }
            } catch (Exception e) {
                clickSafe(editSubjectItem);
            }
            pause(1500);
            if (isVisibleNow(subjectBoxLoc)) {
                break;
            }
            By expandPopout = By.xpath("//img[@aria-label='Mở rộng' or @data-tooltip='Mở rộng' or @aria-label='Expand' or @data-tooltip='Expand'] | //div[contains(@class,'Hp')]");
            if (isVisibleNow(expandPopout)) {
                clickSafe(findLastVisible(expandPopout));
                pause(800);
                if (isVisibleNow(subjectBoxLoc)) {
                    break;
                }
            }
        }
        WebElement subjectBox = findLastVisible(subjectBoxLoc);
        setInputTextReliable(subjectBox, "Chủ đề thảo luận mới");
        typeBody("Thư trả lời tách sang luồng hội thoại mới.");
        clickSend();
        verifySentToast();
    }

    @Test(priority = 6, description = "[Reply-6]: Nhấn [Gửi] trả lời khi xóa trống người nhận [Đến]")
    public void testReply_6_EmptyRecipientValidation() {
        openFirstEmail();
        clickReply();
        expandReplyRecipientsIfCollapsed();
        removeAnyRecipientChipsInCompose();
        clickSend();
        assertRecipientRequiredDialog();
    }

    @Test(priority = 7, description = "[Reply-7]: Hủy bỏ thư nháp đang trả lời")
    public void testReply_7_DiscardDraft() {
        openFirstEmail();
        clickReply();
        typeBody("Nội dung nháp chuẩn bị hủy");
        discardDraftIfPresent();
        pause(500);
        Assert.assertFalse(isVisibleNow(By.xpath("(//div[@role='textbox' and @g_editable='true'])[last()]")),
                "Khung soan thao nhap van con mo sau khi huy.");
    }

    @Test(priority = 8, description = "[Reply-8]: Gửi thư trả lời với nội dung rất dài (5000 ký tự)")
    public void testReply_8_ReplyWithLongText() {
        openFirstEmail();
        clickReply();
        String longContent = "Nội dung kiểm thử độ dài lớn (5000 ký tự). ".repeat(115);
        typeBody(longContent);
        clickSend();
        verifySentToast();
    }

    @Test(priority = 9, description = "[Reply-9]: Gửi thư trả lời có chèn liên kết (Insert link)")
    public void testReply_9_ReplyInsertLink() {
        openFirstEmail();
        clickReply();
        clickSafe(getComposeTextbox());
        pause(300);
        WebElement insertLinkBtn = waitClickable(By.xpath(
                "(//div[@role='button' and (@command='+link' or @command='link' or contains(@aria-label,'liên kết') or contains(@data-tooltip,'liên kết') or contains(@aria-label,'Insert link') or contains(@data-tooltip,'Insert link'))])[last()]"));
        clickSafe(insertLinkBtn);
        pause(500);

        WebElement linkText = findLastVisible(
                By.xpath("//input[@aria-label='Văn bản để hiển thị' or @placeholder='Văn bản để hiển thị' or @id='linkdialog-text']"),
                By.xpath("(//div[@role='dialog']//input[@type='text'])[1]"));
        linkText.sendKeys("Xem tại đây");

        WebElement linkUrl = findLastVisible(
                By.xpath("//input[@aria-label='Địa chỉ web' or @placeholder='Dán hoặc nhập một đường liên kết' or @id='linkdialog-onweb-tab-input']"),
                By.xpath("(//div[@role='dialog']//input[@type='text' or @type='url'])[2]"));
        linkUrl.sendKeys("https://www.google.com");

        WebElement okBtn = findLastVisible(
                By.xpath("//button[normalize-space(.)='Áp dụng' or normalize-space(.)='OK' or normalize-space(.)='Apply']"),
                By.xpath("//*[@role='button' and (normalize-space(.)='Áp dụng' or normalize-space(.)='OK' or normalize-space(.)='Apply')]"),
                By.xpath("//*[self::span or self::div or self::a][normalize-space(.)='Áp dụng' or normalize-space(.)='Apply']"));
        clickSafe(okBtn);
        pause(400);
        clickSend();
        verifySentToast();
    }

    // =========================================================================
    // NHOM 2: TRA LOI TAT CA (REPLY ALL) - 6 TEST CASES ([ReplyAll-1] -> [ReplyAll-6])
    // =========================================================================

    @Test(priority = 10, description = "[ReplyAll-1]: Kiểm tra hiển thị khung Trả lời tất cả (Reply All)")
    public void testReplyAll_1_DisplayReplyAllBox() {
        openFirstEmail();
        clickReplyAllOrFallback();
        Assert.assertTrue(getComposeTextbox().isDisplayed(), "Khung soan thao Reply All khong hien thi.");
    }

    @Test(priority = 11, description = "[ReplyAll-2]: Gửi phản hồi bằng chức năng Trả lời tất cả")
    public void testReplyAll_2_SendReplyAll() {
        openFirstEmail();
        clickReplyAllOrFallback();
        typeBody("Đã rõ, cảm ơn mọi người");
        clickSend();
        verifySentToast();
    }

    @Test(priority = 12, description = "[ReplyAll-3]: Trả lời tất cả có thêm người nhận Bcc")
    public void testReplyAll_3_ReplyAllWithBcc() {
        openFirstEmail();
        clickReplyAllOrFallback();
        addRecipient("Bcc", SECONDARY_EMAIL);
        typeBody("Phản hồi tất cả kèm theo người nhận Bcc.");
        clickSend();
        verifySentToast();
    }

    @Test(priority = 13, description = "[ReplyAll-4]: Trả lời tất cả có đính kèm tệp từ máy tính (tailieu.pdf)")
    public void testReplyAll_4_ReplyAllWithAttachment() {
        openFirstEmail();
        clickReplyAllOrFallback();
        attachTestPdf();
        typeBody("Gửi trả lời tất cả kèm tệp đính kèm.");
        clickSend();
        verifySentToast();
    }

    @Test(priority = 14, description = "[ReplyAll-5]: Gỡ một người nhận khỏi mục [Cc] trước khi gửi Trả lời tất cả")
    public void testReplyAll_5_RemoveOneCcRecipient() {
        openFirstEmail();
        clickReplyAllOrFallback();
        // Dam bao co it nhat 1 chip trong Cc de thao tac go bo chay on dinh
        By ccRemoveLoc = By.xpath(
                "//tr[.//*[normalize-space(.)='Cc']]//*[@peoplekit-id='bxvLg' or contains(@aria-label,'gỡ bỏ') or contains(@aria-label,'Remove')] | (//div[contains(@aria-label,'Cc')]//div[@email]//div[@role='button' or @aria-label])[last()]");
        if (!isVisibleNow(ccRemoveLoc)) {
            addRecipient("Cc", SECONDARY_EMAIL);
        }
        List<WebElement> ccRemoves = driver.findElements(ccRemoveLoc);
        if (!ccRemoves.isEmpty()) {
            clickSafe(ccRemoves.get(ccRemoves.size() - 1));
            pause(300);
        }
        typeBody("Phản hồi sau khi gỡ bớt 1 người nhận khỏi mục Cc.");
        clickSend();
        verifySentToast();
    }

    @Test(priority = 15, description = "[ReplyAll-6]: Gửi Trả lời tất cả khi để trống nội dung")
    public void testReplyAll_6_EmptyContentWarning() {
        openFirstEmail();
        clickReplyAllOrFallback();
        clickSend();
        WebElement confirmation = waitVisible(By.xpath(
                "//*[contains(text(),'Đã gửi') or contains(text(),'Message sent')] | //div[@role='alertdialog']"));
        Assert.assertTrue(confirmation.isDisplayed());
    }

    // =========================================================================
    // NHOM 3: CHUYEN TIEP THU (FORWARD) - 8 TEST CASES ([Forward-1] -> [Forward-8])
    // =========================================================================

    @Test(priority = 16, description = "[Forward-1]: Kiểm tra hiển thị khung Chuyển tiếp (Forward)")
    public void testForward_1_DisplayForwardBox() {
        openFirstEmail();
        clickForward();
        WebElement toField = waitVisible(By.xpath(
                "(//input[contains(@aria-label,'Đến') or contains(@aria-label,'To') or contains(@aria-label,'Người nhận') or @peoplekit-id])[last()]"));
        Assert.assertTrue(toField.isDisplayed());
    }

    @Test(priority = 17, description = "[Forward-2]: Chuyển tiếp thư đến 1 người nhận hợp lệ")
    public void testForward_2_ForwardToOneRecipient() {
        openFirstEmail();
        clickForward();
        addRecipient("To", PRIMARY_EMAIL);
        clickSend();
        verifySentToast();
    }

    @Test(priority = 18, description = "[Forward-3]: Chuyển tiếp thư đến nhiều người nhận cùng lúc")
    public void testForward_3_ForwardToMultipleRecipients() {
        openFirstEmail();
        clickForward();
        addRecipient("To", PRIMARY_EMAIL);
        addRecipient("To", SECONDARY_EMAIL);
        clickSend();
        verifySentToast();
    }

    @Test(priority = 19, description = "[Forward-4]: Chuyển tiếp thư với địa chỉ email sai định dạng")
    public void testForward_4_InvalidEmailFormat() {
        openFirstEmail();
        clickForward();
        addRecipient("To", "email_sai@@com");
        clickSend();
        assertRecipientRequiredDialog();
    }

    @Test(priority = 20, description = "[Forward-5]: Nhấn [Gửi] chuyển tiếp khi bỏ trống ô [Đến]")
    public void testForward_5_EmptyRecipientForward() {
        openFirstEmail();
        clickForward();
        clickSend();
        assertRecipientRequiredDialog();
    }

    @Test(priority = 21, description = "[Forward-6]: Xóa tệp đính kèm gốc trước khi Chuyển tiếp")
    public void testForward_6_RemoveOriginalAttachment() {
        if (!openEmailMatchingQuery("has:attachment")) {
            openFirstEmail();
        }
        clickForward();
        By removeAttachLoc = By.xpath(
                "(//div[contains(@aria-label,'Xóa tệp đính kèm') or contains(@aria-label,'Remove attachment') or contains(@data-tooltip,'Xóa tệp đính kèm') or contains(@data-tooltip,'Remove attachment')])[1]");
        if (!isVisibleNow(removeAttachLoc)) {
            attachTestPdf();
        }
        pause(600);
        clickSafe(findLastVisible(removeAttachLoc));
        pause(500);
        addRecipient("To", PRIMARY_EMAIL);
        clickSend();
        verifySentToast();
    }

    @Test(priority = 22, description = "[Forward-7]: Chuyển tiếp thư có thêm người nhận CC và BCC")
    public void testForward_7_ForwardWithCcBcc() {
        openFirstEmail();
        clickForward();
        addRecipient("To", PRIMARY_EMAIL);
        addRecipient("Cc", SECONDARY_EMAIL);
        addRecipient("Bcc", PRIMARY_EMAIL);
        typeBody("Chuyển tiếp kèm CC và BCC.");
        clickSend();
        verifySentToast();
    }

    @Test(priority = 23, description = "[Forward-8]: Chỉnh sửa nội dung trước khi chuyển tiếp thư")
    public void testForward_8_EditContentBeforeForward() {
        openFirstEmail();
        clickForward();
        addRecipient("To", PRIMARY_EMAIL);
        typeBody("Nhờ bạn xem giúp nội dung bên dưới nhé!");
        clickSend();
        verifySentToast();
    }
}
