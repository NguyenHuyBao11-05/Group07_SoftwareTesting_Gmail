import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.SetupTestCase
import com.kms.katalon.core.annotation.TearDown
import com.kms.katalon.core.annotation.TearDownTestCase

@SetUp(skipped = false)
def setUp() {
    CustomKeywords.'com.group07.gmail.GmailKeywords.cleanupTestLabels'()
}

@TearDown(skipped = false)
def tearDown() {
    CustomKeywords.'com.group07.gmail.GmailKeywords.cleanupTestLabels'()
}

@SetupTestCase(skipped = true)
def setupTestCase() {
}

@TearDownTestCase(skipped = true)
def tearDownTestCase() {
}