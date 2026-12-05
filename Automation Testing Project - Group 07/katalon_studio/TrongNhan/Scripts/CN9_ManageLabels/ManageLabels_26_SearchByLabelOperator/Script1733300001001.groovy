import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [ManageLabels-26]: Tìm kiếm email theo cú pháp toán tử nhãn (label:)
CustomKeywords.'com.group07.gmail.GmailKeywords.ensureLabelExists'('Nhan_A')
CustomKeywords.'com.group07.gmail.GmailKeywords.searchQuery'('label:Nhan_A')
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySearchBoxContainsLabelIgnoreCase'('Nhan_A')
