import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [Forward-6]: Xóa tệp đính kèm gốc trước khi Chuyển tiếp
CustomKeywords.'com.group07.gmail.GmailKeywords.openEmailMatchingQuery'('has:attachment')
CustomKeywords.'com.group07.gmail.GmailKeywords.clickForward'()
CustomKeywords.'com.group07.gmail.GmailKeywords.removeOriginalAttachment'()
CustomKeywords.'com.group07.gmail.GmailKeywords.addPrimaryRecipient'('To')
CustomKeywords.'com.group07.gmail.GmailKeywords.clickSend'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySentToast'()
