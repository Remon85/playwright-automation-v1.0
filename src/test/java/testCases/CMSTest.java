package testCases;

import com.microsoft.playwright.*;
import loginCMS.Login;
import moneybackOffers.SpendOfferCreation;
import org.testng.annotations.*;
import playWrightConfigurations.PlaywrightConfiguration;

import testingAPIs.BaseApiTest;
import com.microsoft.playwright.APIResponse;
import org.testng.Assert;
import testingAPIs.ValuServicesLayer;
import moneybackOffers.SpendOfferCreation;




public class CMSTest extends PlaywrightConfiguration {


    @Test(priority = 1)
    void loginCMS() {

        Login login = new Login();

        login.page = this.page;
        login.testingRedirection();

        // Prod redirection
        /*login.prodRedirection();*/
    }

    @Test(priority = 2)
    void moneybackCMS() {

        SpendOfferCreation spendOfferCreation = new SpendOfferCreation();

        spendOfferCreation.page = this.page;
        spendOfferCreation.addSpendOffer();
    }




}