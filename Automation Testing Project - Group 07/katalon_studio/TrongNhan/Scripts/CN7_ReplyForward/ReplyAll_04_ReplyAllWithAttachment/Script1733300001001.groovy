import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [ReplyAll-4]: Trả lời tất cả có đính kèm tệp từ máy tính (tailieu.pdf)
CustomKeywords.'com.group07.gmail.GmailKeywords.openFirstEmail'()
CustomKeywords.'com.group07.gmail.GmailKeywords.clickReplyAll'()
CustomKeywords.'com.group07.gmail.GmailKeywords.attachTestPdf'()
CustomKeywords.'com.group07.gmail.GmailKeywords.typeBody'('Gửi trả lời tất cả kèm tệp đính kèm.')
CustomKeywords.'com.group07.gmail.GmailKeywords.clickSend'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySentToast'()
