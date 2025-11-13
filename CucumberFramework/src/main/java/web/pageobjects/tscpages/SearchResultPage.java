package web.pageobjects.tscpages;

import genericwrappers.GenericWrapper;
import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.Reporter;
import webutils.LoadProperties;

public class SearchResultPage extends GenericWrapper {

    ProductDetailsPage PDP = new ProductDetailsPage(driver);

    public SearchResultPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//button[text()='Choose options']")
    WebElement CHOOSE_OPTIONS;

    @FindBy(xpath = "//div[contains(text(),'Availability')]")
    WebElement AVAILABILITY;

    @FindBy(xpath = "//span[text()=\"Online Only\"]//ancestor::span//preceding-sibling::div[@class=\"checkBox\"]")
    WebElement ONLINE_ONLY_CHECKBOX;

    @FindBy(xpath = "//b[text()=' Dog Food']")
    WebElement PRODUCT_VIEW;

    private WebElement getSearchResult(String skuId) {
        String xpath = "//div[@class='sku']/span[contains(text(),'" + skuId + "')]";
        return driver.findElement(By.xpath(xpath));
    }

    @FindBy(xpath = "//div[contains(text(),'Savings & Offers')]")
    WebElement SAVINGS_AND_OFFERS;

    @FindBy(xpath = "//span[text()=\"Sale\"]//ancestor::span//preceding-sibling::div[@class=\"checkBox\"]")
    WebElement SALE_OPTION_CHECKBOX;

    @FindBy(xpath = "//a[@id='clear_all_filter']")
    WebElement CLEAR_ALL_FILTER_LINK;

    //Sale Tag xpath on Search Result Page
    @FindBy(xpath = "(//div[@class='price-section']//strong[contains(text(),'Sale')])[1]")
    WebElement SALE_TAG_ON_ITEMS;

    @FindBy(xpath = "//span[text()=\"Clearance\"]//ancestor::span//preceding-sibling::div[@class=\"checkBox\"]")
    WebElement CLEARANCE_OPTION_CHECKBOX;

    //Clearance Tag xpath on Search Result Page
    @FindBy(xpath = "(//div[@class='price-section']//strong[contains(text(),'Clearance')])[1]")
    WebElement CLEARANCE_TAG_ON_ITEMS;

    @FindBy(xpath = "(//div[@id='grid']//button[contains(@title,'Add to Cart,')])[1]")
    WebElement ADD_TO_CART_BUTTON_FOR_FIRST_PRODUCT;

    @FindBy(xpath = "//div[@id='fulfillmentModal']/div[@class='modal-dialog']/div[@class='modal-content']")
    WebElement FULFILLMENT_POP_UP;

    @FindBy(xpath = "//div[@class='fulfilment-header-content']//span[contains(text(),'Item Not Added to Cart')]")
    WebElement ITEM_NOT_ADDED_FULFILLMENT_POP_UP; 

    @FindBy(xpath = "(//button[contains(text(),'Pickup Here')])[1]")
    WebElement PICK_UP_HERE_BUTTON_ON_POP_UP;

    @FindBy(xpath = "//div[@class='additional-options']//button[contains(text(),'Delivery')]")
    WebElement DELIVERY_HERE_BUTTON_ON_POP_UP;

    @FindBy(xpath = "(//button[contains(text(),'Ship It Here')])[1]")
    WebElement SHIP_UP_HERE_BUTTON_ON_POP_UP; 

    @FindBy(xpath = "//div[@class='item-details-desktop']//a[@title='cart']|//a[normalize-space()='View Cart']")
    WebElement VIEW_CART_LINK_ON_SECURE_CHECKOUT_PAGE;

    @FindBy(xpath = "//button[@id='cart-popup-view-cart-btn']") 
    WebElement VIEW_CART_BUTTON_ON_SECURE_CHECKOUT_PAGE_1;

    @FindBy(xpath = "//button[@id='gg-mcr-view-cart-btn']") 
    WebElement VIEW_CART_BUTTON_ON_SECURE_CHECKOUT_PAGE_2;

    @FindBy(xpath = "//div[@id='addToCartModal']//button[@class='close']") 
    public static WebElement CLOSE_BUTTON_ON_SECURE_CHECKOUT_PAGE;

    @FindBy(xpath = "//button[@id='cart-popup-close-icon']") 
    public static WebElement CLOSE_X_ICON_ON_SECURE_CHECKOUT_PAGE;

    @FindBy(xpath = "//a[contains(text(),'E-GIFT CARD')]")
    WebElement E_GIFT_CARD_IMAGE; 

    @FindBy(xpath = "//a[(text()='GIFT CARD')]")
    WebElement GIFT_CARD_IMAGE; 

    @FindBy(xpath = "//button[text()=\"Compare\"]")
    WebElement COMPARE_BUTTON;

    @FindBy(xpath = "//div[contains(@id,'product-img')]")
    WebElement FIRST_PRODUCT_IN_PLP;

    @FindBy(xpath = "//button[contains(text(),'Buy Now')]")
    WebElement BUY_NOW_BUTTON;

    @FindBy(xpath = "//select[@id=\"searchSortOption\"]")
    WebElement SEARCH_SORT_DROPDOWN;

    @FindBy(xpath = "//span[text()='Home']")
    WebElement HOME_IN_BREADCRUMB;

    @FindBy(xpath = "(//button[contains(text(),'Add to Cart') and @class='green'])[1] | (//button[contains(text(),'Add to Cart') and contains(@id,'add2CartBtn')])[2]")
    WebElement A2C_CATEGORY_SEARCH_RESULT;

    @FindBy(xpath = "//a[contains(@id,'WC_BreadCrumb_Link_3')]")
    WebElement CATEGORY_NAV3;

    @FindBy(xpath = "//a[contains(@id,'WC_BreadCrumb_Link_2')]")
    WebElement CATEGORY_NAV2;

    @FindBy(xpath = "//a[contains(@id,'WC_BreadCrumb_Link_1')]")
    WebElement CATEGORY_NAV1;

    @FindBy(xpath = "//div[@data-slot-id='heading-breadcrumb']/p")
    WebElement MISSPELLED_SEARCH;

    @FindBy(xpath = "//div[@data-slot-id='heading-breadcrumb']/h1")
    WebElement SEARCH_RESULT_SKU;

    @FindBy(xpath = "(//a//div[contains(@id,'product')])[1]")
    WebElement SEARCH_PRODUCT1;

    @FindBy(xpath = "(//p//span[contains(@id,'product_name')])[2]")
    WebElement SEARCH_PRODUCT2;

    @FindBy(xpath = "//input[@id='gotopage_products']|//button[@aria-label='Go to next page']")
    WebElement GO_TO_PAGE_INPUT;

    @FindBy(xpath = "(//a[@class='underline-link'])[3]")
    WebElement GO_TO_PAGE_LINK;

    @FindBy(xpath = "//a[@aria-current='true']")
    WebElement CURRENT_PAGE_NO;

    @FindBy(xpath = "(//button[contains(text(),'Choose Options')])[1]")
    WebElement CHOOSE_OPTIONS_BUTTON;

    @FindBy(xpath = "//h1[@data-testid='title-text']")
    WebElement PRODUCT_NAME_IN_PLP;


    private WebElement searchResultTitle(String title) {
        String xpath = "//h1[contains(text(),'" + title + "')]";
        return driver.findElement(By.xpath(xpath));
    }

    private WebElement compareCheckBox(int index) {
        String xpath = "(//label[contains(text(),'Compare')]/span)[" + index + "]";
        return driver.findElement(By.xpath(xpath));
    }

    @FindBy(xpath = "//div[@role='treeitem']//div[@name='Rating']")
    WebElement RATING;

    @FindBy(xpath = "//button[@title='5 Star']")
    WebElement FIVE_STAR_RATING;

    @FindBy(xpath = "//span[text()='All Filters']|//div[@id='filter_container']")
    WebElement OLD_PLP_MENU_BAR;

    @FindBy(xpath = "//span[text()='All Filters']")
    WebElement ALL_FILTERS;

    @FindBy(xpath = "//label[@class='checkbox-container']//span[text()='TSC Subscription Pickup']")
    WebElement SUBSCRIPTION_PICKUP;

    @FindBy(xpath = "//label[@class='checkbox-container']//span[text()='TSC Subscription Delivery']")
    WebElement SUBSCRIPTION_DELIVERY;

    @FindBy(xpath = "//span[text()='Standard Delivery']")
    WebElement STANDARD_DELIVERY;

    @FindBy(xpath = "//div[@aria-label='close all filters']")
    WebElement FILTERS_TAB_CLOSE;

    @FindBy(xpath = "//button[normalize-space()='Add to cart']")
    WebElement ADD_TO_CART;

    @FindBy(xpath = "//button[@id='secure_checkout']")
    WebElement SECURE_CHECKOUT;

    @FindBy(xpath = "//select[@aria-label='Select Frequency Option']")
    WebElement SUBSCRIPTION_DROPDOWN;

    @FindBy(xpath = "//label[@for='tsc_subscript_atc']//span[2]")
    WebElement SUBSCRIPTION_CHECKBOX;

    @FindBy(xpath = "//div[@class='addtocart buy-now-div']//button[@id='add2CartBtn']")
    WebElement ADD_TO_CART_BUTTON_IN_PDP;

    @FindBy(xpath = "//select[@id='searchSortOption']")
    WebElement SORTING_HEADER_ON_PLP;


    public void checkAvailability() {
        timeOut(3000);
        scrollToElementUsingAction(AVAILABILITY);
        clickByJavascript(AVAILABILITY, "Click Availability");
        clickByJavascript(ONLINE_ONLY_CHECKBOX, "Click online only checkbox");
    }

    public void clickChooseOptions() {
        timeOut(5000);
        scrollToElement(CHOOSE_OPTIONS);
        clickByJavascript(CHOOSE_OPTIONS, "Click More options");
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

    public void sortProductListUsingDropDown() {
        selectByValueByWebElement(SEARCH_SORT_DROPDOWN, "4");
    }

    public void clickCompareCheckBox(int index) {
        for (int i = 1; i <= index; i++) {
            timeOut(5000);
            clickByJavascript(compareCheckBox(i), "Click compare check box");
        }
    }

    public void clickCompareButton() {
        clickByWebelement(COMPARE_BUTTON, "Click compare button");
    }

    public void verifySearchResultTitle(String title) {
        webdriverWaitElementToBeVisible(searchResultTitle(title));
    }

    public void clickHomeButtonInBreadCrumb() {
        clickByWebelement(HOME_IN_BREADCRUMB, "Click Home button in breadcrumb");
    }

    public void selectSaleFilter() {
        scrollToElement(SAVINGS_AND_OFFERS);
        clickByWebelement(SAVINGS_AND_OFFERS, "Click on Savings and Offers");
        timeOut(2000);
        clickByJavascript(SALE_OPTION_CHECKBOX, "Selecting the Sale option checkbox");
        timeOut(5000);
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

    public void selectClearanceFilter() {
        scrollToElement(SAVINGS_AND_OFFERS);
        clickByWebelement(SAVINGS_AND_OFFERS, "Click on Savings and Offers");
        clickByJavascript(CLEARANCE_OPTION_CHECKBOX, "Selecting the Clearance option checkbox");
        timeOut(5000);
    }

    public void verifyClearanceTagOnItems() {
        try {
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

    public void addProductToCart() {
        timeOut(5000);
        scrollToElement(ADD_TO_CART_BUTTON_FOR_FIRST_PRODUCT);
        clickElementWithFluentWait(ADD_TO_CART_BUTTON_FOR_FIRST_PRODUCT, "Adding first product on search results");
    }

    public void navigateToCartFromSecurePage() {
        timeOut(8000);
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
//            PDP.clickOnlyAddCartButton();    //re-usable methods of PLP
//            navigateToCartFromSecurePage();  //re-usable methods of PLP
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

    public void select_E_GiftCard() {
        clickByWebelement(E_GIFT_CARD_IMAGE, "Selecting the E-Gift Card");
    }

    public void select_GiftCard() {
        timeOut(2000);
        scrollToElement(GIFT_CARD_IMAGE);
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

    public void misspelledKeyword() {
        try {
            Assert.assertTrue(elementIsDisplayed(MISSPELLED_SEARCH, "Misspelled message is displayed in the page"));
            Allure.addAttachment("misspelledKeyword", "Misspelled message is displayed in the page.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("misspelledKeyword - Failure", "Assertion failed: Misspelled message is NOT displayed in the page." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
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

    public void goToPage(String pageNo) {
        scrollToElement(GO_TO_PAGE_INPUT);
        enterByWebelement(GO_TO_PAGE_INPUT, pageNo, "Enter the page number");
        clickByJavascript(GO_TO_PAGE_LINK, "Clicked the go to page");
    }

    public void verifyPageNumber(String pageNo) {
        scrollToElement(GO_TO_PAGE_INPUT);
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

    public void chooseOptionsForProduct() {
        timeOut(5000);
        scrollToElement(CHOOSE_OPTIONS_BUTTON);
        webdriverWaitElementToBeVisible(CHOOSE_OPTIONS_BUTTON);
        clickByWebelement(CHOOSE_OPTIONS_BUTTON, "Clicked on choose options");
    }

    public void clickRating() {
        scrollToElement(RATING);
        clickByWebelement(RATING, "Click Rating");
    }

    public void clickFiveStarInRating() {
        clickByWebelement(FIVE_STAR_RATING, "Click Five Star Rating");
    }

    public void clickAllFilters() {
        scrollToElement(ALL_FILTERS);
        clickByWebelement(ALL_FILTERS, "Click All Filters Icon");
    }

    public void clickSubscriptionPickUpBox() {
        scrollToElement(SUBSCRIPTION_PICKUP);
        webdriverWaitElementToBeVisible(SUBSCRIPTION_PICKUP);
        clickByJavascript(SUBSCRIPTION_PICKUP, "Click Subscription PickUp Checkbox");
        timeOut(5000);
    }

    public void clickSubscriptionDeliveryBox() {
        webdriverWaitElementToBeVisible(SUBSCRIPTION_DELIVERY);
        clickByJavascript(SUBSCRIPTION_DELIVERY, "Click Subscription Delivery Checkbox");
        timeOut(5000);
    }

    public void clickStandardDeliveryBox() {
        webdriverWaitElementToBeVisible(STANDARD_DELIVERY);
        clickByJavascript(STANDARD_DELIVERY, "Click Standard Delivery Checkbox");
    }

    public void clickOnProductToAddCart() {
        scrollToElement(ADD_TO_CART);
        clickByWebelement(ADD_TO_CART, "Add the product into Add to Cart");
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


    public void selectFirstLiveBird() {
        clickByWebelement(SEARCH_PRODUCT1, "First Live Bird is clicked");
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

    public void disableGoodGrowthUI() {
        timeOut(5000);
        // Load the property to check if the GoodGrowthUI should be disabled
        String disableFlag = LoadProperties.prop.getProperty("disableGoodGrowthUI", "no");

        if ("yes".equalsIgnoreCase(disableFlag)) {
            String currentURL = driver.getCurrentUrl();
            driver.navigate().to(currentURL + "?amigo-override-shutdown=1");
        }
    }

    public void selectTheProduct() {
        clickByWebelement(FIRST_PRODUCT_IN_PLP, "Click Home button in breadcrumb");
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