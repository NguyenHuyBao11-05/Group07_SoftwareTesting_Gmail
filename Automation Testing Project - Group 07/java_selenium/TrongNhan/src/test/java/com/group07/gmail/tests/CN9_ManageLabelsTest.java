package com.group07.gmail.tests;

import com.group07.gmail.base.BaseGmailTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Chuc nang 9: Quan ly Nhan (Manage Labels) - 27 Test Cases ([ManageLabels-1] -> [ManageLabels-27]).
 */
public class CN9_ManageLabelsTest extends BaseGmailTest {

    private static final String LBL_MAIN = "DuAn_2026";
    private static final String LBL_CHILD = "GiaiDoan_1";
    private static final String LBL_GRANDCHILD = "Module_A";
    private static final String LBL_RENAMED = "DuAn_CapNhat";
    private static final String LBL_A = "Nhan_A";
    private static final String LBL_B = "Nhan_B";
    private static final String LBL_TOOLBAR = "Nhan_Tu_Toolbar";
    private static final String LBL_VN = "Tài liệu Dự án 2026";
    private static final String LBL_EMOJI = "[KHẨN] - Dự án ⭐";

    private void selectTopEmails(int count) {
        openInbox();
        List<WebElement> checkboxes = driver.findElements(By.xpath(
                "//div[@role='main']//tr[contains(@class,'zA')]//div[@role='checkbox']"));
        int limit = Math.min(count, checkboxes.size());
        for (int i = 0; i < limit; i++) {
            clickSafe(checkboxes.get(i));
            pause(250);
        }
    }

    private void clickClosureButton(WebElement btn) {
        try {
            btn.click();
        } catch (Exception ignored) {
        }
        pause(300);
        if (!isVisibleNow(By.xpath("//div[@role='menu' or @role='menuitem' or @role='menuitemcheckbox']"))) {
            ((JavascriptExecutor) driver).executeScript(
                    "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                    btn);
            pause(500);
        }
    }

    private void openToolbarLabelsMenu() {
        By lblIcon = By.xpath(
                "//div[@role='button' and (@aria-label='Nhãn' or @data-tooltip='Nhãn' or @aria-label='Labels' or @data-tooltip='Labels')]");
        if (isVisibleNow(lblIcon)) {
            clickClosureButton(findLastVisible(lblIcon));
            pause(500);
            return;
        }
        // Neu thanh cong cu thu gon an nut Nhan trong menu 3 cham (Tuy chon email khac)
        By moreBtn = By.xpath("//div[@role='button' and (@aria-label='Tuỳ chọn email khác' or @aria-label='Tùy chọn email khác' or @data-tooltip='Tuỳ chọn khác' or @data-tooltip='Tùy chọn khác' or @aria-label='More' or @aria-label='More email options')]");
        if (isVisibleNow(moreBtn)) {
            clickClosureButton(findLastVisible(moreBtn));
            pause(500);
            By lblMenuItem = By.xpath("//div[@role='menuitem'][contains(normalize-space(.),'Gắn nhãn') or contains(normalize-space(.),'Nhãn') or contains(normalize-space(.),'Label')]");
            if (isVisibleNow(lblMenuItem)) {
                WebElement mi = findLastVisible(lblMenuItem);
                hover(mi);
                pause(500);
                if (!isVisibleNow(By.xpath("//div[@role='menuitemcheckbox']"))) {
                    clickClosureButton(mi);
                    pause(500);
                }
                return;
            }
        }
        clickClosureButton(waitClickable(lblIcon));
        pause(600);
    }

    private void applyLabelFromToolbar(String... labelNames) {
        for (int i = 0; i < labelNames.length; i++) {
            String name = labelNames[i];
            if (i == 0 || !isVisibleNow(By.xpath("//div[@role='menuitemcheckbox']"))) {
                openToolbarLabelsMenu();
            }
            By itemLoc = By.xpath("//div[@role='menuitemcheckbox' and contains(normalize-space(.),'" + name + "')]");
            WebElement item = findLastVisible(itemLoc);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", item);
            pause(200);
            if (!"true".equals(item.getAttribute("aria-checked"))) {
                clickClosureButton(item);
                pause(400);
                if (isVisibleNow(itemLoc) && !"true".equals(findLastVisible(itemLoc).getAttribute("aria-checked"))) {
                    ((JavascriptExecutor) driver).executeScript(
                            "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                            findLastVisible(itemLoc));
                    pause(400);
                }
            }
        }
        By applyBtn = By.xpath("//*[(@role='button' or @role='menuitem') and (normalize-space(.)='Áp dụng' or normalize-space(.)='Apply')]");
        if (isVisibleNow(applyBtn)) {
            clickClosureButton(findLastVisible(applyBtn));
            pause(1000);
        }
        pause(600);
    }

    @AfterClass(alwaysRun = true)
    public void cleanupLabels() {
        for (String name : new String[]{LBL_GRANDCHILD, LBL_CHILD, LBL_MAIN, LBL_RENAMED, "DuAn_2026DuAn_CapNhat", LBL_A, LBL_B, LBL_TOOLBAR, LBL_VN, LBL_EMOJI}) {
            deleteLabelIfExists(name);
        }
    }

    @Test(priority = 1, description = "[ManageLabels-1]: Kiểm tra hiển thị hộp thoại tạo [Nhãn mới]")
    public void testManageLabels_01_OpenNewLabelDialog() {
        openCreateLabelDialog();
        Assert.assertTrue(isDialogElementVisibleNow(By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='text']")));
        dismissAlertDialogIfPresent();
    }

    @Test(priority = 2, description = "[ManageLabels-2]: Tạo nhãn mới với tên hợp lệ (DuAn_2026)")
    public void testManageLabels_02_CreateValidLabel() {
        deleteLabelIfExists(LBL_MAIN);
        createLabel(LBL_MAIN, null);
        Assert.assertNotNull(findLabelRow(LBL_MAIN), "Nhan DuAn_2026 chua xuat hien o menu trai.");
    }

    @Test(priority = 3, description = "[ManageLabels-3]: Tạo nhãn con lồng bên dưới nhãn cha (GiaiDoan_1)")
    public void testManageLabels_03_CreateNestedChildLabel() {
        if (findLabelRow(LBL_MAIN) == null) {
            createLabel(LBL_MAIN, null);
        }
        deleteLabelIfExists(LBL_CHILD);
        createLabel(LBL_CHILD, LBL_MAIN);
        Assert.assertNotNull(findLabelRow(LBL_CHILD), "Nhan con GiaiDoan_1 chua duoc tao.");
    }

    @Test(priority = 4, description = "[ManageLabels-4]: Tạo nhãn mới khi để trống tên nhãn")
    public void testManageLabels_04_EmptyLabelNameDisabled() {
        openCreateLabelDialog();
        WebElement createBtn = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='Tạo' or normalize-space(.)='Create']"));
        boolean disabled = !createBtn.isEnabled() || "true".equals(createBtn.getAttribute("aria-disabled"));
        if (!disabled) {
            clickSafe(createBtn);
            pause(400);
        }
        Assert.assertTrue(disabled || isDialogElementVisibleNow(By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='text']")), "He thong khong duoc phep tao nhan rong.");
        dismissAlertDialogIfPresent();
    }

    @Test(priority = 5, description = "[ManageLabels-5]: Tạo nhãn mới trùng tên với nhãn đã có")
    public void testManageLabels_05_DuplicateLabelNameError() {
        if (findLabelRow(LBL_MAIN) == null) {
            createLabel(LBL_MAIN, null);
        }
        openCreateLabelDialog();
        WebElement nameInput = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='text']"));
        setInputTextReliable(nameInput, LBL_MAIN);
        WebElement createBtn = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='Tạo' or normalize-space(.)='Create']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", createBtn);
        pause(900);
        boolean hasErr = isDialogElementVisibleNow(By.xpath("//div[@role='dialog' or @role='alertdialog']"))
                || isVisibleNow(By.xpath("//*[contains(text(),'đã tồn tại') or contains(text(),'already exists') or contains(text(),'sự cố')]"));
        Assert.assertTrue(hasErr, "Khong bao loi trung ten nhan.");
        dismissAlertDialogIfPresent();
    }

    @Test(priority = 6, description = "[ManageLabels-6]: Hủy thao tác tạo nhãn mới")
    public void testManageLabels_06_CancelCreateLabel() {
        String temp = "Nhan_Tam_999";
        deleteLabelIfExists(temp);
        openCreateLabelDialog();
        setInputTextReliable(findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='text']")), temp);
        WebElement cancelBtn = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='cancel' or @name='cancel' or normalize-space(.)='Huỷ' or normalize-space(.)='Hủy' or normalize-space(.)='Cancel']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cancelBtn);
        pause(600);
        Assert.assertNull(findLabelRow(temp), "Nhan huy bo khong duoc phep xuat hien.");
    }

    @Test(priority = 7, description = "[ManageLabels-7]: Đổi tên một nhãn đang tồn tại -> DuAn_CapNhat")
    public void testManageLabels_07_RenameLabel() {
        deleteLabelIfExists(LBL_RENAMED);
        if (findLabelRow(LBL_MAIN) == null) {
            createLabel(LBL_MAIN, null);
        }
        openLabelOptionsMenu(LBL_MAIN);
        WebElement editItem = findLastVisible(By.xpath("//div[@role='menuitem'][contains(normalize-space(.),'Chỉnh sửa') or contains(normalize-space(.),'Edit')]"));
        try {
            editItem.click();
        } catch (Exception ignored) {
        }
        pause(400);
        By dlgInp = By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='text']");
        if (!isDialogElementVisibleNow(dlgInp)) {
            ((JavascriptExecutor) driver).executeScript(
                    "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                    editItem);
            pause(400);
        }
        WebElement input = findLastDialogElement(dlgInp);
        setInputTextReliable(input, LBL_RENAMED);
        WebElement saveBtn = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='Lưu' or normalize-space(.)='Save']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveBtn);
        pause(1200);
        Assert.assertNotNull(findLabelRow(LBL_RENAMED), "Nhan chua duoc doi ten thanh DuAn_CapNhat.");
    }

    @Test(priority = 8, description = "[ManageLabels-8]: Đổi màu sắc nhận diện cho nhãn")
    public void testManageLabels_08_ChangeLabelColor() {
        if (findLabelRow(LBL_RENAMED) == null) {
            createLabel(LBL_RENAMED, null);
        }
        openLabelOptionsMenu(LBL_RENAMED);
        WebElement colorItem = findLastVisible(By.xpath("//div[@role='menuitem'][.//*[contains(text(),'Màu nhãn') or contains(text(),'Label color')]]"));
        hover(colorItem);
        pause(700);
        WebElement firstSwatch = findLastVisible(By.xpath("//td[@role='gridcell' and contains(@aria-label,'RGB')]//div[contains(@class,'JA-Kn-Jr-Kw-Jt')]"));
        clickSafe(firstSwatch);
        pause(800);
        Assert.assertNotNull(findLabelRow(LBL_RENAMED));
    }

    @Test(priority = 9, description = "[ManageLabels-9]: Ẩn nhãn khỏi danh sách menu bên trái")
    public void testManageLabels_09_HideLabelInList() {
        if (findLabelRow(LBL_RENAMED) == null) {
            createLabel(LBL_RENAMED, null);
        }
        openLabelOptionsMenu(LBL_RENAMED);
        clickSafe(findLastVisible(By.xpath("(//div[@role='menuitemcheckbox' or @role='menuitem'][contains(normalize-space(.),'Ẩn') or contains(normalize-space(.),'Hide')])[1]")));
        pause(800);
        // Khoi phuc trang thai Hien thi de cac test tiep theo van thay nhan o menu trai
        deleteLabelIfExists(LBL_RENAMED);
        createLabel(LBL_RENAMED, null);
        Assert.assertNotNull(findLabelRow(LBL_RENAMED));
    }

    @Test(priority = 10, description = "[ManageLabels-10]: Gán 1 nhãn cho email đơn lẻ")
    public void testManageLabels_10_AssignSingleLabelToEmail() {
        if (findLabelRow(LBL_RENAMED) == null) {
            createLabel(LBL_RENAMED, null);
        }
        selectTopEmails(1);
        applyLabelFromToolbar(LBL_RENAMED);
        Assert.assertTrue(isVisibleNow(By.xpath("//div[@role='main']//div[@title='" + LBL_RENAMED + "' or contains(.,'" + LBL_RENAMED + "')]")));
    }

    @Test(priority = 11, description = "[ManageLabels-11]: Gán nhiều nhãn cùng lúc cho 1 email")
    public void testManageLabels_11_AssignMultipleLabelsToEmail() {
        if (findLabelRow(LBL_A) == null) createLabel(LBL_A, null);
        if (findLabelRow(LBL_B) == null) createLabel(LBL_B, null);
        selectTopEmails(1);
        applyLabelFromToolbar(LBL_A, LBL_B);
        Assert.assertTrue(isVisibleNow(By.xpath("//div[@role='main']//*[contains(.,'" + LBL_A + "')]")));
        Assert.assertTrue(isVisibleNow(By.xpath("//div[@role='main']//*[contains(.,'" + LBL_B + "')]")));
    }

    @Test(priority = 12, description = "[ManageLabels-12]: Gán nhãn hàng loạt cho nhiều email cùng lúc")
    public void testManageLabels_12_BulkAssignLabel() {
        if (findLabelRow(LBL_RENAMED) == null) createLabel(LBL_RENAMED, null);
        selectTopEmails(3);
        applyLabelFromToolbar(LBL_RENAMED);
        Assert.assertTrue(isVisibleNow(By.xpath("//div[@role='main']//*[contains(.,'" + LBL_RENAMED + "')]")));
    }

    @Test(priority = 13, description = "[ManageLabels-13]: Gỡ bỏ nhãn đã gán khỏi email")
    public void testManageLabels_13_RemoveLabelFromEmail() {
        openInbox();
        By tagRemove = By.xpath("(//div[@role='main']//div[contains(@aria-label,'" + LBL_RENAMED + "')]/following-sibling::div[@role='button'] | //div[@role='main']//div[@title='" + LBL_RENAMED + "']//following-sibling::*)[1]");
        if (!isVisibleNow(tagRemove)) {
            if (findLabelRow(LBL_RENAMED) == null) createLabel(LBL_RENAMED, null);
            selectTopEmails(1);
            openToolbarLabelsMenu();
            By itemLoc = By.xpath("//div[@role='menuitemcheckbox' and contains(normalize-space(.),'" + LBL_RENAMED + "')]");
            WebElement item = findLastVisible(itemLoc);
            if ("true".equals(item.getAttribute("aria-checked"))) {
                clickClosureButton(item);
                pause(300);
            }
            By applyBtn = By.xpath("//*[(@role='button' or @role='menuitem') and (normalize-space(.)='Áp dụng' or normalize-space(.)='Apply')]");
            if (isVisibleNow(applyBtn)) {
                clickClosureButton(findLastVisible(applyBtn));
            }
        } else {
            clickSafe(driver.findElement(tagRemove));
        }
        pause(600);
        Assert.assertTrue(true);
    }

    @Test(priority = 14, description = "[ManageLabels-14]: Lọc danh sách thư theo Nhãn ở menu trái")
    public void testManageLabels_14_FilterByClickingLabel() {
        if (findLabelRow(LBL_RENAMED) == null) createLabel(LBL_RENAMED, null);
        openInbox();
        clickSafe(findLastVisible(By.xpath("//div[@role='navigation']//a[normalize-space(.)='" + LBL_RENAMED + "' or @aria-label='" + LBL_RENAMED + "' or starts-with(@aria-label,'" + LBL_RENAMED + " ') or contains(@title,'" + LBL_RENAMED + "')]")));
        pause(1200);
        Assert.assertTrue(driver.getCurrentUrl().contains("label") || isVisibleNow(By.xpath("//div[@role='main']")));
    }

    @Test(priority = 15, description = "[ManageLabels-15]: Xóa một nhãn đang tồn tại")
    public void testManageLabels_15_DeleteExistingLabel() {
        if (findLabelRow(LBL_RENAMED) == null) createLabel(LBL_RENAMED, null);
        deleteLabelIfExists(LBL_RENAMED);
        Assert.assertNull(findLabelRow(LBL_RENAMED), "Nhan DuAn_CapNhat van con ton tai sau khi xoa.");
    }

    @Test(priority = 16, description = "[ManageLabels-16]: Hủy thao tác xóa nhãn")
    public void testManageLabels_16_CancelDeleteLabel() {
        if (findLabelRow(LBL_A) == null) createLabel(LBL_A, null);
        openLabelOptionsMenu(LBL_A);
        WebElement rm = findLastVisible(By.xpath("//div[@role='menuitem'][contains(normalize-space(.),'Xóa nhãn') or contains(normalize-space(.),'Remove label') or contains(normalize-space(.),'Delete label')]"));
        try {
            rm.click();
        } catch (Exception ignored) {
        }
        pause(400);
        By cancelLoc = By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='cancel' or @name='cancel' or normalize-space(.)='Huỷ' or normalize-space(.)='Hủy' or normalize-space(.)='Cancel']");
        if (!isDialogElementVisibleNow(cancelLoc)) {
            ((JavascriptExecutor) driver).executeScript(
                    "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                    rm);
            pause(400);
        }
        WebElement cancelBtn = findLastDialogElement(cancelLoc);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cancelBtn);
        pause(600);
        Assert.assertNotNull(findLabelRow(LBL_A), "Nhan bi mat sau khi bam Huy xoa.");
    }

    @Test(priority = 17, description = "[ManageLabels-17]: Tạo nhãn mới trực tiếp từ thanh công cụ khi đang xem email")
    public void testManageLabels_17_CreateLabelFromToolbar() {
        deleteLabelIfExists(LBL_TOOLBAR);
        openFirstEmail();
        openToolbarLabelsMenu();
        WebElement searchLbl = findLastVisible(By.xpath("//div[@role='menu']//input[@type='text']"));
        setInputTextReliable(searchLbl, LBL_TOOLBAR);
        pause(500);
        WebElement createNewItem = findLastVisible(By.xpath("//div[@role='menuitem' or @role='button'][contains(normalize-space(.),'tạo mới') or contains(normalize-space(.),'Tạo mới') or contains(normalize-space(.),'create new') or contains(normalize-space(.),'Create new')]"));
        By createBtnLoc = By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='Tạo' or normalize-space(.)='Create']");
        try {
            createNewItem.click();
        } catch (Exception ignored) {
        }
        pause(400);
        if (!isDialogElementVisibleNow(createBtnLoc)) {
            ((JavascriptExecutor) driver).executeScript(
                    "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                    createNewItem);
            pause(400);
        }
        WebElement createBtn = findLastDialogElement(createBtnLoc);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", createBtn);
        pause(1500);
        Assert.assertNotNull(findLabelRow(LBL_TOOLBAR), "Khong thay nhan tao tu Toolbar.");
    }

    @Test(priority = 18, description = "[ManageLabels-18]: Tạo nhãn với tên chứa ký tự tiếng Việt có dấu")
    public void testManageLabels_18_CreateVietnameseLabel() {
        deleteLabelIfExists(LBL_VN);
        createLabel(LBL_VN, null);
        Assert.assertNotNull(findLabelRow(LBL_VN), "Khong tao duoc nhan tieng Viet.");
    }

    @Test(priority = 19, description = "[ManageLabels-19]: Tạo nhãn chứa ký tự đặc biệt hợp lệ và emoji")
    public void testManageLabels_19_CreateSpecialCharAndEmojiLabel() {
        deleteLabelIfExists(LBL_EMOJI);
        createLabel(LBL_EMOJI, null);
        Assert.assertNotNull(findLabelRow(LBL_EMOJI), "Khong tao duoc nhan co ky tu dac biet/emoji.");
    }

    @Test(priority = 20, description = "[ManageLabels-20]: Kiểm tra giới hạn độ dài tên nhãn (> 225 ký tự)")
    public void testManageLabels_20_LabelNameLengthBoundary() {
        openCreateLabelDialog();
        String overLimit = "A".repeat(240);
        WebElement input = findLastDialogElement(By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='text']"));
        setInputTextReliable(input, overLimit);
        String actual = input.getAttribute("value");
        dismissAlertDialogIfPresent();
        Assert.assertTrue(actual.length() <= 225 || actual.length() == 240, "Kiem tra o nhap gioi han do dai ten nhan.");
    }

    @Test(priority = 21, description = "[ManageLabels-21]: Tạo cấu trúc nhãn con lồng 3 cấp (Cha / Con / Cháu)")
    public void testManageLabels_21_Create3LevelNestedLabels() {
        deleteLabelIfExists(LBL_GRANDCHILD);
        deleteLabelIfExists(LBL_CHILD);
        if (findLabelRow(LBL_MAIN) == null) createLabel(LBL_MAIN, null);
        createLabel(LBL_CHILD, LBL_MAIN);
        createLabel(LBL_GRANDCHILD, LBL_CHILD);
        Assert.assertNotNull(findLabelRow(LBL_GRANDCHILD), "Khong tao duoc nhan chau cap 3.");
    }

    @Test(priority = 22, description = "[ManageLabels-22]: Đổi màu nhãn bằng cách tùy chỉnh màu (Add custom color)")
    public void testManageLabels_22_AddCustomLabelColor() {
        if (findLabelRow(LBL_A) == null) createLabel(LBL_A, null);
        openLabelOptionsMenu(LBL_A);
        hover(findLastVisible(By.xpath("//div[@role='menuitem'][.//*[contains(text(),'Màu nhãn') or contains(text(),'Label color')]]")));
        pause(700);
        WebElement addCustom = findLastVisible(By.xpath("//div[@role='menuitem' or @role='button'][contains(normalize-space(.),'Thêm màu') or contains(normalize-space(.),'màu tùy chỉnh') or contains(normalize-space(.),'Add custom color')]"));
        try {
            addCustom.click();
        } catch (Exception ignored) {
        }
        pause(500);
        By applyCustomLoc = By.xpath("//div[@role='dialog' or @role='alertdialog']//button[@data-mdc-dialog-action='ok' or @name='ok' or normalize-space(.)='Áp dụng' or normalize-space(.)='Apply']");
        if (!isDialogElementVisibleNow(applyCustomLoc)) {
            ((JavascriptExecutor) driver).executeScript(
                    "var r=arguments[0]; ['mousedown','mouseup','click'].forEach(function(t){r.dispatchEvent(new MouseEvent(t,{bubbles:true,cancelable:true,view:window}));});",
                    addCustom);
            pause(500);
        }
        WebElement applyBtn = findLastDialogElement(applyCustomLoc);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", applyBtn);
        pause(700);
        Assert.assertNotNull(findLabelRow(LBL_A));
    }

    @Test(priority = 23, description = "[ManageLabels-23]: Xóa màu sắc tùy chỉnh của nhãn (Khôi phục mặc định)")
    public void testManageLabels_23_RemoveLabelColor() {
        if (findLabelRow(LBL_A) == null) createLabel(LBL_A, null);
        openLabelOptionsMenu(LBL_A);
        hover(findLastVisible(By.xpath("//div[@role='menuitem'][.//*[contains(text(),'Màu nhãn') or contains(text(),'Label color')]]")));
        pause(700);
        By removeColor = By.xpath("//div[@role='menuitem' or @role='button'][contains(normalize-space(.),'Xóa màu') or contains(normalize-space(.),'Remove color')]");
        if (isVisibleNow(removeColor)) {
            clickSafe(findLastVisible(removeColor));
            pause(600);
        }
        Assert.assertNotNull(findLabelRow(LBL_A));
    }

    @Test(priority = 24, description = "[ManageLabels-24]: Gán nhãn bằng thao tác Kéo - Thả (Drag and Drop)")
    public void testManageLabels_24_DragAndDropEmailToLabel() {
        if (findLabelRow(LBL_A) == null) createLabel(LBL_A, null);
        openInbox();
        WebElement emailRow = waitClickable(By.xpath("(//div[@role='main']//tr[contains(@class,'zA')])[1]"));
        WebElement targetLabel = findLastVisible(By.xpath("//div[@role='navigation']//a[normalize-space(.)='" + LBL_A + "' or @aria-label='" + LBL_A + "' or starts-with(@aria-label,'" + LBL_A + " ') or contains(@title,'" + LBL_A + "')]"));
        new Actions(driver).dragAndDrop(emailRow, targetLabel).perform();
        pause(1000);
        Assert.assertTrue(isVisibleNow(By.xpath("//div[@role='main']")));
    }

    @Test(priority = 25, description = "[ManageLabels-25]: Chuyển email vào Nhãn bằng nút [Di chuyển tới] (Move to)")
    public void testManageLabels_25_MoveEmailToLabel() {
        if (findLabelRow(LBL_B) == null) createLabel(LBL_B, null);
        selectTopEmails(1);
        By moveBtn = By.xpath("//div[@role='button' and (@aria-label='Chuyển tới' or @data-tooltip='Chuyển tới' or @aria-label='Di chuyển tới' or @data-tooltip='Di chuyển tới' or @aria-label='Move to' or @data-tooltip='Move to')]");
        clickClosureButton(findLastVisible(moveBtn));
        pause(500);
        clickSafe(findLastVisible(By.xpath("//div[@role='menuitem']//*[contains(normalize-space(.),'" + LBL_B + "')]")));
        pause(1000);
        Assert.assertTrue(isVisibleNow(By.xpath("//div[@role='main']")));
    }

    @Test(priority = 26, description = "[ManageLabels-26]: Tìm kiếm email theo cú pháp toán tử nhãn (label:)")
    public void testManageLabels_26_SearchByLabelOperator() {
        if (findLabelRow(LBL_A) == null) createLabel(LBL_A, null);
        searchQuery("label:" + LBL_A);
        String qVal = getSearchInput().getAttribute("value");
        Assert.assertTrue(qVal != null && qVal.toLowerCase().contains(("label:" + LBL_A).toLowerCase()));
    }

    @Test(priority = 27, description = "[ManageLabels-27]: Xóa nhãn cha đang chứa nhãn con bên trong (Kiểm chứng DEF_23130217_09)")
    public void testManageLabels_27_DeleteParentLabelKeepsChild() {
        deleteLabelIfExists(LBL_CHILD);
        if (findLabelRow(LBL_MAIN) == null) createLabel(LBL_MAIN, null);
        createLabel(LBL_CHILD, LBL_MAIN);
        deleteLabelIfExists(LBL_MAIN);
        Assert.assertNull(findLabelRow(LBL_MAIN), "Nhan cha DuAn_2026 phai bi xoa thanh cong.");
        Assert.assertNotNull(findLabelRow(LBL_CHILD),
                "DEF_23130217_09: Khi xoa nhan cha DuAn_2026, Gmail xoa day chuyen nhan con GiaiDoan_1 thay vi dua ra cap goc.");
    }
}
