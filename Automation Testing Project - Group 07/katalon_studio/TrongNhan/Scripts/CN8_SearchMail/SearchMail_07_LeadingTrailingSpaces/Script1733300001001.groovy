import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-7]: Tìm kiếm từ khóa có khoảng trắng ở đầu và cuối
CustomKeywords.'com.group07.gmail.GmailKeywords.searchQuery'('   Hóa đơn   ')
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySearchExecutedOrNoMatch'()
