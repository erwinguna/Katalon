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

WebUI.navigateToUrl('http://10.1.1.40:100/')

WebUI.setText(findTestObject('Object Repository/SM_Prep1/Page_Login/input_Nik_form-control'), '0000101')

WebUI.setEncryptedText(findTestObject('Object Repository/SM_Prep1/Page_Login/input_Password_form-control'), 'aeHFOx8jV/A=')

WebUI.click(findTestObject('Object Repository/SM_Prep1/Page_Login/button_Sign In'))

WebUI.click(findTestObject('Object Repository/SM_Prep1/Page_Profile/a_Production App'))

WebUI.click(findTestObject('Object Repository/SM_Prep1/Page_Profile/a_Scan In'))

WebUI.setViewPortSize(500, 800)

barcode.each({ def data ->
	WebUI.setText(findTestObject('Object Repository/SM_Prep1/Page_Scan In/input_Scan QRCode_form-control'), data)

	WebUI.sendKeys(findTestObject('Object Repository/SM_Prep1/Page_Scan In/input_Scan QRCode_form-control'), Keys.chord(Keys.ENTER))
})


