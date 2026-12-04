import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-14]: Lọc theo trường [Từ] với email không có thư
CustomKeywords.'com.group07.gmail.GmailKeywords.openAdvancedSearch'()
CustomKeywords.'com.group07.gmail.GmailKeywords.fillAdvancedInput'('Từ', 'From', 'no_one_999@gmail.com')
CustomKeywords.'com.group07.gmail.GmailKeywords.clickAdvancedSearchSubmit'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyNoMessagesMatched'()
