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

Mobile.startApplication('C:\\Users\\Erwin\\Downloads\\WOWS Mobile-v1(0.0.11) - debug.apk', true)

Mobile.tap(findTestObject('Object Repository/WOWS/android.widget.TextView - Setting Dynamic URL'), 0)

//Mobile.setText(findTestObject('Object Repository/WOWS/android.widget.EditText - http10.1.1.40'), 'http://10.1.1.40', 0)
//
//Mobile.setText(findTestObject('Object Repository/WOWS/android.widget.EditText - 44'), '44', 0)
Mobile.tap(findTestObject('Object Repository/WOWS/android.widget.Button - Save'), 0)

Mobile.tap(findTestObject('Object Repository/WOWS/android.widget.Button - Yes'), 0)

Mobile.setText(findTestObject('Object Repository/WOWS/android.widget.EditText (1)'), '666666', 0)

Mobile.tap(findTestObject('Object Repository/WOWS/android.widget.Button - Verification'), 0)

Mobile.tap(findTestObject('Object Repository/WOWS/android.widget.Button - Finish'), 0)

Mobile.setText(findTestObject('Object Repository/WOWS/android.widget.EditText - Masukan NIK'), '7221118', 0)

Mobile.setText(findTestObject('Object Repository/WOWS/android.widget.EditText - Password'), 'password', 0)

Mobile.tap(findTestObject('Object Repository/WOWS/android.widget.Button - Sign In'), 0)

//Mobile.startApplication('C:\\Users\\Erwin\\Downloads\\WOWS Mobile-v1(0.0.11) - debug.apk', false)
//Mobile.tap(findTestObject('Object Repository/WOWS/android.widget.TextView - Check Data'), 0)
//Mobile.tap(findTestObject('Object Repository/WOWS/androidx.cardview.widget.CardView'), 0)
//Mobile.tap(findTestObject('Object Repository/WOWS/android.widget.ImageView'), 0)
//
//Mobile.tap(findTestObject('Object Repository/WOWS/android.widget.TextView - Weighing'), 0)
Mobile.tap(findTestObject('Object Repository/WOWS/android.widget.ImageView (1)'), 0)

Mobile.tap(findTestObject('Object Repository/WOWS/android.widget.TextView - Weighing (1)'), 0)

Mobile.setText(findTestObject('Object Repository/WOWS/android.widget.EditText - Scan QR Code'), '1291-KULY-0086', 0)


