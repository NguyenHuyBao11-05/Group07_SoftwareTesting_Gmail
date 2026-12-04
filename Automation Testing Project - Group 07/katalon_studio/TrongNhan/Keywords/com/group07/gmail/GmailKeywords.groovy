package com.group07.gmail

import com.kms.katalon.core.annotation.Keyword
import org.openqa.selenium.By

/**
 * Katalon Custom Keywords (@Keyword) cho Gmail Automation Suite (CN7, CN8, CN9).
 * Cho phep ca Manual View va Script View trong Katalon Studio goi truc tiep.
 * Truong Trong Nhan - 23130217 - Group 07.
 */
class GmailKeywords {

    @Keyword
    def pauseMs(long millis) {
        GmailHelper.pause(millis)
    }

    // ==================== CN7: REPLY / REPLY ALL / FORWARD ====================

    @Keyword
    def openInbox() {
        GmailHelper.openInbox()
    }

    @Keyword
    def openFirstEmail() {
        GmailHelper.openFirstEmail()
    }

    @Keyword
    def openEmailMatchingQuery(String query) {
        if (!GmailHelper.openEmailMatchingQuery(query)) {
            GmailHelper.openFirstEmail()
        }
    }

    @Keyword
    def clickReply() {
        GmailHelper.clickReply()
    }

    @Keyword
    def clickReplyAll() {
        GmailHelper.clickReplyAllOrFallback()
    }

    @Keyword
    def clickForward() {
        GmailHelper.clickForward()
    }

    @Keyword
    def verifyComposeBoxDisplayed() {
        GmailHelper.verifyComposeTextboxDisplayed("Khung soan thao tra loi/phan hoi khong hien thi.")
    }

    @Keyword
    def verifyForwardToFieldDisplayed() {
        GmailHelper.verifyForwardToFieldDisplayed()
    }

    @Keyword
    def typeBody(String text) {
        GmailHelper.typeBody(text)
    }

    @Keyword
    def typeLongBody5000Chars() {
        GmailHelper.typeLongBody()
    }

    @Keyword
    def addPrimaryRecipient(String field) {
        GmailHelper.addRecipient(field, GmailHelper.getPrimaryEmail())
    }

    @Keyword
    def addSecondaryRecipient(String field) {
        GmailHelper.addRecipient(field, GmailHelper.getSecondaryEmail())
    }

    @Keyword
    def addRecipient(String field, String email) {
        GmailHelper.addRecipient(field, email)
    }

    @Keyword
    def attachTestPdf() {
        GmailHelper.attachTestPdf()
    }

    @Keyword
    def editReplySubject(String newSubject) {
        GmailHelper.editReplySubject(newSubject)
    }

    @Keyword
    def removeToRecipientChips() {
        GmailHelper.expandReplyRecipientsIfCollapsed()
        GmailHelper.removeAnyRecipientChipsInCompose()
    }

    @Keyword
    def removeOneCcRecipient() {
        GmailHelper.removeOneCcChipOrSeed()
    }

    @Keyword
    def discardDraftAndVerifyClosed() {
        GmailHelper.discardDraftIfPresent()
        GmailHelper.verifyComposeBoxClosed()
    }

    @Keyword
    def insertLinkInCompose(String linkText, String url) {
        GmailHelper.insertLinkInCompose(linkText, url)
    }

    @Keyword
    def removeOriginalAttachment() {
        GmailHelper.removeAttachmentInForward()
    }

    @Keyword
    def clickSend() {
        GmailHelper.clickSend()
    }

    @Keyword
    def verifySentToast() {
        GmailHelper.verifySentToast()
    }

    @Keyword
    def verifyEmptyContentSentOrAlert() {
        GmailHelper.verifyEmptyContentConfirmationOrSent()
    }

    @Keyword
    def verifyRecipientRequiredDialog() {
        GmailHelper.assertRecipientRequiredDialog()
    }

    // ==================== CN8: SEARCH MAIL ====================

    @Keyword
    def verifySearchBarAndOptions() {
        GmailHelper.verifySearchBarAndOptionsDisplayed()
    }

    @Keyword
    def clearSearchBox() {
        GmailHelper.clearSearch()
    }

    @Keyword
    def typeSearchKeyword(String keyword) {
        GmailHelper.typeInSearchInput(keyword)
    }

    @Keyword
    def verifyAutoSuggestOrSearchText(String keyword) {
        GmailHelper.verifyAutoSuggestOrValue(keyword)
    }

    @Keyword
    def searchQuery(String query) {
        GmailHelper.searchQuery(query)
    }

    @Keyword
    def verifySearchExecutedOrNoMatch() {
        GmailHelper.assertSearchExecutedOrNoMatch()
    }

    @Keyword
    def verifyNoMessagesMatched() {
        GmailHelper.assertNoMessagesMatched()
    }

    @Keyword
    def verifyCaseInsensitiveSearch(String upperKw, String lowerKw) {
        GmailHelper.verifyCaseInsensitiveSearch(upperKw, lowerKw)
    }

    @Keyword
    def verifyMainListVisible() {
        GmailHelper.assertTrue(GmailHelper.isVisibleNow(By.xpath("//div[@role='main']")), "Danh sach thu chinh khong hien thi.")
    }

    @Keyword
    def verifySearchBoxEmpty() {
        GmailHelper.assertEquals(GmailHelper.getSearchBoxValue(), "", "O tim kiem chua duoc xoa trang.")
    }

    @Keyword
    def openAdvancedSearch() {
        GmailHelper.openAdvancedSearch()
    }

    @Keyword
    def verifyAdvancedSearchHasWordsFieldVisible() {
        GmailHelper.assertTrue(GmailHelper.isVisibleNow(By.xpath("//*[contains(normalize-space(.),'Có các từ') or contains(normalize-space(.),'Has the words')]")),
                "Bieu mau Tim kiem nang cao khong hien thi truong [Co cac tu].")
    }

    @Keyword
    def verifyAdvancedSearchDefaultValues() {
        GmailHelper.assertTrue(GmailHelper.isVisibleNow(By.xpath("//*[contains(text(),'lớn hơn') or contains(text(),'greater than')]")),
                "Khong thay gia tri mac dinh [lon hon].")
        GmailHelper.assertTrue(GmailHelper.isVisibleNow(By.xpath("//*[contains(text(),'1 ngày') or contains(text(),'1 day')]")),
                "Khong thay gia tri mac dinh [1 ngay].")
        GmailHelper.assertTrue(GmailHelper.isVisibleNow(By.xpath("//*[contains(text(),'Tất cả thư') or contains(text(),'All Mail')]")),
                "Khong thay gia tri mac dinh [Tat ca thu].")
    }

    @Keyword
    def fillAdvancedInput(String vnLabel, String enLabel, String value) {
        GmailHelper.fillAdvInput(vnLabel, enLabel, value)
    }

    @Keyword
    def setAdvancedCheckbox(String vnLabel, String enLabel, boolean checked) {
        GmailHelper.setAdvCheckbox(vnLabel, enLabel, checked)
    }

    @Keyword
    def selectAdvancedDropdownOption(String vnTrigger, String enTrigger, String vnOpt, String enOpt) {
        GmailHelper.selectDropdownOption(vnTrigger, enTrigger, vnOpt, enOpt)
    }

    @Keyword
    def clickAdvancedSearchSubmit() {
        GmailHelper.clickAdvancedSearchSubmit()
    }

    @Keyword
    def verifySearchBoxContains(String expectedSubstring) {
        GmailHelper.verifySearchBoxContains(expectedSubstring)
    }

    @Keyword
    def verifySearchBoxContainsTwo(String expectedA, String expectedB) {
        GmailHelper.verifySearchBoxContains(expectedA, expectedB)
    }

    @Keyword
    def verifySearchBoxContainsThree(String expectedA, String expectedB, String expectedC) {
        GmailHelper.verifySearchBoxContains(expectedA, expectedB, expectedC)
    }

    @Keyword
    def verifySearchBoxContainsAny(String optA, String optB) {
        GmailHelper.verifySearchBoxContainsAny(optA, optB)
    }

    // ==================== CN9: MANAGE LABELS ====================

    @Keyword
    def openNewLabelDialogAndVerify() {
        GmailHelper.openCreateLabelDialog()
        GmailHelper.assertTrue(GmailHelper.isDialogElementVisibleNow(By.xpath("//div[@role='dialog' or @role='alertdialog']//input[@type='text']")),
                "Hop thoai tao Nhan moi khong hien thi.")
        GmailHelper.dismissAlertDialogIfPresent()
    }

    @Keyword
    def deleteLabelIfExists(String labelName) {
        GmailHelper.deleteLabelIfExists(labelName)
    }

    @Keyword
    def createLabel(String labelName, String parentName) {
        GmailHelper.createLabel(labelName, parentName)
    }

    @Keyword
    def ensureLabelExists(String labelName) {
        GmailHelper.ensureLabelExists(labelName)
    }

    @Keyword
    def verifyLabelExists(String labelName, String errorMsg) {
        GmailHelper.assertNotNull(GmailHelper.findLabelRow(labelName), errorMsg)
    }

    @Keyword
    def verifyLabelDeleted(String labelName, String errorMsg) {
        GmailHelper.assertNull(GmailHelper.findLabelRow(labelName), errorMsg)
    }

    @Keyword
    def verifyEmptyLabelNameBlocked() {
        GmailHelper.verifyEmptyLabelNameBlocked()
    }

    @Keyword
    def verifyDuplicateLabelError(String labelName) {
        GmailHelper.verifyDuplicateLabelError(labelName)
    }

    @Keyword
    def cancelCreateLabel(String tempName) {
        GmailHelper.cancelCreateLabelAndVerifyAbsent(tempName)
    }

    @Keyword
    def renameLabel(String oldName, String newName) {
        GmailHelper.renameLabel(oldName, newName)
    }

    @Keyword
    def changeLabelColor(String labelName) {
        GmailHelper.changeLabelColor(labelName)
    }

    @Keyword
    def hideLabelAndRestore(String labelName) {
        GmailHelper.hideLabelAndRestoreVisibility(labelName)
    }

    @Keyword
    def selectTopEmails(int count) {
        GmailHelper.selectTopEmails(count)
    }

    @Keyword
    def applyOneLabelFromToolbar(String labelName) {
        GmailHelper.applyLabelFromToolbar(labelName)
    }

    @Keyword
    def applyTwoLabelsFromToolbar(String labelA, String labelB) {
        GmailHelper.applyLabelFromToolbar(labelA, labelB)
    }

    @Keyword
    def verifyMainListContainsLabel(String labelName) {
        GmailHelper.assertTrue(GmailHelper.isVisibleNow(By.xpath("//div[@role='main']//*[contains(.,'" + labelName + "')]")),
                "Khong thay nhan [" + labelName + "] hien thi tren danh sach thu.")
    }

    @Keyword
    def removeLabelFromEmail(String labelName) {
        GmailHelper.removeLabelFromEmail(labelName)
    }

    @Keyword
    def filterByClickingLabel(String labelName) {
        GmailHelper.filterByClickingLabel(labelName)
    }

    @Keyword
    def cancelDeleteLabel(String labelName) {
        GmailHelper.cancelDeleteLabelAndVerifyExists(labelName)
    }

    @Keyword
    def createLabelFromToolbar(String labelName) {
        GmailHelper.createLabelFromToolbar(labelName)
    }

    @Keyword
    def verifyLabelNameLengthBoundary() {
        GmailHelper.verifyLabelNameLengthBoundary()
    }

    @Keyword
    def addCustomLabelColor(String labelName) {
        GmailHelper.addCustomLabelColor(labelName)
    }

    @Keyword
    def removeLabelColor(String labelName) {
        GmailHelper.removeLabelColor(labelName)
    }

    @Keyword
    def dragAndDropFirstEmailToLabel(String labelName) {
        GmailHelper.dragAndDropFirstEmailToLabel(labelName)
    }

    @Keyword
    def moveFirstEmailToLabel(String labelName) {
        GmailHelper.moveFirstEmailToLabel(labelName)
    }

    @Keyword
    def verifySearchBoxContainsLabelIgnoreCase(String labelName) {
        String qVal = GmailHelper.getSearchInput().getAttribute("value")
        GmailHelper.assertTrue(qVal != null && qVal.toLowerCase().contains(("label:" + labelName).toLowerCase()),
                "O tim kiem [" + qVal + "] khong chua cu phap label:" + labelName)
    }

    @Keyword
    def cleanupTestLabels() {
        GmailHelper.cleanupTestLabels()
    }
}
