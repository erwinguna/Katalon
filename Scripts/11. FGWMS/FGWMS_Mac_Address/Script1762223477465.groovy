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

Mobile.startApplication('C:\\Users\\Erwin\\Downloads\\fgwms-prodversion-v.1.0.3-prod.apk', true)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.TextView - Setting (2)'), 0)

Mobile.setText(findTestObject('FGWMS_mobile/android.widget.EditText (12)'), '6', 0)

Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText (13)'), '6', 0)

Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText (14)'), '6', 0)

Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText (15)'), '6', 0)

Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText (16)'), '6', 0)

Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText (17)'), '6', 0)

Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText - 31003 (1)'), '32003', 0)

Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText - MAC'), 'test mac123', 0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.Button - Save (2)'), 0)

Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText - NIK (2)'), '123456', 0)

Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText - Password (2)'), '12345678', 0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.Button - Log in (2)'), 0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.ImageView'), 0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.TextView - Scan In Confirm Locator'), 0)

Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText - Scan QR Locator (2)'), '131-INV1.00.16.01', 
    0)

Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText - Scan QR UCC (2)'), '00000912018064830033', 
    0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.Button - Upload UCC placement (2)'), 0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.Button'), 0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.ImageView (1)'), 0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.TextView - Scan Out Locator'), 0)

Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText - UCC Number'), '00000912018064756647', 
    0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.Button - Upload Locator Out'), 0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.Button (1)'), 0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.ImageView (2)'), 0)

Mobile.pressBack()

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.ImageView (3)'), 0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.TextView - Scan Register'), 0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.TextView - Select Location'), 0)

Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText - Search'), '20', 0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.TextView - 209'), 0)

Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText - Input Code'), '00000912018064756647', 
    0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.Button - Upload'), 0)

Mobile.pressBack()

Mobile.tap(findTestObject('FGWMS_mobile/android.widget.ImageView'), 0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.TextView - Scan In Mutation (NYX)'), 0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.RelativeLayout'), 0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.RelativeLayout (1)'), 0)

Mobile.setText(findTestObject('Object Repository/FGWMS_mobile/android.widget.EditText - Input Code (1)'), '00000912018064756647', 
    0)

Mobile.tap(findTestObject('Object Repository/FGWMS_mobile/android.widget.Button - Upload (1)'), 0)

Mobile.pressBack()

