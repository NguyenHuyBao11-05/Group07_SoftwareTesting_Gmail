import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-5]: Tìm kiếm với từ khóa không tồn tại
CustomKeywords.'com.group07.gmail.GmailKeywords.searchQuery'('xyz_khong_ton_tai_99999')
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyNoMessagesMatched'()
