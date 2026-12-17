package AutomationSessions.ks;

import com.microsoft.playwright.*;
import org.testng.annotations.Test;
import java.nio.file.Paths;

public class FileUploadTest {

    @Test
    public void uploadSingleFileTest() throws InterruptedException{
        try(Playwright pw = Playwright.create()){
            Browser browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            BrowserContext context = browser.newContext();
            Page page = context.newPage();
            page.navigate("https://demo.automationtesting.in/FileUpload.html");
            page.setInputFiles("//input[@id='input-4']", Paths.get("Files/doctor.jpg"));
            Thread.sleep(3000);
        }
    }

}
