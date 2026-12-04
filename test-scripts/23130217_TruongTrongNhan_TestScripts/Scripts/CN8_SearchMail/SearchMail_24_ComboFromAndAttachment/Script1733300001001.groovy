import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-24]: Lọc kết hợp [Từ] + [Có tệp đính kèm]
CustomKeywords.'com.group07.gmail.GmailKeywords.openAdvancedSearch'()
CustomKeywords.'com.group07.gmail.GmailKeywords.fillAdvancedInput'('Từ', 'From', 'sender_test@gmail.com')
CustomKeywords.'com.group07.gmail.GmailKeywords.setAdvancedCheckbox'('Chứa tệp đính kèm', 'Has attachment', true)
CustomKeywords.'com.group07.gmail.GmailKeywords.clickAdvancedSearchSubmit'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySearchBoxContainsTwo'('from:(sender_test@gmail.com)', 'has:attachment')
