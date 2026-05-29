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

//'6741117',	'2830523'
List<Integer> nik = ['2830523','6741117',]
int data = 85  //85
int data_skip = 0
//90-50=40
List<Integer> day = [0]

nik.each({ def data_nik ->

WebUI.callTestCase(findTestCase('Test Cases/17. Phoenix/Login'), [('username') : data_nik, ('password') : 'RigbBhfdqOBGNlJIWM1ClA=='], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/button_Skip to Main Content_t_Button_navControl'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/span_Transaction'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/span_Transaction_a-TreeView-toggle'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/div_PreApproval'))

day.each({ def data_day ->
	LocalDate today = LocalDate.now().plusDays(data_day)
	
	String formattedDate = today.format(DateTimeFormatter.ofPattern('yyMMdd'))
	
WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Pre Approval/input_Export Excel_pre_approval_rpt_ig_tool_d470f1'),
	formattedDate +'\n')




for (int i = data_skip; i < data; i++) {
	println('===================================================================== ')
	println('NIK : ' + data_nik)
	println('TOTAL DATA : ' + i)
	if (WebUI.waitForElementVisible(findTestObject('Object Repository/Phoenix/Page_Pre Approval/img_Status_apex-edit-view'), 5, FailureHandling.CONTINUE_ON_FAILURE)) {
		WebUI.click(findTestObject('Object Repository/Phoenix/Page_Pre Approval/img_Status_apex-edit-view'))
		
		//WebUI.click(findTestObject('Object Repository/Phoenix/Page_Detail Validate Stock/input_Report Size Run Calculation_select-all'))
		
		WebUI.click(findTestObject('Object Repository/Phoenix/Page_Detail Validate Stock/span_Validate'))
		
		WebUI.click(findTestObject('Object Repository/Phoenix/Page_Detail Validate Stock/button_OK (2)'))
	}
}
WebUI.click(findTestObject('Object Repository/Phoenix/Page_Material  Sub Assembly/button_Reset'))
data_skip = 0
})
})

