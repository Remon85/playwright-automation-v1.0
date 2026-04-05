/*
package expirments;

import com.microsoft.playwright.APIResponse;
import org.testng.Assert;
import org.testng.annotations.*;
import java.util.HashMap;
import java.util.Map;

public class RunTest extends CMSAPITesting {

    private APIservices apiServices; // Corrected camelCase naming

    @BeforeTest
    public void setup() {
        initRequest();
        apiServices = new APIservices(request);
    }

    @AfterTest
    public void tearDown() {
        disposeRequest();
    }

    @Test
    public void getAmounts() {
        APIResponse response = apiServices.getOffers(buildParams());
        validateResponse(response);
        logResponse(response);
    }

    private Map<String, Object> buildParams() {
        Map<String, Object> params = new HashMap<>();
        params.put("OfferSearchCriteria.CustomerId", "567933236");
        params.put("OfferSearchCriteria.MerchantId", "Merchant886");
        params.put("OfferSearchCriteria.TransactionAmount", 1000);
        params.put("OfferSearchCriteria.CustomerStatusId", 1);
        params.put("OfferSearchCriteria.TransactionTypeId", 1);
        params.put("OfferSearchCriteria.TransactionDateTime", "2026-03-24 00:00:00.000");
        params.put("OfferSearchCriteria.TerminalType", 2);
        return params;
    }

    private void validateResponse(APIResponse response) {
        Assert.assertEquals(response.status(), 200, "Status code mismatch!");
        Assert.assertTrue(response.ok(), "API response was not successful");
    }

    private void logResponse(APIResponse response) {
        System.out.println("========== RESPONSE ==========");
        System.out.println("Status: " + response.status());
        System.out.println("URL Called: " + response.url());
        System.out.println("Body: " + response.text());
        System.out.println("==============================");
    }
}*/
