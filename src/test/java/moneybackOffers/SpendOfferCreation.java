package moneybackOffers;

import com.microsoft.playwright.*;
import org.testng.Assert;
import playWrightConfigurations.PlaywrightConfiguration;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

public class SpendOfferCreation extends PlaywrightConfiguration {

    public int randomNum;

    // Locators Section

    // // Moneyback Navigation
    private Locator moneyBackMenu;
    private Locator offersMenu;
    private Locator addNewButton;
    private Locator dropDown;
    private Locator spendButton;
    // "Form"
    private Locator offerNameInput;
    private Locator statusDropdown;
    private Locator dropdownPanel;
    private Locator startDate;
    private Locator endDate;
    private Locator terminalType;
    private Locator dropdownPanel01;
    private Locator dropdownPanel02;
    private Locator offerTypeDropdown;
    private Locator multipleTransaction;
    private Locator offerCapAmount;
    private Locator offerTransCount;

    // Add Ranges
    private Locator addNewRange;

    // Ranges' Details
    private Locator firstRangeMinimum;
    private Locator firstRangeCap;
    private Locator firstRangeMoneyback;
    private Locator firstPercentageCheckbox;
    private Locator firstMoneybackCheckbox;

    private  Locator secondRangeMinimum;
    private Locator secondRangeCap;
    private Locator secondRangeMoneyback;
    private Locator secondPercentageCheckbox;
    private Locator secondMoneybackCheckbox;

    private Locator thirdRangeMinimum;
    private Locator thirdRangeCap;
    private Locator thirdRangeMoneyback;

    private Locator CreateOffer;

    // Entities Redirection
    private Locator entitiesRedirection;

    // Update Entities
    private Locator addMerchant;
    private Locator insertmanually;
    private Locator addEntity;
    private Locator checkButton;
    private Locator updateMerchantIDs;
    private Locator addTerminal;
    private Locator updateTerminalIDs;
    private Locator addTerminalLocation;
    private Locator updateTerminalLocationsIDs;

    // Offer Details Redirection
    private Locator backButton;

    // Publish the offer
    private Locator publishButton;
    private Locator publishConfirmation;

    // Created Offers Assertion
    private Locator createdOffers;


    public void addSpendOffer() {

        // Elements

        // Moneyback Navigation
        moneyBackMenu = page.getByText("Money Back");
        offersMenu = page.locator("a[href='/pages/moneyBack']");
        addNewButton = page.locator("button:has-text('ADD NEW')");
        dropDown = page.locator(".select-button.placeholder");
        spendButton = page.getByText("Spend");

        // Form Elements
        offerNameInput = page.getByPlaceholder("Offer Name");
        statusDropdown = page.locator("ng-select") .filter(new Locator.FilterOptions()
                .setHasText("Select status")) .locator(".ng-input");;
        dropdownPanel = page.locator(".ng-dropdown-panel");
        startDate = page.getByPlaceholder("Start Date");
        endDate = page.getByPlaceholder("End Date");
        terminalType = page.locator("ng-select") .filter(new Locator.FilterOptions()
                .setHasText("Select Terminal Type")) .locator(".ng-input");
        dropdownPanel01 = page.locator(".ng-dropdown-panel");
        offerTypeDropdown = page.locator("button:has-text('Offer Type')");
        multipleTransaction = page.getByText("Multiple transactions per customer");
        offerCapAmount = page.getByPlaceholder("Offer Cap Amount");
        offerTransCount = page.getByPlaceholder("Transaction count");

        // Add Ranges
        addNewRange = page.locator("button[nbtooltip='Add a new range']");

        // Ranges Details
        firstRangeMinimum = page.getByPlaceholder("Minimum amount").nth(0);
        firstRangeCap = page.getByPlaceholder("Transaction cap amount").nth(0);
        firstRangeMoneyback = page.getByPlaceholder("Money Back Amount").nth(0);
        firstPercentageCheckbox = page.locator("#isMoneyBackPercentage0");
        firstMoneybackCheckbox = page.locator("#availableForCashout0");

        secondRangeMinimum = page.getByPlaceholder("Minimum amount").nth(1);
        secondRangeCap = page.getByPlaceholder("Transaction cap amount").nth(1);
        secondRangeMoneyback = page.getByPlaceholder("Money Back Amount").nth(1);
        secondPercentageCheckbox = page.locator("#isMoneyBackPercentage1");
        secondMoneybackCheckbox = page.locator("#availableForCashout1");

        thirdRangeMinimum = page.getByPlaceholder("Minimum amount").nth(2);
        thirdRangeCap = page.getByPlaceholder("Transaction cap amount").nth(2);
        thirdRangeMoneyback = page.getByPlaceholder("Money Back Amount").nth(2);

        // Offer Creation
        CreateOffer = page.locator("button:has-text(' Create Offer ')");

        // Entities Redirection
        entitiesRedirection = page.locator("button:has-text(' Update Entities ')");

        // Update Entities
        addMerchant = page.getByText("Merchant ID");
        insertmanually = page.locator("button:has-text('insert manually')");
        addEntity = page.locator("input.mat-input-element.mat-form-field-autofill-control");
        checkButton = page.locator("span.mat-button-wrapper:has(mat-icon:text('check'))");
        updateMerchantIDs = page.locator("button:has-text(' Update merchant ids ')");
        addTerminal = page.getByText("Terminal ID");
        updateTerminalIDs = page.locator("button:has-text(' Update terminal ids ')");
        addTerminalLocation = page.getByText("Terminal Location");
        updateTerminalLocationsIDs = page.locator("button:has-text(' Update terminal locations ')");

        // Offer Details Redirection
        backButton = page.locator("button.back-btn");

        // Publish the offer
        publishButton = page.locator("button:has-text(' Publish')");
        publishConfirmation = page.locator("button:has-text('Ok')");

        // Created Offers Assertion
        createdOffers = page.locator(".ng-star-inserted");


        // Executions

        // Moneyback Navigation
        moneyBackMenu.click();
        offersMenu.click();
        page.waitForURL("**/moneyBack");
        addNewButton.click();
        dropDown.click();
        spendButton.click();

        Random offerNumber = new Random();
        randomNum = offerNumber.nextInt(900);

        // Form Details
        offerNameInput.fill("Spend Auto "+ randomNum);
        statusDropdown.click();
        dropdownPanel.waitFor();
        dropdownPanel.getByText("OAC").click();
        statusDropdown.click();
        dropdownPanel.waitFor();
        dropdownPanel.getByText("LimitActivated").click();

        startDate.fill(LocalDate.now().toString());
        endDate.fill(LocalDate.now().plusDays(3).toString());

        terminalType.click();
        dropdownPanel01.waitFor();
        dropdownPanel01.getByText("pos").click();
        terminalType.click();
        dropdownPanel01.waitFor();
        dropdownPanel01.getByText("OnLine").click();

        offerTypeDropdown.click();
        multipleTransaction.click();
        offerCapAmount.fill("100000");
        offerTransCount.fill("10");

        // Adding 3 Ranges
        addNewRange.click();
        addNewRange.click();
        Assert.assertTrue(page.getByText("Range #3").isVisible());

        // First Range Details
        firstRangeMinimum.fill("1");
        firstRangeCap.fill("10000");
        firstRangeMoneyback.fill("10");
        firstPercentageCheckbox.click();
        firstMoneybackCheckbox.click();
        // Second Range Details
        secondRangeMinimum.fill("10001");
        secondRangeCap.fill("20000");
        secondRangeMoneyback.fill("20");
        secondPercentageCheckbox.click();
        secondMoneybackCheckbox.click();
        // Third Range Details
        thirdRangeMinimum.fill("20001");
        thirdRangeCap.fill("50000");
        thirdRangeMoneyback.fill("500");

        // Offer Creation
        CreateOffer.click();

        // Entities Redirection
        entitiesRedirection.click();

        // Add Merchant Entities
        addMerchant.click();
        insertmanually.nth(0).click();
        addEntity.click();
        addEntity.fill("Merchant" + randomNum);
        checkButton.click();
        updateMerchantIDs.click();
        // Add Terminal Entities
        addTerminal.click();
        insertmanually.nth(0).click();
        addEntity.click();
        addEntity.fill("Terminal" + randomNum);
        checkButton.click();
        updateTerminalIDs.click();

        // Add Terminal Locations Entities
        addTerminalLocation.click();
        insertmanually.nth(0).click();
        addEntity.click();
        addEntity.fill("Terminal Location" + randomNum);
        checkButton.click();
        updateTerminalLocationsIDs.click();

        // Offer Details Redirection
        backButton.click();

        // Publish the offer
        publishButton.click();
        publishConfirmation.click();

        // Created Offers Assertion
        // Offers List API: https://10.96.128.118/cms-api/dashboard/MoneyBackValuOffers?page=1&pageSize=20
        page.waitForResponse("https://10.96.128.118/cms-api/dashboard/"
                + "MoneyBackValuOffers?page=1&pageSize=20", () -> {});
        List<String> offersList = createdOffers.allInnerTexts();
        Assert.assertTrue(offersList.contains("Spend Auto " + randomNum));










    }



}
