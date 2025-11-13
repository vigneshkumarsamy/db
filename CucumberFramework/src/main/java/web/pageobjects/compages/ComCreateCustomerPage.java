package web.pageobjects.compages;

import genericwrappers.GenericWrapper;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import io.cucumber.datatable.DataTable;

import java.util.List;
import java.util.Map;

public class ComCreateCustomerPage extends GenericWrapper {
    public ComCreateCustomerPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[@uid='tpPrimaryContactInformation']//a[contains(text(),'Create/Modify Address')]")
    WebElement CREATE_MODIFY_ADDRESS;

    @FindBy(xpath = "//div[@uid='txtFirstName']//input[contains(@id,'idx_form_TextBox_')]")
    WebElement FIRST_NAME;

    @FindBy(xpath = "//div[@uid='txtLastName']//input[contains(@id,'idx_form_TextBox_')]")
    WebElement LAST_NAME;

    @FindBy(xpath = "//div[@uid='extn_loginEmailID_txt']//input[contains(@id,'idx_form_TextBox_')]")
    WebElement LOGIN_EMAIL_ID;

    @FindBy(id = "idx_form_TextBox_17")
    WebElement PRIMARY_PHONE_TYPE;

    @FindBy(xpath = "//div[@uid='extn_addressLine1_txt']//input[contains(@id,'idx_form_TextBox_')]")
    WebElement ADDRESS_LINE_1_CUSTOMER_ADDRESS;

    @FindBy(xpath = "//div[@uid='extn_addressLine2_txt']//input[contains(@id,'idx_form_TextBox_')]")
    WebElement ADDRESS_LINE_2_CUSTOMER_ADDRESS;

    @FindBy(xpath = "//div[@uid='extn_city_txt']//input[contains(@id,'idx_form_TextBox_')]")
    WebElement CITY_CUSTOMER_ADDRESS;

    @FindBy(xpath = "//div[@uid='extn_state_fs']//input[contains(@id,'idx_form_FilteringSelect_')]")
    WebElement STATE_PROVINCE_CUSTOMER_ADDRESS;

    @FindBy(xpath = "//div[@uid='extn_zipCode_txt']//input[contains(@id,'idx_form_TextBox_')]")
    WebElement ZIP_CODE_CUSTOMER_ADDRESS;

    @FindBy(xpath = "//span[@uid='extn_apply_bt']//span[contains(@id,'dijit_form_Button_')]")
    WebElement APPLY_CUSTOMER_ADDRESS;

    @FindBy(xpath = "(//span[@uid='extn_apply_bt']//span[contains(@id,'dijit_form_Button_')])[2]")
    WebElement APPLY_CUSTOMER_ADDRESS_2;

    @FindBy(id = "idx_widget_SingleMessage_0_messageTitle")
    WebElement EXTERNAL_SYSTEM_IS_DOWN_ERROR;

    @FindBy(xpath = "//div[@uid='singlemessagelabelpopup']//div[contains(text(),'An exact address match')]")
    WebElement EXACT_ADDRESS_FOUND_ERROR;

    @FindBy(xpath = "//div[@uid='singlemessagelabelpopup']//span[contains(@id,'idx_widget_SingleMessage_')]/div")
    WebElement ERROR_MESSAGE_CUSTOMER_ADDRESS;

    @FindBy(xpath = "//div[@uid='tpPrimaryContactInformation']//a[contains(text(),'Select Store')]")
    WebElement SELECT_STORE;

    @FindBy(xpath = "//div[@uid='txtZipCode']//input[contains(@id,'idx_form_TextBox_')]")
    WebElement POSTAL_CODE_SELECT_VIEW;

    @FindBy(xpath = "(//div[@uid='listStore']//tr)[2]")
    WebElement FIRST_STORE_FROM_THE_LIST;

    @FindBy(xpath = "//span[contains(text(),'Find Nearest Stores')]")
    WebElement FIND_NEAREST_STORES_SELECT_VIEW;

    @FindBy(xpath = "//div[@uid='StoreSelection']//span[@uid='Popup_btnNext']//span[@role='presentation']/span")
    WebElement APPLY_SELECT_VIEW;

    @FindBy(xpath = "//span[@uid='confirmBttn2']/span/span")
    WebElement CONFIRM_BUTTON;

    @FindBy(xpath = "//div[@uid='chkOverrideAddresss']//input[contains(@id,'idx_form_CheckBox')]")
    WebElement OVERRIDE_ADDRESS_VERIFICATION_FAILURE;

    @FindBy(xpath = "(//div[@aria-label='Address Capture']//span[@data-ibmsc-uid='btnUseThisAddress'])[1]")
    WebElement SELECT_ADDRESS;

    public void clickOnCreateModifyAddressLink() {
        clickByJavascript(CREATE_MODIFY_ADDRESS, "Clicking  on create/modify address link");
    }

    public void enterContactInformation(String communicationEmail) {
        enterByWebelement(FIRST_NAME, "TEST_USER", "Entering first name");
        enterByWebelement(LAST_NAME, RandomStringUtils.random(10, true, false), "Entering last name");
        enterByWebelement(LOGIN_EMAIL_ID, communicationEmail, "Entering email id");
        enterByWebelement(PRIMARY_PHONE_TYPE, RandomStringUtils.random(10, false, true), "Entering email id");
    }


    public void enterAddressDetails(DataTable dataTable) {
        List<Map<String, String>> addressData = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> data : addressData) {
            String line1 = data.get("Line1");
            String line2 = data.get("Line2");
            String city = data.get("City");
            String state = data.get("State");
            String zipcode = data.get("Zipcode");
            enterByWebelement(waitForElementToBeAvailable(ADDRESS_LINE_1_CUSTOMER_ADDRESS), line1, "Entering first name");
            enterByWebelement(ADDRESS_LINE_2_CUSTOMER_ADDRESS, line2, "Entering first name");
            enterByWebelement(CITY_CUSTOMER_ADDRESS, city, "Entering first name");
            enterByWebelement(STATE_PROVINCE_CUSTOMER_ADDRESS, state, "Entering first name");
            enterByWebelement(ZIP_CODE_CUSTOMER_ADDRESS, zipcode, "Entering first name");
        }
    }

    public void updateAddressDetails(DataTable dataTable) {
        List<Map<String, String>> addressData = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> data : addressData) {
            String line = data.get("Line");
            String city = data.get("City");
            String state = data.get("State");
            String zipcode = data.get("Zipcode");
        enterByWebelement(waitForElementToBeInteractable(ADDRESS_LINE_1_CUSTOMER_ADDRESS), line, "Entering first name");
        enterByWebelement(CITY_CUSTOMER_ADDRESS, city, "Entering first name");
        enterByWebelement(STATE_PROVINCE_CUSTOMER_ADDRESS, state, "Entering first name");
        enterByWebelement(ZIP_CODE_CUSTOMER_ADDRESS, zipcode, "Entering first name");
    }
    }

    public void clickOnApplyCustomerAddress() {
        clickByJavascript(APPLY_CUSTOMER_ADDRESS, "Clicking on apply button");
    }

    public void clickOnApplyCustomerAddressAfterSelection() {
        scrollToElement(APPLY_CUSTOMER_ADDRESS_2);
        clickByJavascript(APPLY_CUSTOMER_ADDRESS_2, "Clicking on apply button");
    }

    public void clickOnOverrideAddressFailureCheckBox() {
        waitForElementToBeAvailable(SELECT_ADDRESS);
        selectGivenAddress();
        if (OVERRIDE_ADDRESS_VERIFICATION_FAILURE.isDisplayed())
            clickByJavascript(waitForElementToBeAvailable(OVERRIDE_ADDRESS_VERIFICATION_FAILURE), "Clicking on override checkbox");
    }

    public void selectGivenAddress() {
        //if(EXACT_ADDRESS_FOUND_ERROR.isDisplayed())
        if (SELECT_ADDRESS.isDisplayed())
            SELECT_ADDRESS.click();
    }

    public void clickOnSelectStoreLink() {
        scrollUpByPixel();
        clickByWebelement(SELECT_STORE, "Clicking on select store link");
    }

    public void enterPostalCodeAndFindNearestStore(String postalCode1) {
        enterByWebelement(POSTAL_CODE_SELECT_VIEW, postalCode1, "Entering postal code");
        clickByJavascript(FIND_NEAREST_STORES_SELECT_VIEW, "Clicking on find nearest store");
        waitTillLoadingCompletesOnCOM();
        clickByJavascript(FIRST_STORE_FROM_THE_LIST, "Selecting the nearest store from the list");
    }

    public void clickOnApplySelectStore() {

        clickByJavascript(APPLY_SELECT_VIEW, "Clicking on apply button");
    }

    public void clickOnConfirmButton() {
        scrollUpByPixel();
        clickByJavascript(waitForElementToBeAvailable(CONFIRM_BUTTON), "Clicking on confirm button");
    }

}
