import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileAbstractKeyword as MobileAbstractKeyword
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import java.time.LocalDate as LocalDate
import java.time.format.DateTimeFormatter as DateTimeFormatter

//===============================
//	@Keyword
// Start App
Mobile.startApplication('C:\\Users\\Erwin\\Downloads\\MWMS\\v3.0.66-beta.apk', false)

LocalDate today = LocalDate.now().plusDays(3)

String formattedDate = today.format(DateTimeFormatter.ofPattern('yyyy-MM-dd'))

//String value = '111-CHM2.C.10.00.01'
// Login
//Mobile.tap(findTestObject('Object Repository/WMS/android.widget.Button - LOGIN'), 5)
//
//Mobile.setText(findTestObject('Object Repository/WMS/android.widget.EditText - NIK'), '3070623', 0)
//
//Mobile.setText(findTestObject('Object Repository/WMS/android.widget.EditText - Password'), 'user123', 0)
//
//Mobile.tap(findTestObject('Object Repository/WMS/android.widget.Button - LOGIN (1)'), 5)
// Navigasi
Mobile.tap(findTestObject('Object Repository/WMS/android.widget.TextView - Update Expired Date by QR Code (1)'), 0)

//TestObject objx = new TestObject()
//
//objx.addProperty('xpath', com.kms.katalon.core.testobject.ConditionType.EQUALS, '//android.widget.EditText')
//
//Mobile.tap(objx, 5)
//
//Mobile.setText(objx, '1f33a46c-cb16-429a-abeb-9c9b21335331', 5) 
pilih('1f33a46c-cb16-429a-abeb-9c9b21335331')

if (Mobile.waitForElementNotPresent(findTestObject('Object Repository/WMS/android.widget.EditText - New Expired Date'), 
    5, FailureHandling.STOP_ON_FAILURE) == false) {
    Mobile.setText(findTestObject('Object Repository/WMS/android.widget.EditText - New Expired Date'), formattedDate, 0)

    Mobile.tap(findTestObject('Object Repository/WMS/android.widget.Button - UPDATE'), 0)
} else {
//	Mobile.clearText(findTestObject('Object Repository/WMS/android.widget.EditText - 1f33a46c-cb16-429a-abeb-9c9b21335331'),
//		0)
	pilih('\n')
}


def pilih(String value1) {
    TestObject obj = new TestObject()

    obj.addProperty('xpath', com.kms.katalon.core.testobject.ConditionType.EQUALS, '//android.widget.EditText')

    Mobile.tap(obj, 5)

    Mobile.setText(obj, value1, 5)
}

