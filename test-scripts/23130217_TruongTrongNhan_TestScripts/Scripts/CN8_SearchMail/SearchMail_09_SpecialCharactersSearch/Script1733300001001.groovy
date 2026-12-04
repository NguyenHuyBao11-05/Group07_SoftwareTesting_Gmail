import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-9]: Tìm kiếm với chuỗi ký tự đặc biệt
CustomKeywords.'com.group07.gmail.GmailKeywords.searchQuery'('!@#$%^&*()')
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySearchExecutedOrNoMatch'()
