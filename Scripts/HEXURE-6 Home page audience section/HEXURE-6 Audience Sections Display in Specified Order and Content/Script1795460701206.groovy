import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

CustomKeywords.'CommonLogin.openUrlAndAcceptPrivacy'(page_url)
String order = WebUI.executeJavaScript("return Array.from(document.querySelectorAll('h1,h2,h3,h4,h5,h6')).map(e => (e.innerText || '').trim()).filter(Boolean).join(' | ')", []) as String
assert order.indexOf('IMOs') >= 0
assert order.indexOf('Financial Institutions') >= 0
assert order.indexOf('Carriers') >= 0
assert order.indexOf('IMOs') < order.indexOf('Financial Institutions')
assert order.indexOf('Financial Institutions') < order.indexOf('Carriers')
String sectionCheck = WebUI.executeJavaScript("""
    const headings = ['IMOs', 'Financial Institutions', 'Carriers'];
    return headings.every(name => { const heading = Array.from(document.querySelectorAll('h1,h2,h3,h4,h5,h6')).find(e => (e.innerText || '').includes(name)); if (!heading) return false; const container = heading.closest('section, article'); if (!container) return false; return (container.innerText || '').trim().length > 80 && !!container.querySelector('img') && !!container.querySelector('a[href], button'); }).toString();
""", []) as String
assert sectionCheck == 'true'
WebUI.closeBrowser()