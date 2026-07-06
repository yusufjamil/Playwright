package playwrightsessions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class HasElements 
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Playwright playwright=Playwright.create();
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page=browser.newPage();
//		page.navigate("https://orangehrm.com/30-day-free-trial");
//		Locator locator=page.locator(" select#Form_getForm_Country:has(option[value='India'])");
//		locator.allInnerTexts().forEach(e->System.out.println(e));
		
		page.navigate("https://amazon.com/");
		Locator footerList=page.locator("div.navFooterLinkCol:has(a[href='https://www.amazon.jobs'])");
		footerList.allInnerTexts().forEach(ele->System.out.println(ele));
		page.close();
		browser.close();
		
		
	}

}
