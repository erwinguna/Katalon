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
import java.time.LocalDate as LocalDate
import java.time.format.DateTimeFormatter as DateTimeFormatter
import java.util.Collections as Collections

List<Integer> data_remark = remark

List<Integer> data_priority = priority_st

List<Integer> data_area = Area

//List<Integer> data_style = style

List<Integer> data_bucket_II7343_100 = bucket_II7343_100

List<Integer> data_bucket_FV6141_102 = bucket_FV6141_102

List<Integer> data_bucket_FZ2155_102 = bucket_FZ2155_102

List<Integer> data_request_type = request_type

List<Integer> data_ncvs = ncvs

List<Integer> data_reason_bb = reason_bb

List<Integer> data_reason_bm = reason_bm

List<Integer> data_department = department

//WebUI.callTestCase(findTestCase('Test Cases/17. Phoenix/Login'), [('username') : '444', ('password') : 'RigbBhfdqOBGNlJIWM1ClA=='], 
//    FailureHandling.STOP_ON_FAILURE)

//WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/button_Skip to Main Content_t_Button_navControl'))
//
//WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/span_Transaction'))
//
//WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/div_Material  Sub Assembly'))

//WebUI.click(findTestObject('Object Repository/Phoenix/Page_PHOENIX-APP-DEV/div_Material  Sub Assembly (1)'))



WebUI.click(findTestObject('Object Repository/Phoenix/Page_Material  Sub Assembly/button_Add Material'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_STYLE'))


//	for (int i = 0; i < 5; i++) {
//	    Collections.shuffle(data_style)
//	}
//	
//	println('data_style : ' + data_style.get(1))
//	
//	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text'), 
//	    style.get(1))
//	
//	if (data_style.get(1) == 'FV6141-102') {
//	    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_FV6141-102'))
//	} else if (data_style.get(1) == 'II7343-100') {
//	    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_II7343-100'))
//	} else if (data_style.get(1) == 'FZ2155-102') {
//	    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_FZ2155-102'))
//	}
	

println('loop style_param 1 : ' + style_param)

	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text'),
		style_param)
	
	println('loop style_param 2 : ' + style_param)
	
	if (style_param == 'FV6141-102') {
		WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_FV6141-102'))
	} else if (style_param == 'II7343-100') {
		WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_II7343-100'))
	} else if (style_param == 'FZ2155-102') {
		WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_FZ2155-102'))
	} else if (style_param == '343938-639') {
		WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_343938-639'))
	}


//WebUI.selectOptionByValue(findTestObject('Object Repository/Phoenix/Attribute/dropdown_style'), 'FZ2155-102', false)
WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_CATEGORY_AREA'))

//for (int i = 0; i < 5; i++) {
//    Collections.shuffle(data_area)
//}
//println('data_area : ' + data_area.get(1))

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (category_area)'), 
    area_param)
if (area_param == 'all') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_ALL AREA'))
} else if (area_param == 'adhesive') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_ADHESIVE'))
} else if (area_param == 'upper') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_UPPER'))
} else if (area_param == 'bottom') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_BOTTOM'))
}


WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_ITEM_NUMBER'))

if (area_param == 'upper') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_FG.MAN.FZ2155-102 - M VAPOR LITE 3 HC - _ee4b1f'))
} else if (area_param == 'adhesive') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_PH.ADH.ASSY-63000 - ASSEMBLING BONDGAP REPAIR'))
} else if (area_param == 'bottom') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_PH.ASF.BIO-OXALID - STOCKFIT DEGRESER BI_f972d9'))
} else if (area_param == 'all') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_FG.MAN.FZ2155-102 - M VAPOR LITE 3 HC - _ee4b1f'))
}

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_BUCKET'))

//II7343-100
// 260119SO, 251110SO, 251103SO, 251027SO
//FZ2155-102
// 250818SO, 250811SO, 250804SO, 250721SO
//FV6141-102
// 251013SO, 251006SO, 250630SO, 250210SO
//if (data_style.get(1) == 'FV6141-102') {
if (style_param == 'FV6141-102') {
    for (int i = 0; i < 5; i++) {
        Collections.shuffle(data_bucket_FV6141_102)
    }
    
    println('data_bucket_FV6141_102 : ' + data_bucket_FV6141_102.get(1))

    WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (bucket)'), 
        data_bucket_FV6141_102.get(1))

    if (data_bucket_FV6141_102.get(1) == '251013SO') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_251013SO'))
    } else if (data_bucket_FV6141_102.get(1) == '251006SO') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_251006SO'))
    } else if (data_bucket_FV6141_102.get(1) == '250630SO') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_250630SO'))
    } else if (data_bucket_FV6141_102.get(1) == '250210SO') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_250210SO'))
    }
//} else if (data_style.get(1) == 'II7343-100') {
} else if (style_param == 'II7343-100') {
    for (int i = 0; i < 5; i++) {
        Collections.shuffle(data_bucket_II7343_100)
    }
    
    println('data_bucket_II7343_100 : ' + data_bucket_II7343_100.get(1))

    WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (bucket)'), 
        data_bucket_II7343_100.get(1))

    if (data_bucket_II7343_100.get(1) == '260119SO') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_260119SO'))
    } else if (data_bucket_II7343_100.get(1) == '251110SO') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_251110SO'))
    } else if (data_bucket_II7343_100.get(1) == '251103SO') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_251103SO'))
    } else if (data_bucket_II7343_100.get(1) == '251027SO') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_251027SO'))
    }
//} else if (data_style.get(1) == 'FZ2155-102') {
} else if (style_param == 'FZ2155-102') {
    for (int i = 0; i < 5; i++) {
        Collections.shuffle(data_bucket_FZ2155_102)
    }
    
    println('data_bucket_FZ2155_102 : ' + data_bucket_FZ2155_102.get(1))

    WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (bucket)'), 
        data_bucket_FZ2155_102.get(1))

    if (data_bucket_FZ2155_102.get(1) == '250818SO') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_250818SO'))
    } else if (data_bucket_FZ2155_102.get(1) == '250811SO') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_250811SO'))
    } else if (data_bucket_FZ2155_102.get(1) == '250804SO') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_250804SO'))
    } else if (data_bucket_FZ2155_102.get(1) == '250721SO') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_250721SO'))
    }
} 
else if (style_param == '343938-639') {
	for (int i = 0; i < 5; i++) {
		Collections.shuffle(data_bucket_FZ2155_102)//	data_bucket_FZ2155_102 => 343938-639
	}

	println('data_bucket_343938-639 : ' + data_bucket_FZ2155_102.get(1))

	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (bucket)'),
		data_bucket_FZ2155_102.get(1))

	if (data_bucket_FZ2155_102.get(1) == '250818SO') {
		WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_250818SO'))
	} else if (data_bucket_FZ2155_102.get(1) == '250811SO') {
		WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_250811SO'))
	} else if (data_bucket_FZ2155_102.get(1) == '250804SO') {
		WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_250804SO'))
	} else if (data_bucket_FZ2155_102.get(1) == '250721SO') {
		WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_250721SO'))
	}
}



WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_REQUEST_TYPE'))

//for (int i = 0; i < 5; i++) {
//    Collections.shuffle(data_request_type)
//}
//
//println('data_request_type : ' + data_request_type.get(1))

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (req_type)'), 
    bon_type_param)

if (bon_type_param == 'Bon Merah') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_Bon Merah (BM)'))
} else if (bon_type_param == 'Bon Biru') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_Bon Biru (BB)'))
}

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_NCVS'))

for (int i = 0; i < 5; i++) {
    Collections.shuffle(data_ncvs)
}

println('data_ncvs : ' + data_ncvs.get(1))

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (ncvs)'), 
    data_ncvs.get(1))

if (data_ncvs.get(1) == '111') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-111'))
} else if (data_ncvs.get(1) == '101') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-101'))
} else if (data_ncvs.get(1) == '102') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-102'))
} else if (data_ncvs.get(1) == '103') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-103'))
} else if (data_ncvs.get(1) == '104') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-104'))
} else if (data_ncvs.get(1) == '105') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-105'))
} else if (data_ncvs.get(1) == '106') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-106'))
} else if (data_ncvs.get(1) == '107') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-107'))
} else if (data_ncvs.get(1) == '109') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-109'))
} else if (data_ncvs.get(1) == '110') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-110'))
} else if (data_ncvs.get(1) == '112') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-112'))
} else if (data_ncvs.get(1) == '113') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-113'))
} else if (data_ncvs.get(1) == '114') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-114'))
} else if (data_ncvs.get(1) == '115') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-115'))
} else if (data_ncvs.get(1) == '116') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-116'))
} else if (data_ncvs.get(1) == '202') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-202'))
} else if (data_ncvs.get(1) == '205') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-205'))
} else if (data_ncvs.get(1) == '210') {
    WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NCVS-210'))
} else if (data_ncvs.get(1) == 'Adis 1') {
	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_All NCVS Adis 1'))
} else if (data_ncvs.get(1) == 'Adis 2') {
	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_All NCVS Adis 2'))
}


LocalDate today = LocalDate.now().plusDays(7)

String formattedDate = today.format(DateTimeFormatter.ofPattern('MM/dd/yyyy'))

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_NEED_BY_DATE'), formattedDate)
//WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_NEED_BY_DATE'), '12/10/2025')
WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/div_Basic Infromation                      _bfe992'))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_REASON'))

if (bon_type_param == 'Bon Merah') {
    for (int i = 0; i < 5; i++) {
        Collections.shuffle(data_reason_bm)
    }
    
    println('data_reason_bm : ' + data_reason_bm.get(1))

    WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (reason)'), 
        data_reason_bm.get(1))

    if (data_reason_bm.get(1) == 'Reject Process Upper') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_BM01-Reject Process Upper'))
    } else if (data_reason_bm.get(1) == 'C Grade Upper') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_BM04-C Grade Upper'))
    } else if (data_reason_bm.get(1) == 'Material Loss') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_BM11-Material Loss'))
    } else if (data_reason_bm.get(1) == 'Development Issue') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_BM18-Development Issue'))
    } else if (data_reason_bm.get(1) == 'Lab Test') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_BM10-Lab Test'))
    } else if (data_reason_bm.get(1) == 'Reject IP Hole') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_BM08-Reject IP Hole'))
    }
} else if (bon_type_param == 'Bon Biru') {
    for (int i = 0; i < 5; i++) {
        Collections.shuffle(data_reason_bb)
    }
    
    println('data_reason_bb : ' + data_reason_bb.get(1))

    WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (reason)'), 
        data_reason_bb.get(1))

    if (data_reason_bb.get(1) == 'Screen Printing') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_BB01-Screen Printing'))
    } else if (data_reason_bb.get(1) == 'Component Loss Vendor') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_BB12-Component Loss Vendor'))
    } else if (data_reason_bb.get(1) == 'Painting') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_BB04-PaintingSpray'))
    } else if (data_reason_bb.get(1) == 'Laminating Vendor') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_BB06-Laminating Vendor'))
    } else if (data_reason_bb.get(1) == 'No Sew Vendor') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_BB08-No Sew Vendor'))
    } else if (data_reason_bb.get(1) == 'Cold Transfer') {
        WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_BB10-Cold Transfer'))
    }
}

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_RESPONSIBLE_AREA'))

for (int i = 0; i < 5; i++) {
    Collections.shuffle(data_department)
}

println('data_department : ' + data_department.get(1))

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (responsible_area)'), 
    data_department.get(1))

if (data_department.get(1) == 'Assembly') {
	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_Assembly Department'))
//	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_Assembly'))
} else if (data_department.get(1) == 'cbmj') {
	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_CBMJ'))
} else if (data_department.get(1) == 'CSC Adis 1') {
	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_CSC Adis 1'))
} else if (data_department.get(1) == 'CSC Adis 2') {
	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_CSC Adis 2'))
} else if (data_department.get(1) == 'Cutting Adis 1') {
	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_Cutting Adis 1'))
} else if (data_department.get(1) == 'Dong Shin') {
	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_Dong Shin'))
} else if (data_department.get(1) == 'No Sew Adis 1') {
	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_No Sew Adis 1'))
} else if (data_department.get(1) == 'MEOD') {
	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_MEOD'))
}

for (int i = 0; i < 5; i++) {
    Collections.shuffle(data_remark)
}

println('data_remark : ' + data_remark.get(1))

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_REMARK'), data_remark.get(1))


for (int i = 0; i < 5; i++) {
	Collections.shuffle(data_priority)
}

println('data_remark : ' + data_priority.get(1))

WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input__P1002_PRIORITY'))

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Search_a-PopupLOV-search apex-item-text (Priority)'),
	data_priority.get(1))

if (data_priority.get(1)== 'normal') {
	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_NORMAL'))
} else if (data_priority.get(1)== 'urgent') {
	WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/li_URGENT'))
}

List<Integer> size = ['1', '2','3','4']
List<Integer> size_value = ['1.1', '2.2']

for (int i = 0; i < 5; i++) {
	Collections.shuffle(size)
	Collections.shuffle(size_value)
}

if (size.get(1) == '1') {
	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_03T'), size_value.get(0))
	
	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_004'), size_value.get(1))
} else if (size.get(1) == '2') {
	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_04T'), size_value.get(0))
	
	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_005'), size_value.get(1))
} else if (size.get(1) == '3') {
	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_03T'), size_value.get(0))
	
	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_04T'), size_value.get(1))
} else if (size.get(1) == '4') {
	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_03T'), size_value.get(0))
	
	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_005'), size_value.get(1))
}

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_05T'), '2.')

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_006'), '4.6')

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_06T'), '1.5')

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_007'), '1.8')

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_07T'), '2.1')

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_008'), '5.57')

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_08T'), '1.22')

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_009'), '1.33')

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_09T'), '5.23')

WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_010'), '2.')


if (style_param != '343938-639') {

	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_011'), '3.90')
	
	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_012'), '3')
	
	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_12T'), '4.05')
	
	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_013'), '1.77')

} else if (style_param == '343938-639') {
	
	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_002'), '3.90')
	
	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_02T'), '3')
	
	WebUI.setText(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/input_Input Size Run_P1002_003'), '4.05')
}



WebUI.click(findTestObject('Object Repository/Phoenix/Page_Basic Infromation/button_Next'))


