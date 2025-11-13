package web.pageobjects.sompages;

import genericwrappers.GenericWrapper;
import io.qameta.allure.Allure;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import java.util.List;

public class SOMOrderResultsPage extends GenericWrapper {

    SoftAssert softAssert = new SoftAssert();

    public SOMOrderResultsPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public static int STS_Delivery = 0;

        @FindBy(xpath = "(//span[@uid='lblName'])[1]")
    WebElement NAME_OF_FIRST_RESULT_ORDER;

    @FindBy(xpath = "//a[contains(@aria-label,'Click to view order summary')]")
    WebElement ORDER_ID_OF_FIRST_RESULT_ORDER;

    @FindBy(xpath = "(//div[@uid='lblDayPhone'])[1]")
    WebElement PHONE_NUMBER_OF_FIRST_RESULT_ORDER;

    @FindBy(xpath = "(//span[@uid='extn_shipmentDescList_L'])[1]")
    WebElement STATUS_OF_FIRST_RESULT_ORDER;

    @FindBy(xpath = "//span[text()='Search Results']")
    WebElement SEARCH_RESULTS_TAB_LABEL;

    @FindBy(xpath = "//div[@uid='shipmentShortDetails']")
    List<WebElement> SEARCH_RESULT_COUNT;

    @FindBy(xpath = "//div[@class='messageWrapper compact']")
    WebElement ERROR_MESSAGE;

    @FindBy(xpath = "//div[text()='No orders found.']")
    WebElement NO_ORDER_MESSAGE;

    @FindBy(xpath = "//span[text()='Yes']")
    WebElement ERROR_YES_BUTTON;

    @FindBy(xpath = "//div[@title='Next List of Items']")
    WebElement SEARCH_RESULTS_NEXT_Tab;

    @FindBy(xpath = "//div[contains(text(),'Previous')]")
    WebElement SEARCH_RESULTS_PREVIOUS_Tab;

    @FindBy(xpath = "//div[@class='inlineBlockPageSizeChange']//input[@class='dijitReset dijitInputInner']")
    WebElement RESULT_PER_PAGE;

    @FindBy(xpath = "//a[@title='Order Fulfillment View']")
    WebElement ORDER_FULFILLMENT_VIEW;

    @FindBy(xpath = "//input[@id='scanSKUField']")
    WebElement SEARCH_SKU_NO;

    @FindBy(xpath = "//button[@id='searchSKUBtn']")
    WebElement SEARCH_SKU_BUTTON;

    @FindBy(xpath = "//span[text()='Customer Information']")
    WebElement CUSTOMER_INFORMATION;

    @FindBy(xpath = "//input[@id='address_firstName_address_capture']")
    WebElement FIRSTNAME_TEXTBOX;

    @FindBy(xpath = "//input[@id='address_lastName_address_capture']")
    WebElement LASTNAME_TEXTBOX;

    @FindBy(xpath = "//input[@id='address_dayPhone_address_capture']")
    WebElement PHONENO_TEXTBOX;

    @FindBy(xpath = "//input[@id='address_emailId_address_capture']")
    WebElement EMAIL_TEXTBOX;

    @FindBy(xpath = "//input[@id='address_city_address_capture']")
    WebElement CITY_TEXTBOX;

    @FindBy(xpath = "//input[@id='address_addressLine1_address_capture']")
    WebElement ADDRESS1_TEXTBOX;

    @FindBy(xpath = "//input[@id='address_zipCode_address_capture']")
    WebElement ZIP_TEXTBOX;

    @FindBy(xpath = "//button[@class='btn btn-default btn-sm' and contains(text(),'OK')]")
    WebElement OK_BUTTON;

    @FindBy(xpath = "//span[@class='btn-label' and contains(text(),'Delivery Service')]")
    WebElement DELIVERY_SERVICE;

    @FindBy(xpath = "//select[@id='deliveryservice_service']")
    WebElement DELIVERY_SERVICE_LIST;

    @FindBy(xpath = "//option[@value='Market Standard Delivery']")
    WebElement SELECT_DELIVERY_SERVICE_LIST;

    @FindBy(xpath = "//select[@id='deliveryservice_signaturerequired']")
    WebElement SIGNATURE_REQUIRED;

    @FindBy(xpath = "(//option[@value='Y'])[2]")
    WebElement SELECT_SIGNATURE_REQUIRED;

    @FindBy(xpath = "//textarea[@class='form-control gift-message ng-pristine ng-untouched ng-valid ng-empty ng-valid-maxlength']")
    WebElement DELIVERY_NOTES;

    @FindBy(xpath = "//input[@id='InstoreOrderNo']")
    WebElement POS_TICKET;

    @FindBy(xpath = "//div[@class='order-number']//span[@ng-bind='model.getCompleteOrderDetails.Order.OrderNo']")
    WebElement CAPTURE_ORDER_NUMBER;

    @FindBy(xpath = "//span[@class='btn-text' and contains(text(),'Confirm Order')]")
    WebElement CONFIRM_ORDER_BUTTON;

    @FindBy(xpath = "(//span[text()='Start Backroom Pick'])[1]")
    WebElement START_BACKROOM_PICK;

    public void verifyNameIsMatched(String fName, String lName) {
        String fullName = fName + " " + lName;
        try {
            scrollToElement(SEARCH_RESULTS_TAB_LABEL);
            String Name = NAME_OF_FIRST_RESULT_ORDER.getText();
            System.out.println(Name);
            System.out.println(fullName);
            Assert.assertEquals(Name,fullName);
            Allure.addAttachment("verifyNameIsMatched", "First Result of Order customer name is Matched as Expected - " + getText(NAME_OF_FIRST_RESULT_ORDER));
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyNameIsMatched - Failure", "Assertion failed: First Result of Order customer name is NOT Matched as Expected, " + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifyOrderIdIsMatched(String orderNum) {
        try {
            scrollToElement(SEARCH_RESULTS_TAB_LABEL);
            Assert.assertEquals(getText(ORDER_ID_OF_FIRST_RESULT_ORDER), orderNum);
            Allure.addAttachment("verifyOrderIdIsMatched", "First Result of Order ID is Matched as Expected - " + getText(ORDER_ID_OF_FIRST_RESULT_ORDER));
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyOrderIdIsMatched - Failure", "Assertion failed: First Result of Order ID is NOT Matched as Expected, " + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifyPhoneNumberIsMatched(String phoneNumber) {
        try {
            scrollToElement(SEARCH_RESULTS_TAB_LABEL);
            Assert.assertTrue(getText(PHONE_NUMBER_OF_FIRST_RESULT_ORDER).contains(phoneNumber));
            Allure.addAttachment("verifyPhoneNumberIsMatched", "First Result of Order Phone Number is Matched as Expected - " + getText(PHONE_NUMBER_OF_FIRST_RESULT_ORDER));
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyPhoneNumberIsMatched - Failure", "Assertion failed: First Result of Order Phone Number is NOT Matched as Expected, " + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifyOrderStatusIsDisplayed() {
        try {

            scrollToElement(SEARCH_RESULTS_TAB_LABEL);
            Assert.assertTrue(checkIsDisplayed(STATUS_OF_FIRST_RESULT_ORDER));
            Allure.addAttachment("verifyOrderStatusIsDisplayed", "First Result of Order Status is displayed as Expected - " + getText(STATUS_OF_FIRST_RESULT_ORDER));
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyOrderStatusIsDisplayed - Failure", "Assertion failed: First Result of Order Status is NOT displayed as Expected, " + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void clickOnOrderNumber() {
        clickByWebelement(ORDER_ID_OF_FIRST_RESULT_ORDER, "Clicking on Order Number to see more details of that order");
    }

    public void verifySearchResultLabelIsDisplayed() {
        try {
            scrollToElement(SEARCH_RESULTS_TAB_LABEL);
            Assert.assertTrue(checkIsDisplayed(SEARCH_RESULTS_TAB_LABEL));
            Allure.addAttachment("verifySearchResultLabelIsDisplayed", "Search Results Label is displayed as Expected - " + getText(SEARCH_RESULTS_TAB_LABEL));
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifySearchResultLabelIsDisplayed - Failure", "Assertion failed: Search Results Label is NOT displayed as Expected, " + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifiesOrderSearchResultsCount(int orderCount) {
        int totalProducts = 0;
        if (orderCount == 0) {
            if (checkIsDisplayed(ERROR_MESSAGE)) {
                timeOut(3000);
                clickByWebelement(ERROR_YES_BUTTON, "click the yes button");
                Reporter.log("There are no orders and zero results verified.");
            } else if (checkIsDisplayed(NO_ORDER_MESSAGE)) {
                Reporter.log("There are no orders and zero results verified.");
            } else if (!checkIsDisplayed(NO_ORDER_MESSAGE)) {
                totalProducts += SEARCH_RESULT_COUNT.size();
                int Banner_No = orderCount;
                Assert.assertEquals(totalProducts, Banner_No);
                Allure.addAttachment("", "");
            } else {
                Reporter.log("There are no orders and zero results verified.");
                // Attach the failure result to the Allure report
                Allure.addAttachment("", "");
                addScreenshotToAllureReport();
                // Re-throw the assertion error to ensure the test is marked as failed
            }
        } else if (orderCount <= 20) {
            try {
                totalProducts += SEARCH_RESULT_COUNT.size();
                Assert.assertEquals(totalProducts, orderCount);
                Allure.addAttachment("", "");
            } catch (AssertionError e) {
                // Attach the failure result to the Allure report
                Allure.addAttachment("", "");
                addScreenshotToAllureReport();
                // Re-throw the assertion error to ensure the test is marked as failed
                throw e;
            }
        } else {
            try {
                String nextDd;
                scrollToElement(SEARCH_RESULTS_PREVIOUS_Tab);
                clickByWebelement(RESULT_PER_PAGE, "click page count");
                RESULT_PER_PAGE.clear();
                enterByWebelement(RESULT_PER_PAGE, "60", "enter the page count");
                RESULT_PER_PAGE.sendKeys(Keys.ENTER);
                timeOut(8000);
                scrollToElement(SEARCH_RESULTS_PREVIOUS_Tab);
                totalProducts += SEARCH_RESULT_COUNT.size();
                nextDd = SEARCH_RESULTS_NEXT_Tab.getAttribute("class");
                while (!nextDd.contains("Disabled")) {
                    clickByWebelement(SEARCH_RESULTS_NEXT_Tab, "click Next Button");
                    timeOut(5000);
                    scrollToElement(SEARCH_RESULTS_PREVIOUS_Tab);
                    totalProducts += SEARCH_RESULT_COUNT.size();
                    nextDd = SEARCH_RESULTS_NEXT_Tab.getAttribute("class");
                    boolean nxt = nextDd.contains("Disabled");
                    timeOut(5000);
                }
                Assert.assertEquals(totalProducts, orderCount);
                Allure.addAttachment("", "");
            } catch (AssertionError e) {
                // Attach the failure result to the Allure report
                Allure.addAttachment("", "");
                addScreenshotToAllureReport();
                // Re-throw the assertion error to ensure the test is marked as failed
                throw e;
            }
        }
    }

    public void clickOrderFulfillmentView() {
        try {
            timeOut(10000);
            scrollToElement(ORDER_FULFILLMENT_VIEW);
            clickByWebelement(ORDER_FULFILLMENT_VIEW, "click OrderFulfillmentView");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("click OrderFulfillmentView - Failure", "OrderFulfillmentView is NOT Click, " + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void searchSKUNo(String SKU) {
        try {
            timeOut(10000);
            enterByWebelement(SEARCH_SKU_NO, SKU, "enter the SKU no");
            clickByWebelement(SEARCH_SKU_BUTTON, "click Search SKU Button");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("click OrderFulfillmentView - Failure", "OrderFulfillmentView is NOT Click, " + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void clickCustomerInformation() {
        try {
            timeOut(5000);
            clickByWebelement(CUSTOMER_INFORMATION, "click Customer Information Button");
            webdriverWaitElementToBeVisible(FIRSTNAME_TEXTBOX);
            enterByWebelement(FIRSTNAME_TEXTBOX, "TSC", "enter the Firstname");
            enterByWebelement(LASTNAME_TEXTBOX, "PROD", "enter the Lastname");
            enterByWebelement(PHONENO_TEXTBOX, "1234512345", "enter the PhoneNo");
            enterByWebelement(EMAIL_TEXTBOX, "tsctest@gmail.com", "enter the Email");
            enterByWebelement(ADDRESS1_TEXTBOX, "5401 Virginia Way", "enter the Lastname");
            enterByWebelement(CITY_TEXTBOX, "BRENTWOOD", "enter the Lastname");
            enterByWebelement(ZIP_TEXTBOX, "37027", "enter the Lastname");
            timeOut(5000);
            clickByWebelement(OK_BUTTON, "click Customer Information OK Button");
            timeOut(5000);
            clickByWebelement(OK_BUTTON, "click Customer Information OK Button");

        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("click Customer Information - Failure", "Customer Information is NOT Click, " + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void clickDeliveryService() {
        try {
            timeOut(5000);
            clickByWebelement(DELIVERY_SERVICE, "click Delivery Service Button");
            webdriverWaitElementToBeVisible(DELIVERY_SERVICE_LIST);
            clickByWebelement(DELIVERY_SERVICE_LIST, "click Delivery Service");
            clickByWebelement(SELECT_DELIVERY_SERVICE_LIST, "Select Delivery Service");
            clickByWebelement(SIGNATURE_REQUIRED, "click Signature Required");
            clickByWebelement(SELECT_SIGNATURE_REQUIRED, "Select Signature Required");
            clickByWebelement(SELECT_SIGNATURE_REQUIRED, "Select Signature Required");
            enterByWebelement(DELIVERY_NOTES, "Market Delivery", "enter the Delivery note");
            timeOut(5000);
            clickByWebelement(OK_BUTTON, "click Delivery Service OK Button");

        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("click Customer Information - Failure", "Customer Information is NOT Click, " + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void clickPOSTicketNumber() {
        try {
            enterByWebelement(POS_TICKET, "1234", "enter the value in POS Ticket Field");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyOrderStatusIsDisplayed - Failure", "Assertion failed: First Result of Order Status is NOT displayed as Expected, " + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void clickConfirmButton() {
        try {
            timeOut(5000);
            clickByWebelement(CONFIRM_ORDER_BUTTON, "click the Confirm Order Button");
            timeOut(60000);
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyOrderStatusIsDisplayed - Failure", "Assertion failed: First Result of Order Status is NOT displayed as Expected, " + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void clickStartBackroomPickup() {
        try {
            timeOut(5000);
            webdriverWaitElementToBeVisible(START_BACKROOM_PICK);
            clickByWebelement(START_BACKROOM_PICK, "Clicking on Start Backroom Pick");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyOrderStatusIsDisplayed - Failure", "Assertion failed: First Result of Order Status is NOT displayed as Expected, " + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }
}
