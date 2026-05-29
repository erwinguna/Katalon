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

WebUI.comment("IP yang digunakan: " + serverIP)

WebUI.navigateToUrl('http://10.1.1.40/')

WebUI.setText(findTestObject('Object Repository/SM_Prep2/Page_Login/input_NIK_form-nik'), '0000102')

WebUI.setEncryptedText(findTestObject('Object Repository/SM_Prep2/Page_Login/input_Password_form-password'), 'aeHFOx8jV/A=')

WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_Login/button_Sign In'))

WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_Shoetown Group/div_PRODUCTION APP'))

WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_Shoetown Group/div_WIP'))

WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_Shoetown Group/div_121-SM2-IN'))

WebUI.click(findTestObject('Object Repository/SM_Prep2/Page_121-SM2-IN/input_Scan QRCode_form.qrcode'))

WebUI.setViewPortSize(450, 450)

barcode.each({ def data ->
        WebUI.setText(findTestObject('Object Repository/SM_Prep2/Page_121-SM2-IN/input_Scan QRCode_form.qrcode'), data)

        WebUI.sendKeys(findTestObject('Object Repository/SM_Prep2/Page_121-SM2-IN/input_Scan QRCode_form.qrcode'), Keys.chord(
                Keys.ENTER))
    })

