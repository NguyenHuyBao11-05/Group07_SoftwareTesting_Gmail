import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-23]: Lọc theo phạm vi thư mục [Thư đã gửi]
CustomKeywords.'com.group07.gmail.GmailKeywords.openAdvancedSearch'()
CustomKeywords.'com.group07.gmail.GmailKeywords.selectAdvancedDropdownOption'('Tất cả thư', 'All Mail', 'Thư đã gửi', 'Sent Mail')
CustomKeywords.'com.group07.gmail.GmailKeywords.fillAdvancedInput'('Tiêu đề', 'Subject', 'Test')
CustomKeywords.'com.group07.gmail.GmailKeywords.clickAdvancedSearchSubmit'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySearchBoxContainsAny'('in:sent', 'subject:')
