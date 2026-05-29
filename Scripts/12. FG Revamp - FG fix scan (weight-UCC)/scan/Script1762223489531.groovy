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

//WebUI.setText(findTestObject('null'), '22222222222222222222')
//WebUI.sendKeys(findTestObject('Object Repository/Your_Object'), Keys.chord(Keys.ENTER))
//WebUI.sendKeys(findTestObject('null'), Keys.chord(Keys.ENTER))


WebUI.openBrowser('')

WebUI.navigateToUrl('http://localhost/')

WebUI.setText(findTestObject('Object Repository/FG Revamp/Page_User Login/input_Login_nik'), '123456')

WebUI.setEncryptedText(findTestObject('Object Repository/FG Revamp/Page_User Login/input_Login_password'), 'aeHFOx8jV/A=')


//WebUI.waitForElementClickable(findTestObject('Object Repository/FG Revamp/Page_User Login/button_Log in'), 10)
//
//WebUI.click(findTestObject('Object Repository/FG Revamp/Page_User Login/button_Log in'))

//WebUI.click(findTestObject('Object Repository/FG Revamp/Page_User Login/button_Log in', [('id') : 'signin']))

WebUI.click(findTestObject('id=signin'))

WebUI.selectOptionByValue(findTestObject('Object Repository/FG Revamp/Page_Dashboard  Scan Ucc/select_Select Location Warehouse           _631479'), 
    '121-FGD6', true)

UCC.each({ def data ->
	WebUI.setText(findTestObject('Object Repository/FG Revamp/Page_Dashboard  Scan Ucc/input_Dashboard  Scan UCC_ucc'), data)

	WebUI.sendKeys(findTestObject('Object Repository/FG Revamp/Page_Dashboard  Scan Ucc/input_Dashboard  Scan UCC_ucc'), Keys.chord(Keys.ENTER))
})

