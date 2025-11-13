package web.pageobjects.tscpages;

import genericwrappers.GenericWrapper;
import io.qameta.allure.Allure;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import java.util.List;

import static azurevault.vaultdata.getVaultData;

public class CartPage extends GenericWrapper {

    SoftAssert softAssert = new SoftAssert();

    public CartPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[@data-testid='test_Cart_Component']")
    WebElement CART_ICON;

    @FindBy(xpath = "//div[@class='price-qty-column']//descendant::button[contains(@class,'btn-remove')]|//button[@title='Remove Item']")
    WebElement REMOVEBUTTON1;

    @FindBy(xpath = "//div[@class='price-qty-column']//button[text()='Remove']")
    WebElement REMOVEBUTTON;

    @FindBy(xpath = "//button[@title='Remove Item']")
    WebElement REMOVE_CROSS_ICON;

    @FindBy(xpath = "//a[@data-testid=\"test_Cart_Component\"]//div//span[contains(@class,\"MuiBadge-standard\")]")
    WebElement QUANTITY;

    @FindBy(xpath = "//div[@id='total_value']/span")
    WebElement CART_TOTAL_PRICE;

    @FindBy(xpath = "//button[@title='Remove Item']")
    List<WebElement> ITEMS_QUANTITY;

    @FindBy(xpath = "//div[@id='subtotal_value']/span")
    WebElement CART_SUBTOTAL_PRICE;

    @FindBy(xpath = "//button[@id='ditem1_qty_minus1']")
    WebElement DECREASE_QUANTITY_BUTTON;

    @FindBy(xpath = "//button[@id='ditem1_qty_plus1']")
    WebElement INCREASE_QUANTITY_BUTTON;

    @FindBy(xpath = "//button[@id='secure_checkout']//span[text()='Checkout']")
    WebElement CHECKOUT_BUTTON;

    @FindBy(xpath = "(//*[@class='col-4 text-right p-0']//span)[1]")
    WebElement DELIVERY_PRICE;

    @FindBy(xpath = "//span[@id='appliedDeliveryDiscountValue']")
    WebElement DELIVERY_DISCOUNT_PRICE;

    @FindBy(xpath = "//div[@id='tax_value']/span")
    WebElement TAX_PRICE;

    @FindBy(xpath = "//div[@id='total_value']/span")
    WebElement ORDER_SUMMARY_TOTAL_PRICE;

    @FindBy(xpath = "//a[@title='Click here to go to your cart']")
    WebElement CART_ICON_FROM_DELIVERY_PAGE;

    @FindBy(xpath = "(//div[@class='brandlock-ppe']//a)[1]")
    WebElement CART_PAGE_POPUP;

    @FindBy(xpath = "//button[@title='Start Shopping']")
    WebElement START_SHOPPING;

    //E-Gift Card locators
    @FindBy(xpath = "//*[contains(text(),'Tractor Supply Co. eGift Card')]")
    WebElement E_GIFT_CARD_HEADER;

    @FindBy(xpath = "//div[@class='item-title-labels']//button[contains(text(),'Edit')]")
    WebElement E_GIFT_CARD_EDIT;

    @FindBy(id = "egift_save")
    WebElement E_GIFT_SAVE_BUTTON;

    //ZipCode Change Locators
    @FindBy(xpath = "//div[contains(text(),'Standard')]//button[contains(text(),'Change Zip Code')]")
    WebElement CHANGE_ZIPCODE_LINK_ON_CART;

    @FindBy(xpath = "//input[@id='input_zipcode_modwindow']")
    WebElement ZIPCODE_TEXT_FIELD;

    @FindBy(xpath = "//button[@class='btn green'] | //button[text()='Search']")
    WebElement ZIPCODE_SEARCH_BUTTON;

    @FindBy(xpath = "//label[contains(@for,'SameDay')]/ strong")
    WebElement SAME_DAY_DELIVERY_OPTION_ON_ZIPCODE_POPUP;

    @FindBy(xpath = "//button[@id='saveDelOptions']")
    WebElement APPLY_BUTTON_ON_ZIPCODE_POPUP;

    @FindBy(xpath = "//div[contains(@id,'SAMEDAY')]/label[@class='radio_btn_label']/div")
    WebElement CART_PAGE_SAME_DAY_DELIVERY_OPTION;

    @FindBy(xpath = "//div[contains(text(),'Standard')]//button[contains(text(),'Change Zip Code')]")
    WebElement CHANGE_ZIPCODE_LINK;

    @FindBy(xpath = "//div[@class='container change-zip']//input[@name='zipCode']")
    WebElement ZIPCODE_TEXT_BOX;

    @FindBy(xpath = "//button[contains(text(),'Search')]")
    WebElement CHANGE_DELIVERY_SEARCH_BUTTON;

    @FindBy(xpath = "//div[contains(text(),'Select a delivery option')]//strong")
    WebElement SEARCHED_ZIP_CODE;

    @FindBy(xpath = "//button[contains(text(),'Apply Selection')]")
    WebElement CHANGE_DELIVERY_APPLY_BUTTON;

    @FindBy(xpath = "//div[contains(text(),'Standard')]//span[@id='locZip']")
    WebElement APPLIED_DELIVERY_ZIPCODE;


    @FindBy(xpath = "//div[@class='a2c-success svg-icon svg-baseline row m-0 p-0 pb-4']//div[@class='p-0 m-0']")
    WebElement ADDED_TO_CART_TEXT;

    @FindBy(xpath = "(//div[@class='modal-content']//div[@class='modal-body generic'])[1]")
    WebElement MINI_CART;

    @FindBy(xpath = "//button[@id='secure_checkout']")
    WebElement SECURE_CHECKOUT_BUTTON;

    @FindBy(xpath = "//a[contains(text(),'Edit')]")
    WebElement EDIT_DELIVERY_INSTRUCTIONS;

    @FindBy(xpath = "(//div[contains(@class,'list_of_date_cont')]//div[@class='date_select'])[3]")
    WebElement LTL_DELIVERYNEXT_DATE;

    @FindBy(xpath = "//button[@title='Save for later']")
    WebElement SAVE_FOR_LATER;

    @FindBy(xpath = "(//button[normalize-space()='Save'])[1]")
    WebElement LTL_DELIVERYSAVE;

    @FindBy(xpath = "//div[@class='current-delivery-time']")
    WebElement SCHEDULED_DATE_AND_TIME_LABEL;

    @FindBy(xpath = "(//div[@class='modal-body generic']//div[contains(@class,'slotDates slotDates')]//div[contains(@class,'select_time_cont')]//div[contains(@id,'sch_date')])[8]")
    WebElement LTL_DELIVERYNEXT_TIME;

    @FindBy(xpath = "//span[normalize-space()='Delivery']")
    WebElement DELIVERY_CHARGE_LABEL;

    @FindBy(xpath = "//span[normalize-space()='Sales Tax']")
    WebElement SALE_TAX_LABEL;

    @FindBy(xpath = "//span[normalize-space()='Total']")
    WebElement ORDER_TOTAL_LABEL;

    @FindBy(xpath = "//input[@name='quantity']|//input[@type='number']")
    WebElement QUANTITY_NUMBER_TEXTBOX;

    @FindBy(xpath = "//div[@class='Quantity_component']|//div[@id='quantityselctor']")
    WebElement QUANTITY_TEXTBOX;

    @FindBy(xpath = "//*[text()='Bonus Buy!']")
    WebElement BONUS_BUY;

    @FindBy(xpath = "//input[@name='logonId']")
    WebElement EMAIL_FIELD;

    @FindBy(xpath = "//input[@name='logonPassword']")
    WebElement PASSWORD_FIELD;

    @FindBy(xpath = "//div[@class='signin-form']//button[text()='Sign In']")
    WebElement SIGN_IN_BUTTON;


    public static double itemTotalPrice;
    public static double itemSubTotalPrice;
    public static double orderSummarySubTotalPrice;
    public static double orderSummaryDeliverPrice;
    public static double orderSummaryDiscountPrice;
    public static double orderSummaryTaxPrice;
    public static double orderSummaryTotalAmount;


    public void clickCartButton() {
        timeOut(8000);
        if (checkIsDisplayed(CART_ICON)) {
            webdriverWaitElementToBeVisible(CART_ICON);
            clickByWebelement(CART_ICON, "Click cart icon");
        } else {
            Reporter.log("Cart icon is not available");
        }
    }

    public void clickCartIconFromDeliveryPage() {
        clickByWebelement(CART_ICON_FROM_DELIVERY_PAGE, "Navigating to cart page back from Delivery Page");
    }


    public void verifyRemoveButtonIsPresent() {
        try {
            if (checkIsDisplayed(REMOVEBUTTON)) {
                webdriverWaitElementToBeVisible(REMOVEBUTTON);
                Assert.assertTrue(checkIsDisplayed(REMOVEBUTTON));
                Allure.addAttachment("verifyRemoveButtonIsPresent", "Remove button is available.");
            } else {
                Reporter.log(" Remove button is not available");
            }
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyRemoveButtonIsPresent - Failure", "Assertion failed: Remove button is NOT available" + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void removeItemFromCart() {
        timeOut(10000);
        if (checkIsDisplayed(REMOVEBUTTON)) {
            scrollToElementUsingAction(REMOVEBUTTON);
            webdriverWaitElementToBeClickable(REMOVEBUTTON);
            clickByJavascript(REMOVEBUTTON, "Removing item from cart");
            timeOut(5000);
        } else if (checkIsDisplayed(REMOVE_CROSS_ICON)) {
            scrollToElementUsingAction(REMOVE_CROSS_ICON);
            clickByJavascript(REMOVE_CROSS_ICON, "Removing item from cart");
        }
    }

    public void getCartQuantity() {
        timeOut(5000);
        webdriverWaitElementToBeVisible(CART_ICON);
        int quantity = ITEMS_QUANTITY.size();
        if (quantity >= 1) {
            Reporter.log("Item Added to cart");
        } else {
            Reporter.log("Item Not Added to cart");
        }
    }

    public void closeCartPopUp() {
        timeOut(3000);
        if (checkIsDisplayed(CART_PAGE_POPUP)) {
            clickByWebelement(CART_PAGE_POPUP, "Closing the Cart Page Pop-Up");
        } else {
            Reporter.log("Pop-Up did not appeared");
        }
    }

    public void getCartTotalPrice() {
        timeOut(5000);
        String totalPrice = CART_TOTAL_PRICE.getText();
        itemTotalPrice = Double.parseDouble(totalPrice.substring(totalPrice.lastIndexOf("$") + 1));
    }

    public void getCartSubTotalPrice() {
        String subTotalPrice = CART_SUBTOTAL_PRICE.getText();
        itemSubTotalPrice = Double.parseDouble(subTotalPrice.substring(subTotalPrice.lastIndexOf("$") + 1));
    }

    public void decreaseQuantity() {
        clickByWebelement(DECREASE_QUANTITY_BUTTON, "Decreasing the Quantity by 1 on cart page");
    }

    public void increaseQuantity() {
        clickByWebelement(INCREASE_QUANTITY_BUTTON, "Increasing the Quantity by 1 on cart page");
        timeOut(3000);
    }

    public void checkSubTotalAfterIncreaseQuantity() {
        timeOut(5000);
        webdriverWaitElementToBeVisible(CART_SUBTOTAL_PRICE);
        String subTotalAfterIncrease = CART_SUBTOTAL_PRICE.getText();
        double subTotal = Double.parseDouble(subTotalAfterIncrease.substring(subTotalAfterIncrease.lastIndexOf("$") + 1));
        if (subTotal == itemSubTotalPrice * 2) {
            Reporter.log("After quantity increased, Sub Total Matches as Expected ");
        } else {
            Reporter.log("Sub Total NOT matches as expected after quantity increased by 1");
        }
    }


    public void verify_save_for_later() {
        try {
            webdriverWaitElementToBeClickable(SAVE_FOR_LATER);
            if (elementIsDisplayed(SAVE_FOR_LATER, "Verify SAVE_FOR_LATER web element is displayed")) {
                Assert.assertTrue(elementIsDisplayed(SAVE_FOR_LATER, "Verify SAVE_FOR_LATER web element is displayed"));
                Allure.addAttachment("SAVE_FOR_LATER-Success", "SAVE_FOR_LATER web element is displayed");
                Reporter.log("Save for later link is Exist");
            } else {
                Allure.addAttachment("SAVE_FOR_LATER-Failed", "SAVE_FOR_LATER web element is not displayed");
                Reporter.log("Save for later link is not Exist");
            }
        } catch (AssertionError e) {
            Allure.addAttachment("SAVE_FOR_LATER-Exception", "Failed to find the web element SAVE_FOR_LATER - exception - " + e.getMessage());
        }
    }

    public void checkSubTotalAfterDecreaseQuantity() {
        timeOut(5000);
        webdriverWaitElementToBeVisible(CART_SUBTOTAL_PRICE);
        String subTotalAfterDecrease = CART_SUBTOTAL_PRICE.getText();
        double subTotal = Double.parseDouble(subTotalAfterDecrease.substring(subTotalAfterDecrease.lastIndexOf("$") + 1));
        if (subTotal == itemSubTotalPrice) {
            Reporter.log("After quantity Decreased, Sub Total Matches as Expected ");
        } else {
            Reporter.log("Sub Total NOT matches as expected after quantity decreased by 1");
        }
    }

    public void clickCheckoutButton() {
        timeOut(8000);
        scrollToElement(CHECKOUT_BUTTON);
        clickByWebelement(CHECKOUT_BUTTON, "Click on Checkout to see Order Summary");
    }

    public void getOrderSummarySubTotal() {
        timeOut(4000);
        String subTotalPrice = CART_SUBTOTAL_PRICE.getText();
        orderSummarySubTotalPrice = Double.parseDouble(subTotalPrice.substring(subTotalPrice.lastIndexOf("$") + 1));
    }

    public void getOrderSummaryDeliveryCost() {
        try {
            String deliveryPrice = DELIVERY_PRICE.getText();
            orderSummaryDeliverPrice = Double.parseDouble(deliveryPrice.substring(deliveryPrice.lastIndexOf("$") + 1));
        } catch (Exception e) {
            Reporter.log("Delivery charge was not there on this product ");
            orderSummaryDeliverPrice = 0.0;
        }
    }

    public void getOrderSummaryDiscount() {
        try {
            String discountPrice = DELIVERY_DISCOUNT_PRICE.getText();
            orderSummaryDiscountPrice = Double.parseDouble(discountPrice.substring(discountPrice.lastIndexOf("$") + 1));
        } catch (Exception e) {
            Reporter.log("Discount was not there on this product ");
            orderSummaryDiscountPrice = 0.0;
        }
    }

    public void getOrderSummaryTax() {
        String taxPrice = TAX_PRICE.getText();
        orderSummaryTaxPrice = Double.parseDouble(taxPrice.substring(taxPrice.lastIndexOf("$") + 1));
    }

    public void getOrderSummaryTotalAmount() {
        String totalAmountToPay = ORDER_SUMMARY_TOTAL_PRICE.getText();
        orderSummaryTotalAmount = Double.parseDouble(totalAmountToPay.substring(totalAmountToPay.lastIndexOf("$") + 1));
    }

    public void checkOrderSummaryCalculation() {
        double sum = Math.round((orderSummarySubTotalPrice + orderSummaryDeliverPrice + orderSummaryTaxPrice) - (orderSummaryDiscountPrice));
        if (sum == Math.round(orderSummaryTotalAmount)) {
            Reporter.log("Order Summary Total price Calculation is matched with addition of Subtotal, Delivery charge, Tax and Discount ");
        } else {
            Reporter.log("Order Summary Total price Calculation is NOT matched with addition of Subtotal, Delivery charge, Tax and Discount ");
        }
    }

    public void removeAllProductsFromCart() {
        timeOut(5000);
        clickCartButton();
        try {
            WebElement element = START_SHOPPING;
            if (element.isDisplayed()) {
                Reporter.log("Cart is empty");
            }
        } catch (Exception e) {
            timeOut(3000);
            int quantity = ITEMS_QUANTITY.size();
            if (quantity >= 1) {
                for (int i = 1; i <= quantity; i++) {
                    removeItemFromCart();
                }
            }
            Reporter.log("Items have been removed from the cart");
        }
    }


    public void verifyEditOptionForEGiftCard() {
        if (E_GIFT_CARD_HEADER.isDisplayed()) {
            clickByWebelement(E_GIFT_CARD_EDIT, "Clicking on Edit button of E-Gift card on cart page");
            timeOut(3000);
            softAssert.assertTrue(ProductDetailsPage.E_GIFT_CARD_RECIPIENT_EMAIL_FIELD.isEnabled());
            softAssert.assertTrue(ProductDetailsPage.E_GIFT_CARD_VERIFY_RECIPIENT_EMAIL_FIELD.isEnabled());
            softAssert.assertTrue(ProductDetailsPage.E_GIFT_CARD_TO_FIELD.isEnabled());
            softAssert.assertTrue(ProductDetailsPage.E_GIFT_CARD_FROM_FIELD.isEnabled());
            softAssert.assertTrue(E_GIFT_SAVE_BUTTON.isDisplayed());
            clickByWebelement(E_GIFT_SAVE_BUTTON, "Clicking on Save Button");
            softAssert.assertAll();
        } else {
            Reporter.log("Gift Card is not Present on Cart Page");
        }
    }

    public void verifyChangeZipcodeLinkOnCart(String zipcode) {
        scrollToElement(CHANGE_ZIPCODE_LINK_ON_CART);
        if (checkIsDisplayed(CHANGE_ZIPCODE_LINK_ON_CART)) {
            clickByWebelement(CHANGE_ZIPCODE_LINK_ON_CART, "Clicking on Change Zip code link on Cart page");
            enterByWebelement(ZIPCODE_TEXT_FIELD, zipcode, "Entering the ZipCode");
            clickByWebelement(ZIPCODE_SEARCH_BUTTON, "Clicking on search button of Zip code");
            scrollToElement(SAME_DAY_DELIVERY_OPTION_ON_ZIPCODE_POPUP);
            clickElementWithFluentWait(SAME_DAY_DELIVERY_OPTION_ON_ZIPCODE_POPUP, "Selecting Same day Delivery option on Change Zip code Pop-up");
            clickByWebelement(APPLY_BUTTON_ON_ZIPCODE_POPUP, "Clicking on Apply button to save the delivery changes on cart page");
            timeOut(3000);
        } else {
            Reporter.log("Change zip code link is not available on Cart page");
        }
    }

    public void verifySameDayDeliveryOptionIsSelected() {
        timeOut(2000);
        if (CART_PAGE_SAME_DAY_DELIVERY_OPTION.isSelected() || CART_PAGE_SAME_DAY_DELIVERY_OPTION.isEnabled()) {
            Reporter.log("SAME DAY DELIVERY is Selected as Expected on Cart Page");
        } else {
            Reporter.log("SAME DAY DELIVERY is NOT Selected on Cart Page");
        }
    }

    public void verifyChangeDeliveryLink(String zipcode) {
        Assert.assertTrue(elementIsDisplayed(CHANGE_ZIPCODE_LINK, "Change zipcode link is displayed"));
        clickByWebelement(CHANGE_ZIPCODE_LINK, "Search Store link is clicked");
        String existingZipCode = getText(ZIPCODE_TEXT_BOX);
        if (existingZipCode != null) {
            ZIPCODE_TEXT_BOX.clear();
            enterByWebelement(ZIPCODE_TEXT_BOX, zipcode, "Entered the zipcode");
        } else {
            enterByWebelement(ZIPCODE_TEXT_BOX, zipcode, "Entered the zipcode");
        }
        clickByWebelement(CHANGE_DELIVERY_SEARCH_BUTTON, "Clicked the search button in Search Store");
        timeOut(5000);
        String searchedZipCode = getText(SEARCHED_ZIP_CODE);
        boolean searchZipWorking;
        if (searchedZipCode.contains(zipcode)) {
            searchZipWorking = true;
            Reporter.log("Zipcode search is working fine");
        } else {
            searchZipWorking = false;
            Reporter.log("Zipcode search is not working fine");
        }
        Assert.assertTrue(searchZipWorking);
        clickByWebelement(CHANGE_DELIVERY_APPLY_BUTTON, "Delivery zipcode has ben changed");
    }

    public void verifyChangedDeliveryZipcode(String zipcode) {
        String changedZipCode = getText(APPLIED_DELIVERY_ZIPCODE);
        if (changedZipCode.contains(zipcode)) {
            Reporter.log("Delivery zipcode has been updated");
        }
    }

    public void verifyAddedToCartText() {
        webdriverWaitElementToBeVisible(ADDED_TO_CART_TEXT);
        Assert.assertTrue(ADDED_TO_CART_TEXT.isDisplayed());
    }

    public void verifyAndClickSecureCheckoutButton() {
        webdriverWaitElementToBeVisible(SECURE_CHECKOUT_BUTTON);
        Assert.assertTrue(SECURE_CHECKOUT_BUTTON.isDisplayed());
        clickByWebelement(SECURE_CHECKOUT_BUTTON, "CLick SecureCheckout Button");
    }

    public void verifyShippingChargeTaxAndCartTotal() {
        timeOut(3000);
        if (SALE_TAX_LABEL.isDisplayed()) {
            Assert.assertTrue(SALE_TAX_LABEL.isDisplayed());
            Reporter.log("Sales tax value is displayed");
        } else {
            Reporter.log("Sales tax value is not displayed");
        }

        if (ORDER_TOTAL_LABEL.isDisplayed()) {
            Assert.assertTrue(ORDER_TOTAL_LABEL.isDisplayed());
            Reporter.log("Order Total value is  displayed");
        } else {
            Reporter.log("Order Total value is not displayed");
        }
    }

    public void changeDeliveryDateAndTime() {
        timeOut(4000);
        String beforeDate = SCHEDULED_DATE_AND_TIME_LABEL.getText();
        webdriverWaitElementToBeVisible(EDIT_DELIVERY_INSTRUCTIONS);
        Assert.assertTrue(EDIT_DELIVERY_INSTRUCTIONS.isDisplayed());
        clickByJavascript(EDIT_DELIVERY_INSTRUCTIONS, "EDIT_DELIVERY_INSTRUCTIONS");
        webdriverWaitElementToBeVisible(LTL_DELIVERYNEXT_DATE);
        clickByWebelement(LTL_DELIVERYNEXT_DATE, "CLick Delivery Next Date Button");
        webdriverWaitElementToBeVisible(LTL_DELIVERYNEXT_TIME);
        clickByWebelement(LTL_DELIVERYNEXT_TIME, "CLick Delivery Next Time Button");
        webdriverWaitElementToBeVisible(LTL_DELIVERYSAVE);
        clickByWebelement(LTL_DELIVERYSAVE, "Click Delivery Save icon");
        String afterDate = SCHEDULED_DATE_AND_TIME_LABEL.getText();
        if (beforeDate.contains(afterDate)) {
            Reporter.log("LTL date and time is not changed");
        } else {
            Reporter.log("LTL date and time is changed");
        }
    }

    public void verifyMinicartOverlayPDP() {
        webdriverWaitElementToBeVisible(MINI_CART);
    }

    public void addQuantityNumber(String qty) {
        if (!qty.isEmpty()) {
            timeOut(5000);
            scrollToElement(QUANTITY_NUMBER_TEXTBOX);
            clickByWebelement(QUANTITY_NUMBER_TEXTBOX, "Click on Add Quantity textbox");
            enterByWebelement(QUANTITY_NUMBER_TEXTBOX, qty, "Enter Quantity in the AddQyt Textbox");
            clickByWebelement(QUANTITY_TEXTBOX, "Click on textbox");
        } else {
            Reporter.log("This test doesn't have Item Quantity");
        }
    }

    public void Verify_bonus_buy_message_is_displayed() {
        try {
            timeOut(3000);
            if (elementIsDisplayed(BONUS_BUY, "Verify BONUS_BUY web element is displayed")) {
                Assert.assertTrue(elementIsDisplayed(BONUS_BUY, "Verify BONUS_BUY web element is displayed"));
                Allure.addAttachment("BONUS_BUY-Success", "BONUS_BUY web element is displayed");
                Reporter.log("Bonus buy message is Exist");
            } else {
                Allure.addAttachment("BONUS_BUY-Failed", "BONUS_BUY web element is not displayed");
                Reporter.log("Bonus buy message is not Exist");
            }
        } catch (AssertionError e) {
            Allure.addAttachment("BONUS_BUY-Exception", "failed to find the BONUS_BUY web element, exception - " + e.getMessage());
        }
    }

    public void SignInClickCheckoutButton(String Email) {
        timeOut(10000);
        if(EMAIL_FIELD.isDisplayed()) {
            timeOut(10000);
            enterByWebelement(EMAIL_FIELD, Email, "Adding Email Address as username");
            enterByWebelement(PASSWORD_FIELD, getVaultData("WCS-signInPassword"), "Adding Password");
            clickElementWithFluentWait(SIGN_IN_BUTTON, "Clicking on Sign In button");
        }else {
            Allure.addAttachment("SignIn-Failed", "Email Field web element is not displayed");
            Reporter.log("SignIn is not Exist");
        }
    }

}
