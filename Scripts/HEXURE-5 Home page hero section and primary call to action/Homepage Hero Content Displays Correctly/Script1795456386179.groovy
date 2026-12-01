import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

CustomKeywords.'CommonLogin.openUrlAndAcceptPrivacy'(page_url)
WebUI.verifyElementVisible(findTestObject('HEXURE-5 Home page hero section and primary call to action/Hero Headline'))
String heroHeadlineText = WebUI.getText(findTestObject('HEXURE-5 Home page hero section and primary call to action/Hero Headline')).replaceAll(/\s+/, ' ').trim()
WebUI.verifyEqual(heroHeadlineText, 'Connecting Sales for Insurance and Financial Services')
WebUI.verifyElementVisible(findTestObject('HEXURE-5 Home page hero section and primary call to action/Hero Body Text'))
WebUI.verifyNotEqual(WebUI.getText(findTestObject('HEXURE-5 Home page hero section and primary call to action/Hero Body Text')).replaceAll(/\s+/, ' ').trim(), '')
WebUI.closeBrowser()