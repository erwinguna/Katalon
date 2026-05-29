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

WebUI.navigateToUrl('http://10.1.1.40:47/login')

WebUI.setText(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_NIK_nik'), '7221118')

WebUI.setEncryptedText(findTestObject('Page_Build Plan/input_Password_password'), 'oub8mrfKlWN4Nmqsmf3IhA==')

WebUI.click(findTestObject('Page_Build Plan/button_Login'))

WebUI.click(findTestObject('Page_Build Plan/button_Build Plan List'))

WebUI.click(findTestObject('Page_Build Plan/div_Uploaded File'))

WebUI.click(findTestObject('Page_Build Plan/div_Supply Plan Constraint'))

WebUI.click(findTestObject('Page_Build Plan/div_Drag  drop or Choose files to upload .x_7ec2c4'))

WebUI.click(findTestObject('Page_Build Plan/button_Upload'))

WebUI.click(findTestObject('Page_Build Plan/button_Ok'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_NIK_nik'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_NIK_nik'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_NIK_nik'))

WebUI.setText(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_NIK_nik'), '')

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_NIK_nik'))

WebUI.setText(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_NIK_nik'), '33')

