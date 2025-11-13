package web.pageobjects.tscpages;

import genericwrappers.GenericWrapper;
import io.qameta.allure.Allure;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;
import webutils.LoadProperties;

public class NewPLPPage extends GenericWrapper {

    StoreDetailsPage SDP = new StoreDetailsPage(driver);
    NewVsOldPDP UIPDP = new NewVsOldPDP(driver);

    public NewPLPPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "(//div[@class='productgrid']//div[contains(@class,'MuiBox-root css')])[1]")
    WebElement NEW_PLP_MENU_BAR;

    @FindBy(xpath = "(//div[@id='ProductGrid-2Model']//div)[2]")
    WebElement NEW_PLP_MENU_BAR1;

    @FindBy(xpath = "//div[contains(@id,'product-img')]")
    WebElement SKU_PRODUCT_ON_NEW_PLP;

    @FindBy(xpath = "//span[contains(text(),'All filters')]")
    WebElement ALL_FILTERS;

    @FindBy(xpath = "//div[contains(text(),'Customer Rating')]|//h3[contains(text(),'Customer Rating')]")
    WebElement CUSTOMER_RATING;

    @FindBy(xpath = "(//div[text()='Customer Rating']/ancestor::node()[3]//label)[5]|(//h3[text()='Customer Rating']/ancestor::node()[3]//label)[5]")
    WebElement FIVE_STAR_RATING;

    @FindBy(xpath = "//div[contains(text(),'Savings & Offers')]|//h3[contains(text(),'Savings & Offers')]")
    WebElement SAVING_AND_OFFERS;

    @FindBy(xpath = "//span[@aria-label='Sale']")
    WebElement SALE_OPTION_CHECKBOX;

    @FindBy(xpath = "//span[@aria-label='Clearance']")
    WebElement CLEARANCE_OPTION_CHECKBOX;

    @FindBy(xpath = "(//p[@aria-label='Sale']//b[contains(text(),'Sale')])[1]")
    WebElement SALE_TAG_ON_ITEMS;

    @FindBy(xpath = "(//p[@aria-label='Clearance']//b[contains(text(),'Clearance')])[1]")
    WebElement CLEARANCE_TAG_ON_ITEMS;

    @FindBy(xpath = "//label[@aria-label='Standard Delivery  ']")
    WebElement SUBSCRIPTION_STANDARD;

    @FindBy(xpath = "//input[@aria-label='Subscription']/..//span[contains(@class,'MuiSwitch-thumb css')]")
    WebElement SUBSCRIPTION_PICKUP;


    @FindBy(xpath = "//a[text()='Clear All']")
    WebElement CLEAR_ALL_FILTER_LINK;

    @FindBy(xpath = "(//button/span[text()='Choose options'])[1]")
    WebElement CHOOSE_OPTIONS;

    @FindBy(xpath = "(//button[text()='Choose options'])[1]")
    WebElement CHOOSE_OPTIONS_BUTTON;

    @FindBy(xpath = "//div[contains(text(),'Availability')]|//h3[contains(text(),'Availability')]")
    WebElement AVAILABILITY;

    @FindBy(xpath = "//p[contains(text(),'Online Only')]")
    WebElement ONLINE_ONLY_CHECKBOX;

    @FindBy(xpath = "//h1[@data-testid='title-text']")
    WebElement PRODUCT_NAME_IN_PLP;

    @FindBy(xpath = "(//div[@id='product-grid']//button/span[contains(text(),'Add to cart')])[1]")
    WebElement ADD_TO_CART_BUTTON_FOR_FIRST_PRODUCT;

    private WebElement compareCheckBox(int index) {
        String xpath = "(//label[@aria-label='Compare']//span[text()='Compare'])[" + index + "]|(//label[contains(@id,'comparebox')])[" + index + "]";
        return driver.findElement(By.xpath(xpath));
    }

    @FindBy(xpath = "//button/span[contains(text(),'Compare')]")
    WebElement COMPARE_BUTTON;

    @FindBy(xpath = "//li[@class=\"breadcrumb-item\"]//span[text()=\"Home\"]")
    WebElement HOME_IN_BREADCRUMB;

    @FindBy(xpath = "//a[contains(text(),'E-GIFT CARD')]")
    WebElement E_GIFT_CARD_IMAGE;

    @FindBy(xpath = "//a[(text()='GIFT CARD')]")
    WebElement GIFT_CARD_IMAGE;

    @FindBy(xpath = "(//div[@id='product-grid']//h3)[1]")
    WebElement SEARCH_PRODUCT1;

    @FindBy(xpath = "(//div[@id='product-grid']//h3)[2]")
    WebElement SEARCH_PRODUCT2;

    @FindBy(xpath = "//div[@class='breadcrumb']//h1")
    WebElement SEARCH_RESULT_SKU;

    @FindBy(xpath = "//label[@class='checkbox-container']//span[text()='TSC Subscription Delivery']")
    WebElement SUBSCRIPTION_DELIVERY;

    @FindBy(xpath = "//div[@class='fulfilment-header-content']//span[contains(text(),'Item Not Added to Cart')]")
    WebElement ITEM_NOT_ADDED_FULFILLMENT_POP_UP;

    @FindBy(xpath = "(//button[contains(text(),'Pickup Here')])[1]")
    WebElement PICK_UP_HERE_BUTTON_ON_POP_UP;

    @FindBy(xpath = "//div[@class='additional-options']//button[contains(text(),'Delivery')]")
    WebElement DELIVERY_HERE_BUTTON_ON_POP_UP;

    @FindBy(xpath = "(//button[contains(text(),'Ship It Here')])[1]")
    WebElement SHIP_UP_HERE_BUTTON_ON_POP_UP;

    @FindBy(xpath = "//select[@aria-label='Select Frequency Option']")
    WebElement SUBSCRIPTION_DROPDOWN;

    @FindBy(xpath = "//label[@for='tsc_subscript_atc']//span[2]")
    WebElement SUBSCRIPTION_CHECKBOX;

    @FindBy(xpath = "//button[@id='secure_checkout']")
    WebElement SECURE_CHECKOUT;

    @FindBy(xpath = "//div[contains(@id,'product-img')]")
    WebElement FIRST_PRODUCT_IN_PLP;

    @FindBy(xpath = "//button[@aria-label='Sort By Most Popular']")
    WebElement SEARCH_SORT_DROPDOWN;

    @FindBy(xpath = "//div[contains(text(),'Sort')]|//p[contains(text(),'Sort')]")
    WebElement SEARCH_SORT_DROPDOWN_UNDER_ALLFILTER;

    @FindBy(xpath = "(//span[text()='Price: Low to High'])[1]")
    WebElement SEARCH_SORT_LOW_TO_HIGH;

    @FindBy(xpath = "//div[@class='item-details-desktop']//a[@title='cart']|//a[normalize-space()='View Cart']")
    WebElement VIEW_CART_LINK_ON_SECURE_CHECKOUT_PAGE;

    @FindBy(xpath = "//button[@id='cart-popup-view-cart-btn']")
    WebElement VIEW_CART_BUTTON_ON_SECURE_CHECKOUT_PAGE_1;

    @FindBy(xpath = "//button[contains(text(),'Sort')]")
    WebElement SORTING_HEADER_ON_PLP;

    @FindBy(xpath = "//button[@aria-label='Go to next page']")
    WebElement GO_TO_NEXT_PAGE;

    @FindBy(xpath = "//button[@aria-current='true']")
    WebElement CURRENT_PAGE_NO;

    @FindBy(xpath = "//button[contains(text(),'Buy now')]")
    WebElement BUY_NOW_BUTTON;

    @FindBy(xpath = "//button[@id='gg-mcr-view-cart-btn']")
    WebElement VIEW_CART_BUTTON_ON_SECURE_CHECKOUT_PAGE_2;

    private WebElement getSearchResult(String skuId) {
        String xpath = "//span[text()='" + skuId + "']";
        return driver.findElement(By.xpath(xpath));
    }

    private WebElement searchResultTitle(String title) {
        String xpath = "//h1[contains(text(),'" + title + "')]";
        return driver.findElement(By.xpath(xpath));
    }

    @FindBy(xpath = "//p[@data-testid='final-text']")
    WebElement CATEGORY_NAV3;

    @FindBy(xpath = "(//a[@data-testid='breadcrumb-redirect'])[2]")
    WebElement CATEGORY_NAV2;

    @FindBy(xpath = "(//a[@data-testid='breadcrumb-redirect'])[1]")
    WebElement CATEGORY_NAV1;

    @FindBy(xpath = "(//button[contains(text(),'Add to cart')])[1]")
    WebElement A2C_CATEGORY_SEARCH_RESULT;

    @FindBy(xpath = "//button[@data-testid='view-results-button']")
    WebElement VIEW_RESULTS;

    public void selectSaleFilter() {
        scrollToElement(SAVING_AND_OFFERS);
        clickByWebelement(SAVING_AND_OFFERS, "Click on Savings and Offers");
        timeOut(2000);
        clickByJavascript(SALE_OPTION_CHECKBOX, "Selecting the Sale option checkbox");
        timeOut(5000);
        clickByWebelement(VIEW_RESULTS,"");
    }

    public void disableNewPDPUI() {
        timeOut(5000);
        String disableFlag = LoadProperties.prop.getProperty("disableNewPDPUI", "yes");
        if ("yes".equalsIgnoreCase(disableFlag)) {
            timeOut(2000); // Additional delay if needed
            try {
                String currentURL = driver.getCurrentUrl();
                if (currentURL.contains("?newpdp")) {
                    Reporter.log("Old PDP is Present");
                } else {
                    driver.navigate().to(currentURL + "?newpdp=false");
                }
            } catch (WebDriverException e) {
                Reporter.log("Navigation failed: " + e.getMessage());
            }
        }
    }


    public void checkAvailability() {
        timeOut(3000);
        scrollToElementUsingAction(AVAILABILITY);
        clickByJavascript(AVAILABILITY, "Click Availability");
        clickByJavascript(ONLINE_ONLY_CHECKBOX, "Click online only checkbox");
    }

    public void clickChooseOptions() {
        timeOut(10000);
        scrollToElement(CHOOSE_OPTIONS);
        clickByJavascript(CHOOSE_OPTIONS, "Click More options");
    }

    public void selectClearanceFilter() {
        scrollToElement(SAVING_AND_OFFERS);
        clickByWebelement(SAVING_AND_OFFERS, "Click on Savings and Offers");
        clickByJavascript(CLEARANCE_OPTION_CHECKBOX, "Selecting the Clearance option checkbox");
        timeOut(5000);
        clickByWebelement(VIEW_RESULTS,"");
    }

    public void clickRating() {
        scrollToElement(CUSTOMER_RATING);
        clickByWebelement(CUSTOMER_RATING, "Click Rating");
    }

    public void clickFiveStarInRating() {
        clickByWebelement(FIVE_STAR_RATING, "Click Five Star Rating");
    }


    public void clickAllFilters() {
        scrollIntoViewByElement(ALL_FILTERS);
        clickByWebelement(ALL_FILTERS, "Click All Filters Icon");
    }

    public void clickViewResultsButtonOnFilter() {
        SDP.closeCookies();
        scrollIntoViewByElement(VIEW_RESULTS);
        clickByWebelement(VIEW_RESULTS, "Click View results to see the filtering");
    }

    public void clickSubscriptionPickUpBox() {
        timeOut(5000);
        scrollToElement(SUBSCRIPTION_PICKUP);
        clickByJavascript(SUBSCRIPTION_PICKUP, "Click Subscription PickUp Checkbox");
    }

    public void verifySaleTagOnItems() {
        try {
            scrollToElement(SALE_TAG_ON_ITEMS);
            Assert.assertTrue(SALE_TAG_ON_ITEMS.isDisplayed());
            Assert.assertEquals(getTextByWebElement(SALE_TAG_ON_ITEMS), "Sale");
            Allure.addAttachment("verifySaleTagOnItems", "Sale Tag is displayed on Products listing items");
            timeOut(2000);
            clickByJavascript(CLEAR_ALL_FILTER_LINK, "Clearing all the filters selected");
            driver.navigate().refresh();
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifySaleTagOnItems - Failure", "Assertion failed: Sale Tag is NOT displayed on Products listing items" + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        } catch (StaleElementReferenceException e) {
            timeOut(2000);
            verifySaleTagOnItems();
        }
    }

    public void verifyClearanceTagOnItems() {
        try {
            timeOut(5000);
            webdriverWaitElementToBeVisible(CLEARANCE_TAG_ON_ITEMS);
            Assert.assertTrue(CLEARANCE_TAG_ON_ITEMS.isDisplayed());
            Assert.assertEquals(getTextByWebElement(CLEARANCE_TAG_ON_ITEMS), "Clearance");
            Allure.addAttachment("verifyClearanceTagOnItems", "Clearance Tag is displayed on Products listing items");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyClearanceTagOnItems - Failure", "Assertion failed: Clearance Tag is NOT displayed on Products listing items" + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void clickSubscriptionDeliveryBox() {
        webdriverWaitElementToBeVisible(SUBSCRIPTION_DELIVERY);
        clickByJavascript(SUBSCRIPTION_DELIVERY, "Click Subscription Delivery Checkbox");
        timeOut(5000);
    }

    public void clickStandardDeliveryBox() {
        webdriverWaitElementToBeVisible(SUBSCRIPTION_STANDARD);
        clickByJavascript(SUBSCRIPTION_STANDARD, "Click Standard Delivery Checkbox");
    }


    public void pickUpOrShipUpOrDeliveryHereOption() {
        if (checkIsDisplayed(ITEM_NOT_ADDED_FULFILLMENT_POP_UP)) {
            timeOut(3000);
            if (checkIsDisplayed(PICK_UP_HERE_BUTTON_ON_POP_UP)) {
                scrollToElement(PICK_UP_HERE_BUTTON_ON_POP_UP);
                clickElementWithFluentWait(PICK_UP_HERE_BUTTON_ON_POP_UP, "Selecting Pickup here Button for an item");
            } else if (checkIsDisplayed(DELIVERY_HERE_BUTTON_ON_POP_UP)) {
                scrollToElement(DELIVERY_HERE_BUTTON_ON_POP_UP);
                clickElementWithFluentWait(DELIVERY_HERE_BUTTON_ON_POP_UP, "Selecting Delivery here Button for an item");
            } else if (checkIsDisplayed(SHIP_UP_HERE_BUTTON_ON_POP_UP)) {
                scrollToElement(SHIP_UP_HERE_BUTTON_ON_POP_UP);
                clickElementWithFluentWait(SHIP_UP_HERE_BUTTON_ON_POP_UP, "Selecting ShipUp here Button for an item");
            } else {
                Reporter.log("No Fulfillment Pop-up is displayed while adding an Item to cart");
            }
        } else {
            Reporter.log("Item is added to cart as expected");
        }
    }

    public void selectTheTscSubscription(String autoship) {
        webdriverWaitElementToBeVisible(SUBSCRIPTION_DROPDOWN);
        selectVisibileTextByWebElement(SUBSCRIPTION_DROPDOWN, autoship);
    }

    public void clickSubscriptionCheckbox() {
        clickByWebelement(SUBSCRIPTION_CHECKBOX, "Click the TSC Subscription Checkbox");
    }

    public void validateTheSecureCheckoutButton() {
        webdriverWaitElementToBeVisible(SECURE_CHECKOUT);
        Assert.assertTrue(SECURE_CHECKOUT.isDisplayed());
    }

    public void clickTheSecureCheckoutButton() {
        clickByWebelement(SECURE_CHECKOUT, "Click the Secure CheckOut");
    }

    public void selectTheProduct() {
        clickByWebelement(FIRST_PRODUCT_IN_PLP, "Click Home button in breadcrumb");
    }

    public void sortProductListUsingDropDown() {
        if (checkIsDisplayed(SEARCH_SORT_DROPDOWN_UNDER_ALLFILTER)) {
            scrollToElement(SEARCH_SORT_DROPDOWN_UNDER_ALLFILTER);
            clickByWebelement(SEARCH_SORT_DROPDOWN_UNDER_ALLFILTER, "");
        } else {
            clickByWebelement(SEARCH_SORT_DROPDOWN, "");
        }
        clickByWebelement(SEARCH_SORT_LOW_TO_HIGH, "");
    }

    public void navigateToCartFromSecurePage() {
        timeOut(3000);
        if (checkIsDisplayed(VIEW_CART_BUTTON_ON_SECURE_CHECKOUT_PAGE_1)) {
            clickByWebelement(VIEW_CART_BUTTON_ON_SECURE_CHECKOUT_PAGE_1, "Navigating to cart page from Secure checkout Pop-up");
        } else if (checkIsDisplayed(VIEW_CART_BUTTON_ON_SECURE_CHECKOUT_PAGE_2)) {
            clickByWebelement(VIEW_CART_BUTTON_ON_SECURE_CHECKOUT_PAGE_2, "Navigating to cart page from Secure checkout Pop-up");
        } else if (checkIsDisplayed(VIEW_CART_LINK_ON_SECURE_CHECKOUT_PAGE)) {
            clickByWebelement(VIEW_CART_LINK_ON_SECURE_CHECKOUT_PAGE, "Navigating to cart page from Secure checkout Pop-up");
        }
    }

    public void add2CartOrChooseOption() {
        if (checkIsDisplayed(CHOOSE_OPTIONS)) {
            clickChooseOptions();
            timeOut(10000);
            UIPDP.setUitype();
        } else if (checkIsDisplayed(ADD_TO_CART_BUTTON_FOR_FIRST_PRODUCT)) {
            addProductToCart();
            try {
                pickUpOrShipUpOrDeliveryHereOption();
                navigateToCartFromSecurePage();
            } catch (Exception e) {
                Reporter.log("Exception triggered while having Fulfillment pop up");
            }
        } else {
            Reporter.log("NO action performed on Search result page");
        }
    }

    public void verifySearchResult(String searchKey) {
        scrollToElement(getSearchResult(searchKey));
        webdriverWaitElementToBeVisible(getSearchResult(searchKey));
    }

    public void verifySortDropDownIsPresent() {
        try {
            webdriverWaitElementToBeVisible(SEARCH_SORT_DROPDOWN);
            Assert.assertTrue(checkIsDisplayed(SEARCH_SORT_DROPDOWN));
            Allure.addAttachment("verifySortDropDownIsPresent", "User is on top of page.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifySortDropDownIsPresent - Failure", "Assertion failed: User is NOT on top of page." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifySearchResultTitle(String title) {
        webdriverWaitElementToBeVisible(searchResultTitle(title));
    }

    public void select_E_GiftCard() {
        clickByWebelement(E_GIFT_CARD_IMAGE, "Selecting the E-Gift Card");
    }

    public void select_GiftCard() {
        clickByWebelement(GIFT_CARD_IMAGE, "Selecting the Gift Card");
    }

    public void addProductToCartFromCategorySearch() {
        timeOut(2000);
        scrollToElement(A2C_CATEGORY_SEARCH_RESULT);
        clickElementWithFluentWait(A2C_CATEGORY_SEARCH_RESULT, "Adding first product on Category Search results");
    }

    public void verifyBreadcrumbCatgeoryNav() {
        String nav3 = getText(CATEGORY_NAV3);
        Reporter.log("Checked breadcrumb " + nav3);
        String nav2 = getText(CATEGORY_NAV2);
        Reporter.log("Checked breadcrumb " + nav2);
        String nav1 = getText(CATEGORY_NAV1);
        Reporter.log("Checked breadcrumb " + nav1);
    }

    public void clickSKU_Product() {
        timeOut(3000);
        clickByWebelement(SKU_PRODUCT_ON_NEW_PLP, "Selecting Sku Id Product on New PLP UI");
    }

    public void clickCompareCheckBox(int index) {
        for (int i = 1; i <= index; i++) {
            timeOut(8000);
            clickByJavascript(compareCheckBox(i), "Click compare check box");
        }
    }

    public void clickCompareButton() {
        clickByWebelement(COMPARE_BUTTON, "Click compare button");
    }

    public void clickHomeButtonInBreadCrumb() {
        clickByWebelement(HOME_IN_BREADCRUMB, "Click Home button in breadcrumb");
    }

    public void addProductToCart() {
        timeOut(5000);
        scrollIntoViewByElement(ADD_TO_CART_BUTTON_FOR_FIRST_PRODUCT);
        clickElementWithFluentWait(ADD_TO_CART_BUTTON_FOR_FIRST_PRODUCT, "Adding first product on search results");
    }

    public void productIsVisible(String product) {
        String productName1 = getText(SEARCH_PRODUCT1);
        String productName2 = getText(SEARCH_PRODUCT2);
        if ((productName1.contains(product)) || (productName2.contains(product))) {
            Reporter.log(product + " is available in the search result");
        } else {
            Reporter.log(product + " is not available in the search result");
        }
    }

    public void searchResultSku(String sku) {
        String searchResult = getText(SEARCH_RESULT_SKU);
        boolean skuAvailable = false;
        if (searchResult.contains(sku)) {
            skuAvailable = true;
            Reporter.log(sku + " is available in the search result");
        }
        try {
            Assert.assertTrue(skuAvailable);
            Allure.addAttachment("searchResultSku", "SKU is available in the search result.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("searchResultSku - Failure", "Assertion failed: SKU is NOT available in the search result." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void selectFirstLiveBird() {
        clickByWebelement(SEARCH_PRODUCT1, "First Live Bird is clicked");
    }

    public void chooseOptionsForProduct() {
        timeOut(10000);
        scrollToElement(CHOOSE_OPTIONS);
        webdriverWaitElementToBeVisible(CHOOSE_OPTIONS);
        clickByWebelement(CHOOSE_OPTIONS, "Clicked on choose options");
    }

    public void verifyPLPPage() {
        try {
            scrollToElement(SORTING_HEADER_ON_PLP);
            webdriverWaitElementToBeVisible(SORTING_HEADER_ON_PLP);
            Assert.assertTrue(checkIsDisplayed(SORTING_HEADER_ON_PLP));
            Allure.addAttachment("verifyPLPPage", "PLP page is displayed.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyPLPPage - Failure", "Assertion failed: PLP page is NOT displayed." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void goToPage(String pageNo) {
        int no = Integer.parseInt(pageNo);
        for (int i = 1; i < no; i++) {
            timeOut(2000);
            scrollToElement(GO_TO_NEXT_PAGE);
            clickByWebelement(GO_TO_NEXT_PAGE, "");
        }
    }

    public void verifyPageNumber(String pageNo) {
        scrollToElement(GO_TO_NEXT_PAGE);
        String currentPage = getText(CURRENT_PAGE_NO);
        boolean selectedPage = false;
        if (currentPage.contains(pageNo)) {
            selectedPage = true;
            Reporter.log("User is currently on page " + pageNo);
        }
        try {
            Assert.assertTrue(selectedPage);
            Allure.addAttachment("verifyPageNumber", "User is on the navigated page.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyPageNumber - Failure", "Assertion failed: User is NOT on the navigated page." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifyBuyNowButton() {
        try {
            webdriverWaitElementToBeVisible(BUY_NOW_BUTTON);
            org.junit.Assert.assertTrue(BUY_NOW_BUTTON.isDisplayed());
            Allure.addAttachment("verifyBuyNowButton", "Buy Now Button is available.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyBuyNowButton - Failure", "Assertion failed: Buy Now Button is NOT available." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }



}