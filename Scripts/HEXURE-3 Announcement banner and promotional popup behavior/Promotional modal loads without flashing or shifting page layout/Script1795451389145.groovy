import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

CustomKeywords.'CommonLogin.openUrlAndAcceptPrivacy'(page_url)
try {
    WebUI.deleteAllCookies()
    WebUI.executeJavaScript("localStorage.clear(); sessionStorage.clear(); document.querySelector('.cky-overlay')?.remove(); document.querySelector('.cky-consent-container')?.remove();", null)
    WebUI.verifyElementPresent(findTestObject('Object Repository/HEXURE-3 Announcement banner and promotional popup behavior/HEXURE3_AnnouncementBanner'), 20)
    WebUI.verifyElementPresent(findTestObject('Object Repository/HEXURE-3 Announcement banner and promotional popup behavior/HEXURE3_Header'), 15)
    List before = WebUI.executeJavaScript("return [document.documentElement.scrollWidth, document.documentElement.scrollHeight, document.querySelector('.elementor-element-fe36e33')?.getBoundingClientRect().top || 0]", null)
    WebUI.delay(3)
    List after = WebUI.executeJavaScript("return [document.documentElement.scrollWidth, document.documentElement.scrollHeight, document.querySelector('.elementor-element-fe36e33')?.getBoundingClientRect().top || 0]", null)
    WebUI.verifyEqual(after[0], before[0])
    WebUI.verifyEqual(after[2], before[2])
} finally {
    WebUI.closeBrowser()
}