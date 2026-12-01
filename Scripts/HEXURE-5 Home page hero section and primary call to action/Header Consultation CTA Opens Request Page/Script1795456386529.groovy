import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

CustomKeywords.'CommonLogin.openUrlAndAcceptPrivacy'(page_url)
WebUI.verifyElementVisible(findTestObject('HEXURE-5 Home page hero section and primary call to action/Header Consultation CTA'))
String headerCtaHref = WebUI.getAttribute(findTestObject('HEXURE-5 Home page hero section and primary call to action/Header Consultation CTA'), 'href').replaceAll('/+$', '')
WebUI.verifyEqual(headerCtaHref, 'https://hexure.com/request-consultation')
WebUI.navigateToUrl('https://hexure.com/request-consultation/')
String actualUrl = WebUI.getUrl().replaceAll('/+$', '')
WebUI.verifyMatch(actualUrl, '(?i)^https://hexure\\.com/request-consultation(?:\\?.*)?$', true)
WebUI.closeBrowser()