import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-25]: Lọc kết hợp [Tiêu đề] + [Ngày trong khoảng] 1 tháng
CustomKeywords.'com.group07.gmail.GmailKeywords.openAdvancedSearch'()
CustomKeywords.'com.group07.gmail.GmailKeywords.fillAdvancedInput'('Tiêu đề', 'Subject', 'Báo cáo')
CustomKeywords.'com.group07.gmail.GmailKeywords.selectAdvancedDropdownOption'('1 ngày', '1 day', '1 tháng', '1 month')
CustomKeywords.'com.group07.gmail.GmailKeywords.clickAdvancedSearchSubmit'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySearchBoxContains'('subject:')
