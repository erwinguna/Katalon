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
import java.util.Arrays as Arrays
import java.util.Collections as Collections

WebUI.openBrowser('')

WebUI.navigateToUrl('http://10.1.1.40:45/login')

WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input_NIK_nik'), '0009')

WebUI.setEncryptedText(findTestObject('Object Repository/WOWS/Page_WOW System/input_Password_password'), '8SQVv/p9jVScEs4/2CZsLw==')

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Login'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Weighing'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_3. Upper-1'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Fast Moving_1'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Solid Type_1_2'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/span_Form (1)'))

WebUI.setViewPortSize(480, 1020)

int total = 0

int data_skip = 0

List<Integer> numbers = random_numb

line.each({ def data_line ->
        waste_id.each({ def data_waste_id ->
                int count = 0

                weight.eachWithIndex({ def data_weight, def Index ->
                        //                weight.each({ def data_weight ->
                        total = (total + 1)

                        count = (count + 1)

                        for (int i = 0; i < 5; i++) {
                            //di acak 5 kali
                            Collections.shuffle(numbers)
                        }
                        
                        println('Random : ' + numbers.get(Index))

                        if (total > data_skip) {
                            WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__scan'), numbers.get(
                                    Index).toString())

                            //							WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__scan'), data_weight)
                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit'))

                            if (((count >= 2) && (count <= weight.size())) && (data_skip <= 1)) {
                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit_1'))

                                WebUI.delay(1)

                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Back to Form'))
                            } else {
                                data_skip = 0

                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__line'), data_line)

                                WebUI.delay(1)

                                if (data_line == '1') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Line 1'))
                                } else if (data_line == '2') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Line 2'))
                                } else if (data_line == '3') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Line 3_1'))
                                } else if (data_line == '4') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Line 4'))
                                } else if (data_line == '5') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Line 5'))
                                }
                                
                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__waste_id'), 
                                    data_waste_id)

                                WebUI.delay(1)

                                if (data_waste_id == '262') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_262'))
                                } else if (data_waste_id == '202') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_202'))
                                } else if (data_waste_id == '269') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_269'))
                                } else if (data_waste_id == '204') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_204'))
                                } else if (data_waste_id == '287') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_287'))
                                } else if (data_waste_id == '292') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_292'))
                                } else if (data_waste_id == '280') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_280'))
                                } else if (data_waste_id == '270') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_270'))
                                } else if (data_waste_id == '265') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_265'))
                                } else if (data_waste_id == '261') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_261'))
                                } else if (data_waste_id == '242') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_242'))
                                } else if (data_waste_id == '212') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_212'))
                                } else if (data_waste_id == '296') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_296'))
                                }
                                
                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit_1'))

                                WebUI.delay(1)

                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Back to Form'))
                            }
                            
                            if (count == weight.size()) {
                                WebUI.refresh()
                            }
                        }
                    })
            })
    })

