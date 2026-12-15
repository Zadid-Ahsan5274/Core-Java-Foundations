package AutomationSessions.ks;

import org.testng.annotations.Test;
import com.microsoft.playwright.*;;

public class ViewportTest {

    @Test
    public void viewportTest() throws InterruptedException {
        try(Playwright playwright = Playwright.create()){
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions());
            BrowserContext context = browser.newContext(new Browser.NewContextOptions().setViewportSize(1600,1200));
            Page page = context.newPage();
            page.navigate("https://www.google.com/");

            page.fill("#ti6dpd","Playwright");
            page.keyboard().press("Enter");
            Thread.sleep(5000);
            page.close();
        }
    }
    
}
