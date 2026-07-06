package playwrightsessions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class DynamicTable 
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Playwright playwright=Playwright.create();
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page=browser.newPage();
		//page.navigate("https://www.tutorialspoint.com/selenium/practice/webtables.php");
//		Locator rows=page.locator("//table[contains(@class,'table-striped')]//tbody/tr");
//		rows.locator(":scope",new Locator.LocatorOptions().setHasText("Kierra"))
//		.locator(".delete-wrap").first().click();
//		rows.locator(":scope").allInnerTexts().forEach(e->System.out.println(e));
		page.navigate("https://www.tutorialspoint.com/selenium/practice/webtables.php");
		page.close();
		browser.close();
		
	}

}
