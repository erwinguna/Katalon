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

//Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Username'), '7221118', 0)
//
//Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Password'), 'user123', 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Login'), 0)
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - CREATE'), 0)
//===============================================================================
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
//Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (11)'), '50', 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - SUBMIT'), 0)
//
//Mobile.delay(1)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok'), 0)
shift.each({ def data_shift ->
        crafted.each({ def data_crafted ->
                model2.each({ def data_model ->
                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (20)'), 0)

                        Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.AutoCompleteTextView - Choose Shift'), 
                            data_shift, 0)

                        //						Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.AutoCompleteTextView - Choose Shift (2)'), data_shift, 0)
                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - NIK-Name (6)'), 
                            0)

                        //                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - NIK-Name (5)'), 0)
                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (21)'), 0)

                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.AutoCompleteTextView - Choose Crafted'), 
                            0)

                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (22)'), 0)

                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.AutoCompleteTextView - 123456-ROHMAN'), 
                            0)

                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (23)'), 0)

                        Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.AutoCompleteTextView - Choose Crafted (1)'), 
                            data_crafted, 0)

                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Machine (5)'), 
                            0)

                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (24)'), 0)

                        //                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Machine (6)'), 0) //type A
                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Input Planning (1)'), 
                            0 //RUB-9-10A
                            )

                        //                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Crafted (2)'), 0 )
                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (25)'), 0)

                        Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.AutoCompleteTextView - Choose Model'), 
                            data_model, 0)

                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Mold Code (4)'), 
                            0)

                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (26)'), 0)

                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Size (3)'), 0)

                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (27)'), 0)

                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Color (4)'), 
                            0)

                        Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (12)'), 
                            '100', 0)

                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - SUBMIT (4)'), 0)

                        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (8)'), 0)
                    })
            })
    })

Mobile.pressBack()



