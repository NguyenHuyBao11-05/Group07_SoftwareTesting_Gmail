import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-4]: Tìm kiếm với từ khóa hợp lệ trong Nội dung
CustomKeywords.'com.group07.gmail.GmailKeywords.searchQuery'('MeetingLink2026')
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySearchExecutedOrNoMatch'()
