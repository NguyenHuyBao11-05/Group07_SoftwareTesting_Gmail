import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [Reply-7]: Hủy bỏ thư nháp đang trả lời
CustomKeywords.'com.group07.gmail.GmailKeywords.openFirstEmail'()
CustomKeywords.'com.group07.gmail.GmailKeywords.clickReply'()
CustomKeywords.'com.group07.gmail.GmailKeywords.typeBody'('Nội dung nháp chuẩn bị hủy')
CustomKeywords.'com.group07.gmail.GmailKeywords.discardDraftAndVerifyClosed'()
