import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

CustomKeywords.'CommonLogin.openUrlAndAcceptPrivacy'(page_url)
String headerCtaText = WebUI.getText(findTestObject('HEXURE-5 Home page hero section and primary call to action/Header Consultation CTA')).replaceAll(/\s+/, ' ').trim()
WebUI.verifyEqual(headerCtaText, 'Request a Consultation')
String heroCtaText = WebUI.getText(findTestObject('HEXURE-5 Home page hero section and primary call to action/Hero Consultation CTA')).replaceAll(/\s+/, ' ').trim()
WebUI.verifyEqual(heroCtaText, 'Request a Consultation')
WebUI.verifyElementVisible(findTestObject('HEXURE-5 Home page hero section and primary call to action/Header Consultation CTA'))
WebUI.verifyElementVisible(findTestObject('HEXURE-5 Home page hero section and primary call to action/Hero Consultation CTA'))
WebUI.closeBrowser()