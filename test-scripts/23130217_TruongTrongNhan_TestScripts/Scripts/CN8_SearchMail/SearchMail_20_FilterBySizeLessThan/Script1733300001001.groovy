import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-20]: Lọc theo [Kích thước] nhỏ hơn 1 MB
CustomKeywords.'com.group07.gmail.GmailKeywords.openAdvancedSearch'()
CustomKeywords.'com.group07.gmail.GmailKeywords.selectAdvancedDropdownOption'('lớn hơn', 'greater than', 'nhỏ hơn', 'less than')
CustomKeywords.'com.group07.gmail.GmailKeywords.fillAdvancedInput'('Kích thước', 'Size', '1')
CustomKeywords.'com.group07.gmail.GmailKeywords.clickAdvancedSearchSubmit'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySearchBoxContainsAny'('smaller:1M', '1M')
