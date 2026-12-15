package AutomationSessions.ks;
import com.microsoft.playwright.*;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.List;
import org.testng.annotations.Test;

public class MaximizeBrowserTest {

    @Test
    public void chromiumMaximizeBrowserTest() throws InterruptedException {
        Playwright pw = Playwright.create();
        Browser browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(List.of("--start-maximized")));
        BrowserContext context = browser.newContext(new Browser.NewContextOptions().setViewportSize(1600,1000));
        Page page = context.newPage();

        page.navigate("https://www.google.com/");
        Thread.sleep(2000);
        page.close();
    }

    @Test
    public void firefoxMaximizeBrowserTest() throws InterruptedException {
        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int width = dimension.width;
        int height = dimension.height;
        Playwright pw = Playwright.create();
        //Browser browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(List.of("--start-maximized")).setChannel("webkit"));
        Browser browser = pw.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(List.of("--start-maximized")));
        BrowserContext context = browser.newContext(new Browser.NewContextOptions().setViewportSize(width,height));
        Page page = context.newPage();

        page.navigate("https://www.google.com/");
        Thread.sleep(2000);
        page.close();
    }

     @Test
    public void webkitMaximizeBrowserTest() throws InterruptedException {
        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int width = dimension.width;
        int height = dimension.height;
        Playwright pw = Playwright.create();
        //Browser browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(List.of("--start-maximized")).setChannel("webkit"));
        Browser browser = pw.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(List.of("--start-maximized")));
        BrowserContext context = browser.newContext(new Browser.NewContextOptions().setViewportSize(width,height));
        Page page = context.newPage();

        page.navigate("https://www.google.com/");
        Thread.sleep(2000);
        page.close();
    }
    
}
