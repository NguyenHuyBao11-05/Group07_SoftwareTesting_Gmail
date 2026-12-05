import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [ReplyAll-5]: Gỡ một người nhận khỏi mục [Cc] trước khi gửi Trả lời tất cả
CustomKeywords.'com.group07.gmail.GmailKeywords.openFirstEmail'()
CustomKeywords.'com.group07.gmail.GmailKeywords.clickReplyAll'()
CustomKeywords.'com.group07.gmail.GmailKeywords.removeOneCcRecipient'()
CustomKeywords.'com.group07.gmail.GmailKeywords.typeBody'('Phản hồi sau khi gỡ bớt 1 người nhận khỏi mục Cc.')
CustomKeywords.'com.group07.gmail.GmailKeywords.clickSend'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySentToast'()
