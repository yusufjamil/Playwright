package playwrightsessions;
import com.microsoft.playwright.options.FilePayload;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class FileUpload 
{

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub
		Playwright playwright=Playwright.create();
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page=browser.newPage();
		page.navigate("https://davidwalsh.name/demo/multiple-file-upload.php");
		page.setInputFiles("input#filesToUpload", Paths.get("C:\\Users\\imyja\\Downloads\\basic-text.pdf"));
		page.setInputFiles("input#filesToUpload", new Path [0]);
		page.setInputFiles("input#filesToUpload", new Path [] {Paths.get("C:\\Users\\imyja\\Downloads\\basic-text.pdf"),Paths.get("C:\\Users\\imyja\\Downloads\\basic-text.pdf"),Paths.get("C:\\Users\\imyja\\Downloads\\basic-text.pdf")});
		page.setInputFiles("input#filesToUpload", 
				new FilePayload("test.text","text/plain","Text File".
						getBytes(StandardCharsets.UTF_8)
				)
				);
		page.close();
		browser.close();
	}

}
