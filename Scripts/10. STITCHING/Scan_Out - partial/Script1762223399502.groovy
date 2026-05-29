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

WebUI.navigateToUrl('http://10.1.1.40:82/')

WebUI.setText(findTestObject('Object Repository/STITCHING/Page_Login/input_NIK_nik'), '7221118')

WebUI.setEncryptedText(findTestObject('Object Repository/STITCHING/Page_Login/input_Password_password'), 'lsdNNXlVAZI=')

WebUI.click(findTestObject('Object Repository/STITCHING/Page_Login/button_Login'))

WebUI.delay(2)

WebUI.navigateToUrl('http://10.1.1.40:82/transaction/scan-out')

WebUI.click(findTestObject('Object Repository/STITCHING/Page_Scan Out/div_Partials'))

qrcode.each({ def data_qrcode ->

        WebUI.setText(findTestObject('Object Repository/STITCHING/Page_Scan Out/input_Scan QR Code_form-control mt-3 mb-0'), data_qrcode)
		WebUI.delay(1)
//		WebUI.setText(findTestObject('Object Repository/STITCHING/Page_Scan Out/input_Scan QR Code_form-control mt-3 mb-0'), '111D8422-1755-45C9-87DE-15C0196E7D59-213')
		
		WebUI.doubleClick(findTestObject('Object Repository/STITCHING/Page_Scan Out/i_Scan QR Code_fas fa-plus'))
		
		WebUI.click(findTestObject('Object Repository/STITCHING/Page_Scan Out/i_Scan QR Code_fas fa-plus'))
		
		WebUI.delay(5)
		
		WebUI.click(findTestObject('Object Repository/STITCHING/Page_Scan Out/button_Tap In ID Card'))
		
//		WebUI.setText(findTestObject('Object Repository/STITCHING/Page_Scan Out/input_text'), '0165225689')
//		
//		WebUI.sendKeys(findTestObject('Object Repository/STITCHING/Page_Scan Out/input_text'), Keys.chord(Keys.ENTER))

        WebUI.delay(1)
    })





