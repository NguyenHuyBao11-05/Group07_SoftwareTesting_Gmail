import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [ManageLabels-18]: Tạo nhãn với tên chứa ký tự tiếng Việt có dấu
CustomKeywords.'com.group07.gmail.GmailKeywords.deleteLabelIfExists'('Tài liệu Dự án 2026')
CustomKeywords.'com.group07.gmail.GmailKeywords.createLabel'('Tài liệu Dự án 2026', null)
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyLabelExists'('Tài liệu Dự án 2026', 'Khong tao duoc nhan tieng Viet.')
