import com.group07.gmail.GmailHelper
import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.annotation.AfterTestSuite
import com.kms.katalon.core.annotation.BeforeTestCase
import com.kms.katalon.core.annotation.BeforeTestSuite
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.context.TestSuiteContext

class GmailTestListener {

    @BeforeTestSuite
    def beforeTestSuite(TestSuiteContext testSuiteContext) {
        GmailHelper.ensureReadyForTest()
    }

    @BeforeTestCase
    def beforeTestCase(TestCaseContext testCaseContext) {
        GmailHelper.ensureReadyForTest()
    }

    @AfterTestCase
    def afterTestCase(TestCaseContext testCaseContext) {
        String status = testCaseContext.getTestCaseStatus()
        String name = GmailHelper.shortCaseName(testCaseContext.getTestCaseId())
        if ("FAILED".equalsIgnoreCase(status) || "ERROR".equalsIgnoreCase(status)) {
            GmailHelper.captureScreenshot("FAIL_" + name)
        } else if ("PASSED".equalsIgnoreCase(status)) {
            GmailHelper.captureScreenshot("PASS_" + name)
        }
        GmailHelper.cleanupAfterTestCase()
    }

    @AfterTestSuite
    def afterTestSuite(TestSuiteContext testSuiteContext) {
        GmailHelper.tearDownIfNotDebugBrowser()
    }
}
