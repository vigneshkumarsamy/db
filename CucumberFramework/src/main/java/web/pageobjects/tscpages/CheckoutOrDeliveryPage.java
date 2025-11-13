package web.pageobjects.tscpages;

import genericwrappers.GenericWrapper;
import io.qameta.allure.Allure;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

import static azurevault.vaultdata.getVaultData;

public class CheckoutOrDeliveryPage extends GenericWrapper {

    SoftAssert softAssert = new SoftAssert();

    public CheckoutOrDeliveryPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[@class='icon-wrapper']/a[@title='profile']")
    WebElement CHECKOUT_PAGE_PROFILE_ICON;

    @FindBy(xpath = "//div[@id='sign-in-dropdown']//a[text()=\"Sign in\"]")
    WebElement CHECKOUT_PAGE_SIGN_IN_LINK;

    @FindBy(xpath = "//input[@id='WC_AccountDisplay_FormInput_logonId_In_Logon_1']")
    WebElement CHECKOUT_PAGE_EMAIL_FIELD;

    @FindBy(xpath = "//input[@id='WC_AccountDisplay_FormInput_logonPassword_In_Logon_1']")
    WebElement CHECKOUT_PAGE_PASSWORD_FIELD;

    @FindBy(xpath = "//button[@id='WC_AccountDisplay_links_1']")
    WebElement CHECKOUT_PAGE_LOGIN_BUTTON;

    @FindBy(xpath = "//h2[contains(text(),'Delivery')]")
    WebElement DELIVERY_PAGE_HEADING;

    @FindBy(xpath = "//a[@title='Back to Cart']")
    WebElement DELIVERY_PAGE_HEADING_1;

    @FindBy(xpath = "(//span[contains(text(),'Continue to Payment')]//parent::button)[1]")
    WebElement CONTINUE_TO_PAYMENT;

    @FindBy(xpath = "//h3[text()='Order Summary']")
    WebElement ORDER_SUMMARY_TEXT;

    @FindBy(xpath = "//*[contains(text(),'Subtotal')]")
    WebElement PRODUCT_PRICE_LABEL;

    @FindBy(xpath = "//strong[contains(text(),'Post Office')]")
    WebElement USPS_SHIPPING_DELIVERY;

    @FindBy(xpath = "(//input[contains(@name, 'zipCode')])[2]")
    WebElement SHIPPING_ZIP;

    @FindBy(xpath = "(//input[contains(@name, 'firstName')])[1]")
    WebElement SHIPPING_FNAME;

    @FindBy(xpath = "(//input[contains(@name, 'lastName')])[1]")
    WebElement SHIPPING_LNAME;

    @FindBy(xpath = "(//input[contains(@name, 'address1')])[1]")
    WebElement SHIPPING_ADDRESS1;

    @FindBy(xpath = "(//input[contains(@name, 'email1')])[1]")
    WebElement SHIPPING_EMAIL;

    @FindBy(xpath = "(//input[contains(@name, 'phone1')])[1]")
    WebElement SHIPPING_PHONE;

    @FindBy(xpath = "(//input[contains(@name, 'city')])[1]")
    WebElement SHIPPING_CITY;

    @FindBy(xpath = "//select[@aria-label='Choose state']")
    WebElement CHOOSE_STATE;

    @FindBy(xpath = "//div[contains(text(),'18 years or older')]|//p[contains(text(),'18 years or older')]")
    WebElement AGE_RESTRICTED_MESSAGE;

    @FindBy(xpath = "//div[@id='prop-65-warning']|(//div[@class='delivery-notice']//a[contains(text(),'P65Warnings')])[1]")
    WebElement PROP65_MESSAGE;

    @FindBy(xpath = "//div[@class='container mt-3 p-0 address-form']//strong[text()='Pickup Person:']")
    WebElement PICKUP_PERSON_FORM;

    @FindBy(xpath = "(//input[@name='altemail1'])[1]")
    WebElement PICKUP_EMAIL_FIELD;

    @FindBy(xpath = "(//input[@name='altphone1'])[1]")
    WebElement PICKUP_PHONE_FIELD;

    @FindBy(xpath = "(//input[@name='altfirstName'])[1]")
    WebElement PICKUP_FIRST_NAME_FIELD;

    @FindBy(xpath = "(//input[@name='altlastName'])[1]")
    WebElement PICKUP_LAST_NAME_FIELD;

    @FindBy(xpath = "(//input[@name='email1'])[1]")
    WebElement PICKUP_EMAIL_FIELD2;

    @FindBy(xpath = "(//input[@name='phone1'])[1]")
    WebElement PICKUP_PHONE_FIELD2;

    @FindBy(xpath = "(//input[@name='firstName'])[1]")
    WebElement PICKUP_FIRST_NAME_FIELD2;

    @FindBy(xpath = "(//input[@name='lastName'])[1]")
    WebElement PICKUP_LAST_NAME_FIELD2;

    @FindBy(xpath = "//span[@class='step-text']")
    WebElement SHIPPING_INFORMATION_LABEL;
    @FindBy(xpath = "//button[contains(text(),'Change Store')]")
    WebElement CHANGE_STORE_S2S;

    @FindBy(xpath = "//div[@class='container change-zip']//input[@name='zipCode']")
    WebElement CHANGE_STORE_ZIPCODE_TEXT;

    @FindBy(xpath = "//button[contains(text(),'Search')]")
    WebElement CHANGE_STORE_SEARCH_BUTTON;

    @FindBy(xpath = "(//button[contains(text(),'Ship It Here')])[1]")
    WebElement SHIP_IT_HERE_BUTTON;

    @FindBy(xpath = "//button[contains(text(),'Change Store')]")
    WebElement PICKUP_CHANGE_STORE;

    @FindBy(xpath = "(//button[contains(text(),'Pickup Here')])[1]")
    WebElement PICKUP_HERE_BUTTON;

    @FindBy(xpath = "//div[contains(text(),'Note')]")
    WebElement NOTE_SHIPPING_DETAILS;

    @FindBy(xpath = "//a[text()='Edit']")
    WebElement EDIT_BILLING_DETAILS;

    @FindBy(xpath = "//strong[contains(text(),'Standard Delivery')]")
    WebElement STANDARD_BILLING_DETAILS;

    @FindBy(xpath = "(//div[@class='radio-option']//button[@class='green'])[1]")
    WebElement USE_DELIVERY_ADDRESS;

    @FindBy(xpath = "//div[@class='modal-body']/div[@class='text-center']/img")
    WebElement LOADING_ICON;

    public void verifyDeliveryOrCheckoutPage() {
        try {
            timeOut(3000);
            if (checkIsDisplayed(DELIVERY_PAGE_HEADING))
                Assert.assertTrue(checkIsDisplayed(DELIVERY_PAGE_HEADING));
            else
                Assert.assertTrue(checkIsDisplayed(DELIVERY_PAGE_HEADING_1)); //checking back to cart link of delivery page
            Allure.addAttachment("verifyDeliveryOrCheckoutPage", "Delivery or Checkout page Heading is displayed");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyDeliveryOrCheckoutPage - Failure", "Assertion failed: Delivery or Checkout page Heading is NOT displayed. " + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void clickContinueButton() {
        timeOut(3000);
        if(checkIsDisplayed(CONTINUE_TO_PAYMENT)) {
            scrollToElement(CONTINUE_TO_PAYMENT);
            clickByWebelement(CONTINUE_TO_PAYMENT, "Clicking on Continue for Payment page");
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

    public void verifyUSPSDeliveryOptionIsDisplayed() {
        try {
            softAssert.assertTrue(USPS_SHIPPING_DELIVERY.isDisplayed(), "Product price is not displayed");
            Allure.addAttachment("verifyUSPSDeliveryOptionIsDisplayed", "USPS Delivery Option is displayed as Expected");
            softAssert.assertAll();
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyUSPSDeliveryOptionIsDisplayed - Failure", "Assertion failed: USPS Delivery Option is NOT displayed as Expected" + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void enterShippingDetails() {
        try {
            timeOut(5000);
            enterByWebelement(SHIPPING_EMAIL, "post_production_automation@tractorsupply.com", "Entering the email address");
            enterByWebelement(SHIPPING_PHONE, "6154404000", "Entering the phone number");
            enterByWebelement(SHIPPING_FNAME, "Tractor", "Entering the first name");
            enterByWebelement(SHIPPING_LNAME, "Company", "Entering the last name");
            enterByWebelement(SHIPPING_ADDRESS1, "5401 Virginia Way", "Entering the street address");
            enterByWebelement(SHIPPING_ZIP, "37069", "Entering the zip code");
            SHIPPING_ZIP.sendKeys(Keys.TAB);
            SHIPPING_CITY.sendKeys(Keys.TAB);
            CHOOSE_STATE.sendKeys(Keys.TAB);
            CHOOSE_STATE.sendKeys(Keys.TAB);
            timeOut(5000);
            waitToCompleteLoading();
            clickUseThisDeliveryAddress();
//            clickByJavascript(USE_DELIVERY_ADDRESS,"");
        } catch (Exception e) {
            Reporter.log("Address fields are not available");
        }
    }

    public void clickUseThisDeliveryAddress() {
        try {
            timeOut(5000);
            clickElementWithFluentWait(USE_DELIVERY_ADDRESS, "Selecting the Suggested delivery address");
        } catch (Exception e) {
            Reporter.log("Use Delivery Address field is not available");
        }
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // 10 seconds timeout
//        try {
//            WebElement DeliveryAddressButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[contains(text(),'Delivery Address')])[1]")));
//            DeliveryAddressButton.click();
//        } catch (Exception e) {
//            Reporter.log("Element Not Present");
//        }
    }

    public void enterPickupPersonDetails() {
        timeOut(10000);
        try {
            String attribute = CONTINUE_TO_PAYMENT.getAttribute("class");
            if (attribute.contains("disabled")) {
                timeOut(3000);
                if (checkIsDisplayed(PICKUP_PERSON_FORM)) {
                    scrollToElement(PICKUP_PERSON_FORM);
                    enterByWebelement(PICKUP_EMAIL_FIELD, "post_production_automation@tractorsupply.com", "Entering the Pickup person email address");
                    enterByWebelement(PICKUP_PHONE_FIELD, "6156492244", "Entering the Pickup person phone number");
                    enterByWebelement(PICKUP_FIRST_NAME_FIELD, "Postproduction", "Entering the Pickup person first name");
                    enterByWebelement(PICKUP_LAST_NAME_FIELD, "Automation", "Entering the Pickup person last name");
                    PICKUP_LAST_NAME_FIELD.sendKeys(Keys.TAB);
                    timeOut(5000);
                } else {
                    Reporter.log("Address fields are not available");
                }
            }
        } catch (Exception e) {
            Reporter.log("Address fields are not available");
        }
    }

    public void enterSecondPickupPersonDetails() {
        timeOut(10000);
        try {
            String continueButton;
            do {
                String attribute = CONTINUE_TO_PAYMENT.getAttribute("class");
                if (attribute.contains("disabled")) {
                    timeOut(5000);
                    if (checkIsDisplayed(NOTE_SHIPPING_DETAILS) || checkIsDisplayed(EDIT_BILLING_DETAILS) || checkIsDisplayed(STANDARD_BILLING_DETAILS)) {
                        scrollToElement(PICKUP_EMAIL_FIELD2);
                        enterByWebelement(PICKUP_EMAIL_FIELD2, "post_production_automation@tractorsupply.com", "Entering the Pickup person email address");
                        enterByWebelement(PICKUP_PHONE_FIELD2, "6156492244", "Entering the Pickup person phone number");
                        enterByWebelement(PICKUP_FIRST_NAME_FIELD2, "Glen", "Entering the Pickup person first name");
                        enterByWebelement(PICKUP_LAST_NAME_FIELD2, "Wingerd", "Entering the Pickup person last name");
                        if (checkIsDisplayed(EDIT_BILLING_DETAILS)) {
                            enterByWebelement(SHIPPING_ADDRESS1, "5401 Virginia Way", "Entering the street address");
                            timeOut(3000);
                            SHIPPING_ADDRESS1.sendKeys(Keys.TAB);
                            timeOut(3000);
                            clickElementWithFluentWait(USE_DELIVERY_ADDRESS, "click Use delivery address button");
                        } else {
                            Reporter.log("Address fields are not available");
                        }
                        if (checkIsDisplayed(NOTE_SHIPPING_DETAILS) || checkIsDisplayed(STANDARD_BILLING_DETAILS)) {
                            String continueBtn = CONTINUE_TO_PAYMENT.getAttribute("class");
                            if (continueBtn.contains("disabled")) {
                                enterByWebelement(SHIPPING_ADDRESS1, "1773 Theta Pike", "Entering the street address");
                                enterByWebelement(SHIPPING_ZIP, "38401", "Entering the zip code");
                                timeOut(3000);
                                SHIPPING_ADDRESS1.sendKeys(Keys.TAB);
                            }
                        } else {
                            Reporter.log("Address fields and Zip code are not available");
                        }

                    } else {
                        Reporter.log("Address fields are not available");
                    }
                }
                timeOut(10000);
                continueButton = CONTINUE_TO_PAYMENT.getAttribute("class");
            } while (continueButton.contains("disabled"));
        } catch (Exception e) {
            Reporter.log("Address fields are not available");

        }

    }

    public void verifyShippingInformation() {
        softAssert.assertTrue(SHIPPING_INFORMATION_LABEL.isDisplayed(), "Shipping Information displaying");
        String actualText = SHIPPING_INFORMATION_LABEL.getText().trim();
    }

    public void verifyAgeRestrictedAndProp65message() {
        try {
            webdriverWaitElementToBeVisible(AGE_RESTRICTED_MESSAGE);
            Assert.assertTrue(elementIsDisplayed(AGE_RESTRICTED_MESSAGE, ""));
            webdriverWaitElementToBeVisible(PROP65_MESSAGE);
            Assert.assertTrue(elementIsDisplayed(PROP65_MESSAGE, ""));
            Allure.addAttachment("verifyAgeRestrictedAndProp65message", "Age Restricted And Prop65 message is displayed as expected");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyAgeRestrictedAndProp65message - Failure", "Assertion failed: Age Restricted And Prop65 message is NOT displayed as expected" + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void signInFromCheckoutPage(String email) {
        if (checkIsDisplayed(CHECKOUT_PAGE_PROFILE_ICON)) {
            clickByWebelement(CHECKOUT_PAGE_PROFILE_ICON, "Clicking on Profile icon in Checkout Page");
        } else {
            Reporter.log("User icon is Not present");
        }
        clickByWebelement(CHECKOUT_PAGE_SIGN_IN_LINK, "Selecting Sign in Link to perform sign in");
        timeOut(2000);
        enterByWebelement(CHECKOUT_PAGE_EMAIL_FIELD, email, "Entering Email Address on checkout page");
        enterByWebelement(CHECKOUT_PAGE_PASSWORD_FIELD, getVaultData("WCS-signInPassword"), "Entering Password on checkout page");
        timeOut(1000);
        clickByWebelement(CHECKOUT_PAGE_LOGIN_BUTTON, "Clicking on Sign in Button");
        timeOut(5000);
        if (!(checkIsDisplayed(CHECKOUT_PAGE_PROFILE_ICON))) {
            Reporter.log("User icon is Not present, Hence Login In Successful");
        } else {
            Reporter.log("User icon is present, hence Login Failed on Checkout page");
        }
    }

    public void changeS2SStore(String zipcode) {
        if (checkIsDisplayed(CHANGE_STORE_S2S)) {
            clickByWebelement(CHANGE_STORE_S2S, "Clicking on change store link to check for different Zipcode");
            enterByWebelement(CHANGE_STORE_ZIPCODE_TEXT, zipcode, "Entering the Zipcode");
            clickByWebelement(CHANGE_STORE_SEARCH_BUTTON, "Clicking on Search Button");
            scrollToElement(SHIP_IT_HERE_BUTTON);
            clickByWebelement(SHIP_IT_HERE_BUTTON, "Clicking on Ship It Here button");
            timeOut(3000);
        }
    }

    public void changePickUpStore(String zipcode) {
        if (checkIsDisplayed(PICKUP_CHANGE_STORE)) {
            clickByWebelement(PICKUP_CHANGE_STORE, "Clicking on change store link to check for different Zipcode");
            enterByWebelement(CHANGE_STORE_ZIPCODE_TEXT, zipcode, "Entering the Zipcode");
            clickByWebelement(CHANGE_STORE_SEARCH_BUTTON, "Clicking on Search Button");
            clickByWebelement(PICKUP_HERE_BUTTON, "Clicking on PickUp Here button");
        }
    }

    public void waitToCompleteLoading() {
        waitForElementToDisappear(LOADING_ICON);
    }

}

