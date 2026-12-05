import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [ManageLabels-2]: Tạo nhãn mới với tên hợp lệ (DuAn_2026)
CustomKeywords.'com.group07.gmail.GmailKeywords.deleteLabelIfExists'('DuAn_2026')
CustomKeywords.'com.group07.gmail.GmailKeywords.createLabel'('DuAn_2026', null)
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyLabelExists'('DuAn_2026', 'Nhan DuAn_2026 chua xuat hien o menu trai.')
