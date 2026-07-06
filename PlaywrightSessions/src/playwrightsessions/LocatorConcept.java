package playwrightsessions;

import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LocatorConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Playwright playwright=Playwright.create();
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		BrowserContext browserContext=browser.newContext();
		Page page=browserContext.newPage();
		
		//page.navigate("https://academy.naveenautomationlabs.com/");
		page.navigate("https://www.orangehrm.com/orangehrm-30-day-trial");
		
//		//Single Element
//		Locator searchTitleBar=page.locator(".searchTxtBox");
//		searchTitleBar.first().fill("Test");
//		
//		Locator loginBtn=page.locator("text=Login");
//		int loginBtnCount=loginBtn.count();
//		System.out.println(loginBtnCount);
//		loginBtn.hover();
//		loginBtn.click();
		
		//Multiple Elements
		Locator countryOptions=page.locator("#Form_getForm_Country option");
		System.out.println(countryOptions.count());
		
//		for(int i=0;i<countryOptions.count();i++)
//		{
//			String countryText=countryOptions.nth(i).textContent();
//			System.out.println(countryText);
//		}
		
		List<String> countryOptionsText=countryOptions.allTextContents();
		
//		for(String option:countryOptionsText)
//		{
//			System.out.println(option);
//		}
		
		countryOptionsText.forEach(option->System.out.println(option));
		
		
		
		
		
	}

}
