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

WebUI.setText(findTestObject('Object Repository/L004/input_Username_username'), '0112522009')

WebUI.setEncryptedText(findTestObject('Object Repository/L004/input_Password_password'), 'dAVmQGd2dMA=')

WebUI.click(findTestObject('Object Repository/L004/form_document.getElementById(anchor).value _70e5d4'))

WebUI.click(findTestObject('Object Repository/L004/button_Log in'))

WebUI.setText(findTestObject('Object Repository/L004/input_Username_username'), '0112522009')

WebUI.setEncryptedText(findTestObject('Object Repository/L004/input_Password_password'), '/hFnxpu7X9kIboQhdOeMLg==')

WebUI.click(findTestObject('Object Repository/L004/button_Log in'))

WebUI.click(findTestObject('Object Repository/L004/span_Devia UAI'))

WebUI.click(findTestObject('Object Repository/L004/a_Log out'))

WebUI.verifyElementPresent(findTestObject('Object Repository/L004/div_Site homeUAIStudentdeskS.I.APerpustakaa_9624f0'), 
    0)

WebUI.closeBrowser()

