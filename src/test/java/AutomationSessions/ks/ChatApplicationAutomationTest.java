package AutomationSessions.ks;

import org.testng.annotations.Test;

import com.microsoft.playwright.*;

public class ChatApplicationAutomationTest {

    @Test
    public void chatApplicationAutomationTest() throws InterruptedException{
        try(Playwright playwright = Playwright.create()){
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

            BrowserContext context1 = browser.newContext();
            BrowserContext context2 = browser.newContext();

            Page page1 = context1.newPage();
            Page page2 = context2.newPage();

            page1.navigate("https://dev.automationtesting.in/");
            page2.navigate("https://demo.automationtesting.in/");

            
        }
    }
    
}
