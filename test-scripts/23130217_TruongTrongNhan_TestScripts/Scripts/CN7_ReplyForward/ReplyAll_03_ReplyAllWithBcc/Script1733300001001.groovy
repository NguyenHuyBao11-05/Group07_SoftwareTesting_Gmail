import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [ReplyAll-3]: Trả lời tất cả có thêm người nhận Bcc
CustomKeywords.'com.group07.gmail.GmailKeywords.openFirstEmail'()
CustomKeywords.'com.group07.gmail.GmailKeywords.clickReplyAll'()
CustomKeywords.'com.group07.gmail.GmailKeywords.addSecondaryRecipient'('Bcc')
CustomKeywords.'com.group07.gmail.GmailKeywords.typeBody'('Phản hồi tất cả kèm theo người nhận Bcc.')
CustomKeywords.'com.group07.gmail.GmailKeywords.clickSend'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySentToast'()
