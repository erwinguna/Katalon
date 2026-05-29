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

WebUI.callTestCase(findTestCase('Test Cases/16. Build Plan/Login'), [('username') : '7221118', ('password') : 'oub8mrfKlWN4Nmqsmf3IhA=='], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/span_Build Plan List'))

def bp = 'BPTemplate_BR_20251117_V.23.4'

WebUI.navigateToUrl('http://10.1.1.80:47/build-plan-list/draft-final/' + bp)

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_Manage Build Plan_1'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/li_Add Balancing'))

//WebUI.scrollToPosition(0, 500)
WebUI.scrollToElement(findTestObject('Object Repository/Build Plan/Page_Build Plan/div_Balancing FG Capacity (Manual)'), 
    5)

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/x'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_Add_1_2x'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_Bucket Date_rf'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/svg_Run_rdp-chevron'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_29'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/svg_Run_rdp-chevron'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/svg_Run_rdp-chevron'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/svg_Run_rdp-chevron'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/svg_Run_rdp-chevron'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/svg_Run_rdp-chevron'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/svg_Run_rdp-chevron'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_15'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/button_Add_1'))

WebUI.click(findTestObject('Object Repository/Build Plan/Page_Build Plan/input_Balancing FG Capacity (Manual)_Privat_fc48e3'))

