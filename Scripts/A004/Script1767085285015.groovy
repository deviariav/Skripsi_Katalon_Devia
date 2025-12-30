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

WebUI.navigateToUrl('https://elearning.uai.ac.id/login/index.php')

WebUI.setText(findTestObject('Object Repository/A002/input_Username_username'), '0112522009')

WebUI.setEncryptedText(findTestObject('Object Repository/A002/input_Password_password'), '/hFnxpu7X9kIboQhdOeMLg==')

WebUI.click(findTestObject('Object Repository/A002/button_Log in'))

WebUI.click(findTestObject('Object Repository/A002/div_Pemrograman Web Dinamis - IF22A'))

WebUI.click(findTestObject('Object Repository/A002/a_Pemrograman Web Dinamis - IF22A'))

WebUI.click(findTestObject('Object Repository/A002/span_Test Tugas Upload File PDF Assignment'))

WebUI.click(findTestObject('Object Repository/A002/button_Edit submission'))

WebUI.click(findTestObject('Object Repository/A002/div_You can drag and drop files here to add_ebeecb'))

WebUI.delay(5)

WebUI.click(findTestObject('Object Repository/A002/a_Upload a file'))

WebUI.delay(3)

WebUI.uploadFile(findTestObject('A002/input_Attachment_yui_3_17_2_1_1767083533523_753'), 'C:\\Users\\ASUS\\Downloads\\File_Besar.pdf')

WebUI.click(findTestObject('Object Repository/A002/button_Upload this file'))

WebUI.delay(5)

WebUI.verifyElementPresent(findTestObject('A004/msg_Error_TooLarge'), 10)

WebUI.closeBrowser()

