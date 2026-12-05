import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [ManageLabels-21]: Tạo cấu trúc nhãn con lồng 3 cấp (Cha / Con / Cháu)
CustomKeywords.'com.group07.gmail.GmailKeywords.deleteLabelIfExists'('Module_A')
CustomKeywords.'com.group07.gmail.GmailKeywords.deleteLabelIfExists'('GiaiDoan_1')
CustomKeywords.'com.group07.gmail.GmailKeywords.ensureLabelExists'('DuAn_2026')
CustomKeywords.'com.group07.gmail.GmailKeywords.createLabel'('GiaiDoan_1', 'DuAn_2026')
CustomKeywords.'com.group07.gmail.GmailKeywords.createLabel'('Module_A', 'GiaiDoan_1')
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyLabelExists'('Module_A', 'Khong tao duoc nhan chau cap 3.')
