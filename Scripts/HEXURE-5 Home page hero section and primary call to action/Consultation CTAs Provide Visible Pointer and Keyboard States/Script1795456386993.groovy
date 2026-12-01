import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

CustomKeywords.'CommonLogin.openUrlAndAcceptPrivacy'(page_url)
WebUI.verifyElementVisible(findTestObject('HEXURE-5 Home page hero section and primary call to action/Header Consultation CTA'))
WebUI.mouseOver(findTestObject('HEXURE-5 Home page hero section and primary call to action/Header Consultation CTA'))
WebUI.verifyElementAttributeValue(findTestObject('HEXURE-5 Home page hero section and primary call to action/Header Consultation CTA'), 'href', 'https://hexure.com/request-consultation/', 10)
WebUI.verifyElementVisible(findTestObject('HEXURE-5 Home page hero section and primary call to action/Hero Consultation CTA'))
WebUI.mouseOver(findTestObject('HEXURE-5 Home page hero section and primary call to action/Hero Consultation CTA'))
WebUI.verifyElementAttributeValue(findTestObject('HEXURE-5 Home page hero section and primary call to action/Hero Consultation CTA'), 'href', 'https://hexure.com/request-consultation/', 10)
WebUI.verifyElementClickable(findTestObject('HEXURE-5 Home page hero section and primary call to action/Header Consultation CTA'))
WebUI.verifyElementClickable(findTestObject('HEXURE-5 Home page hero section and primary call to action/Hero Consultation CTA'))
WebUI.closeBrowser()