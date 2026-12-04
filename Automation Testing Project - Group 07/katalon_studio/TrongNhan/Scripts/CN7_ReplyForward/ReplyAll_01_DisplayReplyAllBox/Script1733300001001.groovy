import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [ReplyAll-1]: Kiểm tra hiển thị khung Trả lời tất cả (Reply All)
CustomKeywords.'com.group07.gmail.GmailKeywords.openFirstEmail'()
CustomKeywords.'com.group07.gmail.GmailKeywords.clickReplyAll'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyComposeBoxDisplayed'()
