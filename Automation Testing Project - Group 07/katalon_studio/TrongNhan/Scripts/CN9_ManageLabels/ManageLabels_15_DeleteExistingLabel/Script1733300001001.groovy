import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [ManageLabels-15]: Xóa một nhãn đang tồn tại
CustomKeywords.'com.group07.gmail.GmailKeywords.ensureLabelExists'('DuAn_CapNhat')
CustomKeywords.'com.group07.gmail.GmailKeywords.deleteLabelIfExists'('DuAn_CapNhat')
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyLabelDeleted'('DuAn_CapNhat', 'Nhan DuAn_CapNhat van con ton tai sau khi xoa.')
