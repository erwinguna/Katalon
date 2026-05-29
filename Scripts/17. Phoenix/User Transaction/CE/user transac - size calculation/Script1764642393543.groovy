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

//WebUI.callTestCase(findTestCase('Test Cases/17. Phoenix/User Transaction/CE/user transac - basic information'), [('style_param') : style_param], FailureHandling.CONTINUE_ON_FAILURE)

//WebUI.callTestCase(findTestCase('Test Cases/17. Phoenix/User Transaction/user transac - Basic Information v2'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Size Calculation/input_Search_P1003_DYN_SEARCH'), 'RM.')

WebUI.sendKeys(findTestObject('Object Repository/Phoenix/Page_Size Calculation/input_Search_P1003_DYN_SEARCH'), Keys.chord(Keys.ENTER))
//
//WebUI.click(findTestObject('Object Repository/Phoenix/Page_Size Calculation/input_Report Size Calculation_select-all'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Size Calculation/span_Next'))

if (WebUI.waitForElementVisible(findTestObject('Object Repository/Phoenix/Page_Size Calculation/div_1 error has occurred'), 5, FailureHandling.CONTINUE_ON_FAILURE)) {
	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Size Calculation/input_Report Size Calculation_select-all'))
	
	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Size Calculation/span_Next'))
}