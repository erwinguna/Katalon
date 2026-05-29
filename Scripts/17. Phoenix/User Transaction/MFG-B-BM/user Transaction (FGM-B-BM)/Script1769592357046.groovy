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

List<Integer> RN = ['BB2605280036-B\n','BM2605280031-B\n']

//RN.each({ def RND ->
	//================================= YIELD ======================================== 204	32709
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/01.user YIELD'), [('RN') : RN, ('username') : '32709'], FailureHandling.STOP_ON_FAILURE)
	WebUI.delay(3)
	//================================= STOCK 1 ========================================224		105244
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/02.user STOCK 1'), [('RN') : RN, ('username') : '105244'], FailureHandling.STOP_ON_FAILURE)
	WebUI.delay(3)
	//================================= STOCK 2 ========================================214 	40916
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/02.user STOCK 2'), [('RN') : RN, ('username') : '40916'], FailureHandling.STOP_ON_FAILURE)
	WebUI.delay(3)
	//================================= STOCK 3 ======================================== 213	6100924
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/02.user STOCK 3'), [('RN') : RN, ('username') : '6100924'], FailureHandling.STOP_ON_FAILURE)
	WebUI.delay(3)
	//================================= Pre Approval ========================================205	2830523
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/03.user PreApproval'), [('RN') : RN, ('username') : '2830523'], FailureHandling.STOP_ON_FAILURE)
	WebUI.delay(3)
	//================================= Approval 1 ======================================== 206		4021014
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/04.user Approval 1'), [('RN') : RN, ('username') : '4021014'], FailureHandling.STOP_ON_FAILURE)
	WebUI.delay(3)
	//================================= Approval 2 ======================================== 1220608 233
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/05.user Approval 2'), [('RN') : RN, ('username') : '1220608'], FailureHandling.STOP_ON_FAILURE)
	WebUI.delay(3)
//})
