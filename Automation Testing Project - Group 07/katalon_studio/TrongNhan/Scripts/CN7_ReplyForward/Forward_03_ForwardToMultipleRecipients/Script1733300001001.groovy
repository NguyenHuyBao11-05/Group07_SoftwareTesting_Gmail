import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [Forward-3]: Chuyển tiếp thư đến nhiều người nhận cùng lúc
CustomKeywords.'com.group07.gmail.GmailKeywords.openFirstEmail'()
CustomKeywords.'com.group07.gmail.GmailKeywords.clickForward'()
CustomKeywords.'com.group07.gmail.GmailKeywords.addPrimaryRecipient'('To')
CustomKeywords.'com.group07.gmail.GmailKeywords.addSecondaryRecipient'('To')
CustomKeywords.'com.group07.gmail.GmailKeywords.clickSend'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySentToast'()
