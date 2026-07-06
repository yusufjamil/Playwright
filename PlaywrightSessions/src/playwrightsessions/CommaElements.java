package playwrightsessions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class CommaElements 
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Playwright playwright=Playwright.create();
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page=browser.newPage();
		page.navigate("https://academy.naveenautomationlabs.com/");
		page.locator("a:has-text('Login'),a:has-text('login'),a:has-text('SIGNIN'),a:has-text('signin')").click();
		page.close();
		browser.close();
	}

}
