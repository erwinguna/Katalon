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

Mobile.startApplication('C:\\Users\\Erwin\\Downloads\\mwms-prodversion-v.2.2.16.apk', false)

Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.ImageView (1)'), 0)

def matrix = [qrcode1, qrcode2, qrcode3]

//loop1
locator.eachWithIndex({ def data_locator, def Index1 ->
        Mobile.setText(findTestObject('Object Repository/Material WMS/android.widget.EditText - Scan BarCode Locator'), 
            data_locator, 0)

        //loop2
        //	System.out.println(" =====" +data_locator+" =====")
        for (int i = 0; i < (matrix[Index1]).size(); i++) {
            //		System.out.println(matrix[Index1][i])
            Mobile.setText(findTestObject('Object Repository/Material WMS/android.widget.EditText - Scan QR Code Item Incoming'), 
                (matrix[Index1])[i], 0)

            Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.EditText - YYYY-MM-DD'), 0)

            Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.ImageButton (2)'), 0)

            Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.Button - OK'), 0)

            Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.Button - SUBMIT'), 0)

            Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.Button - YES,SURE'), 0)
        }
        
        Mobile.delay(5)
		Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.Button'), 0)
    })


