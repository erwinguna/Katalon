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

Mobile.startApplication('C:\\Users\\Erwin\\Downloads\\fgwms-mobile-dev.apk', false)

//Mobile.tap(findTestObject('Object Repository/FGWMS-Register/android.widget.TextView - Setting'), 0)
//
//Mobile.setText(findTestObject('Object Repository/FGWMS-Register/android.widget.EditText'), '6', 0)
//
//Mobile.setText(findTestObject('Object Repository/FGWMS-Register/android.widget.EditText (1)'), '6', 0)
//
//Mobile.setText(findTestObject('Object Repository/FGWMS-Register/android.widget.EditText (2)'), '6', 0)
//
//Mobile.setText(findTestObject('Object Repository/FGWMS-Register/android.widget.EditText (3)'), '6', 0)
//
//Mobile.setText(findTestObject('Object Repository/FGWMS-Register/android.widget.EditText (4)'), '6', 0)
//
//Mobile.setText(findTestObject('Object Repository/FGWMS-Register/android.widget.EditText (5)'), '6', 0)
//
//Mobile.setText(findTestObject('Object Repository/FGWMS-Register/android.widget.EditText - 31003'), '32003', 0)
//
//Mobile.tap(findTestObject('Object Repository/FGWMS-Register/android.widget.Button - Save'), 0)
//
//Mobile.setText(findTestObject('Object Repository/FGWMS-Register/android.widget.EditText - NIK'), '123456', 0)
//
//Mobile.setText(findTestObject('Object Repository/FGWMS-Register/android.widget.EditText - Password'), '12345678', 0)
//
//Mobile.tap(findTestObject('Object Repository/FGWMS-Register/android.widget.Button - Log in'), 0)
//
Mobile.tap(findTestObject('Object Repository/FGWMS-Register/android.widget.ImageView'), 0)

Mobile.tap(findTestObject('Object Repository/FGWMS-Register/android.widget.TextView - Scan Register'), 0)

//==============================================================================================
//Mobile.tap(findTestObject('Object Repository/FGWMS-Register/android.widget.TextView - Select Location'), 0)
//Mobile.tap(findTestObject('Object Repository/FGWMS-Register/android.widget.TextView - 103'), 0)
////Mobile.tap(findTestObject('Object Repository/FGWMS-Register/android.widget.RelativeLayout'), 0)//101
//==============================================================================================
Mobile.tap(findTestObject('Object Repository/FGWMS-Register/android.widget.RelativeLayout (2)'), 0)

Mobile.setText(findTestObject('Object Repository/FGWMS-Register/android.widget.EditText - Search'), ncvs, 0)

Mobile.tap(findTestObject('Object Repository/FGWMS-Register/android.widget.RelativeLayout (3)'), 0)

UCC.each({ def data ->
        Mobile.setText(findTestObject('Object Repository/FGWMS-Register/android.widget.EditText - Input Code'), data, 0)
    })

//Mobile.tap(findTestObject('Object Repository/FGWMS-Register/android.widget.Button - Upload'), 0)






