package web.pageobjects.compages;

import genericwrappers.GenericWrapper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;

public class ComCustomerSearchPage extends GenericWrapper {
    public ComCustomerSearchPage(WebDriver driver){
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[@uid='txt_customerFirstNameAdvanced']//div[@role='presentation']//input")
    WebElement FIRSTNAME ;

    @FindBy(xpath = "//div[@uid='txt_customerLastNameAdvanced']//div[@role='presentation']//input")
    WebElement LASTNAME ;

    @FindBy(xpath = "//div[@uid='txt_customerEmailAdvanced']//div[@role='presentation']//input")
    WebElement COMMUNICATION_EMAIL_ID ;

    @FindBy(xpath = "//div[@uid='extn_loginEmailId_txt']//div[@role='presentation']//input")
    WebElement LOGIN_EMAIL_ID ;

    @FindBy(xpath = "//div[@uid='txt_customerPhoneNumberAdvanced']//div[@role='presentation']//input")
    WebElement PRIMARY_TELEPHONE_NO ;

    @FindBy(xpath = "//div[@uid='txt_customerPostalCodeAdvanced']//div[@role='presentation']//input")
    WebElement POSTAL_CODE ;

    @FindBy(id = "idx_widget_SingleMessage_0_messageTitle")
    WebElement NO_RECORDS_FOUND ;

    @FindBy(xpath = "//a[@class='sc-hyperLink-column']")
    WebElement SEARCH_CUSTOMER_ID ;

    @FindBy(xpath = "//div[@aria-label='Customer Search Screen Title']//span[@uid='lb_screenTitle']")
    WebElement CUSTOMER_SEARCH_TAB_TITLE;

    @FindBy(xpath = "//div[@role='presentation']//span[@role='button']")
    WebElement SEARCH_BUTTON;

    @FindBy(xpath = "//div[@uid='listGrid']//tbody")
    List<WebElement> SEARCH_RESULTS_GRID;

    @FindBy(xpath = "(//div[@class='gridxBodyEmpty'])[1]")
    WebElement NO_ITEMS_TO_DISPLAY;

    @FindBy(xpath = "//a[contains(text(),'395739891')]")
    WebElement CUSTOMER_ID;

    @FindBy(xpath = "(//div[@uid='listGrid']//a)[1]")
    WebElement FIRST_CUSTOMER_ID_SEARCH_RESULTS;


    public void verifyCustomerSearchTabTitle(){
        Assert.assertTrue(verifyExpectedAndActualTextOfElement(CUSTOMER_SEARCH_TAB_TITLE, "Customer Search", "Customer Search title is not displayed as expected"));
    }

    public void   enterCommunicationEmail(String email){
        enterByWebelement(COMMUNICATION_EMAIL_ID, email, "Entering communication email");
    }

    public void clickOnSearchButton(){
        clickByJavascript(SEARCH_BUTTON, "Clicking on the search button");
    }

    public void clickOnFirstCustomerFromTheList(){
        clickByWebelement(waitForElementToBeInteractable(FIRST_CUSTOMER_ID_SEARCH_RESULTS), "Click on first customer id "+FIRST_CUSTOMER_ID_SEARCH_RESULTS.getText());
    }

    public void verifyErrorMessage(String errorMessage){
        Assert.assertEquals(getText(waitForElementToBeAvailable(NO_RECORDS_FOUND)).trim(),
                errorMessage, "Customer Search title is not displayed as expected");
    }

    public void clearInputFields(){
        COMMUNICATION_EMAIL_ID.clear();
        FIRSTNAME.clear();
        LASTNAME.clear();
        LOGIN_EMAIL_ID.clear();
        PRIMARY_TELEPHONE_NO.clear();
        POSTAL_CODE.clear();
    }

    public void enterFirstName(String firstName){
        enterByWebelement(FIRSTNAME, firstName, "Entering first name");
    }

    public void enterLastName(String lastName){
        enterByWebelement(LASTNAME, lastName, "Entering last name");
    }

    public void enterPhoneNumber(String phoneNumber){
        enterByWebelement(PRIMARY_TELEPHONE_NO, phoneNumber, "Entering the phone number");
    }

    public void verifySearchResultsGridExists(){
        waitUntil(()-> getText(waitForElementToBeAvailable(NO_ITEMS_TO_DISPLAY)).equalsIgnoreCase(""));
        Assert.assertTrue(verifyExpectedAndActualTextOfElement(NO_ITEMS_TO_DISPLAY, "", ""));
        if(!getText(waitForElementToBeAvailable(NO_ITEMS_TO_DISPLAY)).isEmpty() && !(SEARCH_RESULTS_GRID.size() > 2)){
            addScreenshotToAllureReport();
            Assert.fail("Search Results are not displayed!");
        }else{

        }
    }

    public void verifyCustomerId(String customerId){
        waitUntil(()-> getText(waitForElementToBeAvailable(NO_ITEMS_TO_DISPLAY)).equalsIgnoreCase(""));
        if(!getText(waitForElementToBeAvailable(NO_ITEMS_TO_DISPLAY)).isEmpty() && !(SEARCH_RESULTS_GRID.size() > 2)
        && !getText(CUSTOMER_ID).equalsIgnoreCase(customerId)){
            addScreenshotToAllureReport();
            Assert.fail("Customer ID '"+customerId+"' is not displayed in the results");
        }
    }

    public void clickCustomerID(){
        clickByJavascript(SEARCH_CUSTOMER_ID,"");
    }
}

