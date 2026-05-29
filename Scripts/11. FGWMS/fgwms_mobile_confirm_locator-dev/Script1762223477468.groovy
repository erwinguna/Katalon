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

//Mobile.startApplication('C:\\Users\\Erwin\\Downloads\\fgwms-mobile-dev.apk', true)
//
//Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText - NIK (1)'), '0000000', 0)
//
//Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText - Password (1)'), '12345678', 0)
//
//Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.Button - Log in (1)'), 0)



UCC.each({ def data ->
		Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText - Scan QR UCC (1)'), data,
			0)
	})

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.Button - Upload UCC placement (1)'), 0)

