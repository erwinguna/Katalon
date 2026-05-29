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

//Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Username (1)'), '111222', 0)
//
//Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Password (1)'), 'user123', 0)
//
//Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Login (1)'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton'), 0)

Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.CheckedTextView - Transaction (1)'), 0)

//============================================ F I L T E R ====================================
//==============================================================================================
shift.each({ def data_shift ->
        Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Choose Shift (11)'), data_shift, 
            0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.view.ViewGroup (2)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - Date (1)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - OK (7)'), 0)

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.ImageButton (46)'), 0)

        //================================================================================================
        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Output'), 0 //OUTPUT Baris 1 kolom 1
            )

        output1.eachWithIndex({ def data_out, def Index ->
                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (2)'), data_out, 
                    0)

                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (3)'), output2[
                    Index], 0)

                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (4)'), output3[
                    Index], 0)

                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (5)'), output4[
                    Index], 0)

                //                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - SUBMIT (2)'), 0)
                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Submit (2)'), 0)

                //                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (5)'), 0)
                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (10)'), 0)
            })

        Mobile.pressBack()

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Output (1)'), 0 //OUTPUT Baris 1 kolom 2
            )

        output1.eachWithIndex({ def data_out, def Index ->
                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (6)'), data_out, 
                    0)

                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (7)'), output2[
                    Index], 0)

                //        Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (8)'), output3[Index], 0)
                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (9)'), output4[
                    Index], 0)

                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (10)'), output5[
                    Index], 0)

                //                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - SUBMIT (3)'), 0)
                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Submit (2)'), 0)

                //                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (6)'), 0)
                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (10)'), 0)
            })

        Mobile.pressBack()

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Output (2)'), 0 //OUTPUT Baris 2 kolom 2
            )

        output1.eachWithIndex({ def data_out, def Index ->
                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (6)'), data_out, 
                    0)

                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (7)'), output2[
                    Index], 0)

                //        Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (8)'), output3[Index],  0)
                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (9)'), output4[
                    Index], 0)

                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (10)'), output5[
                    Index], 0)

                //                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - SUBMIT (3)'), 0)
                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Submit (2)'), 0)

                //                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (6)'), 0)
                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (10)'), 0)
            })

        Mobile.pressBack()

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Output (3)'), 0 //OUTPUT Baris 2 kolom 1
            )

        output1.eachWithIndex({ def data_out, def Index ->
                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (6)'), data_out, 
                    0)

                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (7)'), output2[
                    Index], 0)

                //        Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (8)'), output3[Index], 0)
                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (9)'), output4[
                    Index], 0)

                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (10)'), output5[
                    Index], 0)

                //                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - SUBMIT (3)'), 0)
                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Submit (2)'), 0)

                //                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (6)'), 0)
                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (10)'), 0)
            })

        Mobile.pressBack()

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Output (4)'), 0)

        output1.eachWithIndex({ def data_out, def Index ->
                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (6)'), data_out, 
                    0)

                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (7)'), output2[
                    Index], 0)

                //        Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (8)'), output3[Index], 0)
                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (9)'), output4[
                    Index], 0)

                Mobile.setText(findTestObject('Object Repository/BDTS-Rubber/android.widget.EditText - 0 (10)'), output5[
                    Index], 0)

                //                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - SUBMIT (3)'), 0)
                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.TextView - Submit (2)'), 0)

                //                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (6)'), 0)
                Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button - Ok (10)'), 0)
            })

        Mobile.pressBack()

        Mobile.tap(findTestObject('Object Repository/BDTS-Rubber/android.widget.Button (2)'), 0)
    })

