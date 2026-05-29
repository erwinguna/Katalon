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
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
//===============================
//	@Keyword
	def pilih(String value1) {

		TestObject obj = new TestObject()

		obj.addProperty(
			    "xpath",
			    ConditionType.EQUALS,
			    "//android.widget.TextView[contains(@text,'" + value1 + "')]"
			)
		
		Mobile.scrollToText(value1)
		Mobile.waitForElementPresent(obj, 5)
		Mobile.tap(obj, 5)
	}

// Start App
Mobile.startApplication('C:\\Users\\Erwin\\Downloads\\MWMS\\v3.0.63-beta.apk', false)

//String value = '111-CHM2.C.10.00.01'

// Login
//Mobile.tap(findTestObject('Object Repository/WMS/android.widget.Button - LOGIN'), 5)
//
//Mobile.setText(findTestObject('Object Repository/WMS/android.widget.EditText - NIK'), '098765', 0)
//
//Mobile.setText(findTestObject('Object Repository/WMS/android.widget.EditText - Password'), 'user123', 0)
//
//Mobile.tap(findTestObject('Object Repository/WMS/android.widget.Button - LOGIN (1)'), 5)

// Navigasi
Mobile.tap(findTestObject('Object Repository/WMS/android.widget.FrameLayout'), 5)

Mobile.tap(findTestObject('Object Repository/WMS/android.widget.TextView - View materials with QR codes that were missed during the stock opname process'),
	0)

Mobile.tap(findTestObject('Object Repository/WMS/android.widget.TextView - View all locator areas involved in the Stock Opname process'),
	0)

Mobile.tap(findTestObject('Object Repository/WMS/android.widget.TextView - 111-CHM2'), 5)

//TestObject obj = new TestObject()
//
//	obj.addProperty(
//    "xpath",
//    ConditionType.EQUALS,
//    "//android.widget.TextView[contains(@text,'" + value + "')]"
//)
//
//Mobile.scrollToText(value)
//Mobile.waitForElementPresent(obj, 5)
//Mobile.tap(obj, 5)

pilih("111-CHM2.C.10.00.01")

pilih("CACO3 B50 - NO SIZE - CLEAR(CLR)")

def qrList = ['27397ca7-2251-4648-a1ec-dff41cd72975',	'59c0b7ac-d612-418f-94d9-68c5c6d92071',	'5a051452-084c-4b15-8a95-47cf8035444d',	'636f3b1d-b6a4-4493-9346-1cd114d0378f',	'7080de98-3d8a-4ba4-8788-51b6d29bb6a9',	'7bb5ce6f-09e4-478b-b461-d56daa532cfa',	'7d59ddf9-67e3-4933-ad29-a79a98d3a62e',	'89e7c8f4-41b7-458c-a444-aab8928877e3',	'c4dd6896-c431-45f0-8a0e-fe1c46e336a2',	'cbe66d26-beb6-4281-9296-7e3ee16c0b4d',	'e0238c2f-165e-4658-a5c7-817726c3c206',	'e7d69c48-ef4a-4d0d-9dda-e7c9a380d48b',	'e97bc7df-286a-4419-bd83-060a9f73f114',	'eeace836-7a07-4c16-9668-4a72c1cacf18',	'eedb0a08-8ec0-45bb-a64b-94eadcc665bd']

for (def qr : qrList) {
    Mobile.scrollToText(qr)

    TestObject DynamicQR = findTestObject('Object Repository/WMS/android.widget.TextView - QR Code ID', [('qrValue') : qr])

    Mobile.tap(DynamicQR, 5)

    Mobile.setText(findTestObject('Object Repository/WMS/android.widget.EditText - QR Code, Scan QR Code Item'), qr, 3)

    Mobile.scrollToText('SUBMIT')

    Mobile.tap(findTestObject('Object Repository/WMS/android.widget.Button - SUBMIT'), 5)

    Mobile.tap(findTestObject('Object Repository/WMS/android.widget.Button - Yes, Sure'), 5)

    Mobile.delay(5)
}

Mobile.closeApplication()

// Close App
Mobile.closeApplication()




