package AutomationSessions.ks;

import com.microsoft.playwright.*;
import org.testng.annotations.Test;
import java.nio.file.Paths;

public class SkipAuthenticationLoginTest {

    @Test
    public void applicationLogin() throws InterruptedException{
        try(Playwright playwright = Playwright.create()){
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            BrowserContext context = browser.newContext();
            Page page = context.newPage();
            page.navigate("https://demowebshop.tricentis.com");
            page.click("//a[contains(.,'Log in')]");
            page.fill("#Email","zadid.ahsan1@mailinator.com");
            page.fill("#Password","123456");
            page.click("//input[@type='submit' and @value='Log in']");
            System.out.println(page.title());
            context.storageState(new BrowserContext.StorageStateOptions().setPath(Paths.get("authentication.json")));
            Thread.sleep(3000);
        }
    }

    @Test
    public void skipAuthenticationLoginTest() throws InterruptedException {
        try(Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            BrowserContext context = browser.newContext(new Browser.NewContextOptions().setStorageStatePath(Paths.get("authentication.json")));
            Page page = context.newPage();
            page.navigate("https://demowebshop.tricentis.com/");
            Thread.sleep(3000);
            System.out.println(page.title());
        }
    }

}
