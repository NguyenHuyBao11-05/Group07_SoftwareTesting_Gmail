import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// [ManageLabels-19]: Tạo nhãn chứa ký tự đặc biệt hợp lệ và emoji
CustomKeywords.'com.group07.gmail.GmailKeywords.deleteLabelIfExists'('[KHẨN] - Dự án ⭐')
CustomKeywords.'com.group07.gmail.GmailKeywords.createLabel'('[KHẨN] - Dự án ⭐', null)
CustomKeywords.'com.group07.gmail.GmailKeywords.verifyLabelExists'('[KHẨN] - Dự án ⭐', 'Khong tao duoc nhan co ky tu dac biet/emoji.')
