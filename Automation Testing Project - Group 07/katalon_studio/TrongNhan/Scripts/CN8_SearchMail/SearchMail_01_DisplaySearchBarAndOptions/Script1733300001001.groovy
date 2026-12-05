import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-1]: Kiểm tra hiển thị thanh tìm kiếm và nút tùy chọn
CustomKeywords.'com.group07.gmail.GmailKeywords.openInbox'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySearchBarAndOptions'()
