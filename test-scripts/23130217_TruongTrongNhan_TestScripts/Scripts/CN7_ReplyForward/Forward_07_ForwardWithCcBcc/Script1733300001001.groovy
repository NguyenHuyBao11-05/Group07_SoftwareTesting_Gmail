import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [Forward-7]: Chuyển tiếp thư có thêm người nhận CC và BCC
CustomKeywords.'com.group07.gmail.GmailKeywords.openFirstEmail'()
CustomKeywords.'com.group07.gmail.GmailKeywords.clickForward'()
CustomKeywords.'com.group07.gmail.GmailKeywords.addPrimaryRecipient'('To')
CustomKeywords.'com.group07.gmail.GmailKeywords.addSecondaryRecipient'('Cc')
CustomKeywords.'com.group07.gmail.GmailKeywords.addPrimaryRecipient'('Bcc')
CustomKeywords.'com.group07.gmail.GmailKeywords.typeBody'('Chuyển tiếp kèm CC và BCC.')
CustomKeywords.'com.group07.gmail.GmailKeywords.clickSend'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySentToast'()
