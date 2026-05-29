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

WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input_NIK_nik'), '0005')

WebUI.setEncryptedText(findTestObject('Object Repository/WOWS/Page_WOW System/input_Password_password'), '8SQVv/p9jVScEs4/2CZsLw==')

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Login'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Weighing'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_2. Rubber'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Fast Moving (3)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Solid Type_1_2 (1)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/span_Form (2)'))

WebUI.setViewPortSize(480, 1020)

int total = 0

int data_skip = 0

List<Integer> numbers = random_numb

List<Integer> ColorType = Arrays.asList('N', 'Light', 'Dark')

shift.each({ def data_shift ->
        line.each({ def data_line ->
                waste_id.each({ def data_waste_id ->
                        model_id.each({ def data_model_id ->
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
                                            WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__scan'), 
                                                numbers.get(Index).toString())

                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit'))

                                            if (((count >= 2) && (count <= weight.size())) && (data_skip <= 1)) {
                                                for (int i = 0; i < 5; i++) {
                                                    Collections.shuffle(ColorType)
                                                }
                                                
                                                
                                                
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
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_CLine 102'))
                                                } else if (data_line == '3') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Ka Line 031'))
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
                                                    data_waste_id)

                                                WebUI.delay(1)

                                                if (data_waste_id == '1') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_101'))
                                                } else if (data_waste_id == '2') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_182'))
                                                } else if (data_waste_id == '3') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_193'))
                                                } else if (data_waste_id == '4') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_174'))
                                                } else if (data_waste_id == '5') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_155'))
                                                } else if (data_waste_id == '6') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_166'))
                                                } else if (data_waste_id == '7') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_171'))
                                                } else if (data_waste_id == '8') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_180'))
                                                } else if (data_waste_id == '9') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_189'))
                                                }
                                                
                                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__model_name'), 
                                                    'c')

                                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_COURT LITE 4 HC'))

                                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__model_id'), 
                                                    data_model_id)

                                                WebUI.delay(1)

                                                if (data_model_id == '102') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FV6141-102_1'))
                                                } else if (data_model_id == '003') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_HQ1465-003_1'))
                                                } else if (data_model_id == '002') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_DV0496-002'))
                                                } else if (data_model_id == '400') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_HQ1465-400_1'))
                                                } else if (data_model_id == '105') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FD2746-105_1'))
                                                } else if (data_model_id == '157') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FD5118-157_1'))
                                                } else if (data_model_id == '001') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FV6148-001'))
                                                }
                                                
                                                for (int i = 0; i < 5; i++) {
                                                    Collections.shuffle(ColorType)
                                                }
                                                
                                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__color_type'), ColorType.get(Index))

                                                WebUI.delay(1)

                                                println('ColorType = ' + ColorType.get(Index))

                                                if (ColorType.get(Index) == 'N') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_NA'))
                                                } else if (ColorType.get(Index) == 'Dark') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Dark'))
                                                } else if (ColorType.get(Index) == 'Light') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Light'))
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

