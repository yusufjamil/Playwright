package playwrightsessions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class TextSelector {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Playwright playwright=Playwright.create();
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page=browser.newPage();
		page.navigate("https://demo.opencart.com/index.php?route=account/login");
		//page.navigate("https://orangehrm.com/30-day-free-trial");
//		Locator contactSales=page.locator(".nav-link contact-btn-nav");
//		Locator contactSales=page.locator("'Contact Sales'");
//		//contactSales.hover();
//		//contactSales.click();
//		
//		Locator links=page.locator("text=Privacy Policy");
//		for(int i=0;i<links.count();i++)
//		{
//			System.out.println(links.nth(i).textContent());
//			String text=links.nth(i).textContent();
//			if(text.equals("Service Privacy Policy"))
//			{
//				links.nth(i).click();
//				break;
//			}
//		}
		
		String header=page.locator("h2:has-text('New Customer')").textContent();
		System.out.println(header);
		
		//String pageHeader=page.locator("'Your Store'").textContent();
		String pageHeader=page.locator("text=Your Store").textContent();
		
		//click on login button
		// traverse from form to input
		page.locator("form input:has-text('Login')").click();
		
		
		page.close();
		browser.close();
		
	}

}
