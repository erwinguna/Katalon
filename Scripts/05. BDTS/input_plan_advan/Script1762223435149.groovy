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

Mobile.startApplication('D:\\Temp\\BDTS_RUBBER_V0.0.3_Prod_Pra_Release.apk', false)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - CREATE (2)'), 0)

shift.each({ def data_shift ->
	crafted.eachWithIndex({ def data_crafted, def Index ->
		//output1.eachWithIndex({ def data_out, def Index ->
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (47)'), 0)
			
			Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.AutoCompleteTextView - Choose Shift (3)'), data_shift, 
			    0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.RelativeLayout (1)'), 0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (48)'), 0)
			
			Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.AutoCompleteTextView - Choose NIK-Name'), 'mamat', 
			    0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.RelativeLayout (2)'), 0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (49)'), 0)
			
			Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.AutoCompleteTextView - Choose Group'), 'a', 
			    0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.RelativeLayout (3)'), 0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (50)'), 0)
			
			Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.AutoCompleteTextView - Choose Crafted (2)'), 
			    data_crafted, 0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.RelativeLayout (4)'), 0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (51)'), 0)
			
			Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.AutoCompleteTextView - Choose Machine (1)'), machine[Index], 0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - CLEAR'), 0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (52)'), 0)
			
			Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.AutoCompleteTextView - Choose Model (1)'), model[Index],0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.RelativeLayout (5)'), 0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (53)'), 0)
			
			Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.AutoCompleteTextView - Choose Mold Id'), moldid[Index], 0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.RelativeLayout (6)'), 0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (54)'), 0)
			
			Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.AutoCompleteTextView - Choose Color'), 'black', 0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.RelativeLayout (7)'), 0)
			
			Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (15)'), '33', 0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - SUBMIT (6)'), 0)
			
			Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (12)'), 0)

            })
    })

Mobile.pressBack()

