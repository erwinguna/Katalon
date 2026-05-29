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

//Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Username'), '7221118', 0)
//
//Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Password'), 'user123', 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Login'), 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - CREATE'), 0)
Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Username (1)'), '7221118', 0)

Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Password (1)'), 'user123', 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Login (1)'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - CREATE (1)'), 0)

//========================================================================================
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (7)'), 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - NIK-Name (4)'), 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - NIK-Name (3)'), 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (8)'), 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Group'), 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (9)'), 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Choose Crafted (6)'), 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (18)'), 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Input Planning'), 0)
//
//Mobile.tap(findTestObject('BDTS-Rubber/android.widget.ImageButton (11)'), 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - AA'), 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (12)'), 0)
//
//Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Choose Model (5)'), 'Zoom', 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Mold Code (3)'), 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (13)'), 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Size (2)'), 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (14)'), 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Color (3)'), 0)
//
////Mobile.setText(findTestObject('BDTS-Rubber/android.widget.EditText - Target Plan Output'), '35', 0)
//
//Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (11)'), '35', 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - SUBMIT'), 0)
//
//Mobile.delay(1)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok'), 0)
shift.each({ def data_shift ->
        crafted.each({ def data_crafted ->
                model.each({ def data_model ->
                        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.EditText - Choose Shift'), 0)

                        Mobile.setText(findTestObject('BDTS-Rubber/android.widget.EditText - Choose Shift'), data_shift, 
                            0)

                        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.TextView - NIK-Name'), 0)

                        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.EditText - Choose NIK-Name'), 0)

                        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.EditText - Choose Group'), 0)

                        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.EditText - Choose Group'), 0)

                        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.EditText - Choose Crafted'), 0)

                        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.EditText - Choose Crafted'), 0)

                        Mobile.setText(findTestObject('BDTS-Rubber/android.widget.EditText - Choose Crafted'), data_crafted, 
                            0)

                        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.TextView - Machine'), 0)

                        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.EditText - Choose Machine'), 0)

                        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.TextView - Crafted'), 0)

                        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.EditText - Choose Model'), 0)

                        Mobile.setText(findTestObject('BDTS-Rubber/android.widget.EditText - Choose Model'), data_model, 
                            0)

                        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.TextView - Mold Code'), 0)

                        Mobile.delay(2)

                        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.EditText - Choose Mold Code'), 0)

                        Mobile.delay(3)

                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Size'), 0)

                        Mobile.delay(1)

                        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.EditText - Choose Color'), 0)

                        Mobile.delay(1)

                        Mobile.tap(findTestObject('BDTS-Rubber/android.widget.TextView - Color'), 0)

                        Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (11)'), 
                            '35', 0)

                        //                        Mobile.setText(findTestObject('BDTS-Rubber/android.widget.EditText - Target Plan Output'), '35', 0)
                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - SUBMIT'), 0)

                        Mobile.delay(1)

                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok'), 0)
                    })
            })
    })

Mobile.pressBack()

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (37)'), 0)

Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Choose Shift (10)'), '1', 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - NIK-Name (7)'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (38)'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Group (1)'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (39)'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Machine (7)'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (40)'), 0)

Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Choose Crafted (8)'), '2', 0)

Mobile.tap(findTestObject('BDTS-Rubber/android.widget.TextView - Machine (7)'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (41)'), 0)

Mobile.tap(findTestObject('BDTS-Rubber/android.widget.TextView - Group (1)'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (42)'), 0)

Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Choose Model (6)'), 'test', 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Mold Code (5)'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (43)'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Size (4)'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (44)'), 0)

Mobile.tap(findTestObject('BDTS-Rubber/android.widget.TextView - Size (4)'), 0)

Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (14)'), '50', 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - SUBMIT (5)'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (9)'), 0)

