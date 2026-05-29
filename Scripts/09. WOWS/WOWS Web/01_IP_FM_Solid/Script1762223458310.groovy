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

WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input_NIK_nik'), '0001')

WebUI.setEncryptedText(findTestObject('Object Repository/WOWS/Page_WOW System/input_Password_password'), '8SQVv/p9jVScEs4/2CZsLw==')

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Login'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Weighing'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_1. IP'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Fast Moving'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Solid Type'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Form'))

WebUI.setViewPortSize(500, 1000)

int total = 0

int data_skip = 0

List<Integer> numbers = random_numb

shift.each({ def data_shift ->
        line.each({ def data_line ->
                waste_id.each({ def data_waste_id ->
                        model_id.each({ def data_model_id ->
                                int count = 0

                                weight.eachWithIndex({ def data_weight, def Index ->
                                        //                                weight.each({ def data_weight ->
                                        total = (total + 1)

                                        count = (count + 1)

                                        for (int i = 0; i < 5; i++) {
                                            //di acak 5 kali
                                            Collections.shuffle(numbers)
                                        }
                                        
                                        println('Random : ' + numbers.get(Index))

                                        if (total > data_skip) {
                                            WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__scan'), 
                                                numbers.get(Index).toString())

                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit'))

                                            if (((count >= 2) && (count <= weight.size())) && (data_skip <= 1)) {
                                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit_1'))

                                                WebUI.delay(1)

                                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Back to Form'))
                                            } else {
                                                data_skip = 0

                                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__line'), 
                                                    data_line)

                                                WebUI.delay(1)

                                                if (data_line == '1') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Line 1'))
                                                } else if (data_line == '2') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Line 2'))
                                                } else if (data_line == '3') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Line 3_1'))
                                                }
                                                
                                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__shift'), 
                                                    data_shift)

                                                WebUI.delay(1)

                                                if (data_shift == '1') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_1_1'))
                                                } else if (data_shift == '2') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_2 (1)'))
                                                } else if (data_shift == '3') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_3_1'))
                                                }
                                                
                                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__waste_id'), 
                                                    '4')

                                                WebUI.delay(1)

                                                if (data_waste_id == '1') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_49'))
                                                } else if (data_waste_id == '2') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_54'))
                                                } else if (data_waste_id == '3') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_74'))
                                                } else if (data_waste_id == '4') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_94'))
                                                }
                                                
                                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__model_name'), 
                                                    'a')

                                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_ALPHA HUARACHE ELT 4 TF'))

                                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__model_id'), 
                                                    data_model_id)

                                                WebUI.delay(1)

                                                if (data_model_id == '157') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FD5118-157'))
                                                } else if (data_model_id == '101') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FV6141-101'))
                                                } else if (data_model_id == '001') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_HQ1465-001'))
                                                } else if (data_model_id == '002') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_DV0496-002'))
                                                } else if (data_model_id == '103') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_HQ1465-103'))
                                                } else if (data_model_id == '400') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_HQ1465-400'))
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
            })
    })

WebUI.acceptAlert()

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_DV0496-002'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FD5118-157'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FV6141-101'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_HQ1465-001'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_DV0496-002'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_HQ1465-103'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_HQ1465-400'))

