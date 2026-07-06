package playwrightsessions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class ShadowDOMElement 
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Playwright playwright=Playwright.create();
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page=browser.newPage();
		//page.navigate("https://books-pwakit.appspot.com/");
		page.navigate("https://selectorshub.com/xpath-practice-page/");
		
		//page.locator("div[id='userName']")
		page.close();
		browser.close();
	}

}
