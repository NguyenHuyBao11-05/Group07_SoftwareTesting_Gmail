import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [ManageLabels-27]: Xóa nhãn cha đang chứa nhãn con bên trong (Kiểm chứng DEF_23130217_09)
CustomKeywords.'com.group07.gmail.GmailKeywords.deleteLabelIfExists'('GiaiDoan_1')
CustomKeywords.'com.group07.gmail.GmailKeywords.ensureLabelExists'('DuAn_2026')
CustomKeywords.'com.group07.gmail.GmailKeywords.createLabel'('GiaiDoan_1', 'DuAn_2026')
CustomKeywords.'com.group07.gmail.GmailKeywords.deleteLabelIfExists'('DuAn_2026')
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyLabelDeleted'('DuAn_2026', 'Nhan cha DuAn_2026 phai bi xoa thanh cong.')
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyLabelExists'('GiaiDoan_1', 'DEF_23130217_09: Khi xoa nhan cha DuAn_2026, Gmail xoa day chuyen nhan con GiaiDoan_1 thay vi dua ra cap goc.')
