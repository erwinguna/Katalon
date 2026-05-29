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

WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input_NIK_nik'), '0007')

WebUI.setEncryptedText(findTestObject('Object Repository/WOWS/Page_WOW System/input_Password_password'), '8SQVv/p9jVScEs4/2CZsLw==')

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Login'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Weighing'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_2. Rubber'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Slow Moving (2)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Solid Type (3)'))

//WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/span_Form (5)'))
WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Form (7)'))

WebUI.setViewPortSize(480, 1020)

int kelipatandari = 9

int kelipatan = 20

int total = 0

int data_skip = 0

List<Integer> numbers = random_numb

List<Integer> ColorType = Arrays.asList('N', 'Light', 'Dark')

shift.each({ def data_shift ->
        line.each({ def data_line ->
                waste_id.each({ def data_waste_id ->
                        model_id.each({ def data_model_id ->
                                int count = 0

                                //				weight.each({ def data_weight ->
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
                                                //						==========================================================================================
                                                println('total = ' + total)

                                                if (count <= ((defect[Index]).size() + 1)) {
                                                    println('count(inside) = ' + count)

                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Add Defect (1)'))

                                                    WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input_Add Defect_defects.0.category_defect'), 
                                                        'c')

                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_C-GRADE( DDR )'))

                                                    WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__defects.0.defect'), 
                                                        defect[Index])

                                                    if ((defect[Index]) == 'tear') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Tearing'))
                                                    } else if ((defect[Index]) == 'age') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Shrink Age'))
                                                    } else if ((defect[Index]) == 'over') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Over Trimming'))
                                                    } else if ((defect[Index]) == 'color') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Different Color'))
                                                    } else if ((defect[Index]) == 'hol') {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Hole'))
                                                    }
                                                    
                                                    println('kelipatan = ' + kelipatandari)

                                                    if (count == 3) {
                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Add Defect (1)'))

                                                        WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__defects.1.category_defect'), 
                                                            'c')

                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_C-GRADE( DDR )_1'))

                                                        WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__defects.1.defect'), 
                                                            'hole')

                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Hole_1'))
                                                    } else if (total == kelipatandari) {
                                                        kelipatandari = (kelipatandari + kelipatan)

                                                        println('kelipatan(inside) = ' + kelipatandari)

                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Add Defect'))

                                                        WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__defects.1.category_defect'), 
                                                            'c')

                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_C-GRADE( DDR )_1'))

                                                        WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__defects.1.defect'), 
                                                            'hole')

                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Hole_1'))

                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Add Defect'))

                                                        WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__defects.2.category_defect'), 
                                                            'c')

                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_C-GRADE( DDR )_1_2'))

                                                        WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__defects.2.defect'), 
                                                            'con')

                                                        WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_Contamination_1'))
                                                    }
                                                }
                                                
                                                //						==========================================================================================
                                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Submit_1'))

                                                WebUI.delay(1)

                                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Back to Form (2)'))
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
                                                    data_waste_id)

                                                WebUI.delay(1)

                                                if (data_waste_id == '04') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_504'))
                                                } else if (data_waste_id == '73') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_573'))
                                                } else if (data_waste_id == '82') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_582'))
                                                } else if (data_waste_id == '57') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_557'))
                                                } else if (data_waste_id == '99') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_99'))
                                                }
                                                
                                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__model_name'), 
                                                    'pro')

                                                WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_CHALLENGE PRO CLY'))

                                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__model_id'), 
                                                    data_model_id)

                                                WebUI.delay(1)

                                                if (data_model_id == '001') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FJ1808-001'))
                                                } else if (data_model_id == '100') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FN4702-100'))
                                                } else if (data_model_id == '006') {
                                                    WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/li_FJ7767-006'))
                                                }
                                                
                                                for (int i = 0; i < 5; i++) {
                                                    Collections.shuffle(ColorType)
                                                }
                                                
                                                WebUI.setText(findTestObject('Object Repository/WOWS/Page_WOW System/input__color_type'), 
                                                    ColorType.get(Index))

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

WebUI.acceptAlert()

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/span_Form (5)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/div_Form (7)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Add Defect (1)'))

WebUI.click(findTestObject('Object Repository/WOWS/Page_WOW System/button_Add Defect (1)'))

