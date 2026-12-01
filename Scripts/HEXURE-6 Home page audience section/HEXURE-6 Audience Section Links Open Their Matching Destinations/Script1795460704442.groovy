import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

CustomKeywords.'CommonLogin.openUrlAndAcceptPrivacy'(page_url)
def clickVisibleCta = { String path ->
    Boolean clicked = WebUI.executeJavaScript("""
        const candidates = Array.from(document.querySelectorAll('a[href*="${path}"]'));
        const target = candidates.find(element => { const style = window.getComputedStyle(element); const rect = element.getBoundingClientRect(); return style.display !== 'none' && style.visibility !== 'hidden' && rect.width > 0 && rect.height > 0; });
        if (!target) return false; target.scrollIntoView({block: 'center', inline: 'nearest'}); target.click(); return true;
    """, []) as Boolean
    assert clicked : "No visible CTA was found for ${path}"
    WebUI.waitForPageLoad(30)
    assert WebUI.getUrl().contains(path) : "CTA ${path} opened an unexpected URL: " + WebUI.getUrl()
}
clickVisibleCta('/imos-bgas/')
WebUI.navigateToUrl(page_url)
WebUI.waitForPageLoad(30)
clickVisibleCta('/financial-institutions/')
WebUI.navigateToUrl(page_url)
WebUI.waitForPageLoad(30)
clickVisibleCta('/carriers/')
WebUI.closeBrowser()