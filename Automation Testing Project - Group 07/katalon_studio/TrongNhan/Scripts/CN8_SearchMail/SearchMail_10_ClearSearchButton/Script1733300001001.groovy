import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-10]: Xóa nhanh từ khóa tìm kiếm bằng nút [X]
CustomKeywords.'com.group07.gmail.GmailKeywords.openInbox'()
CustomKeywords.'com.group07.gmail.GmailKeywords.typeSearchKeyword'('Báo cáo')
CustomKeywords.'com.group07.gmail.GmailKeywords.pauseMs'(500)
CustomKeywords.'com.group07.gmail.GmailKeywords.clearSearchBox'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySearchBoxEmpty'()
