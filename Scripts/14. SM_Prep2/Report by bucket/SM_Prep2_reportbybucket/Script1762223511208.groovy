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

WebUI.navigateToUrl('http://10.1.1.40/')

WebUI.setText(findTestObject('Object Repository/SM_Prep2/Page_Login/input_NIK_form-nik'), '7221118')

WebUI.setEncryptedText(findTestObject('Object Repository/SM_Prep2/Page_Login/input_Password_form-password'), 'aeHFOx8jV/A=')

WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_Login/button_Sign In'))

WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_Shoetown Group/div_REPORT'))

WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_Shoetown Group/div_SUPERMARKET PREP'))

WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_Shoetown Group/div_BREAK DOWN BY BUCKET'))

WebUI.setText(findTestObject('Object Repository/SM_Prep2/Page_Report Break Down/input_BUCKET_vs__search'), '241118SO')

WebUI.sendKeys(findTestObject('Object Repository/SM_Prep2/Page_Report Break Down/input_BUCKET_vs__search'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_Report Break Down/div_Loading'))

WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_Report Break Down/li_105'))

WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_Report Break Down/svg'))

WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_Report Break Down/li_In'))

WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_Report Break Down/svg_STYLE CODE_vs__open-indicator'))

WebUI.setText(findTestObject('Object Repository/SM_Prep2/Page_Report Break Down/input_BUCKET_vs__search'), 'FJ4195-001')

WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_Report Break Down/li_FJ4195-001'))

WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_Report Break Down/button_Search'))

//WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_Report Break Down/button_OK'))

