import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.github.kklisura.cdt.protocol.types.browser.Bucket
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

List<Integer> listdefectno = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 1, 2, 3, 4, 5, 6, 7, 8, 9, 1, 2, 3, 4, 5, 1, 2, 3, 1, 2, 3]

List<Integer> listdefectname = ['POOR TRIMMING', 'STAINCONTAMINATION', 'OVERPOOR CEMENT', 'OVERPOOR PRIMER', 'POOROVER GRINDING'
    , 'YELLOWING', 'TEXTURE INCONSISTENCY', 'COLOR DIFFERENCE', 'POOR PAINTING', 'DOUBLE SKIN', 'UNFITTING', 'SHRINKAGE'
    , 'SOLE LAYING', 'REBOUND', 'COLOR BLEEDING', 'OVER TRIMMING', 'CRACK', 'DAMAGE', 'DELAMINATION', 'BOND GAP', 'AIR TRAPBUBBLE'
    , 'UNDER CURE', 'IP HOLE', 'POOROVER BUFFING']

List<Integer> listpotition = ['Pairs', 'Right', 'Left']

List<Integer> listresult = ['C-Grade', 'Rework']

List<Integer> listloop = [1, 2, 3, 4]


WebUI.openBrowser('')

WebUI.navigateToUrl('http://10.1.1.102:3001/login')

WebUI.setText(findTestObject('Object Repository/QMS/Page_Quality Management System/input__nik'), '7221118')

WebUI.setEncryptedText(findTestObject('Object Repository/QMS/Page_Quality Management System/input__password'), 'lsdNNXlVAZI=')

WebUI.click(findTestObject('Object Repository/QMS/Page_Quality Management System/button_Login'))

WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_Transactions'))

//WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/span_Inspection Assembly'))
//WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/span_Inspection Stitching'))
//
WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/span_Inspection Stockfit'))

//looping

po.eachWithIndex({ def data_po, def Index ->

WebUI.setText(findTestObject('Object Repository/QMS/Page_QM System/input__w-full rounded-2xl border px-3 py-2 _30ca1c'), 
    data_po)

selectdropdownbytext(data_po)

//TestObject obj = new TestObject()
//obj.addProperty('xpath', com.kms.katalon.core.testobject.ConditionType.EQUALS, '//li[contains(@class,\'cursor-pointer\') and contains(text(),\'4510467458-20\')]')
//WebUI.click(obj)


WebUI.setText(findTestObject('Object Repository/QMS/Page_QM System/input__w-full rounded-2xl border px-3 py-2 _30ca1c_1'), 
    bucket.get(Index))

selectdropdownbytext(bucket.get(Index))
//TestObject obj1 = new TestObject()
//obj1.addProperty('xpath', com.kms.katalon.core.testobject.ConditionType.EQUALS, '//li[contains(@class,\'cursor-pointer\') and contains(text(),\'250106SO\')]')
//WebUI.click(obj1)

WebUI.setText(findTestObject('Object Repository/QMS/Page_QM System/input__w-full rounded-2xl border px-3 py-2 _30ca1c_1_2'), 
    stylecode.get(Index))

selectdropdownbytext(stylecode.get(Index))
//TestObject obj2 = new TestObject()
//obj2.addProperty('xpath', com.kms.katalon.core.testobject.ConditionType.EQUALS, '//li[contains(@class,\'cursor-pointer\') and contains(text(),\'HV2530-100\')]')
//WebUI.click(obj2)

WebUI.setText(findTestObject('Object Repository/QMS/Page_QM System/input__w-full rounded-2xl border px-3 py-2 _30ca1c_1_2_3'), 
    ncvs.get(Index))

selectdropdownbytext(ncvs.get(Index))
//TestObject obj3 = new TestObject()
//obj3.addProperty('xpath', com.kms.katalon.core.testobject.ConditionType.EQUALS, '//li[contains(@class,\'cursor-pointer\') and contains(text(),\'113\')]')
//WebUI.click(obj3)

WebUI.setText(findTestObject('Object Repository/QMS/Page_QM System/input__w-full rounded-2xl border px-3 py-2 _30ca1c_1_2_3_4'), 
    ncvsactual.get(Index))

selectdropdownbytext(ncvsactual.get(Index))
//TestObject obj4 = new TestObject()
//
//obj4.addProperty('xpath', com.kms.katalon.core.testobject.ConditionType.EQUALS, '//li[contains(@class,\'cursor-pointer\') and contains(text(),\'102\')]')
//
//WebUI.click(obj4)

//==================================================== LOOPING dengan po yg sama =============================

for (int n = 0; n < listloop.get(1); n++) {
	println('============= list loop : ' + listloop.get(1))
	for (int i = 0; i < 5; i++) {
		Collections.shuffle(listdefectno)
	
		Collections.shuffle(listdefectname)
	
		Collections.shuffle(listpotition)
		
		Collections.shuffle(listresult)
		
		Collections.shuffle(listloop)
	}

	println('====================================================')
	println('list defect number: ' + listdefectno.get(1))
	println('====================================================')
	for (int i = 0; i < listdefectno.get(1); i++) {
	    switch (listdefectname.get(i)) {
	        case 'POOR TRIMMING':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_POOR TRIMMING'))
	
	            break
	        case 'STAINCONTAMINATION':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_STAINCONTAMINATION'))
	
	            break
	        case 'OVERPOOR CEMENT':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_OVERPOOR CEMENT'))
	
	            break
	        case 'OVERPOOR PRIMER':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_OVERPOOR PRIMER'))
	
	            break
	        case 'POOROVER GRINDING':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_POOROVER GRINDING'))
	
	            break
	        case 'YELLOWING':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_YELLOWING'))
	
	            break
	        case 'TEXTURE INCONSISTENCY':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_TEXTURE INCONSISTENCY'))
	
	            break
	        case 'COLOR DIFFERENCE':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_COLOR DIFFERENCE'))
	
	            break
	        case 'POOR PAINTING':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_POOR PAINTING'))
	
	            break
	        case 'DOUBLE SKIN':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_DOUBLE SKIN'))
	
	            break
	        case 'UNFITTING':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_UNFITTING'))
	
	            break
	        case 'SHRINKAGE':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_SHRINKAGE'))
	
	            break
	        case 'SOLE LAYING':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_SOLE LAYING'))
	
	            break
	        case 'REBOUND':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_REBOUND'))
	
	            break
	        case 'COLOR BLEEDING':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_COLOR BLEEDING'))
	
	            break
	        case 'OVER TRIMMING':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_OVER TRIMMING'))
	
	            break
	        case 'CRACK':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_CRACK'))
	
	            break
	        case 'DAMAGE':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_DAMAGE'))
	
	            break
	        case 'DELAMINATION':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_DELAMINATION'))
	
	            break
	        case 'BOND GAP':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_BOND GAP'))
	
	            break
	        case 'AIR TRAPBUBBLE':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_AIR TRAPBUBBLE'))
	
	            break
	        case 'UNDER CURE':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_UNDER CURE'))
	
	            break
	        case 'IP HOLE':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_IP HOLE'))
	
	            break
	        case 'POOROVER BUFFING':
	            WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/div_POOROVER BUFFING'))
	
	            break
	    }
	}

	if (listpotition.get(0) == 'Pairs') {
	    WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/span_Pairs'))
	} else if (listpotition.get(0) == 'Right') {
	    WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/span_Right'))
	} else if (listpotition.get(0) == 'Left') {
	    WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/span_Left'))
	}

	if (listresult.get(0) == 'Rework') {
		WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/button_Rework'))
	} else if (listresult.get(0) == 'C-Grade') {
		WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/button_C-Grade'))
	}

	//WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/button_Output'))
	if (WebUI.waitForElementVisible(findTestObject('Object Repository/QMS/Page_QM System/button_OK_1'), 5, FailureHandling.CONTINUE_ON_FAILURE)) {
		WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/button_OK_1'))
	}
}

WebUI.refresh()

})
//
//WebUI.click(findTestObject('Object Repository/QMS/Page_QM System/button_Output'))



def selectdropdownbytext(String value1) {
    TestObject obj = new TestObject()

    obj.addProperty('xpath', com.kms.katalon.core.testobject.ConditionType.EQUALS, ('//li[contains(@class,\'cursor-pointer\') and contains(text(),\'' + 
        value1) + '\')]')

    WebUI.click(obj)
}

