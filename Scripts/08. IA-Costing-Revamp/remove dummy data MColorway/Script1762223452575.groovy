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

WebUI.navigateToUrl('http://10.1.1.40:55/login')

WebUI.setText(findTestObject('Object Repository/IACostingRevamp/Page_IA-COSTING/input_NIK_nik'), '7221118')

WebUI.setEncryptedText(findTestObject('Object Repository/IACostingRevamp/Page_IA-COSTING/input_Password_password'), '8SQVv/p9jVScEs4/2CZsLw==')

WebUI.click(findTestObject('Object Repository/IACostingRevamp/Page_IA-COSTING/button_Login'))

//WebUI.click(findTestObject('Object Repository/IACostingRevamp/Page_IA-COSTING/svg_Other_MuiSvgIcon-root MuiSvgIcon-fontSi_280cda'))
//
//WebUI.click(findTestObject('Object Repository/IACostingRevamp/Page_IA-COSTING/div_Colorway'))

WebUI.navigateToUrl('http://10.1.1.40:55/pcx-library/colorway')

WebUI.click(findTestObject('Object Repository/IACostingRevamp/Page_IA-COSTING/button_Search'))

WebUI.setText(findTestObject('Object Repository/IACostingRevamp/Page_IA-COSTING/input_Action_ri'), 'aaaa')

for (int i = 0; i < 10; i++) {

	WebUI.click(findTestObject('Object Repository/IACostingRevamp/Page_IA-COSTING/svg_Other_MuiSvgIcon-root MuiSvgIcon-fontSi_280cda'))

	WebUI.click(findTestObject('Object Repository/IACostingRevamp/Page_IA-COSTING/li_Delete'))

	WebUI.click(findTestObject('Object Repository/IACostingRevamp/Page_IA-COSTING/button_Ok'))

	WebUI.delay(5)

}

