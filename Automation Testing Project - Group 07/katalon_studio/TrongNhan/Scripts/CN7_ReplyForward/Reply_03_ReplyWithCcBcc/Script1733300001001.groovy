import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [Reply-3]: Gửi thư trả lời có thêm người nhận CC và BCC
CustomKeywords.'com.group07.gmail.GmailKeywords.openFirstEmail'()
CustomKeywords.'com.group07.gmail.GmailKeywords.clickReply'()
CustomKeywords.'com.group07.gmail.GmailKeywords.addPrimaryRecipient'('Cc')
CustomKeywords.'com.group07.gmail.GmailKeywords.addSecondaryRecipient'('Bcc')
CustomKeywords.'com.group07.gmail.GmailKeywords.typeBody'('Gửi trả lời kèm theo CC và BCC.')
CustomKeywords.'com.group07.gmail.GmailKeywords.clickSend'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySentToast'()
