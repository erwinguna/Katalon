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

Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Username (1)'), '123456', 0)

Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Password (1)'), 'user123', 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Login (1)'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.CheckedTextView - Transaction (1)'), 0)

//============================================ F I L T E R ====================================
//==============================================================================================
shift.each({ def data_shift ->
        Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Choose Shift (11)'), data_shift, 
            0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.view.ViewGroup (2)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Date (1)'), 0)

        //======================== Tablet
                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - OKE'), 0)
        //========================== emulator
//        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - OK (7)'), 0)

        //        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (16)'), 0)
        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (46)'), 0)

        //================================================================================================
		Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Defect'), 0 )//OUTPUT Baris 1 kolom 1
        
        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.view.ViewGroup'), 0)
        
        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView'), 0)
        
        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (1)'), 0)
        
        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (2)'), 0)
        
        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (3)'), 0)
        
        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - SUBMIT (1)'), 0)
        
        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (11)'), 0)
        
        Mobile.pressBack()
        
        Mobile.pressBack()
        
		Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Defect (1)'), 0 ) //OUTPUT Baris 1 kolom 2

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.view.ViewGroup (1)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Spinner (1)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Non-DRRPhylon Codes'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (9)'), 0)

		Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (9)'), 0)
		
		Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (9)'), 0)
		
		Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (10)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - SUBMIT'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (11)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Spinner (1)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - DRRPU Codes'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (5)'), 0)

        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.ImageView (5)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (6)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (7)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (8)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - SUBMIT (1)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (11)'), 0)

        Mobile.pressBack()

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.view.ViewGroup (3)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Spinner (1)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Non-DRRPhylon Codes'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (9)'), 0)

		Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (9)'), 0)
		
		Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (9)'), 0)
		
		Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (10)'), 0)
		
        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - SUBMIT'), 0)
		
		Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (11)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Spinner (1)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - DRRPU Codes'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (5)'), 0)

        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.ImageView (5)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (6)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (7)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageView (8)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - SUBMIT (1)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (11)'), 0)

        Mobile.pressBack()

        Mobile.pressBack()

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button (2)'), 0)
    })




