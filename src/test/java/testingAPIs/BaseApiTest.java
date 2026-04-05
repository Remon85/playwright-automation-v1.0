package testingAPIs;

import com.microsoft.playwright.*;

import java.util.HashMap;
import java.util.Map;

public class BaseApiTest {

    protected Playwright playwright;
    protected APIRequestContext request;

    // Token Declaration
    protected String token = "your_token_here";

    public void setUp() {
        playwright = Playwright.create();

        Map<String, String> headers = new HashMap<>();
        headers.put("accept", "*/*");
        headers.put("Authorization", "Bearer " + token);

        request = playwright.request().newContext(
                new APIRequest.NewContextOptions()
                        .setBaseURL("http://10.96.128.122")
                        .setExtraHTTPHeaders(headers)
        );
    }

    public void tearDown() {
        request.dispose();
        playwright.close();
    }
}