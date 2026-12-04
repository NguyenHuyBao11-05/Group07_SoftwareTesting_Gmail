import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [ManageLabels-3]: Tạo nhãn con lồng bên dưới nhãn cha (GiaiDoan_1)
CustomKeywords.'com.group07.gmail.GmailKeywords.ensureLabelExists'('DuAn_2026')
CustomKeywords.'com.group07.gmail.GmailKeywords.deleteLabelIfExists'('GiaiDoan_1')
CustomKeywords.'com.group07.gmail.GmailKeywords.createLabel'('GiaiDoan_1', 'DuAn_2026')
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyLabelExists'('GiaiDoan_1', 'Nhan con GiaiDoan_1 chua duoc tao.')
