import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-3]: Tìm kiếm với từ khóa hợp lệ trong Tiêu đề
CustomKeywords.'com.group07.gmail.GmailKeywords.searchQuery'('Kế hoạch dự án')
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySearchExecutedOrNoMatch'()
