import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [ManageLabels-11]: Gán nhiều nhãn cùng lúc cho 1 email
CustomKeywords.'com.group07.gmail.GmailKeywords.ensureLabelExists'('Nhan_A')
CustomKeywords.'com.group07.gmail.GmailKeywords.ensureLabelExists'('Nhan_B')
CustomKeywords.'com.group07.gmail.GmailKeywords.selectTopEmails'(1)
CustomKeywords.'com.group07.gmail.GmailKeywords.applyTwoLabelsFromToolbar'('Nhan_A', 'Nhan_B')
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyMainListContainsLabel'('Nhan_A')
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyMainListContainsLabel'('Nhan_B')
