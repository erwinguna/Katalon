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

WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input_NIK_nik'), '00017')

WebUI.setEncryptedText(findTestObject('Object Repository/WOWS/Page_WOW System/input_Password_password'), '8SQVv/p9jVScEs4/2CZsLw==')

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Login'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Weighing'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_5. Stockfit'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Fast Moving (5)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Solid Type (5)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Form (11)'))

WebUI.setViewPortSize(480, 1020)

int total = 0

int data_skip = 373

List<Integer> numbers = random_numb

shift.each({ def data_shift ->
        line.each({ def data_line ->
                waste_id.each({ def data_waste_id ->
                        model_name.each({ def data_model_name ->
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
                                                println((((('total = ' + total) + ' || count = ') + count) + ' || data skip =') + 
                                                    data_skip)

                                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit_1'))

                                                WebUI.delay(1)

                                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Back to Form'))
                                            } else {
                                                data_skip = 0

                                                println((((('(2) \ttotal = ' + total) + ' || count = ') + count) + ' || data skip =') + 
                                                    data_skip)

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
                                                
                                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__waste_id'), 
                                                    data_waste_id)

                                                WebUI.delay(1)

                                                if (data_waste_id == '411') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_411'))
                                                } else if (data_waste_id == '402') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_402'))
                                                } else if (data_waste_id == '413') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_413'))
                                                } else if (data_waste_id == '443') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_443'))
                                                } else if (data_waste_id == '455') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_455'))
                                                } else if (data_waste_id == '467') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_467'))
                                                } else if (data_waste_id == '476') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_476'))
                                                } else if (data_waste_id == '481') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_481'))
                                                } else if (data_waste_id == '493') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_493'))
                                                } else if (data_waste_id == '404') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_404'))
                                                }
                                                
                                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__model_name'), 
                                                    data_model_name)

                                                if (data_model_name == 'pro') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_CHALLENGE PRO CLY'))

                                                    List<Integer> data_model_id = Arrays.asList('001', '100', '006')

                                                    for (int i = 0; i < 3; i++) {
                                                        Collections.shuffle(data_model_id)
                                                    }
                                                    
                                                    WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__model_id'), 
                                                        data_model_id.get(0))

                                                    WebUI.delay(1)

                                                    if (data_model_id.get(0) == '001') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FJ1808-001'))
                                                    } else if (data_model_id.get(0) == '100') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FN4702-100'))
                                                    } else if (data_model_id.get(0) == '006') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FJ7767-006'))
                                                    }
                                                } else if (data_model_name == 'air') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_AIR HEIGHT'))

                                                    List<Integer> data_model_id = Arrays.asList('001', '100', '107')

                                                    for (int i = 0; i < 3; i++) {
                                                        Collections.shuffle(data_model_id)
                                                    }
                                                    
                                                    WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__model_id'), 
                                                        data_model_id.get(0))

                                                    if (data_model_id.get(0) == '001') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_CI0603-001'))
                                                    } else if (data_model_id.get(0) == '100') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_CI0603-100'))
                                                    } else if (data_model_id.get(0) == '107') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_CI0603-107'))
                                                    }
                                                } else if (data_model_name == 'free') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_DYNAMO FREE TD'))

                                                    List<Integer> data_model_id = Arrays.asList('081', '686')

                                                    for (int i = 0; i < 3; i++) {
                                                        Collections.shuffle(data_model_id)
                                                    }
                                                    
                                                    WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__model_id'), 
                                                        data_model_id.get(0))

                                                    if (data_model_id.get(0) == '081') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_CI1186-081'))
                                                    } else if (data_model_id.get(0) == '686') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_CI1188-686'))
                                                    }
                                                } else if (data_model_name == 'midsole') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_MD RUNNER 2 MIDSOLE M'))

                                                    List<Integer> data_model_id = Arrays.asList('001', '010', '410')

                                                    for (int i = 0; i < 3; i++) {
                                                        Collections.shuffle(data_model_id)
                                                    }
                                                    
                                                    WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__model_id'), 
                                                        data_model_id.get(0))

                                                    if (data_model_id.get(0) == '001') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_749794-001'))
                                                    } else if (data_model_id.get(0) == '010') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_749794-010_1'))
                                                    } else if (data_model_id.get(0) == '410') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_749794-410'))
                                                    }
                                                } else if (data_model_name == 'immor') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_GIANNIS IMMORTALITY 4 GS'))

                                                    WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__model_id'), 
                                                        '301')

                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FZ6734-301'))
                                                } else if (data_model_name == 'cross') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_CROSSCOURT GS'))

                                                    List<Integer> data_model_id = Arrays.asList('001', '002')

                                                    for (int i = 0; i < 3; i++) {
                                                        Collections.shuffle(data_model_id)
                                                    }
                                                    
                                                    WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__model_id'), 
                                                        data_model_id.get(0))

                                                    if (data_model_id.get(0) == '001') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FN2231-001'))
                                                    } else if (data_model_id.get(0) == '002') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FN2231-002'))
                                                    }
                                                } else if (data_model_name == 'nike') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_NIKE COURT VISION LO NN(promo)'))

                                                    WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__model_id'), 
                                                        '115')

                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_DH2987-115'))
                                                } else if (data_model_name == 'vapor') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_TIP VAPOR LITE 3'))

                                                    List<Integer> data_model_id = Arrays.asList('001', '101')

                                                    for (int i = 0; i < 3; i++) {
                                                        Collections.shuffle(data_model_id)
                                                    }
                                                    
                                                    WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__model_id'), 
                                                        data_model_id.get(0))

                                                    if (data_model_id.get(0) == '001') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_BP2.FZ2155-001'))
                                                    } else if (data_model_id.get(0) == '101') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_BP2.FZ2156-101'))
                                                    }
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

