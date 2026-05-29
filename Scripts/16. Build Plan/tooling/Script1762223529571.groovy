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

WebUI.openBrowser('')

WebUI.navigateToUrl('http://10.1.1.80:47/login')

WebUI.setText(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_NIK_nik'), '7221118')

WebUI.setEncryptedText(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_Password_password'), 'oub8mrfKlWN4Nmqsmf3IhA==')

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_Login_1'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/span_Build Plan List'))

WebUI.navigateToUrl('http://10.1.1.80:47/build-plan-list/draft-final/BPTemplate_BR_20251002_V.5.45')

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_Manage Build Plan_1'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/li_Add Balancing'))




//WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_Balance Tooling QTY (Ramp-Up)_Private_3f404e'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_Add_1zzz'))




WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_Outsole Code_rg'))

WebUI.delay(3)

WebUI.setText(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_Outsole Code_rg'), 'OS401756-1')

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/p_OS401756-1'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_Product Name (Optional)_rh'))

//WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_Product Name (Optional)_r1o'))
//check all
WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_of_PrivateSwitchBase-input css-j8yymo'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_Bucket Date_rj'))

//WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_Bucket Date_r1q'))
//WebUI.setText(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_of_inputDateRange'), '02/02/2026')
//
//WebUI.setText(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_of_inputDateRange_1'), '03/30/2026')
WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_of_rdp-button_next'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_of_rdp-button_next'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_of_rdp-button_next'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_of_rdp-button_next'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_2'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_of_rdp-button_next'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_30'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/div_of_MuiBackdrop-root MuiBackdrop-invisib_1d7e88'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_Search'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_Run Ramp-up'))

//WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_of_rdp-button_nextzz'))

