/*
package expirments;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;

import java.util.Map;

public class APIservices {

    private final APIRequestContext request;

    public APIservices(APIRequestContext request) {
        this.request = request;
    }

    public APIResponse getOffers(Map<String, Object> queryParams) {

        */
/*//*
/ Use setQueryParameters (plural) when passing a whole Map
        return request.get("/dashboard/ValuOffers",
         RequestOptions.create().setQueryParameters(queryParams));*//*


        // Create the base options
        RequestOptions options = RequestOptions.create();

        // Because your version doesn't support .setQueryParameters(Map),
        // we loop through the map manually:
        if (queryParams != null) {
            for (Map.Entry<String, Object> entry : queryParams.entrySet()) {
                options.setQueryParam(entry.getKey(), entry.getValue().toString());
            }
        }

        return request.get("/dashboard/ValuOffers", options);
    }
    public APIResponse get(String endpoint, Map<String, String> headers) {
        RequestOptions options = RequestOptions.create();

        headers.forEach(options::setHeader); // ✅ safe for all versions

        return request.get(endpoint, options);
    }

}*/
