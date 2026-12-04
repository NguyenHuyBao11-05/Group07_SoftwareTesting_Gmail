import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-2]: Kiểm tra danh sách gợi ý khi gõ từ khóa
CustomKeywords.'com.group07.gmail.GmailKeywords.openInbox'()
CustomKeywords.'com.group07.gmail.GmailKeywords.pauseMs'(600)
CustomKeywords.'com.group07.gmail.GmailKeywords.clearSearchBox'()
CustomKeywords.'com.group07.gmail.GmailKeywords.typeSearchKeyword'('Báo cáo')
CustomKeywords.'com.group07.gmail.GmailKeywords.pauseMs'(1000)
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyAutoSuggestOrSearchText'('Báo cáo')
