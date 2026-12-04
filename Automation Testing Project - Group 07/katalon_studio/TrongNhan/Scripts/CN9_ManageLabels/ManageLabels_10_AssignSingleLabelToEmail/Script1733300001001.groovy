import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [ManageLabels-10]: Gán 1 nhãn cho email đơn lẻ
CustomKeywords.'com.group07.gmail.GmailKeywords.ensureLabelExists'('DuAn_CapNhat')
CustomKeywords.'com.group07.gmail.GmailKeywords.selectTopEmails'(1)
CustomKeywords.'com.group07.gmail.GmailKeywords.applyOneLabelFromToolbar'('DuAn_CapNhat')
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyMainListContainsLabel'('DuAn_CapNhat')
