package AutomationSessions.ks;
import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.nio.file.Paths;

public class Example {
    @Test
    public void title_test(){
        try(Playwright playwright = Playwright.create()){
            Browser browser = playwright.chromium().launch();
            BrowserContext context = browser.newContext();
            Page page = context.newPage();
            page.navigate("https://www.playwright.dev/");
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("example.png")));
            // System.out.println(page.title());
            Assert.assertTrue(page.title().contains("Playwright"));
        }
    }
}
