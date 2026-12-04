import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [Reply-1]: Kiểm tra hiển thị khung Trả lời (Reply)
CustomKeywords.'com.group07.gmail.GmailKeywords.openFirstEmail'()
CustomKeywords.'com.group07.gmail.GmailKeywords.clickReply'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyComposeBoxDisplayed'()
