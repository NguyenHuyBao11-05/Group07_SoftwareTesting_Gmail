import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-8]: Tìm kiếm khi chỉ nhập khoảng trắng (Space)
CustomKeywords.'com.group07.gmail.GmailKeywords.searchQuery'('     ')
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyMainListVisible'()
