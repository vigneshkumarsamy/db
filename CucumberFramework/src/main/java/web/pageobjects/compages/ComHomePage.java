package web.pageobjects.compages;

import genericwrappers.GenericWrapper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.Reporter;
import webutils.LoadProperties;

public class ComHomePage extends GenericWrapper {
    public ComHomePage(WebDriver driver){
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "Customer Search")
    WebElement CUSTOMER_SEARCH ;

    @FindBy(linkText = "Create Consumer")
    WebElement CREATE_CONSUMER;

    @FindBy(linkText = "Order Search")
    WebElement ORDER_SEARCH;

    @FindBy(xpath = "//div[@class='scLoadingIcon']")
    WebElement LOADING_ICON;

    @FindBy(xpath = "(//label[text()='Order Number:']/../..//input[contains(@id,'idx_form_TextBox')])[2]")
    WebElement ORDER_NUMBER_FIELD;

    @FindBy(xpath = "(//div[@uid='txtPhoneNo']// input)[1]")
    WebElement ORDER_TELEPHONE_FIELD;

    @FindBy(xpath = "(//div[@uid='txtEmail_Order']// input)[1]")
    WebElement ORDER_COMMUNICATION_EMAIL_ID_FIELD;

    @FindBy(xpath = "//span[contains(text(),'Find Order')]")
    WebElement FIND_ORDER_BUTTON;

    @FindBy(xpath = "//a[contains(text(),'Customer Search')]")
    WebElement  CUSTOMER_SEARCH_LINK;


    public void clickOnCustomerSearchLink(){
        clickByWebelement(CUSTOMER_SEARCH, "Clicking CUSTOMER_SEARCH link from the home page");
    }

    public void clickOnCreateCustomerLink(){
        clickByWebelement(waitForElementToBeAvailable(CREATE_CONSUMER), "Clicking CUSTOMER_SEARCH link from the home page");
    }

    public void clickOnOrderSearchLink(){
        clickByJavascript(ORDER_SEARCH, "Clicking Order Search link from the home page");
    }

    public void waitToCompleteLoading(){
        waitForElementToDisappear(LOADING_ICON);
    }

    public void enterCapturedOrderNumber(){
        waitForElementToDisappear(LOADING_ICON);
        timeOut(5000);
        enterByWebelement(ORDER_NUMBER_FIELD,ComOrderSummaryPage.orderNumber,"Entering the Captured Order Number");
    }

    public void clickOnFindOrder(){
        clickByWebelement(FIND_ORDER_BUTTON,"Clicking on Find Order Button to search");
    }

    public void enterOrderEmailId(String Email){
        enterByWebelement(ORDER_COMMUNICATION_EMAIL_ID_FIELD,Email,"Entering the Email ID");
    }

    public void enterOrderTelephone(String phone){
        enterByWebelement(ORDER_TELEPHONE_FIELD,phone,"Entering the phone number");
    }
    public void clickCustomerSearchLink(){
        clickByWebelement(CUSTOMER_SEARCH_LINK,"Clicking on Customer Search Link to search");
    }

}
