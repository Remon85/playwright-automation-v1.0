package loginCMS;

public class EnvironmentCMS {
    public String loginURL;
    public String loginEmail;
    public String loginPassword;

    public void testingEnvironment() {
        loginURL = "https://10.96.128.118/identity/login";
        loginEmail = "rrizk@valu.com.eg";
        loginPassword = "Test@123";
    }

    public void prodEnvironment() {
        loginURL = "https://10.96.128.118/identity/login";
        loginEmail = "rrizk@valu.com.eg";
        loginPassword = "Test@123";
    }
}
