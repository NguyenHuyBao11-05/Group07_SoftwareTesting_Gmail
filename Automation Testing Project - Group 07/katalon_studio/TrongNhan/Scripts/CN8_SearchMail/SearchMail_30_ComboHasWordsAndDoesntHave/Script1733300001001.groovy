import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [SearchMail-30]: Lọc kết hợp [Có các từ] + [Không có]
CustomKeywords.'com.group07.gmail.GmailKeywords.openAdvancedSearch'()
CustomKeywords.'com.group07.gmail.GmailKeywords.fillAdvancedInput'('Có các từ', 'Has the words', 'Báo cáo')
CustomKeywords.'com.group07.gmail.GmailKeywords.fillAdvancedInput'('Không có', 'Doesn\'t have', 'Nháp')
CustomKeywords.'com.group07.gmail.GmailKeywords.clickAdvancedSearchSubmit'()
CustomKeywords.'com.group07.gmail.GmailKeywords.verifySearchBoxContainsTwo'('Báo cáo', '-')
