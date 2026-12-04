import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [Forward-8]: Chỉnh sửa nội dung trước khi chuyển tiếp thư
CustomKeywords.'com.group07.gmail.GmailKeywords.openFirstEmail'()
CustomKeywords.'com.group07.gmail.GmailKeywords.clickForward'()
CustomKeywords.'com.group07.gmail.GmailKeywords.addPrimaryRecipient'('To')
CustomKeywords.'com.group07.gmail.GmailKeywords.typeBody'('Nhờ bạn xem giúp nội dung bên dưới nhé!')
CustomKeywords.'com.group07.gmail.GmailKeywords.clickSend'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySentToast'()
