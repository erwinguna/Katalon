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

WebUI.navigateToUrl('http://10.1.2.20:31017/')

WebUI.setText(findTestObject('Object Repository/MRC_user/Page_Login/input_Login MRC_nik'), '000001')

WebUI.setEncryptedText(findTestObject('Object Repository/MRC_user/Page_Login/input_Login MRC_password'), 'aeHFOx8jV/A=')

WebUI.click(findTestObject('Object Repository/MRC_user/Page_Login/input_Remember me_signin'))

WebUI.click(findTestObject('Object Repository/MRC_user/Page_dashboard/p_MRC New'))

WebUI.setText(findTestObject('Object Repository/MRC_user/Page_New MRC/input_PMO  COUNTRY_pmo_country'), 'SERANG')

WebUI.click(findTestObject('Object Repository/MRC_user/Page_New MRC/button_Search'))

WebUI.click(findTestObject('Object Repository/MRC_user/Page_New MRC/a_Detail'))

WebUI.selectOptionByValue(findTestObject('Object Repository/MRC_user/Page_New MRC Checkpoint/select_Choose .                            _41459d'), 
    'NOT READY, BUT PROBLEMS ARE BEING SOLVED', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/MRC_user/Page_New MRC Checkpoint/select_Choose .                            _41459d'), 
    'NOT READY, REQUIRING IMMEDIATE ACTIONS', true)

WebUI.click(findTestObject('Object Repository/MRC_user/Page_New MRC Checkpoint/input_IS THE MAINTENANCE OR CALIBRATION OF _afc3d4'))

WebUI.click(findTestObject('Object Repository/MRC_user/Page_New MRC Checkpoint/button_Submit'))

WebUI.click(findTestObject('Object Repository/MRC_user/Page_New MRC Checkpoint/button_OK'))

