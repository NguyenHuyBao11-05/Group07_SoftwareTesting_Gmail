import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-28]: Nhấn [Tìm kiếm] khi để trống toàn bộ biểu mẫu
CustomKeywords.'com.group07.gmail.GmailKeywords.openAdvancedSearch'()
CustomKeywords.'com.group07.gmail.GmailKeywords.clickAdvancedSearchSubmit'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySearchExecutedOrNoMatch'()
