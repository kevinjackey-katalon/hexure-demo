import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

CustomKeywords.'CommonLogin.openUrlAndAcceptPrivacy'(page_url)
WebUI.verifyElementPresent(findTestObject('HEXURE-4 Client Login and Current Clients portal links/Footer Trust Center'), 10)
String portalUrl = 'https://trust.hexure.com'
WebUI.navigateToUrl(portalUrl + '/')
String actualPortalUrl = WebUI.getUrl().replaceAll('/+$', '')
WebUI.verifyEqual(actualPortalUrl, portalUrl)
WebUI.navigateToUrl(page_url)
WebUI.verifyElementPresent(findTestObject('HEXURE-4 Client Login and Current Clients portal links/Footer Trust Center'), 10)
WebUI.closeBrowser()