import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [ManageLabels-12]: Gán nhãn hàng loạt cho nhiều email cùng lúc
CustomKeywords.'com.group07.gmail.GmailKeywords.ensureLabelExists'('DuAn_CapNhat')
CustomKeywords.'com.group07.gmail.GmailKeywords.selectTopEmails'(3)
CustomKeywords.'com.group07.gmail.GmailKeywords.applyOneLabelFromToolbar'('DuAn_CapNhat')
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyMainListContainsLabel'('DuAn_CapNhat')
