/*
package expirments;

import com.microsoft.playwright.*;
import loginCMS.Login;
import moneybackOffers.SpendOfferCreation;
import org.testng.annotations.*;
import org.testng.Assert;
import playWrightConfigurations.PlaywrightConfiguration;

import java.util.HashMap;
import java.util.Map;


public class APItst {


        */
/*record ReturnedAmount(double amount) { }*//*


        private static APIRequestContext requestContext;
        private static Playwright playwright;

        @BeforeTest

        public void setRequestContext() {

            playwright = Playwright.create();

            requestContext = playwright.request().newContext(
                    new APIRequest.NewContextOptions()
                            .setBaseURL("http://10.96.128.122")
                            .setExtraHTTPHeaders(new HashMap<>(){{
                                put("Accept", "application/json");
                            }})
            );
        }



        @Test
        public void getAmounts() {

            Map<String, String> params = new HashMap<>();

            params.put("OfferSearchCriteria.CustomerId", "567933236");
            params.put("OfferSearchCriteria.MerchantId", "Merchant886");
            params.put("OfferSearchCriteria.TransactionAmount", "1000");
            params.put("OfferSearchCriteria.CustomerStatusId", "1");
            params.put("OfferSearchCriteria.TransactionTypeId", "1");
            params.put("OfferSearchCriteria.TransactionDateTime", "2026-03-24 00:00:00.000");
            params.put("OfferSearchCriteria.TerminalType", "2");





                APIResponse response = requestContext.get ("/dashboard/ValuOffers?OfferSearchCriteria." +
                        "CustomerId=567933236" +
                        "&OfferSearchCriteria." +
                        "MerchantId=Merchant886" +
                        "&OfferSearchCriteria." +
                        "TransactionAmount=1000" +
                        "&OfferSearchCriteria." +
                        "CustomerStatusId=1" +
                        "&OfferSearchCriteria." +
                        "TransactionTypeId=1" +
                        "&OfferSearchCriteria." +
                        "TransactionDateTime=2026-03-24%2000%3A00%3A00.000" +
                        "&OfferSearchCriteria." +
                        "TerminalType=2");

                Assert.assertEquals(response.status(), 200);
                System.out.println(response.text());
        }

        @AfterTest
        public void tearDown() {
            requestContext.dispose();
            playwright.close();
        }
    }
*/
