package web.pageobjects.sompages;

import genericwrappers.GenericWrapper;
import io.qameta.allure.Allure;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.util.List;

public class SOMOrderSearchPage extends GenericWrapper {

    SoftAssert softAssert = new SoftAssert();

    public SOMOrderSearchPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    @FindBy(xpath = "(//span[text()='Search'])[3]/parent::span[@role='button']")
    WebElement SEARCH_BUTTON;

    @FindBy(xpath = "//div[contains(text(),'You must enter at least one of the following to search for an Order')]")
    WebElement ERROR_MESSAGE;

    @FindBy(xpath = "(//div[@uid='txt_orderNo']//input)[1]")
    WebElement ORDER_NUMBER_FIELD;

    @FindBy(xpath = "//div[contains(text(),'No orders found')]")
    WebElement NO_ORDERS_FOUND_MESSAGE;

    @FindBy(xpath = "//div[@uid='txt_firstName']/div/div[@role='presentation']/div/input")
    WebElement FIRST_NAME_FIELD;

    @FindBy(xpath = "//div[@uid='txt_lastName']/div/div[@role='presentation']/div/input")
    WebElement LAST_NAME_FIELD;

    @FindBy(xpath = "//div[@uid='txt_dayPhone']/div/div[@role='presentation']/div/input")
    WebElement TELEPHONE_FIELD;

    @FindBy(xpath = "(//label[text()='Ship To Store']//preceding-sibling::div/input)[3]")
    WebElement SHIP_TO_STORE_FULFILLMENT_TYPE;

    @FindBy(xpath = "(//label[text()='Customer Pickup']//preceding-sibling::div/input)[3]")
    WebElement CUSTOMER_PICKUP_FULFILLMENT_TYPE;

    @FindBy(xpath = "//label[text()='Ready for customer pickup']/parent::div/div/input")
    WebElement READY_FOR_CUSTOMER_PICKUP_STATUS;

    @FindBy(xpath = "// label[text()='Cancelled']")
    WebElement CANCELLED_STATUS;

    @FindBy(xpath = "(//span[@title='Close'])[2]")
    WebElement CLOSE_BUTTON;


    @FindBy(xpath = "//label[text()='Ready for backroom pick']")
    WebElement READY_FOR_BACKROOM_PICKUP;

    public void clickSearchButton(){
        clickByWebelement(SEARCH_BUTTON,"Clicking on Search Button");
    }

    public void verifyErrorMessage(){
        try{
            scrollToElement(ERROR_MESSAGE);
            Assert.assertTrue(checkIsDisplayed(ERROR_MESSAGE));
            Allure.addAttachment("verifyErrorMessage","Error Message is displayed as expected - " + getText(ERROR_MESSAGE));
        }catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyErrorMessage - Failure", "Assertion failed: Error Message is NOT displayed as expected" + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void enterOrderNumber(String orderNum){
        enterByWebelement(ORDER_NUMBER_FIELD,orderNum,"Entering Order Number to search Orders");
    }

    public void verifyNoOrderFoundMessage(){
        try{
            scrollToElement(NO_ORDERS_FOUND_MESSAGE);
            Assert.assertTrue(checkIsDisplayed(NO_ORDERS_FOUND_MESSAGE));
            Allure.addAttachment("verifyNoOrderFoundMessage","NO Order Found Error Message is displayed as expected - " + getText(NO_ORDERS_FOUND_MESSAGE));
        }catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyNoOrderFoundMessage - Failure", "Assertion failed: No Order Found Error Message is NOT displayed as expected" + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void enterFirstNameLastName(String firstName, String lastName){
        enterByWebelement(FIRST_NAME_FIELD,firstName,"Entering First Name");
        enterByWebelement(LAST_NAME_FIELD,lastName,"Entering First Name");
    }


    public void enterPhoneNumber(String phoneNumber){
        enterByWebelement(TELEPHONE_FIELD,phoneNumber,"Entering Phone Number");
    }

    public void selectShipToStoreFulfillment(){
        clickByWebelement(SHIP_TO_STORE_FULFILLMENT_TYPE,"Selecting Ship to store fulfillment type on Order search page");
    }

    public void selectCustomerPickupFulfillment(){
        clickByWebelement(CUSTOMER_PICKUP_FULFILLMENT_TYPE,"Selecting Customer Pickup fulfillment type on Order search page");
    }

    public void selectReadyForPickupStatus(){
        clickByWebelement(READY_FOR_CUSTOMER_PICKUP_STATUS,"Selecting Ready for Customer Pickup Status on Order search page");
    }

    public void selectCancelledStatus(){
        clickByWebelement(CANCELLED_STATUS,"Selecting Cancelled Status on Order search page");
    }

    public void clickCloseButton(){
        clickByWebelement(CLOSE_BUTTON,"Clicking on close button");
    }
    public void selectReadyForBackroomPick(){
        webdriverWaitElementToBeVisible(READY_FOR_BACKROOM_PICKUP);
        clickByWebelement(READY_FOR_BACKROOM_PICKUP,"Selecting Ready for backroom pick checkbox on Order search page");
    }


}
