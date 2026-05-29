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

WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input_NIK_nik'), '00013')

WebUI.setEncryptedText(findTestObject('Object Repository/WOWS/Page_WOW System/input_Password_password'), '8SQVv/p9jVScEs4/2CZsLw==')

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Login'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Weighing'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_4. Upper-2'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Fast Moving (4)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Solid Type (2)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/span_Form (4)'))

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
                            //di acak 5 kali
                            Collections.shuffle(numbers)
                        }
                        
                        println('Random : ' + numbers.get(Index))

                        if (total > data_skip) {
                            WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__scan'), numbers.get(
                                    Index).toString())

                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit'))

                            if (((count >= 2) && (count <= weight.size())) && (data_skip < 1)) {
                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit_1'))

                                WebUI.delay(1)

                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Back to Form'))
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
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_A16'))
                                } else if (data_line == '7') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_A17'))
                                } else if (data_line == '8') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_A18'))
                                } else if (data_line == '9') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_A19'))
                                }
                                
                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__waste_id'), 
                                    data_waste_id)

                                WebUI.delay(1)

                                if (data_waste_id == '311') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_311_1'))
                                } else if (data_waste_id == '302') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_302'))
                                } else if (data_waste_id == '303') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_303_1'))
                                } else if (data_waste_id == '349') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_349_1'))
                                } else if (data_waste_id == '357') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_357'))
                                } else if (data_waste_id == '366') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_366'))
                                } else if (data_waste_id == '370') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_370'))
                                } else if (data_waste_id == '383') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_383'))
                                } else if (data_waste_id == '394') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_394'))
                                } else if (data_waste_id == '310') {
                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_310'))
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

