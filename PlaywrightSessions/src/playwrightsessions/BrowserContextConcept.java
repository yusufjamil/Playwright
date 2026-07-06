package playwrightsessions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BrowserContextConcept {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Playwright playwright=Playwright.create();
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		BrowserContext browserContext1=browser.newContext();
		Page p1=browserContext1.newPage();
		p1.navigate("https://www.orangehrm.com/orangehrm-30-day-trial");
		p1.fill("#Form_getForm_subdomain", "test1");
		System.out.println(p1.title());
		
		
		BrowserContext browserContext2=browser.newContext();
		Page p2=browserContext2.newPage();
		p2.navigate("https://www.google.com/");
		p2.fill(".gLFyf", "test");
		System.out.println(p2.title());
		
		p2.close();
		browserContext2.close();
		p1.close();
		browserContext1.close();
		
	}

}
