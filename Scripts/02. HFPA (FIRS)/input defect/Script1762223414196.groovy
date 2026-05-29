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

Mobile.startApplication('C:\\Users\\Erwin\\Downloads\\firs-development-v.2.0.19.apk', true)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.ImageButton'), 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.CheckedTextView - Inspection Result'), 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.TextView'), 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.TextView - 203'), 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.TextView (1)'), 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.TextView - 3503129840-20'), 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.FrameLayout'), 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.TextView - 350312984020'), 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.ImageView'), 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.TextView (2)'), 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.Button - OK'), 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.Spinner'), 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.CheckedTextView - 0700 - 0800'), 0)

Mobile.setText(findTestObject('Object Repository/HFPA/android.widget.EditText (1)'), '3', 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.Spinner (1)'), 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.CheckedTextView - 6'), 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.TextView - 0'), 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.TextView - Stain Outsole'), 0)

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.TextView - Marking'), 0)

Mobile.pressBack()

Mobile.tap(findTestObject('Object Repository/HFPA/android.widget.TextView - submit'), 0)

Mobile.closeApplication()

