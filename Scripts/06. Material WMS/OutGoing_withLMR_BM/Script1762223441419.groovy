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

Mobile.startApplication('D:\\Temp\\mwms-prodversion-v.2.2.14.apk', false)

Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.ImageView (2)'), 0)

itemname.eachWithIndex({ def data_item, def index ->
		Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.TextView - BON MERAH'), 0)
		
		//Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.TextView - BON BIRU'), 0)
		//
		//Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.TextView - BON ALLOWANCE'), 0)
	
        Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.ImageButton (3)'), 0)

        Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.TextView - Item Name'), 0)

        Mobile.setText(findTestObject('Object Repository/Material WMS/android.widget.EditText - Search Need by DateItem Name here (1)'), 
            data_item, 0)

        Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.LinearLayout (1)'), 0)

        Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.CheckBox'), 0)

        Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.Button - SUBMIT (1)'), 0)

        Mobile.setText(findTestObject('Object Repository/Material WMS/android.widget.EditText - Scan QR Code Item Incoming (1)'), 
            qrcode[index], 0)

        Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.Button - SUBMIT MATERIAL'), 0)

        Mobile.tap(findTestObject('Object Repository/Material WMS/android.widget.Button - YES,SURE (1)'), 0)

        Mobile.delay(10)
    })




