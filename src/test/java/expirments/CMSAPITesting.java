/*
package expirments;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;
import java.util.HashMap;
import java.util.Map;

public class CMSAPITesting {
    protected Playwright playwright;
    protected APIRequestContext request;
    protected final String BASE_URL = "http://10.96.128.122";

    public void initRequest() {
        playwright = Playwright.create();
        request = playwright.request().newContext(
                new APIRequest.NewContextOptions()
                        .setBaseURL(BASE_URL)
                        .setExtraHTTPHeaders(defaultHeaders())
        );
    }

    public void disposeRequest() {
        if (request != null) request.dispose();
        if (playwright != null) playwright.close();
    }

    private Map<String, String> defaultHeaders() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Accept", "application/json");
        return headers;
    }
}*/
