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

Mobile.startApplication('D:\\Temp\\BDTS_RUBBER_V0.0.5_Prod_Pra_Release.apk', false)

//Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Username (1)'), '7221118', 0)
//
//Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Password (1)'), 'user123', 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Login (1)'), 0)
Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - CREATE (1)'), 0)

shift.each({ def data_shift ->
        crafted.each({ def data_crafted ->
                model.each({ def data_model ->
                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.ImageButton (1)'), 0)

						Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.AutoCompleteTextView - Choose Shift (1)'), 
						    data_shift, 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.RelativeLayout (7)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.ImageButton (2)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.RelativeLayout (8)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.ImageButton (3)'), 0)
						
						Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.AutoCompleteTextView - Choose Group (1)'), 
						    'A', 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.RelativeLayout (9)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.ImageButton (4)'), 0)
						
						Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.AutoCompleteTextView - Choose Crafted (1)'), 
						    data_crafted, 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.RelativeLayout (10)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.ImageButton (5)'), 0)
						
						Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.AutoCompleteTextView - Choose Machine (1)'), 
						    '3A', 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.Button - CLEAR (1)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.ImageButton (6)'), 0)
						
						Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.AutoCompleteTextView - Choose Model (1)'), 
						    data_model, 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.RelativeLayout (11)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.ImageButton (7)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.RelativeLayout (12)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.ImageButton (8)'), 0)
						
						Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.AutoCompleteTextView - Choose Color (1)'), 
						    'White', 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.RelativeLayout (13)'), 0)
						
						Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.EditText - 0 (1)'), '50', 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.Button - SUBMIT (1)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/NEW/android.widget.Button - Ok (1)'), 0)
                    })
            })
    })

Mobile.pressBack()


