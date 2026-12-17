package AutomationSessions.ks;

import org.testng.annotations.Test;

import com.microsoft.playwright.*;

import java.util.Random;

public class ChatApplicationAutomationTest {

    public static void createUser(Page page, String channelName, String userName){
        page.navigate("https://tlk.io/");
        page.fill("//input[@id='chat_permalink']",channelName);
        page.click("//button[@id='join_button']");
        page.fill("#participant_nickname",userName);
        page.keyboard().press("Enter");
    }

    public static void sendMessage(Page page,String message){
        page.type("#message_body",message,new Page.TypeOptions().setDelay(150));
        page.keyboard().press("Enter");
    }

    @Test
    public void chatApplicationAutomationTest() throws InterruptedException{
        try(Playwright playwright = Playwright.create()){
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

            BrowserContext context1 = browser.newContext();
            BrowserContext context2 = browser.newContext();

            Page page1 = context1.newPage();
            Page page2 = context2.newPage();

            String channelName = "Chat"+new Random().nextInt(1000);
            createUser(page1,channelName,"Ahsan");
            Thread.sleep(3000);
            sendMessage(page1,"Hello there");
            Thread.sleep(3000);

            createUser(page2,channelName,"Zadid");
            Thread.sleep(3000);
            sendMessage(page2,"Hi how is your day?");
            Thread.sleep(3000);

            sendMessage(page1,"It was not good, busy. What about yours?");
            Thread.sleep(3000);
            sendMessage(page2,"Not good too");
            Thread.sleep(3000);

        }
    }
    
}
