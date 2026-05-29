import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import java.time.LocalDate as LocalDate
import java.time.format.DateTimeFormatter as DateTimeFormatter
import java.util.Collections as Collections

List<Integer> RN = ['BM2604100014-U\n',	'BM2604100012-U\n',	'BM2604100002-U\n',]

//RN.each({ def RND ->
	//================================= Pre Approval ========================================217
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/03.user PreApproval'), [('RN') : RN, ('username') : '2830523'], FailureHandling.STOP_ON_FAILURE)
	WebUI.delay(3)
	//================================= Approval 1 ======================================== 218 3640114
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/04.user Approval 1'), [('RN') : RN, ('username') : '3640114'], FailureHandling.STOP_ON_FAILURE)
	WebUI.delay(3)
	//================================= Approval 2 ========================================1220608	 219
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/05.user Approval 2'), [('RN') : RN, ('username') : '1220608'], FailureHandling.STOP_ON_FAILURE)
	WebUI.delay(3)
//})
