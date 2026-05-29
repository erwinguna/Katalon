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

WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input_NIK_nik'), '00011')

WebUI.setEncryptedText(findTestObject('Object Repository/WOWS/Page_WOW System/input_Password_password'), '8SQVv/p9jVScEs4/2CZsLw==')

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Login'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Weighing'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_3. Upper-1'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Slow Moving (4)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Solid Type (6)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/span_Form (8)'))

WebUI.setViewPortSize(480, 1020)

int total = 0

int data_skip = 0

List<Integer> numbers = random_numb

line.each({ def data_line ->
        waste_id.each({ def data_waste_id ->
                int count = 0

                weight.eachWithIndex({ def data_weight, def Index ->
                        total = (total + 1)

                        count = (count + 1)

                        for (int i = 0; i < 5; i++) {
                            //shuffled 5 times
                            Collections.shuffle(numbers)
                        }
                        
                        println('Random : ' + numbers.get(Index))

                        if (total > data_skip) {
                            WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__scan'), numbers.get(
                                    Index).toString())

                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit'))

                            if (((count >= 2) && (count <= weight.size())) && (data_skip <= 1)) {
                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit_1'))

                                WebUI.delay(1)

                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Back to Form (2)'))
                            } else {
                                data_skip = 0

                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__line'), data_line)

                                WebUI.delay(1)

                                if (data_line == '1') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_1'))
                                } else if (data_line == '2') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_2'))
                                } else if (data_line == '3') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_3'))
                                } else if (data_line == '4') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_4'))
                                } else if (data_line == '5') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_5'))
                                } else if (data_line == '6') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_6'))
                                } else if (data_line == '7') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_7'))
                                } else if (data_line == '8') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_8'))
                                }
                                
                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__waste_id'), 
                                    data_waste_id)

                                WebUI.delay(1)

                                if (data_waste_id == '811') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_811'))
                                } else if (data_waste_id == '820') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_820'))
                                } else if (data_waste_id == '813') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_813'))
                                } else if (data_waste_id == '814') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_814'))
                                } else if (data_waste_id == '815') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_815'))
                                } else if (data_waste_id == '816') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_816'))
                                } else if (data_waste_id == '817') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_817'))
                                } else if (data_waste_id == '818') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_818'))
                                } else if (data_waste_id == '819') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_819'))
                                } else if (data_waste_id == '810') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_810'))
                                } else if (data_waste_id == '295') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_295'))
                                } else if (data_waste_id == '812') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_812'))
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

