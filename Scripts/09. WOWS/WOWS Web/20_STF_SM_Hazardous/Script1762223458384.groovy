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

WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input_NIK_nik'), '00020')

WebUI.setEncryptedText(findTestObject('Object Repository/WOWS/Page_WOW System/input_Password_password'), '8SQVv/p9jVScEs4/2CZsLw==')

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Login'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Weighing'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_5. Stockfit'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Slow Moving (3)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Hazardous Type (6)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/span_Form (7)'))

WebUI.setViewPortSize(500, 1000)

int total = 0

int data_skip = 0

List<Integer> numbers = random_numb

List<Integer> data_pack = pack

shift.each({ def data_shift ->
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
                                    WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__scan'), 
                                        numbers.get(Index).toString())

                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit'))

                                    if (((count >= 2) && (count <= weight.size())) && (data_skip < 1)) {
                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit_1'))

                                        WebUI.delay(1)

                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Back to Form'))
                                    } else {
                                        data_skip = 0

                                        WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__line'), 
                                            data_line)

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
                                        
                                        println('data_waste_id : ' + data_waste_id)

                                        WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__waste_id'), 
                                            data_waste_id)

                                        WebUI.delay(1)

                                        if (data_waste_id == '760') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_760'))
                                        } else if (data_waste_id == '717') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_717'))
                                        } else if (data_waste_id == '721') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_721'))
                                        } else if (data_waste_id == '739') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_739'))
                                        } else if (data_waste_id == '748') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_748'))
                                        } else if (data_waste_id == '752') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_752'))
                                        } else if (data_waste_id == '726') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_726'))
                                        } else if (data_waste_id == '724') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_724'))
                                        } else if (data_waste_id == '738') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_738'))
                                        } else if (data_waste_id == '759') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_759'))
                                        }
                                        
                                        for (int i = 0; i < 5; i++) {
                                            Collections.shuffle(data_pack)
                                        }
                                        
                                        println('data_pack : ' + data_pack.get(Index))

                                        WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input_Packaging_packaging_id'), 
                                            data_pack.get(Index))

                                        WebUI.delay(1)

                                        if (data_pack.get(Index) == 'jeri') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Jerigen_1'))
                                        } else if (data_pack.get(Index) == 'bung') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_bungkus'))
                                        } else if (data_pack.get(Index) == 'pall') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_pallet'))
                                        } else if (data_pack.get(Index) == 'buc') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_bucket'))
                                        } else if (data_pack.get(Index) == 'bo') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_box'))
                                        } else if (data_pack.get(Index) == 'dru') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_drum'))
                                        } else if (data_pack.get(Index) == 'pol') {
                                            WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Polybag'))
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

