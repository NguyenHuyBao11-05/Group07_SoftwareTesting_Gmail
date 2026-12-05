import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-27]: Kiểm tra chuỗi toán tử tự động sinh trên thanh tìm kiếm
CustomKeywords.'com.group07.gmail.GmailKeywords.openAdvancedSearch'()
CustomKeywords.'com.group07.gmail.GmailKeywords.fillAdvancedInput'('Từ', 'From', 'boss@company.com')
CustomKeywords.'com.group07.gmail.GmailKeywords.fillAdvancedInput'('Tiêu đề', 'Subject', 'Khẩn')
CustomKeywords.'com.group07.gmail.GmailKeywords.setAdvancedCheckbox'('Chứa tệp đính kèm', 'Has attachment', true)
CustomKeywords.'com.group07.gmail.GmailKeywords.clickAdvancedSearchSubmit'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySearchBoxContainsThree'('from:(boss@company.com)', 'subject:(Khẩn)', 'has:attachment')
