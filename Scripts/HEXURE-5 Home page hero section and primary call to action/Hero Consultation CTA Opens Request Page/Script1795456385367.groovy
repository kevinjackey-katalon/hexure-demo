import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

CustomKeywords.'CommonLogin.openUrlAndAcceptPrivacy'(page_url)
WebUI.verifyElementPresent(findTestObject('HEXURE-5 Home page hero section and primary call to action/Hero Headline'), 10)
WebUI.verifyElementPresent(findTestObject('HEXURE-5 Home page hero section and primary call to action/Hero Body Text'), 10)
WebUI.verifyElementPresent(findTestObject('HEXURE-5 Home page hero section and primary call to action/Hero Image'), 10)
WebUI.verifyElementVisible(findTestObject('HEXURE-5 Home page hero section and primary call to action/Hero Consultation CTA'))
String heroCtaHref = WebUI.getAttribute(findTestObject('HEXURE-5 Home page hero section and primary call to action/Hero Consultation CTA'), 'href').replaceAll('/+$', '')
WebUI.verifyEqual(heroCtaHref, 'https://hexure.com/request-consultation')
WebUI.navigateToUrl('https://hexure.com/request-consultation/')
String actualUrl = WebUI.getUrl().replaceAll('/+$', '')
WebUI.verifyMatch(actualUrl, '(?i)^https://hexure\\.com/request-consultation(?:\\?.*)?$', true)
WebUI.closeBrowser()