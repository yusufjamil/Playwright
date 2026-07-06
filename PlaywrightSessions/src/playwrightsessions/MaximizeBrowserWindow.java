package playwrightsessions;

import java.awt.Dimension;
import java.awt.Toolkit;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class MaximizeBrowserWindow 
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Dimension screensize=Toolkit.getDefaultToolkit().getScreenSize();
		double width=(int)screensize.getWidth();
		double height=(int)screensize.getHeight();
		System.out.println(width);
		System.out.println(height);
		Playwright playwright=Playwright.create();
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		BrowserContext browserContext=browser.newContext(new Browser.NewContextOptions().setViewportSize(1920,1080));
		Page page=browserContext.newPage();
		page.navigate("https://amazon.com/");
		page.close();
		browser.close();
		playwright.close();
	}

}
