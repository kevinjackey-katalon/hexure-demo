import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

CustomKeywords.'CommonLogin.openUrlAndAcceptPrivacy'(page_url)
Boolean prepared = WebUI.executeJavaScript("""
    const heading = Array.from(document.querySelectorAll('h1,h2,h3,h4,h5,h6')).find(e => (e.innerText || '').includes('IMOs'));
    const target = Array.from(document.querySelectorAll('a[href*="/imos-bgas/"]')).find(element => { const style = window.getComputedStyle(element); const rect = element.getBoundingClientRect(); return style.display !== 'none' && style.visibility !== 'hidden' && rect.width > 0 && rect.height > 0; });
    if (!heading || !target) return false; target.scrollIntoView({block: 'center', inline: 'nearest', behavior: 'auto'}); return true;
""", []) as Boolean
assert prepared
Boolean clicked = WebUI.executeJavaScript("""
    const target = Array.from(document.querySelectorAll('a[href*="/imos-bgas/"]')).find(element => { const style = window.getComputedStyle(element); const rect = element.getBoundingClientRect(); return style.display !== 'none' && style.visibility !== 'hidden' && rect.width > 0 && rect.height > 0; });
    if (!target) return false; target.click(); return true;
""", []) as Boolean
assert clicked
WebUI.waitForPageLoad(30)
assert WebUI.getUrl().contains('/imos-bgas/')
WebUI.back()
WebUI.waitForPageLoad(30)
assert WebUI.getUrl().replaceAll('/+$', '').equals('https://hexure.com')
WebUI.closeBrowser()