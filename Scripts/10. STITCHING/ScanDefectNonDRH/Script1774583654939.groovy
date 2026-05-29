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

WebUI.navigateToUrl('http://10.1.1.40:82/transaction/scan-defect-non-drh')

WebUI.click(findTestObject('Object Repository/STITCHING/Page_Scan Defect Non DRH/button_Scan In Defect Non DRH'))

qrcode.each({ def data_qrcode ->
	
	List<Integer> qty = ['1', '2','3','4']
	
	for (int i = 0; i < 5; i++) {
		Collections.shuffle(qty)
	}
WebUI.setText(findTestObject('Object Repository/STITCHING/Page_Scan Defect Non DRH/input_QR Code_input-qrcode-scan-in'), 
    data_qrcode)

WebUI.setText(findTestObject('Object Repository/STITCHING/Page_Scan Defect Non DRH/input_Quantity_form-control scan-defect'), 
    qty.get(1))

WebUI.click(findTestObject('Object Repository/STITCHING/Page_Scan Defect Non DRH/button_Tap In ID Card'))

WebUI.delay(2)

//WebUI.setText(findTestObject('Object Repository/STITCHING/Page_Scan Defect Non DRH/input_text'), '0165225689')
//
//WebUI.sendKeys(findTestObject('Object Repository/STITCHING/Page_Scan Defect Non DRH/input_text'), Keys.chord(Keys.ENTER))
})
