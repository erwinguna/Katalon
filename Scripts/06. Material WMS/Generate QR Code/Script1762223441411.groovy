import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory as MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import io.appium.java_client.android.AndroidDriver as AndroidDriver
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.exception.StepFailedException as StepFailedException

Mobile.startApplication('C:\\Users\\Erwin\\Downloads\\mwms-prodversion-v.2.2.24.apk', false)

//===========================================================================================================
//Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.Button - GET STARTED'), 0)
//
//Mobile.setText(findTestObject('Object Repository/Material WMS/android.widget.EditText - NIK'), '391391391', 0)
//
//Mobile.setText(findTestObject('Object Repository/Material WMS/android.widget.EditText - Password'), 'user123', 0)
//
//Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.Button - LOGIN'), 0)
//==================================================================================================================
//
Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.ImageView'), 0)

ponumber.eachWithIndex({ def data_ponumber, def index ->
        Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.Spinner - Choose Filter (1)'), 0)

        //Mobile.setText(findTestObject('Object Repository/Material WMS/android.widget.Spinner - Choose Filter (4)'), 'PO NUMBER', 0)
        //====== disini pilih filter manual (pilih po number)
        Mobile.delay(2)

        Mobile.setText(findTestObject('Object Repository/Material WMS/android.widget.EditText - Search here (3)'), data_ponumber, 
            0)
		Mobile.delay(2)
        Mobile.hideKeyboard()

//        Mobile.delay(2)

//        TestObject mobileElement = Mobile.findTestObject('Object Repository/Material WMS/android.widget.EditText - 1')

//		def mobileElement = Mobile.findMobileElement('Object Repository/Material WMS/android.widget.EditText - 0')
//		if (Mobile.verifyElementPresent(Mobile.findTestObject('Object Repository/Material WMS/android.widget.EditText - 0'), FailureHandling.OPTIONAL)) {
//        if (mobileElement) {
//		if (Mobile.verifyElementVisible(Mobile.findTestObject('Object Repository/Material WMS/android.widget.EditText - 0'), 0) == false	) {
//		if (Mobile.verifyElementVisible(Mobile.findTestObject('Object Repository/Material WMS/android.widget.EditText - 0'), FailureHandling.OPTIONAL)) {
//            Mobile.clearText(findTestObject('Object Repository/Material WMS/android.widget.EditText - 1'), 0)
//        }
        
        
//        Mobile.setText(Mobile.findTestObject('Object Repository/Material WMS/android.widget.EditText - 0'), '1', 0)

        //		Mobile.clearText(findTestObject('Object Repository/Material WMS/android.widget.EditText - 1'), 0)
        		try {
        			Mobile.setText(findTestObject('Object Repository/Material WMS/android.widget.EditText - 0'), '1', 0)
        		}catch(StepFailedException e){}
        Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.CheckBox (1)'), 0)

        Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.Button - CREATE QR CODE'), 0)

        Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.Button - YES,SURE (3)'), 0)

        Mobile.setText(findTestObject('Object Repository/Material WMS/android.widget.EditText - 0 (1)'), qtyperpackage[index], 
            0)

        Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.Button - SUBMIT (3)'), 0)

        Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.Button - YES,SURE (4)'), 0)

//        Mobile.pressBack()
		Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.ImageButton (5)'), 0)
    })



