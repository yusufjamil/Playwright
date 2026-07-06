package playwrightsessions;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import java.nio.file.Paths;
import java.util.*;

public class TraceInspection 
{
	public static void main(String[] args) {
		try (Playwright playwright = Playwright.create()) {
		      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
		        .setHeadless(false));
		      BrowserContext context = browser.newContext();
		   // Start tracing before creating / navigating a page.
		      context.tracing().start(new Tracing.StartOptions()
		    		  .setScreenshots(true)
		    		  .setSnapshots(true));
		      Page page = context.newPage();
		      page.navigate("https://academy.naveenautomationlabs.com/");
		      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Login")).click();
		      page.frameLocator("#microfe-popup-login").getByPlaceholder("Name").click();
		      page.frameLocator("#microfe-popup-login").getByPlaceholder("Name").press("CapsLock");
		      page.frameLocator("#microfe-popup-login").getByPlaceholder("Name").fill("A");
		      page.frameLocator("#microfe-popup-login").getByPlaceholder("Name").press("CapsLock");
		      page.frameLocator("#microfe-popup-login").getByPlaceholder("Name").fill("Abcdef");
		      page.frameLocator("#microfe-popup-login").getByPlaceholder("Email address").click();
		      page.frameLocator("#microfe-popup-login").getByPlaceholder("Email address").fill("abcdef121@gmail.com");
		      page.frameLocator("#microfe-popup-login").getByPlaceholder("Password").click();
		      page.frameLocator("#microfe-popup-login").getByPlaceholder("Password").press("CapsLock");
		      page.frameLocator("#microfe-popup-login").getByPlaceholder("Password").fill("A");
		      page.frameLocator("#microfe-popup-login").getByPlaceholder("Password").press("CapsLock");
		      page.frameLocator("#microfe-popup-login").getByPlaceholder("Password").fill("Abcdef1@");
		      page.frameLocator("#microfe-popup-login").getByPlaceholder("Enter your number").click();
		      page.frameLocator("#microfe-popup-login").getByPlaceholder("Enter your number").fill("+91 78992-39995");
		      page.frameLocator("#microfe-popup-login").getByRole(AriaRole.BUTTON, new FrameLocator.GetByRoleOptions().setName("Next")).click();
		   // Stop tracing and export it into a zip archive.
		      context.tracing().stop(new Tracing.StopOptions()
		        .setPath(Paths.get("trace.zip")));
	}
	}
	
}
