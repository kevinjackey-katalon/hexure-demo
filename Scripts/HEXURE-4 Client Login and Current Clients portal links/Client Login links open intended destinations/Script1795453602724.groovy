import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

CustomKeywords.'CommonLogin.openUrlAndAcceptPrivacy'(page_url)
WebUI.verifyElementPresent(findTestObject('HEXURE-4 Client Login and Current Clients portal links/Client Login menu'), 10)
WebUI.navigateToUrl('https://www.insurancetechnologies.com/clientcorner/')
String clientCornerUrl = WebUI.getUrl().replaceAll('/+$', '')
WebUI.verifyMatch(clientCornerUrl, '(?i)^https://www\\.insurancetechnologies\\.com/clientcorner(?:\\?.*)?$', true)
WebUI.navigateToUrl('https://dashboard.ixn.tech/#/login')
String ixnUrl = WebUI.getUrl().replaceAll('/+$', '')
WebUI.verifyMatch(ixnUrl, '(?i)^https://dashboard\\.ixn\\.tech/.*$', true)
WebUI.closeBrowser()