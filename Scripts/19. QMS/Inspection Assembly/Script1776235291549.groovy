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



WebUI.openBrowser('')

WebUI.navigateToUrl('http://10.1.1.102:3001/login')

WebUI.setText(findTestObject('Object Repository/QMS/Page_Quality Management System/input__nik'), '7221118')

WebUI.setEncryptedText(findTestObject('Object Repository/QMS/Page_Quality Management System/input__password'), 'lsdNNXlVAZI=')

WebUI.click(findTestObject('Object Repository/QMS/Page_Quality Management System/button_Login'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_Transactions'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/span_Inspection Assembly'))

//WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/span_Inspection Stitching'))
//
//WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/span_Inspection Stockfit'))
//selectDropdown('Object Repository/QMS/Page_QM System/input__w-full rounded-2xl border px-3 py-2 _30ca1c', '4510516123-10')
WebUI.setText(findTestObject('Object Repository/QMS/Page_QM System/input__w-full rounded-2xl border px-3 py-2 _30ca1c'), 
    '4510516123-10')
//String value = "4510516123-10"

//unable to resolve class WebElement 
//List<WebElement> items = DriverFactory.getWebDriver().findElements(
//	By.xpath("//li[contains(@class,'cursor-pointer')]")
//)
//for (WebElement item : items) {
//	if (item.getText().equalsIgnoreCase('4510516123-10')) {
//		item.click()
//		break
//	}
//}

selectdropdownbytext('4510516123-10')
//TestObject obj = new TestObject()
//obj.addProperty(
//	"xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS,
//	"//li[contains(@class,'cursor-pointer') and contains(text(),'" + value + "')]"
//)
//WebUI.click(obj)

//WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/li_4510516123-10x'))

WebUI.setText(findTestObject('Object Repository/QMS/Page_QM System/input__w-full rounded-2xl border px-3 py-2 _30ca1c_1'), 
    '25')

selectdropdownbytext('250203SO')
//value = "250203SO"
//
//TestObject obj = new TestObject()
//obj.addProperty(
//	"xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS,
//	"//li[contains(@class,'cursor-pointer') and contains(text(),'" + value + "')]"
//)
//WebUI.click(obj)
//WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/li_250203SO'))

WebUI.setText(findTestObject('Object Repository/QMS/Page_QM System/input__w-full rounded-2xl border px-3 py-2 _30ca1c_1_2'), 
    '100')

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/li_DN3577-100'))

WebUI.setText(findTestObject('Object Repository/QMS/Page_QM System/input__w-full rounded-2xl border px-3 py-2 _30ca1c_1_2_3'), 
    '11')

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/li_110'))

WebUI.setText(findTestObject('Object Repository/QMS/Page_QM System/input__w-full rounded-2xl border px-3 py-2 _30ca1c_1_2_3_4'), 
    '110')

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/li_110'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_CONTAMINATION UPPER'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_CONTAMINATION BOTTOM'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_OVER CEMENT'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_THREAD END'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_TOE SPRING'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_X-RAY'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/span_PAINT SURFACE QUALITY'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_COLOR MIS-MATCH'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_COLORPAINT MIGRATION'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_OVER BUFFING'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_STITCHING MARGIN'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_ALIGNMENT LR SYMMETRY'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_RAT HOLE'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_OFF-CENTER'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_ROCKING'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_BOND GAP UPPER'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_BOND GAP MIDSOLE'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/span_JUMPBROKENLOOSE STITCH'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_DELAMINATION'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_MATERIAL DAMAGED'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_INTERIOR DEFECT'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_HOLES QUALITY'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/span_WRINKLEDEFORMED BOTTOM'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_WRINKLEDEFORMED UPPER'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/input_Right__r_f_'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/button_Re-Rework'))

def selectdropdownbytext(String value1) {
	TestObject obj = new TestObject()
	obj.addProperty(
		"xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS,
		"//li[contains(@class,'cursor-pointer') and contains(text(),'" + value1 + "')]"
	)
	WebUI.click(obj)
	
}