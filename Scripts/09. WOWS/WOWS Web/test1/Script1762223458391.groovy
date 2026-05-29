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

WebUI.navigateToUrl('http://10.1.1.40:45/login')

WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input_NIK_nik (2)'), '0001')

WebUI.setEncryptedText(findTestObject('Object Repository/WOWS/Page_WOW System/input_Password_password (2)'), '8SQVv/p9jVScEs4/2CZsLw==')

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Login (2)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Weighing (2)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_1. IP (2)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Fast Moving (2)'))

//====================== Hazardous type =====================================
WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Hazardous Type (1)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Form (1) (1)'))

//====================== Solid type =====================================
//WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Solid Type'))
//
//WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Form'))
//WebUI.delay(3)
//
//WebUI.refresh()
WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__scan (1) (1)'), '33.33')

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit (2)'))

WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__line'), '1')

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Line 1'))

WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__shift'), '1')

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_1'))

//pack.each({ def data_pack ->
WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input_Packaging_packaging_id'), 'jeri')

WebUI.delay(1)

//println('weight data = ' + weight)
//
//println('weight = ' + weight.size())

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Jerigen_1'))

//
//        println('total = ' + data_pack.size())
//
//        if (data_pack == 'jeri') {
//            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Jerigen_1'))
//        } else if (data_pack == 'bung') {
//            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_bungkus'))
//        } else if (data_pack == 'pall') {
//            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_pallet'))
//        } else if (data_pack == 'buc') {
//            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_bucket'))
//        } else if (data_pack == 'bo') {
//            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_box'))
//        } else if (data_pack == 'dru') {
//            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_drum'))
//        }
//	})
WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit'))

WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__waste_id'), '4')

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_48'))

