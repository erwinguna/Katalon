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

WebUI.navigateToUrl('http://127.0.0.1:8000/scan')

List<Integer> data_weight = weight

List<String> data_format_input

ucc.each({ def data_ucc ->
        //for (int x = 0; x < data_ucc.size(); x++) {
        for (int i = 0; i < 3; i++) {
            //di acak 3 kali
            Collections.shuffle(data_weight)	
        }
		
		data_format_input = [data_weight.get(14).toString()+data_ucc, //noraml
			data_ucc.substring(0, 7)+data_weight.get(14).toString()+data_ucc.substring(7),
			data_weight.get(14).toString() + data_weight.get(24).toString() + data_ucc,
			data_weight.get(14).toString() + data_ucc.substring(0, 10) + data_weight.get(24).toString() + data_ucc.substring(10),
			data_ucc]
			 
			 for (int x = 0; x < 3; x++) {
				 //di acak 3 kali
				 Collections.shuffle(data_format_input)
			 }
        
        println('Random data input : ' + data_format_input.get(0))
		
		
		
		WebUI.setText(findTestObject('Object Repository/FG_scanner_weight/FG_3rd_phase/Page_FG SCANNER/input_SCAN WEIGHT  UCC_input'),
			data_format_input.get(0))

        WebUI.sendKeys(findTestObject('Object Repository/FG_scanner_weight/FG_3rd_phase/Page_FG SCANNER/input_SCAN WEIGHT  UCC_input'), 
            Keys.chord(Keys.ENTER))
    })



