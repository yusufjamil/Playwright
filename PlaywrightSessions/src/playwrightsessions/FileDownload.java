package playwrightsessions;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class FileDownload 
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Playwright playwright=Playwright.create();
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page=browser.newPage();
		page.navigate("https://chromedriver.storage.googleapis.com/index.html?path=102.0.5005.27/");
		Download download=page.waitForDownload(()->{
			page.click("a:text('chromedriver_linux64.zip')");
			
		});
		//download.cancel();
		System.out.println(download.failure());
		System.out.println(download.url());
		System.out.println(download.page().title());
		System.out.println(download.path().toString());
		download.saveAs(Paths.get("chromedriver.zip"));
		System.out.println(download.suggestedFilename());
		page.close();
		browser.close();
		playwright.close();
		
		
	}

}
