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

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_Server 172'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_Data Pemasukan'))

WebUI.delay(5)

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.delay(5)

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_Data Pengeluaran'))

WebUI.delay(5)

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.delay(5)

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_IT Inventory'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_Data Pemasukan'))

WebUI.delay(5)

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_Data Pengeluaran'))

WebUI.delay(5)

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/i_Master Data Base_fas fa-angle-left right'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_Data Pemasukan_1'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.delay(5)

WebUI.selectOptionByValue(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/select_Pilih Jenis BC                      _e1cbf8'), 
    '2.7in', true)

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.delay(5)

WebUI.selectOptionByValue(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/select_Pilih Jenis BC                      _e1cbf8'), 
    '2.3', true)

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.delay(5)

WebUI.selectOptionByValue(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/select_Pilih Jenis BC                      _e1cbf8'), 
    '4.0', true)

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.delay(5)

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear'))

WebUI.delay(5)

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/th_JENIS DOKUMEN'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/th_JENIS DOKUMEN'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_Data Pengeluaran_1'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.delay(5)

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Clear'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/button_Search'))

WebUI.delay(5)

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_Modivt'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/a_TPB'))

WebUI.click(findTestObject('Object Repository/MODIVT-MST-TPB/Page_Monitoring of Data IT Inventory/i_Master Data Base_fas fa-angle-left right_1'))

