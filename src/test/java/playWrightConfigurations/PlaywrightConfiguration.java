package playWrightConfigurations;


import com.microsoft.playwright.BrowserContext;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import com.microsoft.playwright.*;

public class PlaywrightConfiguration  {
    public Playwright playwright;
    public Browser browser;
    public BrowserContext context;
    public Page page;

    @BeforeTest
    public void setup() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false) // show browser
        );

        context = browser.newContext(
                new Browser.NewContextOptions()
                        .setIgnoreHTTPSErrors(true)
        );

        page = context.newPage();
    }

    @AfterTest
    public void tearDown() {
        try {
            Thread.sleep(3000); // just for debugging
        } catch (InterruptedException e) {}

        page.close();
        context.close();
        browser.close();
        playwright.close();
    }
}

