package playwrightsessions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class JavascriptPopups 
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Playwright playwright=Playwright.create();
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page=browser.newPage();
		page.onDialog(dialog->{
			String text=dialog.message();
			System.out.println(text);
			dialog.accept("This is my Alert");
		});
		page.navigate("https://the-internet.herokuapp.com/javascript_alerts");
		page.click("//button[text()='Click for JS Alert']");
		page.click("//button[text()='Click for JS Prompt']");
		page.click("//button[text()='Click for JS Confirm']");
		String result=page.textContent("#result");
		System.out.println(result);
		page.close();
		browser.close();
	}

}
