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

List<Integer> RN = ['BB2605110028-U-1\n']

//RN.each({ def RND ->
	//================================= STOCK 1 ========================================251 '2571122' '210746'
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/02.user STOCK 1'), [('RN') : RN, ('username') : '210746'], FailureHandling.STOP_ON_FAILURE)
	
	//================================= STOCK 2 ========================================252	216160	217412
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/02.user STOCK 2'), [('RN') : RN, ('username') : '217412'], FailureHandling.STOP_ON_FAILURE)
		
	//================================= Pre Approval ======================================== 253	6741117
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/03.user PreApproval'), [('RN') : RN, ('username') : '6741117'], FailureHandling.STOP_ON_FAILURE)
	
	//================================= Approval 1 ======================================== 254		4021014
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/04.user Approval 1'), [('RN') : RN, ('username') : '4021014'], FailureHandling.STOP_ON_FAILURE)
	
	//================================= Approval 2 ========================================1220608 255
	WebUI.callTestCase(findTestCase('17. Phoenix/User Transaction/TRX/05.user Approval 2'), [('RN') : RN, ('username') : '1220608'], FailureHandling.STOP_ON_FAILURE)

//})
