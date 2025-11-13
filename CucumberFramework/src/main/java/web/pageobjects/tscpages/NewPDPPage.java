package web.pageobjects.tscpages;

import genericwrappers.GenericWrapper;
import io.qameta.allure.Allure;
import org.junit.Assert;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
import webutils.LoadProperties;

import java.util.NoSuchElementException;

public class NewPDPPage extends GenericWrapper {

    StoreDetailsPage SDP = new StoreDetailsPage(driver);

    public NewPDPPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "(//div[@id='prodTitle']/h1/span)[2]")
    WebElement PRODUCT_TITLE;

    @FindBy(xpath = "//div[@class='subtotal summary-row']//span[@class='label']")
    WebElement SUB_TOTAL_COUNT;

    @FindBy(xpath = "//a[contains(@aria-label,'item in cart')]//span/span")
    WebElement MINI_CART;

    @FindBy(xpath = "(//a[@title='cart'])[1]")
    WebElement EDIT_CART;

    @FindBy(xpath = "//button[text()='Add']")
    WebElement ADD_SUBSCRIPTON;

    @FindBy(xpath = "//button[text()='Confirm Subscription Interval']")
    WebElement CONFIRM_SUBSCRIPTION;

    @FindBy(xpath = "//h1[text()='Tractor Supply Co.']")
    WebElement VERIFY_STATE_LEVEL_LANDING_PAGE;

    @FindBy(xpath = "//div[@id=\"review_section\"]")
    WebElement REVIEW_SECTION;

    @FindBy(xpath = "//button[text()='Product Details']")
    WebElement PRODUCT_DETAILS;

    @FindBy(xpath = "//div[text()='Product Details']")
    WebElement PRODUCT_DETAILS_TAB;

    @FindBy(xpath = "(//div[@aria-label='sizes']//button)[1]")
    WebElement SIZE_SELECTION;

    @FindBy(xpath = "//select[@name='quickInfoAttrValue' or @name='attrValue' and @aria-label='Sex']")
    WebElement SEX_SELECTION_LIST;

    @FindBy(xpath = "(//div[contains(@class,'Sex')]//fieldset[@id='pack-id']//button)[1]")
    WebElement AEMPDP_FIRST_SEX_OPTION;

    @FindBy(xpath = "//select[@name='quickInfoAttrValue' and @aria-label='Size' or @name='attrValue' and @aria-label='Size']")
    WebElement SIZE_SELECTION_LIST;

    @FindBy(xpath = "(//div[contains(@class,'Size')]//fieldset[@id='pack-id']//button)[1]")
    WebElement AEMPDP_FIRST_SIZE_OPTION;

    @FindBy(xpath = "(//button[contains(@data-testid,'select-Color')])[1]")
    WebElement COLOR_OPTION;

    @FindBy(xpath = "//button[normalize-space()='Add to cart'] | (//button[text()='Add to Cart'])[1]")
    WebElement ADD_TO_CART_BUTTON;

    @FindBy(id = "add2CartBtn")
    WebElement PDP_ADD_TO_CART_BUTTON;

    @FindBy(xpath = "(//button[@class='close'])[3]")
    WebElement CLOSE_BUTTONX;

    @FindBy(xpath = "//section[@class='pack']//label[contains(text(),'Size')]")
    WebElement MULTI_VARIANT_SIZE_OPTION_LABEL;

    @FindBy(xpath = "(//fieldset[@id='pack-id'])[1]")
    WebElement MULTI_VARIANT_SIZE_OPTIONS;

    @FindBy(xpath = "//section[@class='pack']//label[contains(text(),'Color')]")
    WebElement MULTI_VARIANT_COLOR_OPTION_LABEL;

    @FindBy(xpath = "(//fieldset[@id='pack-id'])[2]")
    WebElement MULTI_VARIANT_COLOR_OPTIONS;

    @FindBy(xpath = "//section[@class='pack']")
    WebElement SINGLE_VARIANT_SECTION;

    @FindBy(xpath = "//fieldset[@id='pack-id']")
    WebElement SINGLE_VARIANT_OPTIONS;

    @FindBy(xpath = "//p[text()='Standard Delivery']")
    WebElement STANDARD_DELIVERY_OPTION;

    @FindBy(xpath = "//p[text()='Grassland (Franklin) TN']")
    WebElement SEARCH_STORE_LINK_ON_PDP;

    @FindBy(xpath = "//a[@id='select-diff-stores']")
    WebElement SELECT_DIFFERENT_STORE_LINK_ON_PDP;

    @FindBy(xpath = "//input[@class='zipCode']")
    WebElement SEARCH_STORE_ZIPCODE_ON_PDP;

    @FindBy(xpath = "//button[@id='searchbtn']")
    WebElement SEARCH_STORE_SEARCH_BUTTON_ON_PDP;

    @FindBy(xpath = "//span[@class='store_availability']")
    WebElement SEARCH_STORE_RESULT_ZIPCODE_ON_PDP;

    @FindBy(xpath = "//button[@class='close pickupModal__Close']")
    WebElement SEARCH_STORE_CLOSE_ICON;

    @FindBy(xpath = "//div[contains(text(),'Standard Delivery only available with')]")
    WebElement CASE_PACK_SINGLE_SELECTION_ERROR_MESSAGE;

    //Dog Case of 12 option web element for Dog foods
    @FindBy(xpath = "//button[@class='case-pack-btn case-12-btn case-count-btn']")
    WebElement CASE_SELECTION_OPTION;

    //Cart Overlay Page Elements
    @FindBy(xpath = "(//div[@class=\"modal-header\"]/button[@class=\"close\"])[1]")
    WebElement CLOSE_BUTTON;

    @FindBy(xpath = "//button[@id='secure_checkout']")
    WebElement SECURE_CHECKOUT_BUTTON_CART_OVERLAY;  //Old Cart overlay

    @FindBy(xpath = "//button[@id='gg-mcr-checkout-btn']")
    WebElement SECURE_CHECKOUT_BUTTON_CART_OVERLAY_2; //New 1 cart overlay

    @FindBy(xpath = "//button[@id='cart-popup-checkout-btn']")
    WebElement SECURE_CHECKOUT_BUTTON_CART_OVERLAY_3;  //New 2 cart overlay

    @FindBy(xpath = "//div[@id='klarnaSection']")
    WebElement KLARNA_PAYMENT_SECTION;

    @FindBy(xpath = "//div[@id='atcPapbutton']")
    WebElement PAYPAL_PAYMENT_SECTION;

    @FindBy(xpath = "//div[@id='atcPaylaterSection']")
    WebElement PAY_LATER_PAYMENT_SECTION;

    @FindBy(xpath = "//div[@id='googlePaySection_atc']")
    WebElement GOOGLE_PAY_PAYMENT_SECTION;

    @FindBy(xpath = "//div[@id='applePaySection_atc']")
    WebElement APPLE_PAY_PAYMENT_SECTION;

    @FindBy(xpath = "(//span[@id='sku'])[last()]")
    WebElement SKU_ID_IN_PRODUCT_DETAILS;

    @FindBy(xpath = "//h1[@id='product title']")
    WebElement PRODUCT_NAME_IN_PDP;

    @FindBy(xpath = "(//div[@role='group'])[1]/button[1]")
    WebElement GIFT_CARD_MESSAGE_SELECTION;

    @FindBy(xpath = "(//div[@role='group'])[2]/button[1]")
    WebElement GIFT_CARD_AMOUNT_SELECTION;

    @FindBy(xpath = "//div[@role='group']/button[1]")
    WebElement E_GIFT_CARD_AMOUNT_SELECTION;

    @FindBy(xpath = "//input[@name='recipientEmailAddress']")
    static WebElement E_GIFT_CARD_RECIPIENT_EMAIL_FIELD;

    @FindBy(xpath = "//input[@name='verifyRecipientEmailAddress']")
    static WebElement E_GIFT_CARD_VERIFY_RECIPIENT_EMAIL_FIELD;

    @FindBy(xpath = "//input[@name='recipientName']")
    static WebElement E_GIFT_CARD_TO_FIELD;

    @FindBy(xpath = "//input[@name='senderName']")
    static WebElement E_GIFT_CARD_FROM_FIELD;

    @FindBy(xpath = "//button[contains(text(),'Ingredients')]")
    WebElement INGREDIENTS_DETAILS;

    @FindBy(xpath = "//button[contains(text(),'Guaranteed Analysis')]")
    WebElement GUARANTEED_ANALYSIS;

    @FindBy(xpath = "//table[@aria-label='simple table']//td[text()='Guaranteed Analysis']")
    WebElement GUARANTEED_ANALYSIS_DETAILS;

    @FindBy(xpath = "(//h3[text()=\"May We Recommend\"])[2]")
    WebElement RECOMMEND_TEXT;

    @FindBy(xpath = "//label[@class='pack-label multivariant_size']")
    WebElement SELECT_SIZE_OPTIONS;

    @FindBy(xpath = "//button[@title='M - Select for options']")
    WebElement SELECT_SIZE_MEDIUM;

    @FindBy(xpath = "//div[@aria-label='sizes']/button[1]")
    WebElement SELECT_SEX_OPTIONS;

    @FindBy(xpath = "//div[contains(text(),'White Glove Delivery')]")
    WebElement WHITE_GLOVE_DELIVERY_OPTION;

    @FindBy(xpath = "(//*[contains(text(),'Standard Delivery')])[1]")
    WebElement STANDARD_DELIVERY_AVAILABLE_OPTION;

    @FindBy(xpath = "//div[contains(text(),'Standard Delivery currently not available')]")
    WebElement STANDARD_DELIVERY_NOT_AVAILABLE;

    @FindBy(xpath = "//div[@class='shipping']")
    WebElement SHIPPING_RESTRICTION_MESSAGE;

    @FindBy(xpath = "(//div[@class='available-promotion']//div[@class='promo-list'])[1]")
    WebElement PROMOTION_LIST_PDP;

    @FindBy(xpath = "(//div[@class='promotions']//a[@class='learmorelink'])[1]")
    WebElement PROMOTION_LEARN_MORE_LINK;

    @FindBy(xpath = "//div[@class='available-promotion-modal']//div[@class='content-container']//p[@class='modal-data']")
    WebElement PROMOTION_POP_UP_TEXT;

    @FindBy(xpath = "//button[@id='my-modal1-closebtn']")
    WebElement PROMOTION_POP_UP_CLOSE_BTN;

    @FindBy(xpath = "//div[@ id=\"maywerecommend-pnProductNav\"]//ol//li")
    WebElement RECOMMENDED_PRODUCT_LIST;

    @FindBy(xpath = "(//a[@title=\"Product Rating is 5.0\"])[1]")
    WebElement PRODUCT_RATING;

    @FindBy(xpath = "//div[contains(@class,'pdp-content')]")
    WebElement PRODUCT_DETAIL;

    @FindBy(xpath = "(//div[@class='slick-track']//span[@class='thumb-overlay video'])[1]")
    WebElement VIDEO_BUTTON_IN_PDP;

    @FindBy(xpath = "(//div[@class='s7videoplayer']//video[@class='vjs-tech'])[1]")
    WebElement VIDEO_LAYOUT_PDP;

    @FindBy(xpath = "(//div[@class='slick-list draggable'])[2]")
    WebElement VIDEO_PRODUCT_LAYOUT_PDP;

    @FindBy(xpath = "((//div[@class='s7innercontrolbarcontainer']//div[@class='s7button s7playpausebutton']))[1]")
    WebElement VIDEO_PLAY_IN_PDP;

    @FindBy(xpath = "//button[contains(text(),'Buy now')]")
    WebElement BUY_NOW_BUTTON;

    @FindBy(xpath = "//button[@id='buy-now-pdp']")
    WebElement BUY_NOW_BUTTON_IN_PDP;

    @FindBy(xpath = "//div[@class='ppw-section']")
    WebElement PPW_WARRANTY_SECTION;

    @FindBy(xpath = "//label[@class='checbox-container']//h2[contains(text(),'1 Year Replacement Plan')]")
    WebElement SELECT_ONE_YEAR_WARRANTY;

    @FindBy(xpath = "//a[@id='find-in-stores']")
    WebElement SEARCH_STORE_LINK;

    @FindBy(xpath = "//div[@class='modal-body generic']//input[@id='zipCode']")
    WebElement SEARCH_STORE_ZIPCODE;

    @FindBy(xpath = "//button[@id='searchbtn']")
    WebElement SEARCH_STORE_SEARCH_BUTTON;

    @FindBy(xpath = "//span[@class='store_availability']")
    WebElement SEARCH_STORE_SEARCHED_ZIPCODE;

    @FindBy(xpath = "//div[@class='modal-content']//button[@class='close pickupModal__Close']")
    WebElement SEARCH_STORE_MODAL_CLOSE;

    @FindBy(xpath = "//div[@class='d-flex align-items-center tsc-deep-red font-xs mb-2 nonReturnable']")
    WebElement NON_RETURNABLE_MESSAGE;

    @FindBy(xpath = "//div[@class='custom-message live-bees-message live-birds-message mt-4 font-xs']")
    WebElement LIVE_BIRD_MESSAGE;

    @FindBy(xpath = "(//button[contains(@aria-label,'save to list')])[2]")
    WebElement WISH_LIST_ICON;

    @FindBy(xpath = "//div[contains(text(),'Online Only')]")
    WebElement ONLINE_ONLY_LABEL;

    String PICK_UP_OPTION = "//div[@id='pick-in-store-div']";

    @FindBy(xpath = "//div[@id='ship-to-store-option']//div[contains(text(),'Ship To Store')]")
    WebElement SHIP_TO_STORE;

    @FindBy(xpath = "(//div[contains(text(),'Curbside / Pickup')])[1]")
    WebElement PICKUP_IN_STORE;

    @FindBy(xpath = "(//button[@type='button']//p[contains(text(),'Pickup')])|(//div[@class='radio-option']//p[contains(text(),'Pickup')])[5]|//div[contains(text(),'Curbside / Pickup in Store')]")
    WebElement PICKUP;

    @FindBy(xpath = "//p[contains(text(),'Pickup In Store')]")
    WebElement PICKUP_IN_STORE_PDP;

    @FindBy(xpath = "//div[text()='Same Day Delivery']")
    WebElement SAME_DAY_DELIVERY;

    @FindBy(xpath = "(//div[contains(text(),'Same Day')])[2]|(//p[contains(text(),'Same Day')])[1]")
    WebElement SAME_DAY_DELIVERY_STORE;

    @FindBy(xpath = "(//div[@class='radio-option']//div[contains(text(),'Standard Delivery')])[1]|//p[text()='Standard Delivery']")
    WebElement STANDARD_DELIVERY_STORE;

    @FindBy(xpath = "//button[text()='Case of 12']")
    WebElement CASE12_STANDARD_DELIVERY;

    @FindBy(xpath = "//button[normalize-space()='Add to cart']")
    WebElement ADD_TO_CART;

    @FindBy(xpath = "//button[text()='Single']")
    WebElement SINGLE_STANDARD_DELEIVERY;

    @FindBy(xpath = "//span[text()='Standard Delivery']")
    WebElement STANDARD_DELIVERY;

    @FindBy(xpath = "//button[text()='Add to cart']")
    WebElement ADD_TO_CART_BUTTON_IN_PDP;

    @FindBy(xpath = "//h1[@id='product title'] | (//h1[text()='eGift Card'])[2]")
    WebElement PDP_PRODUCT_TITLE;

    @FindBy(xpath = "(//div[@id='prodTitle']/following::span[@id='sku'])[2]")
    WebElement SKU_ID_ON_PDP;

    @FindBy(xpath = "//label[@id='lable-std-dlvr']//div[@id='div-lable-std-dlvr']")
    WebElement SELECT_STANDARD_DELIVERY;

    @FindBy(xpath = "(//div[contains(text(),'TSC Subscription - Curbside')])[1]")
    WebElement PICKUP_SUBSCRIPTION_OPTION;

    @FindBy(xpath = "//select[@name='subscript_frequency' and @id='dropl']")
    WebElement PICKUP_SUBSCRIPTION_FREQUENCY;

    //Sale Tag xpath on Product details Page
    @FindBy(xpath = "//p[contains(text(),'Sale')]")
    WebElement SALE_TAG_ON_PRODUCT_PAGE;

    //Clearance Tag xpath on Product details Page
    @FindBy(xpath = "//div[@class='pricing-content']//span[contains(text(),'Clearance')]")
    WebElement CLEARANCE_TAG_ON_PRODUCT_PAGE;

    @FindBy(xpath = "//div[@id='addToCartModal']//button[@class='close']")
    public static WebElement CLOSE_BUTTON_ON_SECURE_CHECKOUT_PAGE;

    @FindBy(xpath = "//a[contains(text(),'View Cart')]")
    WebElement VIEW_CART_LINK_ON_SECURE_CHECKOUT_PAGE;

    @FindBy(xpath = "//button[@id='cart-popup-view-cart-btn']")
    WebElement VIEW_CART_BUTTON_ON_SECURE_CHECKOUT_PAGE_1;

    @FindBy(xpath = "//button[@id='gg-mcr-view-cart-btn']")
    WebElement VIEW_CART_BUTTON_ON_SECURE_CHECKOUT_PAGE_2;

    @FindBy(xpath = "//button[@id='cart-popup-close-icon']")
    public static WebElement CLOSE_X_ICON_ON_SECURE_CHECKOUT_PAGE;


    @FindBy(xpath = "//p[text()='Amount: ']/following-sibling::div/button[@type='button'][1]")
    WebElement E_GIFT_CARD_AMOUNT_SELECTION_POC;

    @FindBy(xpath = "//label[text()=\"Recipient's email address *\"]/following-sibling::div/input[@type='text']")
    static WebElement E_GIFT_CARD_RECIPIENT_EMAIL_FIELD_POC;

    @FindBy(xpath = "//label[text()=\"Verify recipient's email address *\"]/following-sibling::div/input[@type='text']")
    static WebElement E_GIFT_CARD_VERIFY_RECIPIENT_EMAIL_FIELD_POC;

    @FindBy(xpath = "//label[text()=\"Recipient's name *\"]/following-sibling::div/input[@type='text']")
    static WebElement E_GIFT_CARD_TO_FIELD_POC;

    @FindBy(xpath = "//label[text()=\"Sender's name *\"]/following-sibling::div/input[@type='text']")
    static WebElement E_GIFT_CARD_FROM_FIELD_POC;

    @FindBy(xpath = "(//p[text()='Size']/following::div/button)[1]")
    WebElement SIZE_SELECTION_POC;

    @FindBy(xpath = "//p[text()='Color:']/following-sibling::div/div/button")
    WebElement COLOR_OPTION_POC;


    public void verifyProductDetailsPage() {
//        disableNewPDPUI();
        timeOut(6000);
        checkIsDisplayed(PDP_PRODUCT_TITLE);
    }

    public void disableNewPDP() {
        timeOut(5000);
        // Load the property to check if the New PDP should be disabled
        String disableFlag = LoadProperties.prop.getProperty("disableNewPDPUI", "yes");

        if ("yes".equalsIgnoreCase(disableFlag)) {
            timeOut(2000);
            String currentURL = driver.getCurrentUrl();
            driver.navigate().to(currentURL + "?newpdp=false");
        }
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
                System.err.println("Navigation failed: " + e.getMessage());
            }
        }
    }


    public void verifyProductDetailsTab() {
        timeOut(3000);
        scrollIntoViewByElement(ADD_TO_CART_BUTTON);
        checkIsDisplayed(PRODUCT_DETAILS_TAB);
    }

    public void selectSize() {
        timeOut(10000);
        if (checkIsDisplayed(SIZE_SELECTION)) {
            scrollToElementUsingJS(SIZE_SELECTION);
            clickByJavascript(SIZE_SELECTION, "Select size");
        } else {
            Reporter.log("Size selection is not available");
        }
        timeOut(5000);
        if (checkIsDisplayed(COLOR_OPTION)) {
            scrollToElementUsingJS(COLOR_OPTION);
            clickByJavascript(COLOR_OPTION, "Select color");
        } else {
            Reporter.log("");
        }
    }

    public void clickOnlyAddCartButton() {
        timeOut(10000);
        scrollIntoViewByElement(ADD_TO_CART_BUTTON);
        webdriverWaitElementToBeClickable(ADD_TO_CART_BUTTON);
        clickByJavascript(ADD_TO_CART_BUTTON, "Click Add to cart button");
    }

    public void selectCaseOf12Option() {
        timeOut(2000);
        if (checkIsDisplayed(CASE_SELECTION_OPTION)) {
            scrollToElement(CASE_SELECTION_OPTION);
            clickByJavascript(CASE_SELECTION_OPTION, "Selecting Case of 12 Option");
        }
    }

    public void verifySingleCaseSelectionErrorMsg() {
        if (checkIsDisplayed(CASE_PACK_SINGLE_SELECTION_ERROR_MESSAGE)) {
            Reporter.log("Standard Delivery Error Message Displayed for Single Case Selection");
        } else
            Reporter.log("Standard Delivery Error Message NOT Displayed for Single Case Selection");

    }

    public void selectStandardDeliveryOnPDP() {
        scrollToElement(STANDARD_DELIVERY_OPTION);
        clickByWebelement(STANDARD_DELIVERY_OPTION, "Selecting Standard Delivery Option On Product Details Page");
    }

    public void verifyAdd2cartButtonIsDisabled() {
        if (checkIsDisplayed(ADD_TO_CART_BUTTON)) {
            Reporter.log("Add To Cart Button is Enabled");
        } else {
            Reporter.log("Add To Cart Button is NOT Enabled as expected");
        }
    }

    public void clickAddCartButton() {
        timeOut(5000);
        webdriverWaitElementToBeClickable(ADD_TO_CART_BUTTON);
        clickByJavascript(ADD_TO_CART_BUTTON, "Click Add to cart button");
    }

    public void pdpAddToCart() {
        timeOut(5000);
        webdriverWaitElementToBeClickable(PDP_ADD_TO_CART_BUTTON);
        clickByJavascript(PDP_ADD_TO_CART_BUTTON, "Click Add to cart on PDP page button");
    }

    public void closeTab() {
        webdriverWaitElementToBeVisible(CLOSE_BUTTONX);
        clickByWebelement(CLOSE_BUTTONX, "Click Close (X) button");
    }


    public void clickCloseButton() {

        timeOut(5000); // Wait for 5 seconds before interacting with elements

        boolean buttonClicked = false; // To track if any close button was successfully clicked

        // Try to click CLOSE_BUTTON
        if (!buttonClicked && checkIsDisplayed(CLOSE_BUTTON)) {
            try {
                CLOSE_BUTTON.click();
//                clickByWebelement(CLOSE_BUTTON, "Click close button");
                buttonClicked = true; // Mark as clicked if successful
            } catch (ElementNotInteractableException e) {
                Allure.addAttachment("ElementNotInteractableException", "CLOSE_BUTTON is not interactable");
            } catch (NoSuchElementException e) {
                Allure.addAttachment("NoSuchElementException", "CLOSE_BUTTON not found in DOM");
            } catch (Exception e) {
                Allure.addAttachment("UnexpectedException", "An unexpected error occurred: " + e.getMessage());
            }
        }

        // Try to click CLOSE_BUTTON_ON_SECURE_CHECKOUT_PAGE
        if (!buttonClicked && checkIsDisplayed(SearchResultPage.CLOSE_BUTTON_ON_SECURE_CHECKOUT_PAGE)) {
            try {
                SearchResultPage.CLOSE_BUTTON_ON_SECURE_CHECKOUT_PAGE.click();
//                clickByWebelement(SearchResultPage.CLOSE_BUTTON_ON_SECURE_CHECKOUT_PAGE, "Closing the Added to cart pop-up");
                buttonClicked = true; // Mark as clicked if successful
            } catch (ElementNotInteractableException e) {
                Allure.addAttachment("ElementNotInteractableException", "CLOSE_BUTTON_ON_SECURE_CHECKOUT_PAGE is not interactable");
            } catch (NoSuchElementException e) {
                Allure.addAttachment("NoSuchElementException", "CLOSE_BUTTON_ON_SECURE_CHECKOUT_PAGE not found in DOM");
            } catch (Exception e) {
                Allure.addAttachment("UnexpectedException", "An unexpected error occurred: " + e.getMessage());
            }
        }

        // Try to click CLOSE_X_ICON_ON_SECURE_CHECKOUT_PAGE
        if (!buttonClicked && checkIsDisplayed(SearchResultPage.CLOSE_X_ICON_ON_SECURE_CHECKOUT_PAGE)) {
            try {
                SearchResultPage.CLOSE_X_ICON_ON_SECURE_CHECKOUT_PAGE.click();
//                clickByWebelement(SearchResultPage.CLOSE_X_ICON_ON_SECURE_CHECKOUT_PAGE, "Closing the Added to cart pop-up");
                buttonClicked = true; // Mark as clicked if successful
            } catch (ElementNotInteractableException e) {
                Allure.addAttachment("ElementNotInteractableException", "CLOSE_X_ICON_ON_SECURE_CHECKOUT_PAGE is not interactable");
            } catch (NoSuchElementException e) {
                Allure.addAttachment("NoSuchElementException", "CLOSE_X_ICON_ON_SECURE_CHECKOUT_PAGE not found in DOM");
            } catch (Exception e) {
                Allure.addAttachment("UnexpectedException", "An unexpected error occurred: " + e.getMessage());
            }
        }

        // If none of the conditions succeeded
        if (!buttonClicked) {
            Allure.addAttachment("clickCloseButton", "CLOSE Icon/Button is not Present on Cart Overlay - Defect");
        }

    }

    public void clickCheckoutOnCartOverlay() {
        timeOut(5000);
        if (checkIsDisplayed(SECURE_CHECKOUT_BUTTON_CART_OVERLAY_2)) {
            clickByWebelement(SECURE_CHECKOUT_BUTTON_CART_OVERLAY_2, "Clicking on Checkout from Cart Overlay");
        } else if (checkIsDisplayed(SECURE_CHECKOUT_BUTTON_CART_OVERLAY_3)) {
            clickByWebelement(SECURE_CHECKOUT_BUTTON_CART_OVERLAY_3, "Clicking on Checkout from Cart Overlay");
        } else if (checkIsDisplayed(SECURE_CHECKOUT_BUTTON_CART_OVERLAY)) {
            clickByWebelement(SECURE_CHECKOUT_BUTTON_CART_OVERLAY, "Clicking on Checkout from Cart Overlay");
        } else
            Allure.addAttachment("clickCheckoutOnCartOverlay", "Checkout Button is not Present on Cart Overlay - Defect");
    }

    public void getSkuIdInProductDetails(String keyword) {
        String text = getText(PRODUCT_NAME_IN_PDP);
//        Assert.assertEquals(text.contains(keyword), true);
    }

    public void fill_E_GiftCardDetails() {
//        scrollToElementUsingAction(E_GIFT_CARD_RECIPIENT_EMAIL_FIELD);
        if (checkIsDisplayed(E_GIFT_CARD_AMOUNT_SELECTION)) {
            clickByJavascript(E_GIFT_CARD_AMOUNT_SELECTION, "Select Amount for E-Gift card");
            scrollToElementUsingAction(E_GIFT_CARD_RECIPIENT_EMAIL_FIELD);
            clickElementWithFluentWait(E_GIFT_CARD_RECIPIENT_EMAIL_FIELD, "click Recipient for E-Gift card");
            enterByWebelement(E_GIFT_CARD_RECIPIENT_EMAIL_FIELD, "testabc@tractorsupply.com", "Enter Recipient Email Address");
            enterByWebelement(E_GIFT_CARD_VERIFY_RECIPIENT_EMAIL_FIELD, "testabc@tractorsupply.com", "Verifying Recipient Email Address");
            enterByWebelement(E_GIFT_CARD_TO_FIELD, "Test To", "Enter Recipient Name");
            enterByWebelement(E_GIFT_CARD_FROM_FIELD, "Test From", "Enter Sender Name");
        }
    }

    public void fill_GiftCardDetails() {
        clickByWebelement(GIFT_CARD_MESSAGE_SELECTION, "Select Respective Message for Gift card");
        scrollToElementUsingAction(GIFT_CARD_AMOUNT_SELECTION);
        clickByWebelement(GIFT_CARD_AMOUNT_SELECTION, "Select Amount for Gift card");
    }

    public void checkOtherPaymentsExists() {
        try {
//            webdriverWaitElementToBeVisible(KLARNA_PAYMENT_SECTION);
            if (KLARNA_PAYMENT_SECTION.isDisplayed()) {
                try {
                    webdriverWaitElementToBeVisible(KLARNA_PAYMENT_SECTION);
//                    Assert.assertTrue(KLARNA_PAYMENT_SECTION.isDisplayed());
                    Reporter.log("KLARNA Payment is Exist on Payment Page");
                    Allure.addAttachment("KLARNA_PAYMENT_SECTION", "KLARNA Payment is Exist on Cart Overly");
                } catch (AssertionError e) {
                    // Attach the failure result to the Allure report
                    Allure.addAttachment("KLARNA_PAYMENT_SECTION - Failure", "KLARNA Payment is NOT Exist on Cart Overly");
                }

                try {
                    Assert.assertTrue(PAYPAL_PAYMENT_SECTION.isDisplayed());
                    Reporter.log("PAYPAL Payment is Exist on Payment Page");
                    Allure.addAttachment("PAYPAL_PAYMENT_SECTION", "PAYPAL Payment is Exist on Cart Overly");
                } catch (AssertionError e) {
                    // Attach the failure result to the Allure report
                    Allure.addAttachment("PAYPAL_PAYMENT_SECTION - Failure", "PAYPAL Payment is NOT Exist on Cart Overly");
                }

                try {
                    Assert.assertTrue(PAY_LATER_PAYMENT_SECTION.isDisplayed());
                    Reporter.log("PAY_LATER Payment is Exist on Payment Page");
                    Allure.addAttachment("PAY_LATER_PAYMENT_SECTION", "PAY_LATER Payment is Exist on Cart Overly");
                } catch (AssertionError e) {
                    // Attach the failure result to the Allure report
                    Allure.addAttachment("PAY_LATER_PAYMENT_SECTION - Failure", "PAY_LATER Payment is NOT Exist on Cart Overly");
                }

                try {
                    Assert.assertTrue(GOOGLE_PAY_PAYMENT_SECTION.isDisplayed());
                    Reporter.log("G_PAY Payment is Exist on Payment Page");
                    Allure.addAttachment("GOOGLE_PAY_PAYMENT_SECTION", "G_PAY Payment is Exist on Cart Overly");
                } catch (AssertionError e) {
                    // Attach the failure result to the Allure report
                    Allure.addAttachment("GOOGLE_PAY_PAYMENT_SECTION - Failure", "G_PAY Payment is NOT Exist on Cart Overly");
                }

                try {
                    Assert.assertTrue(APPLE_PAY_PAYMENT_SECTION.isDisplayed());
                    Reporter.log("APPLE_PAY Payment is Exist on Payment Page");
                    Allure.addAttachment("APPLE_PAY_PAYMENT_SECTION", "APPLE_PAY Payment is Exist on Cart Overly");
                } catch (AssertionError e) {
                    // Attach the failure result to the Allure report
                    Allure.addAttachment("APPLE_PAY_PAYMENT_SECTION - Failure", "APPLE_PAY Payment is NOT Exist on Cart Overly");
                }
            }
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("checkOtherPaymentsExists - Failure", "Assertion failed: Payment options is NOT displayed " + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void validateIngredientsDetails() {
        timeOut(3000);
        scrollToElement(INGREDIENTS_DETAILS);
        elementIsDisplayed(INGREDIENTS_DETAILS, "Ingredients Details are displayed");
    }

    public void validateGuaranteedAnalysisDetails() {
        timeOut(3000);
        scrollToElement(GUARANTEED_ANALYSIS);
        clickElementWithFluentWait(GUARANTEED_ANALYSIS, "Clicked the Guaranteed Analysis expand option");
        elementIsDisplayed(GUARANTEED_ANALYSIS_DETAILS, "Guaranteed Analysis Details are displayed");
    }

    public void selectProductDetailsAndAddToCart() {
        try {
            if (elementIsDisplayed(SELECT_SIZE_OPTIONS, "")) {
                clickByWebelement(SELECT_SIZE_MEDIUM, "Size is selected");
            }
        } catch (Exception e) {
            Reporter.log("Size option is not available");
        }
        try {
            if (checkIsDisplayed(COLOR_OPTION)) {
                scrollToElementUsingJS(COLOR_OPTION);
                clickByJavascript(COLOR_OPTION, "Select color");
            }
        } catch (Exception e) {
            Reporter.log("Color option is not available");
        }
        try {
            if (checkIsDisplayed(SELECT_SEX_OPTIONS)) {
                scrollToElementUsingJS(SELECT_SEX_OPTIONS);
                clickByJavascript(SELECT_SEX_OPTIONS, "Sex option is selected");
            }
        } catch (Exception e) {
            Reporter.log("Color option is not available");
        }
        clickOnlyAddCartButton();
    }

    public void whiteGloveDeliveryOption() {
        Assert.assertTrue(elementIsDisplayed(WHITE_GLOVE_DELIVERY_OPTION, "White Gloves Delivery Option is available"));
        try {
            Assert.assertTrue(checkIsDisplayed(WHITE_GLOVE_DELIVERY_OPTION));
            Allure.addAttachment("whiteGloveDeliveryOption", "White Gloves Delivery Option is available.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("whiteGloveDeliveryOption - Failure", "Assertion failed: White Gloves Delivery Option is NOT available. " + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void standardDeliveryOptionNotAvailable() {
        try {
            Assert.assertFalse(elementIsDisplayed(STANDARD_DELIVERY_AVAILABLE_OPTION, ""));
            Allure.addAttachment("standardDeliveryOptionNotAvailable", "Standard Delivery option is not there.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("standardDeliveryOptionNotAvailable - Failure", "Assertion failed: Standard Delivery option is Enabled which is not expected." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void standardDeliveryOptionAvailable() {
        try {
            Assert.assertTrue(elementIsDisplayed(STANDARD_DELIVERY_NOT_AVAILABLE, "Standard Delivery is available"));
            Allure.addAttachment("standardDeliveryOptionAvailable", "Standard Delivery is available.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("standardDeliveryOptionAvailable - Failure", "Assertion failed: Standard Delivery is NOT available." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void shippingRestriction() {
        try {
            Assert.assertTrue(checkIsDisplayed(SHIPPING_RESTRICTION_MESSAGE));
            Allure.addAttachment("shippingRestriction", "Shipping restriction message is available.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("shippingRestriction - Failure", "Assertion failed: Shipping restriction message is NOT available." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifyPromotionAndLearnMoreLink() {
        Assert.assertTrue(elementIsDisplayed(PROMOTION_LIST_PDP, "Promotion list is displayed"));
        Assert.assertTrue(elementIsDisplayed(PROMOTION_LEARN_MORE_LINK, "Promo links are displayed"));
        clickByWebelement(PROMOTION_LEARN_MORE_LINK, "Clicked the Learn more link");
        Assert.assertTrue(elementIsDisplayed(PROMOTION_POP_UP_TEXT, "Promotion pup up is displayed after clicking on Learn More"));
        clickByWebelement(PROMOTION_POP_UP_CLOSE_BTN, "Closed the promotion pop up");
    }

    public void verifyRecommendedProductList() {
        scrolldownByPixcel();
        scrollToElement(RECOMMENDED_PRODUCT_LIST);
        webdriverWaitElementToBeVisible(RECOMMENDED_PRODUCT_LIST);
    }

    public void verifyProductRating() {
        webdriverWaitElementToBeVisible(PRODUCT_RATING);
    }

    public void verifyPPWWarranty() {
        try {
            webdriverWaitElementToBeVisible(PPW_WARRANTY_SECTION);
            Assert.assertTrue(checkIsDisplayed(PPW_WARRANTY_SECTION));
            Allure.addAttachment("verifyPPWWarranty", "PPW Warranty section is displayed.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyPPWWarranty - Failure", "Assertion failed: PPW Warranty section is NOT displayed." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void selectOneYearWarranty() {
        webdriverWaitElementToBeVisible(SELECT_ONE_YEAR_WARRANTY);
        clickByWebelement(SELECT_ONE_YEAR_WARRANTY, "One Year Warranty option is selected");
    }

    public void verifySingleVariantSection() {
        if (checkIsDisplayed(SINGLE_VARIANT_SECTION)) {
            Assert.assertTrue(checkIsDisplayed(SINGLE_VARIANT_OPTIONS));
            Reporter.log("Single Variant section and options are present for the product");
        } else {
            Reporter.log("Single Variant section and options are NOT available for the product");
            throw new NoSuchElementException("Single Variant section and options are NOT available for the product");
        }
    }

    public void verifyMultiVariantSections() {
        if (checkIsDisplayed(MULTI_VARIANT_SIZE_OPTION_LABEL)) {
            Assert.assertTrue(checkIsDisplayed(MULTI_VARIANT_SIZE_OPTIONS));
            Reporter.log("Multi Variant SIZE section and options are present for the product");
        } else {
            Reporter.log("Multi Variant SIZE section and options are NOT available for the product");
            throw new NoSuchElementException("Multi Variant SIZE section and options are NOT available for the product");
        }
        timeOut(1000);
        if (checkIsDisplayed(MULTI_VARIANT_COLOR_OPTION_LABEL)) {
            Assert.assertTrue(checkIsDisplayed(MULTI_VARIANT_COLOR_OPTIONS));
            Reporter.log("Multi Variant COLOR section and options are present for the product");
        } else {
            Reporter.log("Multi Variant COLOR section and options are NOT available for the product");
            throw new NoSuchElementException("Multi Variant COLOR section and options are NOT available for the product");
        }
    }

//    public void selectStandardDelivery(){
//        if(elementIsDisplayed(STANDARD_DELIVERY_AVAILABLE_OPTION,"")){
//            clickByWebelement(STANDARD_DELIVERY_AVAILABLE_OPTION,"Selected Standard Delivery");
//        }
//    }

    public void checkSearchStoreLinkOnPDP(String zipcode) {
        scrollToElement(SEARCH_STORE_LINK_ON_PDP);
        if (checkIsDisplayed(SEARCH_STORE_LINK_ON_PDP)) {
            clickByWebelement(SEARCH_STORE_LINK_ON_PDP, "Clicking on Search Store link to check for different Zipcode");
            enterByWebelement(SEARCH_STORE_ZIPCODE_ON_PDP, zipcode, "Entering the Zipcode");
            clickByWebelement(SEARCH_STORE_SEARCH_BUTTON_ON_PDP, "Clicking on Search Button");
            String zip = getText(SEARCH_STORE_RESULT_ZIPCODE_ON_PDP);
            if (zip.equals(zipcode)) {
                Reporter.log("Zipcode Searched as Expected on Search Store link of Product Details Page");
            } else {
                Reporter.log("Zipcode is NOT Searched as Expected(Bcz Not Matching) on Search Store link of Product Details Page");
            }
            timeOut(2000);
            clickByWebelement(SEARCH_STORE_CLOSE_ICON, "Closing the Search Store Pop-up");

        } else {
            Reporter.log("Search Store Link is not Present for this Sku_ID");
        }
    }

    public void verifyVideoButtoninPDP() {
        scrollIntoViewByElement(VIDEO_PRODUCT_LAYOUT_PDP);
        timeOut(3000);
        SDP.closeCookies();
        webdriverWaitElementToBeVisible(VIDEO_BUTTON_IN_PDP);
        Assert.assertTrue(VIDEO_BUTTON_IN_PDP.isDisplayed());
        clickByWebelement(VIDEO_BUTTON_IN_PDP, "CLick Video button");
    }

    public void verifyVideoLayout() {
        try {
            webdriverWaitElementToBeVisible(VIDEO_LAYOUT_PDP);
            Assert.assertTrue(VIDEO_LAYOUT_PDP.isDisplayed());
            Allure.addAttachment("verifyVideoLayout", "Video Layout of the Item is Displayed in PDP.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyVideoLayout - Failure", "Assertion failed: Video Layout of the Item is NOT Displayed in PDP." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifyVideoPlayButton() {
        try {
            webdriverWaitElementToBeVisible(VIDEO_PLAY_IN_PDP);
            Assert.assertTrue(VIDEO_PLAY_IN_PDP.isDisplayed());
            Allure.addAttachment("verifyVideoPlayButton", "Video Playbutton Button is Present in Videolayout.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyVideoPlayButton - Failure", "Assertion failed: Video Playbutton Button is NOT Present in Videolayout." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifyBuyNowButton() {
        try {
            webdriverWaitElementToBeVisible(BUY_NOW_BUTTON);
            Assert.assertTrue(BUY_NOW_BUTTON.isDisplayed());
            Allure.addAttachment("verifyBuyNowButton", "Buy Now Button is available.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyBuyNowButton - Failure", "Assertion failed: Buy Now Button is NOT available." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void clickOnBuyNowButton() {
        webdriverWaitElementToBeVisible(BUY_NOW_BUTTON);
        clickByWebelement(BUY_NOW_BUTTON, "Click on buy now button");
    }

    public void checkSelectDifferentStoreLinkOnPDP(String zipcode) {
        scrollToElement(SELECT_DIFFERENT_STORE_LINK_ON_PDP);
        if (checkIsDisplayed(SELECT_DIFFERENT_STORE_LINK_ON_PDP)) {
            clickByWebelement(SELECT_DIFFERENT_STORE_LINK_ON_PDP, "Clicking on Select Different Store link to check for different Zipcode");
            enterByWebelement(SEARCH_STORE_ZIPCODE_ON_PDP, zipcode, "Entering the Zipcode");
            clickByWebelement(SEARCH_STORE_SEARCH_BUTTON_ON_PDP, "Clicking on Search Button");
            String zip = getText(SEARCH_STORE_RESULT_ZIPCODE_ON_PDP);
            if (zip.equals(zipcode)) {
                Reporter.log("Zipcode Searched as Expected on Select Different Store link of Product Details Page");
            } else {
                Reporter.log("Zipcode is NOT Searched as Expected(Bcz Not Matching) on Select Different Store link of Product Details Page");
            }
            timeOut(2000);
            clickByWebelement(SEARCH_STORE_CLOSE_ICON, "Closing the Search Store Pop-up");

        } else {
            Reporter.log("Select Different Store Link is not Present for this Sku_ID");
        }
    }

    public void verifyNonReturnable() {
        try {
            Assert.assertTrue(checkIsDisplayed(NON_RETURNABLE_MESSAGE));
            Allure.addAttachment("verifyNonReturnable", "Non returnable message is displayed.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyNonReturnable - Failure", "Assertion failed: Non returnable message is NOT displayed." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifyLiveBirdMessage() {
        try {
            Assert.assertTrue(checkIsDisplayed(LIVE_BIRD_MESSAGE));
            Allure.addAttachment("verifyLiveBirdMessage", "Live Bird message is displayed.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyLiveBirdMessage - Failure", "Assertion failed: Live Bird message is NOT displayed." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifyWishListIcon() {
        try {
            Assert.assertTrue(checkIsDisplayed(WISH_LIST_ICON));
            Allure.addAttachment("verifyWishListIcon", "Wish List icon is displayed.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyWishListIcon - Failure", "Assertion failed: Wish List icon is NOT displayed." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifyOnlineOnlyOption() {
        scrollToElement(ONLINE_ONLY_LABEL);
        webdriverWaitElementToBeVisible(ONLINE_ONLY_LABEL);
        Assert.assertTrue(elementIsDisplayed(ONLINE_ONLY_LABEL, "Online only label is displayed"));
        boolean pickUp = elementExists(PICK_UP_OPTION);
        if (pickUp == false) {
            Reporter.log("Pick Up option is not displayed");
        } else {
            Reporter.log("Pick Up option displayed");
        }
    }

    public void selectShipToStore() {
        scrollToElement(SHIP_TO_STORE);
        webdriverWaitElementToBeVisible(SHIP_TO_STORE);
        clickByWebelement(SHIP_TO_STORE, "Ship to Store has been selected");
    }

    public void selectPickUpInStore() {
        scrollToElement(PICKUP_IN_STORE);
        webdriverWaitElementToBeVisible(PICKUP_IN_STORE);
        clickByWebelement(PICKUP_IN_STORE, "Pick Up in Store has been selected");
    }

    public void clickEditCart() {
        clickByWebelement(EDIT_CART, "Edit Cart");
    }

    public void verifyAddSubscription() {
        try {
            timeOut(5000);
            webdriverWaitElementToBeVisible(ADD_SUBSCRIPTON);
            clickByWebelement(ADD_SUBSCRIPTON, "Add Subscription");
            if (elementIsDisplayed(CONFIRM_SUBSCRIPTION, "Verify CONFIRM_SUBSCRIPTION web element is displayed")) {
                Assert.assertTrue(elementIsDisplayed(CONFIRM_SUBSCRIPTION, "Verify CONFIRM_SUBSCRIPTION web element is displayed"));
                clickByWebelement(CONFIRM_SUBSCRIPTION, "Confirm Subscription");
                Allure.addAttachment("CONFIRM_SUBSCRIPTION-Success", "CONFIRM_SUBSCRIPTION web element is displayed and able to click it");
                Reporter.log("Confirm Subscription is Exist");
            } else {
                Allure.addAttachment("CONFIRM_SUBSCRIPTION-Failed", "CONFIRM_SUBSCRIPTION web element is not displayed");
                Reporter.log("Confirm Subscription doest not Exist");
            }
        } catch (AssertionError e) {
            Allure.addAttachment("CONFIRM_SUBSCRIPTION-Exception", "Exception occurred while find the web element " + e.getMessage());
            throw e;
        }
    }

    public void selectDeliveryOption(String deliveryOption) {
        if (deliveryOption.equalsIgnoreCase("BOPIS")) {
            timeOut(3000);
            if (checkIsDisplayed(PICKUP)) {
//                webdriverWaitElementToBeVisible(PICKUP);
                scrollToElement(PICKUP);
                clickByWebelement(PICKUP, "Click On Pickup Delivery");
            } else if (checkIsDisplayed(PICKUP_IN_STORE)) {
                timeOut(2000);
                webdriverWaitElementToBeVisible(PICKUP_IN_STORE);
                scrollToElement(PICKUP_IN_STORE);
                clickByWebelement(PICKUP_IN_STORE, "Click On Pickup Delivery");
            }
        } else if (deliveryOption.equalsIgnoreCase("Standard Delivery")) {
            timeOut(2000);
            if (checkIsDisplayed(STANDARD_DELIVERY_STORE)) {
                webdriverWaitElementToBeVisible(STANDARD_DELIVERY_STORE);
                scrollToElement(STANDARD_DELIVERY_STORE);
                clickByWebelement(STANDARD_DELIVERY_STORE, "Click On Standard Delivery");
                if ((checkIsDisplayed(CASE12_STANDARD_DELIVERY))) {
                    timeOut(2000);
                    webdriverWaitElementToBeVisible(CASE12_STANDARD_DELIVERY);
                    scrollToElement(CASE12_STANDARD_DELIVERY);
                    clickByWebelement(CASE12_STANDARD_DELIVERY, "Click On Case 12 Option in Standard Delivery");
                    if (!(ADD_TO_CART.isEnabled())) {
                        timeOut(3000);
                        webdriverWaitElementToBeVisible(SINGLE_STANDARD_DELEIVERY);
                        clickByWebelement(SINGLE_STANDARD_DELEIVERY, "Click On Single Option in Standard Delivery");
                    }
                } else {
                    Reporter.log("Case 12 in Delivery Options Not Available");
                }
            } else if (checkIsDisplayed(STANDARD_DELIVERY)) {
                webdriverWaitElementToBeVisible(STANDARD_DELIVERY);
                scrollToElement(STANDARD_DELIVERY);
                clickByWebelement(STANDARD_DELIVERY, "Click On Standard Delivery");
                if (checkIsDisplayed(CASE12_STANDARD_DELIVERY)) {
                    timeOut(3000);
                    webdriverWaitElementToBeVisible(CASE12_STANDARD_DELIVERY);
                    scrollToElement(CASE12_STANDARD_DELIVERY);
                    clickByWebelement(CASE12_STANDARD_DELIVERY, "Click On Case 12 Option in Standard Delivery");
                    if (!(ADD_TO_CART_BUTTON_IN_PDP.isEnabled())) {
                        timeOut(3000);
                        webdriverWaitElementToBeVisible(SINGLE_STANDARD_DELEIVERY);
                        clickByWebelement(SINGLE_STANDARD_DELEIVERY, "Click On Single Option in Standard Delivery");
                    }
                } else {
                    Reporter.log("Case 12 in Delivery Options Not Available");
                }
            }
        } else if (deliveryOption.equalsIgnoreCase("Same Day Delivery")) {
            timeOut(3000);
            if (checkIsDisplayed(SAME_DAY_DELIVERY_STORE)) {
                webdriverWaitElementToBeVisible(SAME_DAY_DELIVERY_STORE);
                scrollToElement(SAME_DAY_DELIVERY_STORE);
                clickByWebelement(SAME_DAY_DELIVERY_STORE, "Click On Same Day Delivery");
            } else if (checkIsDisplayed(SAME_DAY_DELIVERY)) {
                webdriverWaitElementToBeVisible(SAME_DAY_DELIVERY);
                scrollToElement(SAME_DAY_DELIVERY);
                clickByWebelement(SAME_DAY_DELIVERY, "Click On Same Day Delivery");
            }
        } else {
            Reporter.log("Delivery Options Not Available");
        }
    }


    public void verifyBuyNowButtonInPDP() {
        try {
            Assert.assertTrue(BUY_NOW_BUTTON_IN_PDP.isDisplayed());
            Allure.addAttachment("verifyPDPPage", "BuyNow button in PDP is Displayed");
        } catch (AssertionError e) {
            Allure.addAttachment("verifyPDPPage - Failure", "BuyNow button does not exist Assert Failed: " + e.getMessage());
            throw e;
        }
    }

    public void verifyItemCount() {
        try {
            String miniCartItemCountText = getText(MINI_CART);
            int miniCartItemCount;
            try {
                miniCartItemCount = miniCartItemCountText.isEmpty() ? 0 : Integer.parseInt(miniCartItemCountText);
            } catch (NumberFormatException e) {
                miniCartItemCount = 0;
                Allure.addAttachment("miniCartItemCount-Exception", "Exception occurred while getting miniCartItemCount " + e.getMessage());
                Reporter.log("Failed to parse miniCartItemCountText: " + miniCartItemCountText);
            }
            String subTotalItemCountText = getText(SUB_TOTAL_COUNT).split("\\(")[1].split(" items")[0];
            int subTotalItemCount;
            try {
                subTotalItemCount = Integer.parseInt(subTotalItemCountText);
            } catch (NumberFormatException e) {
                subTotalItemCount = 0;
                Allure.addAttachment("subTotalItemCount-Exception", "Exception occurred while getting subTotalItemCount " + e.getMessage());
                Reporter.log("Failed to parse subTotalItemCountText: " + subTotalItemCountText);
            }
            if (elementIsDisplayed(MINI_CART, "Verify MINI_CART web element is displayed")) {
                if (miniCartItemCount == 0 || subTotalItemCount == 0) {
                    Assert.assertEquals(0, miniCartItemCount);
                    Assert.assertEquals(0, subTotalItemCount);
                    Allure.addAttachment("MINICART_Item_Counts", "MiniCart and SubTotalItemCount are both 0");
                    Reporter.log("MiniCart and SubTotalItemCount are both 0");
                } else {
                    Assert.assertEquals(subTotalItemCount, miniCartItemCount);
                    Allure.addAttachment("MINICART_Item_Counts_match", "MiniCart Item Count matches SubTotalItemCount and Verified Minicart Item Count");
                    Reporter.log("MiniCart Item Count matches SubTotalItemCount and Verified Minicart Item Count");
                }
            } else {
                Allure.addAttachment("Minicart_notDisplayed", "MiniCart is not displayed");
                Reporter.log("MiniCart is not displayed");
            }

        } catch (AssertionError e) {
            Allure.addAttachment("Item_Count-Exception", "Failed to validate item count, exception occurred " + e.getMessage());
            throw e;
        }
    }

    public void addToCartAction() {
        try {
            timeOut(5000);
            if (checkIsDisplayed(ADD_TO_CART_BUTTON_IN_PDP)) {
                timeOut(3000);
                scrollToElementUsingAction(ADD_TO_CART_BUTTON_IN_PDP);
                clickByWebelement(ADD_TO_CART_BUTTON_IN_PDP, "click the Add to Cart");
            } else {
                Reporter.log("Add to Cart not available");
            }
        } catch (Exception e) {
            Reporter.log("Add to Cart not available");
        }
    }

    public void clickBuyNowButton() {
        scrollToElement(BUY_NOW_BUTTON);
        clickByWebelement(BUY_NOW_BUTTON, "Click on Buy Now button");
    }

    public void verifySkuIdOnPDP(String skuId) throws InterruptedException {
        Thread.sleep(15000);
        try {
            Assert.assertTrue(checkIsDisplayed(SKU_ID_ON_PDP));
            Assert.assertEquals(getText(SKU_ID_ON_PDP), skuId);
            Allure.addAttachment("verifySkuIdOnPDP", "SKU ID in PDP is Displayed as Expected");
        } catch (AssertionError e) {
            Allure.addAttachment("verifySkuIdOnPDP - Failure", "SKU ID in PDP is NOT Displayed as Expected, Assert Failed: " + e.getMessage());
            throw e;
        }
    }

    public void clickStandardDeliverySelectOption() {
        webdriverWaitElementToBeVisible(SELECT_STANDARD_DELIVERY);
        scrollToElement(SELECT_STANDARD_DELIVERY);
        clickByWebelement(SELECT_STANDARD_DELIVERY, "Click Standard Delivery Checkbox");
    }

    public void pickUpSubscription() {
        scrollToElement(PICKUP_SUBSCRIPTION_OPTION);
        webdriverWaitElementToBeVisible(PICKUP_SUBSCRIPTION_OPTION);
        clickByWebelement(PICKUP_SUBSCRIPTION_OPTION, "Selected the pick up subscription option");
    }

    public void pickUpSubscriptionFrequency() {
        timeOut(3000);
        try {
            webdriverWaitElementToBeVisible(PICKUP_SUBSCRIPTION_FREQUENCY);
            Assert.assertTrue(elementIsDisplayed(PICKUP_SUBSCRIPTION_FREQUENCY, ""));
            Allure.addAttachment("pickUpSubscriptionFrequency", "Pick Up Subscription frequency is available.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("pickUpSubscriptionFrequency - Failure", "Assertion failed: Pick Up Subscription frequency is NOT available." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifySaleTagOnProduct() {
        try {
            timeOut(3000);
            if (checkIsDisplayed(SALE_TAG_ON_PRODUCT_PAGE)) {
                scrollToElement(SALE_TAG_ON_PRODUCT_PAGE);
                webdriverWaitElementToBeVisible(SALE_TAG_ON_PRODUCT_PAGE);
                Assert.assertTrue(SALE_TAG_ON_PRODUCT_PAGE.isDisplayed());
                Assert.assertEquals("verifySaleTagOnProduct", "Sale", getTextByWebElement(SALE_TAG_ON_PRODUCT_PAGE));
                Allure.addAttachment("verifySaleTagOnProduct", "Sale Tag is displayed and matches expected text.");
            } else {
                Reporter.log("Sale Tag is NOT displayed and NOT matches expected text.");
            }
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifySaleTagOnProduct - Failure", "Assertion failed: Sale Tag is NOT displayed and NOT matches expected text." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifyClearanceTagOnProduct() {
        try {
            scrollToElement(CLEARANCE_TAG_ON_PRODUCT_PAGE);
            webdriverWaitElementToBeVisible(CLEARANCE_TAG_ON_PRODUCT_PAGE);
            Assert.assertTrue(CLEARANCE_TAG_ON_PRODUCT_PAGE.isDisplayed());
            Assert.assertEquals("Clearance", getTextByWebElement(CLEARANCE_TAG_ON_PRODUCT_PAGE));
            Allure.addAttachment("verifyClearanceTagOnProduct", "Clearance Tag is displayed and matches expected text.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyClearanceTagOnProduct - Failure", "Assertion failed: Clearance Tag is NOT displayed and NOT matches expected text." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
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

    public void closeCartOverlayOnSearchPage() {
        try {
            timeOut(10000);
            if (checkIsDisplayed(CLOSE_BUTTON_ON_SECURE_CHECKOUT_PAGE)) {
                webdriverWaitElementToBeVisible(CLOSE_BUTTON_ON_SECURE_CHECKOUT_PAGE);
                clickElementWithFluentWait(CLOSE_BUTTON_ON_SECURE_CHECKOUT_PAGE, "Click close button added to cart pop up");
            } else if (checkIsDisplayed(CLOSE_X_ICON_ON_SECURE_CHECKOUT_PAGE)) {
                clickByWebelement(CLOSE_X_ICON_ON_SECURE_CHECKOUT_PAGE, "Closing the Added to cart pop up when it appears");
            }
        } catch (Exception e) {
            navigateToCartFromSecurePage();
        }
    }

    public void fill_E_GiftCardDetails_poc() {
//        scrollToElementUsingAction(E_GIFT_CARD_RECIPIENT_EMAIL_FIELD);
        if (checkIsDisplayed(E_GIFT_CARD_AMOUNT_SELECTION_POC)) {
            clickByJavascript(E_GIFT_CARD_AMOUNT_SELECTION_POC, "Select Amount for E-Gift card");
            scrollToElementUsingAction(E_GIFT_CARD_RECIPIENT_EMAIL_FIELD_POC);
            clickElementWithFluentWait(E_GIFT_CARD_RECIPIENT_EMAIL_FIELD_POC, "click Recipient for E-Gift card");
            enterByWebelement(E_GIFT_CARD_RECIPIENT_EMAIL_FIELD_POC, "testabc@tractorsupply.com", "Enter Recipient Email Address");
            enterByWebelement(E_GIFT_CARD_VERIFY_RECIPIENT_EMAIL_FIELD_POC, "testabc@tractorsupply.com", "Verifying Recipient Email Address");
            enterByWebelement(E_GIFT_CARD_TO_FIELD_POC, "Test To", "Enter Recipient Name");
            enterByWebelement(E_GIFT_CARD_FROM_FIELD_POC, "Test From", "Enter Sender Name");
        }
    }

    public void selectSize_Poc() {
        timeOut(10000);
        if (checkIsDisplayed(SIZE_SELECTION_POC)) {
            scrollToElementUsingJS(SIZE_SELECTION_POC);
            clickByJavascript(SIZE_SELECTION_POC, "Select size");
        } else {
            Reporter.log("Size selection is not available");
        }
        timeOut(5000);
        if (checkIsDisplayed(COLOR_OPTION_POC)) {
            scrollToElementUsingJS(COLOR_OPTION_POC);
            clickByJavascript(COLOR_OPTION_POC, "Select color");
        } else {
            Reporter.log("");
        }
    }


}
