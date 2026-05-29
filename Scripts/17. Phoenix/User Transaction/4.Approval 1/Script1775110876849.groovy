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

//[MFG] 65 '4021014', ||   [PCC]  60 '3640114','1720996',


List<Integer> nik = ['3640114','4021014','1720996',]

int data = 0 //60

int data_skip = 16

List<Integer> day = [0]

day.each({ def data_day ->
LocalDate today = LocalDate.now().plusDays(data_day)

String formattedDate = today.format(DateTimeFormatter.ofPattern('yyMMdd'))

nik.each({ def data_nik ->


WebUI.callTestCase(findTestCase('Test Cases/17. Phoenix/Login'), [('username') : data_nik, ('password') : 'RigbBhfdqOBGNlJIWM1ClA=='], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/button_Skip to Main Content_t_Button_navControl'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/span_Transaction'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/span_Transaction_a-TreeView-toggle'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/div_Approval1'))

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Approval 1/input_Export Excel_approval_1_rpt_ig_toolba_eb3cef'),
	formattedDate +'\n')

if (data_nik == '4021014') {
	data = 65
}else{
	data = 30
}
//int total = 0

	for (int i = data_skip; i < data; i++) {
		println('===================================================================== ')
		println('NIK : ' + data_nik)
		println('total Approval 1 : ' + i)
		println('data_skip Approval 1 : ' + data_skip)
		println('total data : ' + data)
		
//		if (total > data_skip) {
	//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Approval 1/input_Export Excel_approval_1_rpt_ig_toolba_eb3cef'), 
	//    RN)
			if (WebUI.waitForElementVisible(findTestObject('Object Repository/Phoenix/Page_Approval 1/img_STATUS_apex-edit-view'), 5, FailureHandling.CONTINUE_ON_FAILURE)) {
				WebUI.click(findTestObject('Object Repository/Phoenix/Page_Approval 1/img_STATUS_apex-edit-view'))
		
				//WebUI.click(findTestObject('Object Repository/Phoenix/Page_Detail Validate Stock/input_Report Size Run Calculation_select-all'))
				
				WebUI.click(findTestObject('Object Repository/Phoenix/Page_Detail Validate Stock/span_Validate'))
				
				WebUI.click(findTestObject('Object Repository/Phoenix/Page_Detail Validate Stock/button_OK (2)'))
			}
//		}
//		total = (total + 1)
	}
	
	data_skip = 0
})

})