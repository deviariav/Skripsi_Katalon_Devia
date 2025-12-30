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

WebUI.setText(findTestObject('Object Repository/A007/input_Username_username'), '0112522009')

WebUI.setEncryptedText(findTestObject('Object Repository/A007/input_Password_password'), '/hFnxpu7X9kIboQhdOeMLg==')

WebUI.click(findTestObject('Object Repository/A007/button_Log in'))

WebUI.click(findTestObject('Object Repository/A007/a_Pemrograman Web Dinamis - IF22A'))

WebUI.click(findTestObject('Object Repository/A007/span_Test Tugas Upload File PDF Assignment'))

WebUI.click(findTestObject('Object Repository/A007/button_Remove submission'))

WebUI.click(findTestObject('Object Repository/A007/button_Continue'))

WebUI.click(findTestObject('Object Repository/A007/div____picture______name___ - ___time_______04342b'))

WebUI.closeBrowser()

