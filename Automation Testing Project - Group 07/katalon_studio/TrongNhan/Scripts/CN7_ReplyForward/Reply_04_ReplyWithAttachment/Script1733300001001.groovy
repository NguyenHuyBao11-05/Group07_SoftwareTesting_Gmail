import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [Reply-4]: Gửi thư trả lời có đính kèm tệp từ máy tính (tailieu.pdf)
CustomKeywords.'com.group07.gmail.GmailKeywords.openFirstEmail'()
CustomKeywords.'com.group07.gmail.GmailKeywords.clickReply'()
CustomKeywords.'com.group07.gmail.GmailKeywords.attachTestPdf'()
CustomKeywords.'com.group07.gmail.GmailKeywords.typeBody'('Đính kèm tệp tài liệu PDF phản hồi.')
CustomKeywords.'com.group07.gmail.GmailKeywords.clickSend'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySentToast'()
