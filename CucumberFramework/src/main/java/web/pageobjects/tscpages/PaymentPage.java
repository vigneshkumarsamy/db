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
import webutils.LoadProperties;

import java.time.Duration;

public class PaymentPage extends GenericWrapper {

    SoftAssert softAssert = new SoftAssert();
    private String environmentType = "";
    private String CardTpe = "";

    public PaymentPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2[contains(text(),'Payment')]")
    static WebElement PAYMENT_PAGE_HEADING;

    @FindBy(xpath = "//div[@class='billing-address ']//following-sibling::div[@id='selectedBillingAddress']")
    WebElement EDIT_ADDRESS;

    @FindBy(xpath = "//input[@id='firstName']")
    WebElement BILLING_FIRST_NAME;

    @FindBy(id = "lastName")
    WebElement BILLING_LAST_NAME;

    @FindBy(id = "address1")
    WebElement BILLING_ADDRESS;

    @FindBy(id = "zipCode")
    WebElement BILLING_ZIPCODE;

    @FindBy(xpath = "(//input[@id='email1'])[1]")
    WebElement BILLING_EMAIL_FIELD;

    @FindBy(xpath = "(//input[@id='phone1'])[1]")
    WebElement BILLING_PHONE_NUMBER;

    @FindBy(xpath = "//strong[text()='Other Payment Options:']")
    static WebElement OTHER_PAYMENT_HEADING;

    @FindBy(xpath = "//div[@id='klarna-section']")
    WebElement KLARNA_PAYMENT_SECTION;

    @FindBy(xpath = "//div[@id='paypalSection']")
    WebElement PAYPAL_PAYMENT_SECTION;

    @FindBy(xpath = "//div[@id='paylaterSection']")
    WebElement PAY_LATER_PAYMENT_SECTION;

    @FindBy(xpath = "//div[@id='googlePaySection']")
    WebElement GOOGLE_PAY_PAYMENT_SECTION;

    @FindBy(xpath = "//div[@id='applePaySection']")
    WebElement APPLE_PAY_PAYMENT_SECTION;

    @FindBy(xpath = "//input[@id='credit_num_txtbox']")
    WebElement CARD_NUMBER;

    @FindBy(xpath = "//input[@id='creditCard-number']")
    WebElement NEW_CARD_NUMBER;

    @FindBy(xpath = "//input[@id='creditCard-cvv']")
    WebElement NEW_CARD_CVV;

    @FindBy(xpath = "//input[@id='creditCard-exp']")
    WebElement NEW_CARD_EXP_MM;

//    @FindBy(xpath = "//input[@id='creditCard-number']")
//    WebElement NEW_CARD_NUMBER ;

    @FindBy(xpath = "//a[@id='billAddressEdit']")
    WebElement EDIT_BILLING_DETAILS;

    @FindBy(xpath = "//div[@class='new-card payment-main-column-limit']//input[@id='credit_cvv_txtbox']")
    WebElement CARD_CVV;

    @FindBy(xpath = "//select[@id='credit_expdateMM']")
    WebElement CARD_EXP_MM;

    @FindBy(xpath = "//select[@id='credit_expdateYY']")
    WebElement CARD_EXP_YY;

    @FindBy(xpath = "//a[@id='giftCardOpenCloseBtn']/span[@class='plus']")
    WebElement TSC_GIFT_CARD_PLUS_ICON;

    @FindBy(xpath = "//input[@id='tsc_giftcard_txtbox']")
    WebElement TSC_GIFT_CARD_NUMBER_FIELD;

    @FindBy(xpath = "//input[@id='pin_num_txtbox']")
    WebElement TSC_GIFT_CARD_PIN_FIELD;

    @FindBy(xpath = "//button[@id='place-order']")
    WebElement PLACE_ORDER_BUTTON;

    @FindBy(xpath = "//h1[contains(text(),\"We'd welcome your feedback!\")]")
    WebElement FEEDBACK_POP_UP;

    @FindBy(xpath = "//button[@aria-label='No, thanks']")
    WebElement FEEDBACK_POP_UP_NO_THANKS_BUTTON;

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

    public void checkOtherPaymentsOnPaymentPage() {
        scrollToElementUsingAction(OTHER_PAYMENT_HEADING);
//        webdriverWaitElementToBeVisible(KLARNA_PAYMENT_SECTION);
        try {
            if (KLARNA_PAYMENT_SECTION.isDisplayed()) {
                try {
                    Assert.assertTrue(KLARNA_PAYMENT_SECTION.isDisplayed());
                    Reporter.log("KLARNA Payment is Exist on Payment Page");
                    Allure.addAttachment("KLARNA_PAYMENT_SECTION", "KLARNA Payment is Exist on Payment Page");
                } catch (AssertionError e) {
                    // Attach the failure result to the Allure report
                    Allure.addAttachment("KLARNA_PAYMENT_SECTION - Failure", "KLARNA Payment is NOT Exist on Payment Page");
                }

                try {
                    Assert.assertTrue(PAYPAL_PAYMENT_SECTION.isDisplayed());
                    Reporter.log("PAYPAL Payment is Exist on Payment Page");
                    Allure.addAttachment("PAYPAL_PAYMENT_SECTION", "PAYPAL Payment is Exist on Payment Page");
                } catch (AssertionError e) {
                    // Attach the failure result to the Allure report
                    Allure.addAttachment("PAYPAL_PAYMENT_SECTION - Failure", "PAYPAL Payment is NOT Exist on Payment Page");
                }

                try {
                    Assert.assertTrue(PAY_LATER_PAYMENT_SECTION.isDisplayed());
                    Reporter.log("PAY_LATER Payment is Exist on Payment Page");
                    Allure.addAttachment("PAY_LATER_PAYMENT_SECTION", "PAY_LATER Payment is Exist on Payment Page");
                } catch (AssertionError e) {
                    // Attach the failure result to the Allure report
                    Allure.addAttachment("PAY_LATER_PAYMENT_SECTION - Failure", "PAY_LATER Payment is NOT Exist on Payment Page");
                }

                try {
                    Assert.assertTrue(GOOGLE_PAY_PAYMENT_SECTION.isDisplayed());
                    Reporter.log("G_PAY Payment is Exist on Payment Page");
                    Allure.addAttachment("GOOGLE_PAY_PAYMENT_SECTION", "G_PAY Payment is Exist on Payment Page");
                } catch (AssertionError e) {
                    // Attach the failure result to the Allure report
                    Allure.addAttachment("GOOGLE_PAY_PAYMENT_SECTION - Failure", "G_PAY Payment is NOT Exist on Payment Page");
                }

                try {
                    Assert.assertTrue(APPLE_PAY_PAYMENT_SECTION.isDisplayed());
                    Reporter.log("APPLE_PAY Payment is Exist on Payment Page");
                    Allure.addAttachment("APPLE_PAY_PAYMENT_SECTION", "APPLE_PAY Payment is Exist on Payment Page");
                } catch (AssertionError e) {
                    // Attach the failure result to the Allure report
                    Allure.addAttachment("APPLE_PAY_PAYMENT_SECTION - Failure", "APPLE_PAY Payment is NOT Exist on Payment Page");
                }
            }
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("checkOtherPaymentsOnPaymentPage - Failure", "Assertion failed: Payment Options is NOT displayed as expected" + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }

    }

    public void enterCardDetails() {
        enterByWebelement(CARD_NUMBER, "1111", "");
        enterByWebelement(CARD_CVV, "123", "");
        selectVisibileTextByWebElement(CARD_EXP_MM, "12");
        selectVisibileTextByWebElement(CARD_EXP_YY, "2035");
    }


    public void enterCardDetailsForProdOrders(String Payment, String CardName) {
        timeOut(10000);
        String PaymentMethod = Payment;
        String CardNo = CardName;

        //Test QA Card Default
        String CardNumber = "341111597242000";
        String CMonth = "12";
        String CYear = "2024";
        String CVV = "1154";

        if (PaymentMethod != null && PaymentMethod.length() > 0) {
            if (PaymentMethod.equalsIgnoreCase("VISA")) {
                timeOut(5000);
                CardTpe = "VISA";
                Reporter.log("Payment Method " + PaymentMethod);
                if (CardNo.equalsIgnoreCase("VISA1")) {
                    CardNumber = LoadProperties.prop.getProperty("VISA1");
                    CMonth = LoadProperties.prop.getProperty("VISAMonth1");
                    CYear = LoadProperties.prop.getProperty("VISAYear1");
                    CVV = LoadProperties.prop.getProperty("VISACVV1");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("VISA1"));
                } else if (CardNo.equalsIgnoreCase("VISA2")) {
                    CardNumber = LoadProperties.prop.getProperty("VISA2");
                    CMonth = LoadProperties.prop.getProperty("VISAMonth2");
                    CYear = LoadProperties.prop.getProperty("VISAYear2");
                    CVV = LoadProperties.prop.getProperty("VISACVV2");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("VISA2"));
                } else if (CardNo.equalsIgnoreCase("VISA3")) {
                    CardNumber = LoadProperties.prop.getProperty("VISA3");
                    CMonth = LoadProperties.prop.getProperty("VISAMonth3");
                    CYear = LoadProperties.prop.getProperty("VISAYear3");
                    CVV = LoadProperties.prop.getProperty("VISACVV3");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("VISA3"));
                } else if (CardNo.equalsIgnoreCase("VISA4")) {
                    CardNumber = LoadProperties.prop.getProperty("VISA4");
                    CMonth = LoadProperties.prop.getProperty("VISAMonth4");
                    CYear = LoadProperties.prop.getProperty("VISAYear4");
                    CVV = LoadProperties.prop.getProperty("VISACVV4");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("VISA4"));
                } else if (CardNo.equalsIgnoreCase("VISA5")) {
                    CardNumber = LoadProperties.prop.getProperty("VISA5");
                    CMonth = LoadProperties.prop.getProperty("VISAMonth5");
                    CYear = LoadProperties.prop.getProperty("VISAYear5");
                    CVV = LoadProperties.prop.getProperty("VISACVV5");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("VISA5"));
                } else if (CardNo.equalsIgnoreCase("VISA6")) {
                    CMonth = LoadProperties.prop.getProperty("VISAMonth6");
                    CYear = LoadProperties.prop.getProperty("VISAYear6");
                    CVV = LoadProperties.prop.getProperty("VISACVV6");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("VISA6"));
                } else {
                    CardNumber = "341111597242000"; //Test QA Card Deafult
                    CMonth = "12"; //06
                    CYear = "2024";//2030
                    CVV = "1154";//993
                    environmentType = "UAT";
                    Reporter.log("Enter Credit Card No: QA Default");
                }
                enterByWebelement(CARD_NUMBER, CardNumber, "Entering Visa Card number");
                enterByWebelement(CARD_CVV, CVV, "Entering Visa Card CVV number");
                selectVisibileTextByWebElement(CARD_EXP_MM, CMonth);
                selectVisibileTextByWebElement(CARD_EXP_YY, CYear);
            } else if (PaymentMethod.equalsIgnoreCase("MasterCard")) {
                CardTpe = "MasterCard";
                Reporter.log("Payment Method " + PaymentMethod);
                if (CardNo.equalsIgnoreCase("MasterCard1")) {
                    CardNumber = LoadProperties.prop.getProperty("MasterCard1"); //[AAAAAA]
                    CMonth = LoadProperties.prop.getProperty("MasterMonth1");
                    CYear = LoadProperties.prop.getProperty("MasterYear1");
                    CVV = LoadProperties.prop.getProperty("MasterCVV1");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("MasterCard1"));
                } else if (CardNo.equalsIgnoreCase("MasterCard2")) {
                    CardNumber = LoadProperties.prop.getProperty("MasterCard2");
                    CMonth = LoadProperties.prop.getProperty("MasterMonth2");
                    CYear = LoadProperties.prop.getProperty("MasterYear2");
                    CVV = LoadProperties.prop.getProperty("MasterCVV2");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("MasterCard2"));
                } else if (CardNo.equalsIgnoreCase("MasterCard3")) {
                    CardNumber = LoadProperties.prop.getProperty("MasterCard3");
                    CMonth = LoadProperties.prop.getProperty("MasterMonth3");
                    CYear = LoadProperties.prop.getProperty("MasterYear3");
                    CVV = LoadProperties.prop.getProperty("MasterCVV3");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("MasterCard3"));
                } else if (CardNo.equalsIgnoreCase("MasterCard4")) {
                    CardNumber = LoadProperties.prop.getProperty("MasterCard4");
                    CMonth = LoadProperties.prop.getProperty("MasterMonth4");
                    CYear = LoadProperties.prop.getProperty("MasterYear4");
                    CVV = LoadProperties.prop.getProperty("MasterCVV4");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("MasterCard4"));
                } else if (CardNo.equalsIgnoreCase("MasterCard5")) {
                    CardNumber = LoadProperties.prop.getProperty("MasterCard5");
                    CMonth = LoadProperties.prop.getProperty("MasterMonth5");
                    CYear = LoadProperties.prop.getProperty("MasterYear5");
                    CVV = LoadProperties.prop.getProperty("MasterCVV5");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("MasterCard5"));
                } else {
                    CardNumber = "341111597242000"; //Test QA Card Deafult
                    CMonth = "12"; //06
                    CYear = "2024";//2030
                    CVV = "1154";//993
                    environmentType = "UAT";
                    Reporter.log("Enter Credit Card No: QA Default");
                }
                enterByWebelement(CARD_NUMBER, CardNumber, "Entering Master Card number");
                enterByWebelement(CARD_CVV, CVV, "Entering Master Card CVV number");
                selectVisibileTextByWebElement(CARD_EXP_MM, CMonth);
                selectVisibileTextByWebElement(CARD_EXP_YY, CYear);
            } else if (PaymentMethod.equalsIgnoreCase("AmEx")) {
                CardTpe = "AmEx";
                Reporter.log("Payment Method " + PaymentMethod);
                if (CardNo.equalsIgnoreCase("AmEx1")) {
                    CardNumber = LoadProperties.prop.getProperty("AmEx1"); //"341111597242000" [AAAAAA]
                    CMonth = LoadProperties.prop.getProperty("AmExMonth1");
                    CYear = LoadProperties.prop.getProperty("AmEx1Year1");
                    CVV = LoadProperties.prop.getProperty("AmExCVV1");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("AmEx1"));
                } else if (CardNo.equalsIgnoreCase("AmEx2")) {
                    CardNumber = LoadProperties.prop.getProperty("AmEx2");
                    CMonth = LoadProperties.prop.getProperty("AmExMonth2");
                    CYear = LoadProperties.prop.getProperty("AmEx1Year2");
                    CVV = LoadProperties.prop.getProperty("AmExCVV2");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("AmEx2"));
                } else if (CardNo.equalsIgnoreCase("AmEx3")) {
                    CardNumber = LoadProperties.prop.getProperty("AmEx3");
                    CMonth = LoadProperties.prop.getProperty("AmExMonth3");
                    CYear = LoadProperties.prop.getProperty("AmEx1Year3");
                    CVV = LoadProperties.prop.getProperty("AmExCVV3");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("AmEx3"));
                } else if (CardNo.equalsIgnoreCase("AmEx4")) {
                    CardNumber = LoadProperties.prop.getProperty("AmEx4");
                    CMonth = LoadProperties.prop.getProperty("AmExMonth4");
                    CYear = LoadProperties.prop.getProperty("AmEx1Year4");
                    CVV = LoadProperties.prop.getProperty("AmExCVV4");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("AmEx4"));
                } else if (CardNo.equalsIgnoreCase("AmEx5")) {
                    CardNumber = LoadProperties.prop.getProperty("AmEx5");
                    CMonth = LoadProperties.prop.getProperty("AmExMonth5");
                    CYear = LoadProperties.prop.getProperty("AmEx1Year5");
                    CVV = LoadProperties.prop.getProperty("AmExCVV5");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("AmEx5"));
                } else {
                    CardNumber = "341111597242000"; //Test QA Card Deafult
                    CMonth = "12";
                    CYear = "2024";
                    CVV = "1154";
                    environmentType = "UAT";
                    Reporter.log("Enter Credit Card No: QA Default");
                }
                enterByWebelement(CARD_NUMBER, CardNumber, "Entering AmEx Card number");
                enterByWebelement(CARD_CVV, CVV, "Entering AmEx Card CVV number");
                selectVisibileTextByWebElement(CARD_EXP_MM, CMonth);
                selectVisibileTextByWebElement(CARD_EXP_YY, CYear);
            } else if (PaymentMethod.equalsIgnoreCase("TSCGiftCard")) {
                CardTpe = "TSCGiftCard";
                Reporter.log("Payment Method " + PaymentMethod);
                if (CardNo.equalsIgnoreCase("TSCGiftCard1")) {
                    CardNumber = LoadProperties.prop.getProperty("TSCGiftCard1");
                    CVV = "20396301";
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("TSCGiftCard1"));
                } else if (CardNo.equalsIgnoreCase("TSCGiftCard2")) {
                    CardNumber = LoadProperties.prop.getProperty("TSCGiftCard2");
                    CVV = "55446034";
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("TSCGiftCard2"));
                } else if (CardNo.equalsIgnoreCase("TSCGiftCard3")) {
                    CardNumber = LoadProperties.prop.getProperty("TSCGiftCard3");
                    CVV = "76332804";
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("TSCGiftCard3"));
                } else if (CardNo.equalsIgnoreCase("TSCGiftCard4")) {
                    CardNumber = LoadProperties.prop.getProperty("TSCGiftCard4");
                    CVV = "18331145";
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("TSCGiftCard4"));
                } else if (CardNo.equalsIgnoreCase("TSCGiftCard5")) {
                    CardNumber = LoadProperties.prop.getProperty("TSCGiftCard5");
                    CVV = "48497033";
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("TSCGiftCard5"));
                } else if (CardNo.equalsIgnoreCase("TSCGiftCard6")) {
                    CardNumber = LoadProperties.prop.getProperty("TSCGiftCard6");
                    CVV = "17963981";
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("TSCGiftCard6"));
                } else {
                    CardNumber = "6299400011974739";
                    CVV = "76244934";
                    environmentType = "UAT";
                    Reporter.log("Enter Credit Card No: QA Default TSC Card 6299400011974739");
                }
                clickByWebelement(TSC_GIFT_CARD_PLUS_ICON, "Clicking on TSC Gift Card for Payment");
                enterByWebelement(TSC_GIFT_CARD_NUMBER_FIELD, CardNumber, "Entering TSC Gift Card number");
                enterByWebelement(TSC_GIFT_CARD_PIN_FIELD, CVV, "Entering TSC Gift Card PIN number");

            } else {
                enterByWebelement(CARD_NUMBER, CardNumber, "Entering Default Card number");
                enterByWebelement(CARD_CVV, CVV, "Entering Default Card CVV number");
                selectVisibileTextByWebElement(CARD_EXP_MM, CMonth);
                selectVisibileTextByWebElement(CARD_EXP_YY, CYear);
            }
        }
    }

    public void enterBillingDetails() {
        timeOut(20000);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // 10 seconds timeout
        boolean billing = false;
        try {
            timeOut(5000);
            if (EDIT_ADDRESS.isDisplayed()) {
                timeOut(5000);
            } else {
                timeOut(5000);
                enterByWebelement(BILLING_FIRST_NAME, "Glen", "Entering Billing First Name");
                enterByWebelement(BILLING_LAST_NAME, "Wingerd", "Entering Billing Last Name");
                enterByWebelement(BILLING_ADDRESS, "1773 Theta Pike", "Entering Billing Street Address");
                enterByWebelement(BILLING_ZIPCODE, "38401", "Entering Billing Zipcode");
                enterByWebelement(BILLING_EMAIL_FIELD, "post_production_automation@tractorsupply.com", "Entering Billing Email address");
                enterByWebelement(BILLING_PHONE_NUMBER, "6156492244", "Entering Billing Phone Number");
            }
        } catch (Exception e) {
            Reporter.log("Element Not Present");
        }
    }

    public void clickPlaceOrderButton() {
        clickByWebelement(PLACE_ORDER_BUTTON, "Placing an order by clicking Place order button");
    }

    public void verifyPlaceOrderButton() {
        timeOut(3000);
        if (checkIsDisplayed(PLACE_ORDER_BUTTON)) {
            Reporter.log("Place Order Button is Displayed as Expected");
        } else {
            Reporter.log("Place Order Button is NOT displayed");
        }
    }

    public void closeFeedbackPopUp() {
        try {
            if (checkIsDisplayed(FEEDBACK_POP_UP)) {
                clickByWebelement(FEEDBACK_POP_UP_NO_THANKS_BUTTON, "Closing the Feedback Pop-Up");
            }
        } catch (Exception e) {
            Reporter.log("Feedback pop-up not populated");
        }
    }

    public void enterNewCardDetailsForProdOrders(String Payment, String CardName) {
        timeOut(10000);
        String PaymentMethod = Payment;
        String CardNo = CardName;

        //Test QA Card Default
        String CardNumber = "341111597242000";
        String CMonth = "12/26";
//        String CYear = "2024";
        String CVV = "1154";

        if (PaymentMethod != null && PaymentMethod.length() > 0) {
            if (PaymentMethod.equalsIgnoreCase("VISA")) {
                timeOut(5000);
                CardTpe = "VISA";
                Reporter.log("Payment Method " + PaymentMethod);
                if (CardNo.equalsIgnoreCase("VISA1")) {
                    CardNumber = LoadProperties.prop.getProperty("VISA1");
                    CMonth = LoadProperties.prop.getProperty("NewVISAMonth1");
//                    CYear = LoadProperties.prop.getProperty("VISAYear1");
                    CVV = LoadProperties.prop.getProperty("VISACVV1");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("VISA1"));
                } else if (CardNo.equalsIgnoreCase("VISA2")) {
                    CardNumber = LoadProperties.prop.getProperty("VISA2");
                    CMonth = LoadProperties.prop.getProperty("NewVISAMonth2");
//                    CYear = LoadProperties.prop.getProperty("VISAYear2");
                    CVV = LoadProperties.prop.getProperty("VISACVV2");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("VISA2"));
                } else if (CardNo.equalsIgnoreCase("VISA3")) {
                    CardNumber = LoadProperties.prop.getProperty("VISA3");
                    CMonth = LoadProperties.prop.getProperty("NewVISAMonth3");
//                    CYear = LoadProperties.prop.getProperty("VISAYear3");
                    CVV = LoadProperties.prop.getProperty("VISACVV3");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("VISA3"));
                } else if (CardNo.equalsIgnoreCase("VISA4")) {
                    CardNumber = LoadProperties.prop.getProperty("VISA4");
                    CMonth = LoadProperties.prop.getProperty("NewVISAMonth4");
//                    CYear = LoadProperties.prop.getProperty("VISAYear4");
                    CVV = LoadProperties.prop.getProperty("VISACVV4");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("VISA4"));
                } else if (CardNo.equalsIgnoreCase("VISA5")) {
                    CardNumber = LoadProperties.prop.getProperty("VISA5");
                    CMonth = LoadProperties.prop.getProperty("NewVISAMonth5");
//                    CYear = LoadProperties.prop.getProperty("VISAYear5");
                    CVV = LoadProperties.prop.getProperty("VISACVV5");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("VISA5"));
                } else if (CardNo.equalsIgnoreCase("VISA6")) {
                    CMonth = LoadProperties.prop.getProperty("NewVISAMonth6");
//                    CYear = LoadProperties.prop.getProperty("VISAYear6");
                    CVV = LoadProperties.prop.getProperty("VISACVV6");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("VISA6"));
                } else {
                    CardNumber = "341111597242000"; //Test QA Card Deafult
                    CMonth = "12/26"; //06
//                    CYear = "2024";//2030
                    CVV = "1154";//993
                    environmentType = "UAT";
                    Reporter.log("Enter Credit Card No: QA Default");
                }
                enterByWebelement(NEW_CARD_NUMBER, CardNumber, "Entering Visa Card number");
                enterByWebelement(NEW_CARD_CVV, CVV, "Entering Visa Card CVV number");
                enterByWebelement(NEW_CARD_EXP_MM, CMonth, "");
//                selectVisibileTextByWebElement(CARD_EXP_YY,CYear);
            } else if (PaymentMethod.equalsIgnoreCase("MasterCard")) {
                CardTpe = "MasterCard";
                Reporter.log("Payment Method " + PaymentMethod);
                if (CardNo.equalsIgnoreCase("MasterCard1")) {
                    CardNumber = LoadProperties.prop.getProperty("MasterCard1"); //[AAAAAA]
                    CMonth = LoadProperties.prop.getProperty("NewMasterMonth1");
//                    CYear = LoadProperties.prop.getProperty("MasterYear1");
                    CVV = LoadProperties.prop.getProperty("MasterCVV1");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("MasterCard1"));
                } else if (CardNo.equalsIgnoreCase("MasterCard2")) {
                    CardNumber = LoadProperties.prop.getProperty("MasterCard2");
                    CMonth = LoadProperties.prop.getProperty("NewMasterMonth2");
//                    CYear = LoadProperties.prop.getProperty("MasterYear2");
                    CVV = LoadProperties.prop.getProperty("MasterCVV2");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("MasterCard2"));
                } else if (CardNo.equalsIgnoreCase("MasterCard3")) {
                    CardNumber = LoadProperties.prop.getProperty("MasterCard3");
                    CMonth = LoadProperties.prop.getProperty("NewMasterMonth3");
//                    CYear = LoadProperties.prop.getProperty("MasterYear3");
                    CVV = LoadProperties.prop.getProperty("MasterCVV3");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("MasterCard3"));
                } else if (CardNo.equalsIgnoreCase("MasterCard4")) {
                    CardNumber = LoadProperties.prop.getProperty("MasterCard4");
                    CMonth = LoadProperties.prop.getProperty("NewMasterMonth4");
//                    CYear = LoadProperties.prop.getProperty("MasterYear4");
                    CVV = LoadProperties.prop.getProperty("MasterCVV4");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("MasterCard4"));
                } else if (CardNo.equalsIgnoreCase("MasterCard5")) {
                    CardNumber = LoadProperties.prop.getProperty("MasterCard5");
                    CMonth = LoadProperties.prop.getProperty("NewMasterMonth5");
//                    CYear = LoadProperties.prop.getProperty("MasterYear5");
                    CVV = LoadProperties.prop.getProperty("MasterCVV5");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("MasterCard5"));
                } else {
                    CardNumber = "341111597242000"; //Test QA Card Deafult
                    CMonth = "12/26"; //06
//                    CYear = "2024";//2030
                    CVV = "1154";//993
                    environmentType = "UAT";
                    Reporter.log("Enter Credit Card No: QA Default");
                }
                enterByWebelement(NEW_CARD_NUMBER, CardNumber, "Entering Master Card number");
                enterByWebelement(NEW_CARD_CVV, CVV, "Entering Master Card CVV number");
                enterByWebelement(NEW_CARD_EXP_MM, CMonth, "");
//                selectVisibileTextByWebElement(CARD_EXP_YY,CYear);
            } else if (PaymentMethod.equalsIgnoreCase("AmEx")) {
                CardTpe = "AmEx";
                Reporter.log("Payment Method " + PaymentMethod);
                if (CardNo.equalsIgnoreCase("AmEx1")) {
                    CardNumber = LoadProperties.prop.getProperty("AmEx1"); //"341111597242000" [AAAAAA]
                    CMonth = LoadProperties.prop.getProperty("NewAmExMonth1");
//                    CYear = LoadProperties.prop.getProperty("AmEx1Year1");
                    CVV = LoadProperties.prop.getProperty("AmExCVV1");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("AmEx1"));
                } else if (CardNo.equalsIgnoreCase("AmEx2")) {
                    CardNumber = LoadProperties.prop.getProperty("AmEx2");
                    CMonth = LoadProperties.prop.getProperty("NewAmExMonth2");
//                    CYear = LoadProperties.prop.getProperty("AmEx1Year2");
                    CVV = LoadProperties.prop.getProperty("AmExCVV2");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("AmEx2"));
                } else if (CardNo.equalsIgnoreCase("AmEx3")) {
                    CardNumber = LoadProperties.prop.getProperty("AmEx3");
                    CMonth = LoadProperties.prop.getProperty("NewAmExMonth3");
//                    CYear = LoadProperties.prop.getProperty("AmEx1Year3");
                    CVV = LoadProperties.prop.getProperty("AmExCVV3");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("AmEx3"));
                } else if (CardNo.equalsIgnoreCase("AmEx4")) {
                    CardNumber = LoadProperties.prop.getProperty("AmEx4");
                    CMonth = LoadProperties.prop.getProperty("NewAmExMonth4");
//                    CYear = LoadProperties.prop.getProperty("AmEx1Year4");
                    CVV = LoadProperties.prop.getProperty("AmExCVV4");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("AmEx4"));
                } else if (CardNo.equalsIgnoreCase("AmEx5")) {
                    CardNumber = LoadProperties.prop.getProperty("AmEx5");
                    CMonth = LoadProperties.prop.getProperty("NewAmExMonth5");
//                    CYear = LoadProperties.prop.getProperty("AmEx1Year5");
                    CVV = LoadProperties.prop.getProperty("AmExCVV5");
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("AmEx5"));
                } else {
                    CardNumber = "341111597242000"; //Test QA Card Deafult
                    CMonth = "12/26";
//                    CYear = "2024";
                    CVV = "1154";
                    environmentType = "UAT";
                    Reporter.log("Enter Credit Card No: QA Default");
                }
                enterByWebelement(NEW_CARD_NUMBER, CardNumber, "Entering AmEx Card number");
                enterByWebelement(NEW_CARD_CVV, CVV, "Entering AmEx Card CVV number");
                enterByWebelement(NEW_CARD_EXP_MM, CMonth, "");
//                selectVisibileTextByWebElement(CARD_EXP_YY,CYear);
            } else if (PaymentMethod.equalsIgnoreCase("TSCGiftCard")) {
                CardTpe = "TSCGiftCard";
                Reporter.log("Payment Method " + PaymentMethod);
                if (CardNo.equalsIgnoreCase("TSCGiftCard1")) {
                    CardNumber = LoadProperties.prop.getProperty("TSCGiftCard1");
                    CVV = "20396301";
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("TSCGiftCard1"));
                } else if (CardNo.equalsIgnoreCase("TSCGiftCard2")) {
                    CardNumber = LoadProperties.prop.getProperty("TSCGiftCard2");
                    CVV = "55446034";
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("TSCGiftCard2"));
                } else if (CardNo.equalsIgnoreCase("TSCGiftCard3")) {
                    CardNumber = LoadProperties.prop.getProperty("TSCGiftCard3");
                    CVV = "76332804";
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("TSCGiftCard3"));
                } else if (CardNo.equalsIgnoreCase("TSCGiftCard4")) {
                    CardNumber = LoadProperties.prop.getProperty("TSCGiftCard4");
                    CVV = "18331145";
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("TSCGiftCard4"));
                } else if (CardNo.equalsIgnoreCase("TSCGiftCard5")) {
                    CardNumber = LoadProperties.prop.getProperty("TSCGiftCard5");
                    CVV = "48497033";
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("TSCGiftCard5"));
                } else if (CardNo.equalsIgnoreCase("TSCGiftCard6")) {
                    CardNumber = LoadProperties.prop.getProperty("TSCGiftCard6");
                    CVV = "17963981";
                    Reporter.log("Enter Credit Card No: " + LoadProperties.prop.getProperty("TSCGiftCard6"));
                } else {
                    CardNumber = "6299400011974739";
                    CVV = "76244934";
                    environmentType = "UAT";
                    Reporter.log("Enter Credit Card No: QA Default TSC Card 6299400011974739");
                }
                clickByWebelement(TSC_GIFT_CARD_PLUS_ICON, "Clicking on TSC Gift Card for Payment");
                enterByWebelement(TSC_GIFT_CARD_NUMBER_FIELD, CardNumber, "Entering TSC Gift Card number");
                enterByWebelement(TSC_GIFT_CARD_PIN_FIELD, CVV, "Entering TSC Gift Card PIN number");

            } else {
                enterByWebelement(NEW_CARD_NUMBER, CardNumber, "Entering Default Card number");
                enterByWebelement(NEW_CARD_CVV, CVV, "Entering Default Card CVV number");
                enterByWebelement(NEW_CARD_EXP_MM, CMonth, "");
//                selectVisibileTextByWebElement(CARD_EXP_YY,CYear);
            }
            NEW_CARD_EXP_MM.sendKeys(Keys.TAB);
        }
    }

}
