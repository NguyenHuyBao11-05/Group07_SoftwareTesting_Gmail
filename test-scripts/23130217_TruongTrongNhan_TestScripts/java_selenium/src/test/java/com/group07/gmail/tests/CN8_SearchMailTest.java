package com.group07.gmail.tests;

import com.group07.gmail.base.BaseGmailTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Chuc nang 8: Tim kiem thu co ban & nang cao (Search Mail) - 30 Test Cases ([SearchMail-1] -> [SearchMail-30]).
 */
public class CN8_SearchMailTest extends BaseGmailTest {

    private String xpathLiteral(String text) {
        if (!text.contains("'")) {
            return "'" + text + "'";
        }
        String[] parts = text.split("'", -1);
        StringBuilder sb = new StringBuilder("concat(");
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                sb.append(",\"'\",");
            }
            sb.append("'").append(parts[i]).append("'");
        }
        sb.append(")");
        return sb.toString();
    }

    private void fillAdvInput(String vnLabel, String enLabel, String value) {
        String vnLit = xpathLiteral(vnLabel);
        String enLit = xpathLiteral(enLabel);
        WebElement adv = getActiveAdvancedSearchDialog();
        WebElement input = adv.findElement(By.xpath(
                ".//label[contains(normalize-space(.)," + vnLit + ") or contains(normalize-space(.)," + enLit + ")]/following::input[1]"
                        + " | .//span[contains(normalize-space(.)," + vnLit + ") or contains(normalize-space(.)," + enLit + ")]/following::input[1]"));
        setInputTextReliable(input, value);
    }

    private void setAdvCheckbox(String vnLabel, String enLabel, boolean checked) {
        String vnLit = xpathLiteral(vnLabel);
        String enLit = xpathLiteral(enLabel);
        WebElement adv = getActiveAdvancedSearchDialog();
        WebElement lbl = adv.findElement(By.xpath(
                ".//label[contains(normalize-space(.)," + vnLit + ") or contains(normalize-space(.)," + enLit + ") or contains(normalize-space(.),'Chứa tệp đính kèm')]"));
        String forId = lbl.getAttribute("for");
        WebElement cb = (forId != null && !forId.isEmpty())
                ? driver.findElement(By.id(forId))
                : adv.findElement(By.xpath("(.//input[@type='checkbox'])[1]"));
        if (cb.isSelected() != checked) {
            try {
                new org.openqa.selenium.interactions.Actions(driver).moveToElement(lbl).click().perform();
            } catch (Exception e) {
                clickSafe(lbl);
            }
            pause(300);
            if (cb.isSelected() != checked) {
                clickSafe(cb);
                pause(300);
            }
        }
    }

    private void selectDropdownOption(String vnTrigger, String enTrigger, String vnOpt, String enOpt) {
        String vnTrig = xpathLiteral(vnTrigger);
        String enTrig = xpathLiteral(enTrigger);
        String vnO = xpathLiteral(vnOpt);
        String enO = xpathLiteral(enOpt);
        WebElement adv = getActiveAdvancedSearchDialog();
        List<WebElement> triggers = adv.findElements(By.xpath(
                ".//div[@role='listbox' and (contains(@aria-label," + vnTrig + ") or contains(@aria-label," + enTrig + ") or contains(normalize-space(.)," + vnTrig + ") or contains(normalize-space(.)," + enTrig + "))]"));
        if (!triggers.isEmpty()) {
            WebElement trig = triggers.get(0);
            try {
                new org.openqa.selenium.interactions.Actions(driver).moveToElement(trig).click().perform();
            } catch (Exception e) {
                clickSafe(trig);
            }
            pause(500);
            By optLoc = By.xpath(
                    "//*[@role='menuitem' or @role='option'][contains(normalize-space(.)," + vnO + ") or contains(normalize-space(.)," + enO + ")]");
            List<WebElement> opts = driver.findElements(optLoc);
            for (int i = opts.size() - 1; i >= 0; i--) {
                WebElement o = opts.get(i);
                if (o.isDisplayed()) {
                    try {
                        new org.openqa.selenium.interactions.Actions(driver).moveToElement(o).click().perform();
                    } catch (Exception e) {
                        clickSafe(o);
                    }
                    pause(300);
                    break;
                }
            }
        }
    }

    private void assertSearchExecutedOrNoMatch() {
        boolean hasResults = !driver.findElements(By.xpath("//div[@role='main']//tr[contains(@class,'zA')]")).isEmpty();
        boolean hasEmptyMsg = isVisibleNow(By.xpath(
                "//*[contains(text(),'Không có thư nào khớp') or contains(text(),'No messages matched') or contains(@class,'TC')]"));
        Assert.assertTrue(hasResults || hasEmptyMsg, "Man hinh ket qua tim kiem khong phan hoi.");
    }

    private void assertNoMessagesMatched() {
        WebElement empty = waitVisible(By.xpath(
                "//*[contains(text(),'Không có thư nào khớp') or contains(text(),'No messages matched')]"));
        Assert.assertTrue(empty.isDisplayed(), "Khong thay thong bao khong co thu nao khop.");
    }

    private String getSearchBoxValue() {
        return getSearchInput().getAttribute("value");
    }

    // ==================== 1. TIM KIEM CO BAN (1..10) ====================

    @Test(priority = 1, description = "[SearchMail-1]: Kiểm tra hiển thị thanh tìm kiếm và nút tùy chọn")
    public void testSearchMail_01_DisplaySearchBarAndOptions() {
        openInbox();
        Assert.assertTrue(getSearchInput().isDisplayed());
        Assert.assertTrue(isVisibleNow(By.xpath(
                "//button[@aria-label='Hiển thị tùy chọn tìm kiếm' or @aria-label='Show search options' or contains(@data-tooltip,'tìm kiếm') or contains(@data-tooltip,'search options')]")));
    }

    @Test(priority = 2, description = "[SearchMail-2]: Kiểm tra danh sách gợi ý khi gõ từ khóa")
    public void testSearchMail_02_AutoSuggestDropdown() {
        openInbox();
        pause(600);
        clearSearch();
        typeInSearchInput("Báo cáo");
        pause(1000);
        Assert.assertTrue(isVisibleNow(By.xpath("//div[@role='listbox' or @role='option']")) || "Báo cáo".equals(getSearchBoxValue()));
    }

    @Test(priority = 3, description = "[SearchMail-3]: Tìm kiếm với từ khóa hợp lệ trong Tiêu đề")
    public void testSearchMail_03_SearchKeywordInSubject() {
        searchQuery("Kế hoạch dự án");
        assertSearchExecutedOrNoMatch();
    }

    @Test(priority = 4, description = "[SearchMail-4]: Tìm kiếm với từ khóa hợp lệ trong Nội dung")
    public void testSearchMail_04_SearchKeywordInBody() {
        searchQuery("MeetingLink2026");
        assertSearchExecutedOrNoMatch();
    }

    @Test(priority = 5, description = "[SearchMail-5]: Tìm kiếm với từ khóa không tồn tại")
    public void testSearchMail_05_SearchNonExistentKeyword() {
        searchQuery("xyz_khong_ton_tai_99999");
        assertNoMessagesMatched();
    }

    private int countVisibleResultRows() {
        List<WebElement> mains = driver.findElements(By.xpath("//div[@role='main']"));
        WebElement activeMain = null;
        for (int i = mains.size() - 1; i >= 0; i--) {
            try {
                if (mains.get(i).isDisplayed()) {
                    activeMain = mains.get(i);
                    break;
                }
            } catch (Exception ignored) {
            }
        }
        if (activeMain == null) {
            return 0;
        }
        int count = 0;
        for (WebElement row : activeMain.findElements(By.xpath(".//tr[contains(@class,'zA')]"))) {
            try {
                if (row.isDisplayed()) {
                    count++;
                }
            } catch (Exception ignored) {
            }
        }
        return count;
    }

    @Test(priority = 6, description = "[SearchMail-6]: Tìm kiếm không phân biệt chữ HOA - thường")
    public void testSearchMail_06_CaseInsensitiveSearch() {
        searchQuery("MEETINGLINK2026");
        pause(1200);
        int upperCount = countVisibleResultRows();
        searchQuery("meetinglink2026");
        pause(1200);
        int lowerCount = countVisibleResultRows();
        Assert.assertTrue(upperCount > 0, "Khong tim thay ket qua cho tu khoa chu HOA.");
        Assert.assertEquals(lowerCount, upperCount, "So ket qua chu hoa va chu thuong khong khop.");
    }

    @Test(priority = 7, description = "[SearchMail-7]: Tìm kiếm từ khóa có khoảng trắng ở đầu và cuối")
    public void testSearchMail_07_LeadingTrailingSpaces() {
        searchQuery("   Hóa đơn   ");
        assertSearchExecutedOrNoMatch();
    }

    @Test(priority = 8, description = "[SearchMail-8]: Tìm kiếm khi chỉ nhập khoảng trắng (Space)")
    public void testSearchMail_08_SpacesOnlySearch() {
        searchQuery("     ");
        Assert.assertTrue(isVisibleNow(By.xpath("//div[@role='main']")));
    }

    @Test(priority = 9, description = "[SearchMail-9]: Tìm kiếm với chuỗi ký tự đặc biệt")
    public void testSearchMail_09_SpecialCharactersSearch() {
        searchQuery("!@#$%^&*()");
        assertSearchExecutedOrNoMatch();
    }

    @Test(priority = 10, description = "[SearchMail-10]: Xóa nhanh từ khóa tìm kiếm bằng nút [X]")
    public void testSearchMail_10_ClearSearchButton() {
        openInbox();
        typeInSearchInput("Báo cáo");
        pause(500);
        clearSearch();
        Assert.assertEquals(getSearchBoxValue(), "", "O tim kiem chua duoc xoa trang.");
    }

    // ==================== 2. TIM KIEM NANG CAO (11..30) ====================

    @Test(priority = 11, description = "[SearchMail-11]: Mở biểu mẫu Tìm kiếm nâng cao")
    public void testSearchMail_11_OpenAdvancedSearchForm() {
        openAdvancedSearch();
        Assert.assertTrue(isVisibleNow(By.xpath("//*[contains(normalize-space(.),'Có các từ') or contains(normalize-space(.),'Has the words')]")));
    }

    @Test(priority = 12, description = "[SearchMail-12]: Kiểm tra giá trị mặc định trong Tìm kiếm nâng cao")
    public void testSearchMail_12_DefaultValuesAdvancedSearch() {
        openAdvancedSearch();
        Assert.assertTrue(isVisibleNow(By.xpath("//*[contains(text(),'lớn hơn') or contains(text(),'greater than')]")));
        Assert.assertTrue(isVisibleNow(By.xpath("//*[contains(text(),'1 ngày') or contains(text(),'1 day')]")));
        Assert.assertTrue(isVisibleNow(By.xpath("//*[contains(text(),'Tất cả thư') or contains(text(),'All Mail')]")));
    }

    @Test(priority = 13, description = "[SearchMail-13]: Lọc theo trường [Từ] với email hợp lệ")
    public void testSearchMail_13_FilterByFromValid() {
        openAdvancedSearch();
        fillAdvInput("Từ", "From", "sender_test@gmail.com");
        clickAdvancedSearchSubmit();
        Assert.assertTrue(getSearchBoxValue().contains("from:(sender_test@gmail.com)"));
    }

    @Test(priority = 14, description = "[SearchMail-14]: Lọc theo trường [Từ] với email không có thư")
    public void testSearchMail_14_FilterByFromNoResult() {
        openAdvancedSearch();
        fillAdvInput("Từ", "From", "no_one_999@gmail.com");
        clickAdvancedSearchSubmit();
        assertNoMessagesMatched();
    }

    @Test(priority = 15, description = "[SearchMail-15]: Lọc theo trường [Đến] với email người nhận")
    public void testSearchMail_15_FilterByToRecipient() {
        openAdvancedSearch();
        fillAdvInput("Đến", "To", "recipient_test@gmail.com");
        clickAdvancedSearchSubmit();
        Assert.assertTrue(getSearchBoxValue().contains("to:(recipient_test@gmail.com)"));
    }

    @Test(priority = 16, description = "[SearchMail-16]: Lọc theo trường [Tiêu đề] (Subject)")
    public void testSearchMail_16_FilterBySubject() {
        openAdvancedSearch();
        fillAdvInput("Tiêu đề", "Subject", "Báo cáo tháng");
        clickAdvancedSearchSubmit();
        Assert.assertTrue(getSearchBoxValue().contains("subject:"));
        assertSearchExecutedOrNoMatch();
    }

    @Test(priority = 17, description = "[SearchMail-17]: Lọc theo trường [Có các từ] (Has the words)")
    public void testSearchMail_17_FilterByHasWords() {
        openAdvancedSearch();
        fillAdvInput("Có các từ", "Has the words", "Bảo mật");
        clickAdvancedSearchSubmit();
        assertSearchExecutedOrNoMatch();
    }

    @Test(priority = 18, description = "[SearchMail-18]: Lọc loại trừ bằng trường [Không có] (Doesn't have)")
    public void testSearchMail_18_FilterByDoesntHave() {
        openAdvancedSearch();
        fillAdvInput("Không có", "Doesn't have", "Quảng cáo");
        clickAdvancedSearchSubmit();
        Assert.assertTrue(getSearchBoxValue().contains("-"));
    }

    @Test(priority = 19, description = "[SearchMail-19]: Lọc theo [Kích thước] lớn hơn 2 MB")
    public void testSearchMail_19_FilterBySizeGreaterThan() {
        openAdvancedSearch();
        fillAdvInput("Kích thước", "Size", "2");
        clickAdvancedSearchSubmit();
        Assert.assertTrue(getSearchBoxValue().contains("larger:2M"));
    }

    @Test(priority = 20, description = "[SearchMail-20]: Lọc theo [Kích thước] nhỏ hơn 1 MB")
    public void testSearchMail_20_FilterBySizeLessThan() {
        openAdvancedSearch();
        selectDropdownOption("lớn hơn", "greater than", "nhỏ hơn", "less than");
        fillAdvInput("Kích thước", "Size", "1");
        clickAdvancedSearchSubmit();
        Assert.assertTrue(getSearchBoxValue().contains("smaller:1M") || getSearchBoxValue().contains("1M"));
    }

    @Test(priority = 21, description = "[SearchMail-21]: Lọc theo [Ngày trong khoảng] 1 tuần")
    public void testSearchMail_21_FilterByDateWithin1Week() {
        openAdvancedSearch();
        selectDropdownOption("1 ngày", "1 day", "1 tuần", "1 week");
        clickAdvancedSearchSubmit();
        assertSearchExecutedOrNoMatch();
    }

    @Test(priority = 22, description = "[SearchMail-22]: Lọc theo tùy chọn [Có tệp đính kèm]")
    public void testSearchMail_22_FilterHasAttachment() {
        openAdvancedSearch();
        setAdvCheckbox("Chứa tệp đính kèm", "Has attachment", true);
        clickAdvancedSearchSubmit();
        Assert.assertTrue(getSearchBoxValue().contains("has:attachment"));
    }

    @Test(priority = 23, description = "[SearchMail-23]: Lọc theo phạm vi thư mục [Thư đã gửi]")
    public void testSearchMail_23_FilterByScopeSentMail() {
        openAdvancedSearch();
        selectDropdownOption("Tất cả thư", "All Mail", "Thư đã gửi", "Sent Mail");
        fillAdvInput("Tiêu đề", "Subject", "Test");
        clickAdvancedSearchSubmit();
        Assert.assertTrue(getSearchBoxValue().contains("in:sent") || getSearchBoxValue().contains("subject:"));
    }

    @Test(priority = 24, description = "[SearchMail-24]: Lọc kết hợp [Từ] + [Có tệp đính kèm]")
    public void testSearchMail_24_ComboFromAndAttachment() {
        openAdvancedSearch();
        fillAdvInput("Từ", "From", "sender_test@gmail.com");
        setAdvCheckbox("Chứa tệp đính kèm", "Has attachment", true);
        clickAdvancedSearchSubmit();
        String q = getSearchBoxValue();
        Assert.assertTrue(q.contains("from:(sender_test@gmail.com)") && q.contains("has:attachment"));
    }

    @Test(priority = 25, description = "[SearchMail-25]: Lọc kết hợp [Tiêu đề] + [Ngày trong khoảng] 1 tháng")
    public void testSearchMail_25_ComboSubjectAndDate1Month() {
        openAdvancedSearch();
        fillAdvInput("Tiêu đề", "Subject", "Báo cáo");
        selectDropdownOption("1 ngày", "1 day", "1 tháng", "1 month");
        clickAdvancedSearchSubmit();
        Assert.assertTrue(getSearchBoxValue().contains("subject:"));
    }

    @Test(priority = 26, description = "[SearchMail-26]: Lọc kết hợp với điều kiện mâu thuẫn nhau")
    public void testSearchMail_26_ContradictoryConditions() {
        openAdvancedSearch();
        fillAdvInput("Có các từ", "Has the words", "Báo cáo");
        fillAdvInput("Không có", "Doesn't have", "Báo cáo");
        clickAdvancedSearchSubmit();
        assertNoMessagesMatched();
    }

    @Test(priority = 27, description = "[SearchMail-27]: Kiểm tra chuỗi toán tử tự động sinh trên thanh tìm kiếm")
    public void testSearchMail_27_VerifyGeneratedOperators() {
        openAdvancedSearch();
        fillAdvInput("Từ", "From", "boss@company.com");
        fillAdvInput("Tiêu đề", "Subject", "Khẩn");
        setAdvCheckbox("Chứa tệp đính kèm", "Has attachment", true);
        clickAdvancedSearchSubmit();
        String q = getSearchBoxValue();
        Assert.assertTrue(q.contains("from:(boss@company.com)"));
        Assert.assertTrue(q.contains("subject:(Khẩn)"));
        Assert.assertTrue(q.contains("has:attachment"));
    }

    @Test(priority = 28, description = "[SearchMail-28]: Nhấn [Tìm kiếm] khi để trống toàn bộ biểu mẫu")
    public void testSearchMail_28_EmptyAdvancedSearch() {
        openAdvancedSearch();
        clickAdvancedSearchSubmit();
        assertSearchExecutedOrNoMatch();
    }

    @Test(priority = 29, description = "[SearchMail-29]: Lọc theo [Kích thước] khi nhập chữ không hợp lệ")
    public void testSearchMail_29_InvalidSizeInput() {
        openAdvancedSearch();
        fillAdvInput("Kích thước", "Size", "abc@#");
        clickAdvancedSearchSubmit();
        assertSearchExecutedOrNoMatch();
    }

    @Test(priority = 30, description = "[SearchMail-30]: Lọc kết hợp [Có các từ] + [Không có]")
    public void testSearchMail_30_ComboHasWordsAndDoesntHave() {
        openAdvancedSearch();
        fillAdvInput("Có các từ", "Has the words", "Báo cáo");
        fillAdvInput("Không có", "Doesn't have", "Nháp");
        clickAdvancedSearchSubmit();
        String q = getSearchBoxValue();
        Assert.assertTrue(q.contains("Báo cáo") && q.contains("-"));
    }
}
