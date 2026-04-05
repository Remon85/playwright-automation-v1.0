package loginCMS;

import playWrightConfigurations.PlaywrightConfiguration;
import com.microsoft.playwright.*;
import org.testng.Assert;

public class Login extends PlaywrightConfiguration {

    // Test Date
    public  String expectedTitle = "ValU admin dashboard";
    public String expectedUserName = "Remon Rizk";


    // LOCATORS SECTION "Locators Initiation"
    private Locator emailInput;
    private Locator passwordInput;
    private Locator loginButton;
    private Locator userNameLabel;


    public void testingRedirection() {

        // Locators Declaration
        emailInput = page.getByPlaceholder("Email address");
        passwordInput = page.getByPlaceholder("Password");
        loginButton = page.locator("button:has-text('Log In')");
        userNameLabel = page.getByText(expectedUserName);


        EnvironmentCMS credentials =  new EnvironmentCMS();
        credentials.testingEnvironment();

        page.navigate(credentials.loginURL);
        Assert.assertTrue(page.title().contains(expectedTitle));

        emailInput.fill(credentials.loginEmail);
        passwordInput.fill(credentials.loginPassword);
        loginButton.click();

        page.waitForURL("**/dashboard");
        Assert.assertTrue(page.getByText("Remon Rizk").isVisible());

    }
    public void prodRedirection() {

        // Locators Declaration
        emailInput = page.getByPlaceholder("Email address");
        passwordInput = page.getByPlaceholder("Password");
        loginButton = page.locator("button:has-text('Log In')");
        userNameLabel = page.getByText(expectedUserName);


        EnvironmentCMS credentials =  new EnvironmentCMS();
        credentials.prodEnvironment();

        page.navigate(credentials.loginURL);
        Assert.assertTrue(page.title().contains(expectedTitle));

        emailInput.fill(credentials.loginEmail);
        passwordInput.fill(credentials.loginPassword);
        loginButton.click();

        page.waitForURL("**/dashboard");
        Assert.assertTrue(page.getByText("Remon Rizk").isVisible());

    }
}
