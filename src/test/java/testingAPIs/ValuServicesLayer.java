package testingAPIs;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.RequestOptions;

import java.util.Map;

public class ValuServicesLayer {

    private final APIRequestContext request;

    public ValuServicesLayer(APIRequestContext request) {
        this.request = request;
    }

    // Get Moneyback
    public APIResponse getMoneyback(Map<String, String> queryParams) {

        RequestOptions options = RequestOptions.create();

        queryParams.forEach(options::setQueryParam);

        return request.get("/dashboard/ValuOffers", options);
    }


    // POST REQUEST

   /* public APIResponse postValuOffer(String endpoint, Map<String, Object> body) {

        RequestOptions options = RequestOptions.create()
                .setHeader("Content-Type", "application/json")
                .setData(body);

        return request.post(endpoint, options);
    }*/
}