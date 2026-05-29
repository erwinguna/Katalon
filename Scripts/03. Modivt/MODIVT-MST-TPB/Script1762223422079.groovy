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

WebUI.navigateToUrl('http://10.1.1.40:86/')

WebUI.setText(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Login/input_Opps_nik'), '7221118')

WebUI.setEncryptedText(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Login/input_Opps_password'), 'aeHFOx8jV/A=')

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Login/button_Sign in'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_Real Time'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_TPB'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_TPB PC1 ALIYANTO'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/div_Search                                 _dc753a'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_TPB PC2 ALVIAN'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_TPB PC3 CACA'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear_1'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_TPB PC4 GITA'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear_1'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear_1'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_TPB PC5 HAMAMAH'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear_1'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_TPB PC6 HENI'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear_1'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_TPB PC7 IMA'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear_1'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_TPB PC8 KASTUTI'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear_1'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_TPB PC9 MARWANTO'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear_1'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/p_TPB PC10 SULVI'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear_1'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_TPB PC11 USNIA'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/div_Search                                 _dc753a_1'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear_1'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

