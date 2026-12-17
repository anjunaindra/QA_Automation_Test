import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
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

WebUI.openBrowser(null)

WebUI.switchToWindowTitle('Mobipaid :: Login')

WebUI.setText(findTestObject('LG_002 Login valid/Page_Mobipaid  Login/input_Enter your email'), 'anjunapraditya123@gmail.com')

WebUI.setEncryptedText(findTestObject('LG_002 Login valid/Page_Mobipaid  Login/input_Enter your password'), 'wf+Laf3OkUHXn5ssTT4tUw==')

WebUI.click(findTestObject('LG_002 Login valid/Page_Mobipaid  Login/input_Verify you are human-70e-5ba-212'))

WebUI.click(findTestObject('LG_002 Login valid/Page_Mobipaid  Login/div_LoginSign in with a passkeyOrCreate New Acco'))

WebUI.closeBrowser()

