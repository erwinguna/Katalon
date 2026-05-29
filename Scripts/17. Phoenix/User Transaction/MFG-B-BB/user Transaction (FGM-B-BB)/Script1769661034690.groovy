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

//String RN = 'BM2601280061-B\n'
List<Integer> RN = ['BB2602230014-B\n',	'BB2602230015-B\n',	'BB2602230029-B\n',	'BB2602230001-B\n',	'BB2602230016-B\n']

//RN.each({ def RND ->
	//================================= YIELD ========================================207	32709
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/01.user YIELD'), [('RN') : RN, ('username') : '32709'], FailureHandling.STOP_ON_FAILURE)
	
	//================================= STOCK 1 ========================================240		105244
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/02.user STOCK 1'), [('RN') : RN, ('username') : '105244'], FailureHandling.STOP_ON_FAILURE)
	
	//================================= STOCK 2 ========================================242		40916
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/02.user STOCK 2'), [('RN') : RN, ('username') : '40916'], FailureHandling.STOP_ON_FAILURE)
	
	//================================= STOCK 3 ========================================241		6100924
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/02.user STOCK 3'), [('RN') : RN, ('username') : '6100924'], FailureHandling.STOP_ON_FAILURE)
	
	//================================= Pre Approval ========================================227	6741117
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/03.user PreApproval'), [('RN') : RN, ('username') : '6741117'], FailureHandling.STOP_ON_FAILURE)
	
	//================================= Approval 1 ========================================243 		4021014
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/04.user Approval 1'), [('RN') : RN, ('username') : '4021014'], FailureHandling.STOP_ON_FAILURE)
	
	//================================= Approval 2 ======================================== 244		1220608	
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/05.user Approval 2'), [('RN') : RN, ('username') : '1220608'], FailureHandling.STOP_ON_FAILURE)

//})
