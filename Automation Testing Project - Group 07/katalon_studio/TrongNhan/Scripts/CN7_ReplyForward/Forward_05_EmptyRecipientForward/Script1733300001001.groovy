import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [Forward-5]: Nhấn [Gửi] chuyển tiếp khi bỏ trống ô [Đến]
CustomKeywords.'com.group07.gmail.GmailKeywords.openFirstEmail'()
CustomKeywords.'com.group07.gmail.GmailKeywords.clickForward'()
CustomKeywords.'com.group07.gmail.GmailKeywords.clickSend'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyRecipientRequiredDialog'()
