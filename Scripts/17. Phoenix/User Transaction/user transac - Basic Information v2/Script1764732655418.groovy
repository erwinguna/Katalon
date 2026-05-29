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
import java.time.LocalDate as LocalDate
import java.time.format.DateTimeFormatter as DateTimeFormatter

String nik = '7221118'

WebUI.callTestCase(findTestCase('Test Cases/17. Phoenix/Login'), [('username') : nik, ('password') : 'RigbBhfdqOBGNlJIWM1ClA=='], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/button_Skip to Main Content_t_Button_navControl'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/span_Transaction'))

if (nik == '7221118') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/div_Material  Sub Assembly') //443
        )
} else {//443
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/div_Material  Sub Assembly (1)'))
}

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Material  Sub Assembly/button_Add Material'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_STYLE'))

//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text'),
//	'FZ2155-102')
WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text'), 
    'FV6141-102')

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_FV6141-102'))

//WebUI.selectOptionByValue(findTestObject('Object Repository/Phoenix/Attribute/dropdown_style'), 'FZ2155-102', false)
WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_CATEGORY_AREA'))

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (category_area)'), 
    'adhesive')

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_ADHESIVE'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_ITEM_NUMBER'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_PH.ADH.ASSY-63000 - ASSEMBLING BONDGAP REPAIR'))

//WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_MODEL'))
//WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_M VAPOR LITE 3 HC - FZ2155 - 1762590 -WH_7a86ad'))
WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_BUCKET'))

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (bucket)'), 
    '250630SO')

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_250630SO'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_REQUEST_TYPE'))

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (req_type)'), 
    'Bon Merah')

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_Bon Merah (BM)'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_NCVS'))

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (ncvs)'), 
    'Adis 1')

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_All NCVS Adis 1'))

//LocalDate today = LocalDate.now()
//
//String formattedDate = today.format(DateTimeFormatter.ofPattern('MM/dd/yyyy'))
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_NEED_BY_DATE'), formattedDate)
WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_NEED_BY_DATE'), '02/19/2026')

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/div_Basic Infromation                      _bfe992'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_REASON'))

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (reason)'), 
    'Reject Process Upper')

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_BM01-Reject Process Upper'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_RESPONSIBLE_AREA'))

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (responsible_area)'), 
    'ce')

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_CE Department'))

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_REMARK'), 'fake it till you make it')

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_03T'), '1.1')

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_004'), '1.2')

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_04T'), '1.3')

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_005'), '1.4')

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_05T'), '1.')

//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_006'), '1.6')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_06T'), '1.7')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_007'), '1.8')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_07T'), '1,1')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_008'), '1.11')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_08T'), '1.22')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_009'), '1.33')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_09T'), '1.23')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_010'), '12.')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_10T'), '13')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_011'), '14')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_11T'), '15')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_012'), '16')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_12T'), '17.05')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_013'), '1.77')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_13T'), '1')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_014'), '1')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_14T'), '1')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_015'), '1')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_15T'), '1')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_016'), '1')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_16T'), '1')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_017'), '1')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_17T'), '1')
//
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_018'), '1')
WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/button_Next'))

//WebUI.getText(findTestObject(null), FailureHandling.STOP_ON_FAILURE)
WebUI.delay(10)

//WebUI.click(findTestObject('Object Repository/Phoenix/Page_Size Calculation/span_Next'))
WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Size Calculation/input_Search_P1003_DYN_SEARCH'), 'RM.')

WebUI.sendKeys(findTestObject('Object Repository/Phoenix/Page_Size Calculation/input_Search_P1003_DYN_SEARCH'), Keys.chord(Keys.ENTER))
//
//WebUI.click(findTestObject('Object Repository/Phoenix/Page_Size Calculation/input_Report Size Calculation_select-all'))

//WebUI.click(findTestObject('Object Repository/Phoenix/Page_Size Calculation/span_Next'))

if (WebUI.waitForElementVisible(findTestObject('Object Repository/Phoenix/Page_Size Calculation/div_1 error has occurred'), 5, FailureHandling.CONTINUE_ON_FAILURE)) {
	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Size Calculation/input_Report Size Calculation_select-all'))
	
	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Size Calculation/span_Next'))
}

//if (WebUI.waitForElementVisible(findTestObject('Object Repository/Phoenix/Page_Size Calculation/div_1 error has occurred'), 
//    10, FailureHandling.CONTINUE_ON_FAILURE)) {
//    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Size Calculation/input_Report Size Calculation_select-all'))
//
//    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Size Calculation/span_Next'))
//}
//
//// contoh: cocokkan teks yang mengandung "1 error has occurred" tanpa peduli huruf besar/kecil
////boolean match = WebUI.verifyMatch(text, '(?i).*1 error has occurred.*', true, FailureHandling.CONTINUE_ON_FAILURE)
//String text = WebUI.getText(findTestObject('Object Repository/Phoenix/Page_Size Calculation/div_1 error has occurred'), 
//    FailureHandling.STOP_ON_FAILURE)
//
//println(text)
//
//WebUI.click(findTestObject('Object Repository/Phoenix/Page_Size Calculation/div_1 error has occurred'))
//
//WebUI.acceptAlert()
//
//WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_All NCVS Adis 1'))
//
//WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_All NCVS Adis 2'))

