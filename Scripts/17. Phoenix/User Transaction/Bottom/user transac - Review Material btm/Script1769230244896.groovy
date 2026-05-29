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
import java.util.Collections as Collections

//443 -- 6040824  -- 021750 --7221118 --109773 --216661
String nik_param = '443'

data_nik = nik_param

//nik.each({ def data_nik ->216661216661
//TRX BTM
int total = 0

int data_skip = 8

WebUI.callTestCase(findTestCase('Test Cases/17. Phoenix/Login'), [('username') : data_nik, ('password') : 'RigbBhfdqOBGNlJIWM1ClA=='], 
    FailureHandling.STOP_ON_FAILURE)

//3130723
//(user1234) 9KzOjDimb7zsqjjOXXaQnQ==
//443 - PCC / 7221118 - MFG
//(12345678) RigbBhfdqOBGNlJIWM1ClA==
WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/button_Skip to Main Content_t_Button_navControl'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/span_Transaction'))

if (data_nik == '7221118') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/div_Material  Sub Assembly')) //443
} else {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/div_Material  Sub Assembly (1)'))
}

//WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/div_Material  Sub Assembly (1)'))
List<Integer> style2 = ['FV6141-102', 'FZ2155-102', 'II7343-100']

//'FV6141-102','FZ2155-102','II7343-100','343938-639'
//	for (int i = 0; i < 5; i++) {
//	    Collections.shuffle(style2)
//	}
//
//	println('style2 : ' + style2.get(1))
//
//style2.each({ def data_style ->
style.each({ def data_style ->
        println('loop data_style review: ' + data_style)

        area.each({ def data_area ->
                request_type.each({ def data_request_type ->
                        if (total > data_skip) {
                            WebUI.callTestCase(findTestCase('Test Cases/17. Phoenix/User Transaction/Bottom/user transac - basic information btm'), 
                                [('style_param') : data_style, ('area_param') : data_area, ('bon_type_param') : data_request_type], 
                                FailureHandling.STOP_ON_FAILURE)

                            WebUI.delay(10)

                            WebUI.callTestCase(findTestCase('Test Cases/17. Phoenix/User Transaction/Bottom/user transac - size calculation btm'), 
                                [:], FailureHandling.STOP_ON_FAILURE)

                            //                WebUI.click(findTestObject('Object Repository/Phoenix/Page_Review Material/input_Report Size Run Calculation_select-all'))
                            WebUI.delay(1)

                            WebUI.click(findTestObject('Object Repository/Phoenix/Page_Review Material/span_Submit Material'))

                            WebUI.delay(2)
                        }
                        
                        println('total btm: ' + total)

                        println('data_skip btm: ' + data_skip)

                        total = (total + 1)
                    })
            })
    })

