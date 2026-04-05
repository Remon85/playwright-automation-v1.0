package testCases;

import org.testng.Assert;
import testingAPIs.BaseApiTest;
import com.microsoft.playwright.APIResponse;
import org.testng.asserts.SoftAssert;
import org.testng.annotations.*;
import testingAPIs.ValuServicesLayer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class APICMSTest extends BaseApiTest {
    private ValuServicesLayer valuServicesLayer;

    @BeforeMethod
    public void init() {
        setUp();
        valuServicesLayer = new ValuServicesLayer(request);
    }

    @AfterMethod
    public void cleanup() {
        tearDown();
    }

    @Test
    public void testGetValuOffers() {


        // Format current date-time
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.000");
        String currentDateTime = LocalDateTime.now().format(formatter);

        Map<String, String> queryParams = Map.of(
                "OfferSearchCriteria.CustomerId", "567933236",
                "OfferSearchCriteria.MerchantId", "Merchant643",
                "OfferSearchCriteria.TransactionAmount", "1000",
                "OfferSearchCriteria.CustomerStatusId", "1",
                "OfferSearchCriteria.TransactionTypeId", "1",
                "OfferSearchCriteria.TransactionDateTime", "2026-03-27 00:00:00.000",
                "OfferSearchCriteria.TerminalType", "2"
        );

        APIResponse response = valuServicesLayer.getMoneyback(queryParams);

        System.out.println(response.text());

        SoftAssert softAssert = new SoftAssert();

        Assert.assertEquals(response.status(), 200);
        response.headers().get("content-type");

        softAssert.assertAll();
    }
}


