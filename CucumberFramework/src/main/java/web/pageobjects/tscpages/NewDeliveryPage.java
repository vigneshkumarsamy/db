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

public class NewDeliveryPage extends GenericWrapper {

    public NewDeliveryPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    SoftAssert softAssert = new SoftAssert();

    @FindBy(xpath = "(//input[@name='altemail1'])[1]")
    WebElement PICKUP_EMAIL_FIELD;

    @FindBy(xpath = "(//input[@name='altphone1'])[1]")
    WebElement PICKUP_PHONE_FIELD;

    @FindBy(xpath = "(//input[@name='altfirstName'])[1]")
    WebElement PICKUP_FIRST_NAME_FIELD;

    @FindBy(xpath = "(//input[@name='altlastName'])[1]")
    WebElement PICKUP_LAST_NAME_FIELD;

    @FindBy(xpath = "(//h3[text()='My Order'])[3] | //div[@role='region']/div[@id='gg-summary-container']/div/h3[text()='My Order']")
//    @FindBy(xpath = "//span[text()='Sign In']")
    WebElement MY_ORDER_TEXT;

//    @FindBy(xpath = "(//button[text()='Save and continue'])[1]")
    @FindBy(xpath = "//button[@data-analytics-link='Pickup Person Address Continue']")
    WebElement SAVE_AND_CONTINUE_BUTTON;

    @FindBy(xpath = "(//button[@id='gg-save-shipping'])")
    WebElement SAVE_AND_CONTINUE_SHIPPING_BUTTON;

    @FindBy(xpath = "//strong[text()='Shipping Information']")
    WebElement SHIPPING_INFORMATION;

    @FindBy(xpath = "(//input[@name='email1'])[2]")
    WebElement SHIPPING_EMAIL_FIELD;

    @FindBy(xpath = "(//input[@name='phone1'])[2]")
    WebElement SHIPPING_PHONE_FIELD;

    @FindBy(xpath = "(//input[@name='firstName'])[2]")
    WebElement SHIPPING_FIRST_NAME_FIELD;

    @FindBy(xpath = "(//input[@name='lastName'])[2]")
    WebElement SHIPPING_LAST_NAME_FIELD;

    @FindBy(xpath = "(//input[@name='address1'])[2]")
    WebElement SHIPPING_ADDRESS_FIELD;

    @FindBy(xpath = "//button[@aria-label='Save Shipping Information Single Address']")
    WebElement SAVE_AND_CONTINUE_SHIPPING;

    @FindBy(xpath = "//button[@title='Continue With Selected Address']")
    WebElement CONTINUE_WITH_SELECT_ADDRESS;

    @FindBy(xpath = "//a[@class='gray-link-btn add-secondary-address hide']")
    WebElement NEW_BILLING_EDIT_BUTTON;

    @FindBy(xpath = "//input[@id='firstNameBilling']")
    WebElement NEW_BILLING_FIRST_NAME;

    @FindBy(id = "lastNameBilling")
    WebElement NEW_BILLING_LAST_NAME;

    @FindBy(xpath = "//input[@id='zipCodeBilling']")
    WebElement NEW_BILLING_ZIPCODE;

    @FindBy(xpath = "//input[@id='email1Billing']")
    WebElement NEW_BILLING_EMAIL_FIELD;

    @FindBy(id = "address1Billing")
    WebElement NEW_BILLING_ADDRESS;

    @FindBy(xpath = "//input[@id='phone1Billing']")
    WebElement NEW_BILLING_PHONE_NUMBER;

    @FindBy(xpath = "//button[@id='place-order']")
    WebElement PLACE_ORDER;

    @FindBy(xpath = "//div/strong[text()='Pickup Information']")
    WebElement DELIVERY_PAGE_HEADING;

    @FindBy(xpath = "//div/strong[text()='Shipping Information']")
    WebElement DELIVERY_PAGE_HEADING_1;

    @FindBy(xpath = "//div/h3[text()='Order Summary']/following-sibling::div/span[contains(text(),'Subtotal')]")
    WebElement PRODUCT_PRICE_LABEL;

    @FindBy(xpath = "//h3/strong[contains(text(),'Payment')]")
    WebElement PAYMENT_PAGE_HEADING;

    public void enterNewPickupPersonDetails() {
        timeOut(20000);
        if (checkIsDisplayed(PICKUP_EMAIL_FIELD)) {
            enterByWebelement(PICKUP_EMAIL_FIELD, "post_production_automation@tractorsupply.com", "Entering the Pickup person email address");
            enterByWebelement(PICKUP_PHONE_FIELD, "6156492244", "Entering the Pickup person phone number");
            enterByWebelement(PICKUP_FIRST_NAME_FIELD, "Glen", "Entering the Pickup person first name");
            enterByWebelement(PICKUP_LAST_NAME_FIELD, "Wingerd", "Entering the Pickup person last name");
            timeOut(5000);
            clickByWebelement(SAVE_AND_CONTINUE_BUTTON, "Clicking on Save and Continue for Payment page");

        }
    }

    public void enterNewShippingDetails() {
        timeOut(20000);
        if (SHIPPING_EMAIL_FIELD.isDisplayed()) {
            enterByWebelement(SHIPPING_EMAIL_FIELD, "post_production_automation@tractorsupply.com", "Entering the Pickup person email address");
            enterByWebelement(SHIPPING_PHONE_FIELD, "6156492244", "Entering the Pickup person phone number");
            enterByWebelement(SHIPPING_FIRST_NAME_FIELD, "Glen", "Entering the Pickup person first name");
            enterByWebelement(SHIPPING_LAST_NAME_FIELD, "Wingerd", "Entering the Pickup person last name");
            enterByWebelement(SHIPPING_ADDRESS_FIELD, "5401 Virginia Way", "Entering Billing Street Address");
            timeOut(5000);
            clickByJavascript(SAVE_AND_CONTINUE_SHIPPING, "Clicking on Save and Continue for Payment page");
            timeOut(10000);
            Boolean CONTINUE = CONTINUE_WITH_SELECT_ADDRESS.isDisplayed();
            if (CONTINUE) {
                clickByJavascript(CONTINUE_WITH_SELECT_ADDRESS, "Clicking on Save and Continue for Payment page");
            }
        }
    }

    public void clickSaveAndContinueButton() {
        timeOut(10000);
        if (checkIsDisplayed(CONTINUE_WITH_SELECT_ADDRESS)) {
            clickByJavascript(CONTINUE_WITH_SELECT_ADDRESS, "Clicking on Save and Continue for Payment page");
        }
    }

    public void enterNewBillingDetails() {
        timeOut(20000);
        if (checkIsDisplayed(NEW_BILLING_EDIT_BUTTON)) {
            enterByWebelement(NEW_BILLING_FIRST_NAME, "Glen", "Entering Billing First Name");
            enterByWebelement(NEW_BILLING_LAST_NAME, "Wingerd", "Entering Billing Last Name");
            enterByWebelement(NEW_BILLING_ADDRESS, "1773 Theta Pike", "Entering Billing Street Address");
            enterByWebelement(NEW_BILLING_ZIPCODE, "38401", "Entering Billing Zipcode");
            enterByWebelement(NEW_BILLING_EMAIL_FIELD, "post_production_automation@tractorsupply.com", "Entering Billing Email address");
            enterByWebelement(NEW_BILLING_PHONE_NUMBER, "6156492244", "Entering Billing Phone Number");
        } else {
            Reporter.log("Already Fill the Billing Address");
        }
    }

    public void verifyDeliveryOrCheckoutPage() {
        try {
            timeOut(3000);
            if (checkIsDisplayed(DELIVERY_PAGE_HEADING))
                Assert.assertTrue(checkIsDisplayed(DELIVERY_PAGE_HEADING));
            else
                Assert.assertTrue(checkIsDisplayed(DELIVERY_PAGE_HEADING_1));
            Allure.addAttachment("verifyDeliveryOrCheckoutPage", "Pickup or Shipping Information page Heading is displayed");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyDeliveryOrCheckoutPage - Failure", "Assertion failed: Pickup or Shipping Information page Heading is NOT displayed. " + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifyProductPriceIsDisplayed() {
        try {
            softAssert.assertTrue(PRODUCT_PRICE_LABEL.isDisplayed(), "Product price is not displayed");
            Allure.addAttachment("verifyProductPriceIsDisplayed", "Product Price is displayed as Expected");
            softAssert.assertAll();
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyProductPriceIsDisplayed - Failure", "Assertion failed: Product Price is NOT displayed as Expected" + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }

    }

    public void verifyPaymentPage() {
        timeOut(5000);
        try {
            timeOut(3000);
            webdriverWaitElementToBeVisible(PAYMENT_PAGE_HEADING);
//            Assert.assertTrue(checkIsDisplayed(PAYMENT_PAGE_HEADING));
            Allure.addAttachment("verifyUserOnPaymentPage", "User is On Payment Page as expected");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyUserOnPaymentPage - Failure", "Assertion failed: User is NOT on the Payment Page" + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

}
