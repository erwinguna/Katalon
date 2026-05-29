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

WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input_NIK_nik'), '0006')

WebUI.setEncryptedText(findTestObject('Object Repository/WOWS/Page_WOW System/input_Password_password'), '8SQVv/p9jVScEs4/2CZsLw==')

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Login'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Weighing'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_2. Rubber'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Fast Moving (3)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Hazardous Type (4)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/span_Form (3)'))

WebUI.setViewPortSize(480, 1020)

int total = 0

int data_skip = 0

List<Integer> numbers = random_numb

shift.each({ def data_shift ->
        line.each({ def data_line ->
                waste_id.each({ def data_waste_id ->
                        pack.each({ def data_pack ->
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
                                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit_1'))

                                                WebUI.delay(1)

                                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Back to Form' //												WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_531'))
                                                        ) //												
                                                    ) //												WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_551'))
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
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Aline301'))
                                                } else if (data_line == '5') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_51Aline 01'))
                                                } else if (data_line == '9') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Aline901'))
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

                                                if (data_waste_id == '59') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_559'))
                                                } else if (data_waste_id == '21') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_521'))
                                                } else if (data_waste_id == '15') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_115'))
                                                } else if (data_waste_id == '17') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_117'))
                                                }
                                                
                                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input_Packaging_packaging_id'), 
                                                    data_pack)

                                                WebUI.delay(1)

                                                if (data_pack == 'jeri') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Jerigen_1'))
                                                } else if (data_pack == 'bung') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_bungkus'))
                                                } else if (data_pack == 'pall') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_pallet'))
                                                } else if (data_pack == 'buc') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_bucket'))
                                                } else if (data_pack == 'bo') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_box'))
                                                } else if (data_pack == 'dru') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_drum'))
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

