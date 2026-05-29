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
//6040824, '214215','109773'
List<Integer> nik = ['7221118','443', ]
//String nik = ['443', '7221118']//['6040824', '109773', '214215']

List<Integer> day = [0]

nik.each({ def data_nik ->

	day.each({ def data_day ->
		LocalDate today = LocalDate.now().plusDays(data_day)
				
		String formattedDate = today.format(DateTimeFormatter.ofPattern('yyMMdd'))
	
		WebUI.callTestCase(findTestCase('Test Cases/17. Phoenix/Login'), [('username') : data_nik, ('password') : 'RigbBhfdqOBGNlJIWM1ClA=='], 
				FailureHandling.STOP_ON_FAILURE)

		WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/button_Skip to Main Content_t_Button_navControl'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/span_Transaction'))

//7221118
if (data_nik == '7221118') {
WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/div_Material  Sub Assembly'))
} else { //443
WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/div_Material  Sub Assembly (1)')) 
}

int total = 0
int data_skip = 0

//request_type.each({ def data_request_type ->

//	req_numb.each({ def data_req_numb ->
		total = (total + 1)
		println('total : ' + total)
		println('data_skip : ' + data_skip)
		if (total > data_skip) {
	
			WebUI.setText(findTestObject('Object Repository/Phoenix/input_Add Material_report_material_ig_toolb_0a9a13'), data_nik + 
			    '\n')
			
			WebUI.setText(findTestObject('Object Repository/Phoenix/input_Add Material_report_material_ig_toolb_0a9a13'), 'DRAFT' + 
			    '\n')
			
			WebUI.setText(findTestObject('Object Repository/Phoenix/input_Add Material_report_material_ig_toolb_0a9a13'), formattedDate +'\n')
			
//			WebUI.setText(findTestObject('Object Repository/Phoenix/input_Add Material_report_material_ig_toolb_0a9a13'), data_request_type)
			
//			WebUI.setText(findTestObject('Object Repository/Phoenix/input_Add Material_report_material_ig_toolb_0a9a13'), data_req_numb)
			
			
			
			WebUI.click(findTestObject('Object Repository/Phoenix/Page_Material  Sub Assembly/span_concat(Search for , , -A, , )_u-selector'))
			
			WebUI.click(findTestObject('Object Repository/Phoenix/Page_Material  Sub Assembly/button_Request'))
			
			WebUI.delay(3)
			
			WebUI.click(findTestObject('Object Repository/Phoenix/Page_Material  Sub Assembly/button_Reset'))
		}
//	})
//})

})
})