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

Mobile.startApplication('C:\\Users\\Erwin\\Downloads\\BDTS_RUBBER_V1.0.22_Dev.apk', true) 

Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Username (1)'), '111222', 0)

Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Password (1)'), 'user123', 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Login (1)'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - CREATE (1)'), 0)

shift.each({ def data_shift ->
        crafted.each({ def data_crafted ->
                model2.each({ def data_model ->
                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (37)'), 0)

						Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Choose Shift (10)'), data_shift, 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - NIK-Name (7)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (38)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Group (1)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (39)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Machine (7)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (40)'), 0)
						
						Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Choose Crafted (8)'), data_crafted, 0)
						
						Mobile.tap(findTestObject('BDTS-Rubber/android.widget.TextView - Machine (7)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (41)'), 0)
						
						Mobile.tap(findTestObject('BDTS-Rubber/android.widget.TextView - Group (1)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (42)'), 0)
						
						Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Choose Model (6)'), data_model, 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Mold Code (5)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (43)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Size (4)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (44)'), 0)
						
						Mobile.tap(findTestObject('BDTS-Rubber/android.widget.TextView - Size (4)'), 0)
						
						Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (14)'), '50', 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - SUBMIT (5)'), 0)
						
						Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (9)'), 0)
                    })
            })
    })

Mobile.pressBack()



