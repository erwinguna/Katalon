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

WebUI.navigateToUrl('http://istitch.adis.co.id/')

WebUI.setText(findTestObject('Object Repository/STITCHING/Page_Login/input_NIK_nik'), '7221118')

WebUI.setEncryptedText(findTestObject('Object Repository/STITCHING/Page_Login/input_Password_password'), 'lsdNNXlVAZI=')

WebUI.click(findTestObject('Object Repository/STITCHING/Page_Login/button_Login'))

WebUI.delay(2)

WebUI.navigateToUrl('http://istitch.adis.co.id/transaction/scan-defect')

qrcode.each({ def data_qrcode ->
        //        WebUI.setText(findTestObject('Object Repository/STITCHING/Page_Scan Out/input_Scan QR Code_form-control mt-3 mb-0'), 
        //            data_qrcode)
        WebUI.setText(findTestObject('Object Repository/STITCHING/Page_Scan Defect/input_Scan QR Code_input-qrcode'), data_qrcode)

        //        WebUI.click(findTestObject('Object Repository/STITCHING/Page_Scan Defect/div_Scan QR Code_input-group-text'))
        WebUI.doubleClick(findTestObject('Object Repository/STITCHING/Page_Scan Defect/div_Scan QR Code_input-group-text_1'))

        //	WebUI.click(findTestObject('Object Repository/STITCHING/Page_Scan Defect/div_Scan QR Code_input-group-text'))
//        WebUI.delay(5)
		WebUI.click(findTestObject('Object Repository/STITCHING/Page_Scan Defect/div_Successfully Scan Out Defect'))
		WebUI.click(findTestObject('Object Repository/STITCHING/Page_Scan Defect/svg'))
		WebUI.click(findTestObject('Object Repository/STITCHING/Page_Scan Defect/path'))

        WebUI.click(findTestObject('Object Repository/STITCHING/Page_Scan Defect/button_Tap In ID Card'))

        //	WebUI.setText(findTestObject('Object Repository/STITCHING/Page_Scan Defect/input_text'), '0165225689\n')
        //	WebUI.sendKeys(findTestObject('Object Repository/STITCHING/Page_Scan Defect/input_text'), Keys.chord(Keys.ENTER))
        WebUI.delay(2)
    })

