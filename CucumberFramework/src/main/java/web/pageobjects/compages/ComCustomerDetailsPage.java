package web.pageobjects.compages;

import genericwrappers.GenericWrapper;
import io.qameta.allure.Allure;
import io.qameta.allure.model.Status;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;

public class ComCustomerDetailsPage extends GenericWrapper {
    public ComCustomerDetailsPage(WebDriver driver){
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[@aria-label='Customer Details Screen Title']//span[@uid='lb_screenTitle']")
    WebElement CUSTOMER_DETAILS_TITLE;

    @FindBy(xpath = "//span[contains(text(),'Tax Exempt')]")
    WebElement TAX_EXEMPT_TAB ;

    @FindBy(xpath = "//div[@uid='shippingAddressPanel']//span[@uid='lblCityStateZip']")
    WebElement CITY_STATE_ZIP_SHIPTO;

    @FindBy(xpath = "//div[@uid='shippingAddressPanel']//span[@uid='lblAddressLine1']")
    WebElement ADDRESS_LINE1_SHIPTO;

    @FindBy(xpath = "//div[@uid='shippingAddressPanel']//span[@uid='lblCountry']")
    WebElement COUNTRY_SHIPTO;

    @FindBy(xpath = "//div[@uid='extn_storeID_dl']//span[@class='scDataValue']")
    WebElement DEFAULT_STORE;

    @FindBy(xpath = "//span[contains(text(),'Home')][@role='tab']")
    WebElement HOME_TAB;

    @FindBy(linkText = "Manage Consumer")
    WebElement MANAGE_CONSUMER;


    public void selectTaxExemptTab(){
        clickByJavascript(TAX_EXEMPT_TAB, "Clicking on TAX EXEMPT tab");
    }

    public void verifyTaxExemptTabIsSelected(){
        Assert.assertEquals(TAX_EXEMPT_TAB.getAttribute("aria-selected"),
                "true", "TAX EXEMPT tab is selected successfully");
    }

    public void verifyCustomerDetailsPageTitle(){
        if(!waitForElementToBeInteractable(CUSTOMER_DETAILS_TITLE).getText().trim().equalsIgnoreCase("Customer Details")){
            addScreenshotToAllureReport();
            Assert.fail("CUSTOMER DETAILS page is not displayed!");
        }else{
            Allure.step("Customer Details Page Is Displayed", Status.PASSED);
        }
    }

    public void verifyDefaultAddress(String address){
        Assert.assertTrue(verifyExpectedAndActualTextOfElement(DEFAULT_STORE, address, "Verify Default Address"),
                "Default store verification failed! Found: " + DEFAULT_STORE.getText());
    }

    public void verifyShipToAddress(List<String> address){
        Assert.assertTrue(verifyExpectedAndActualTextOfElement(ADDRESS_LINE1_SHIPTO, address.getFirst(), "Verify Address: Line1"),
                "Verify address - Line 1 verification failed! Found: " + ADDRESS_LINE1_SHIPTO.getText());
        Assert.assertTrue(verifyExpectedAndActualTextOfElement(CITY_STATE_ZIP_SHIPTO, address.get(1), "Verify Address: City, State & Zip"),
                "Verify address - City, State & Zip verification failed! Found: " + CITY_STATE_ZIP_SHIPTO.getText());
        Assert.assertTrue(verifyExpectedAndActualTextOfElement(COUNTRY_SHIPTO, address.getLast(), "Verify Address: Country"),
                "Verify address - Country verification failed! Found: " + COUNTRY_SHIPTO.getText());
    }

    public void clickOnHomeTab(){
        clickByJavascript(HOME_TAB, "Clicking on HOME");
    }

    public void clickOnMangeConsumer(){
        clickByJavascript(MANAGE_CONSUMER, "Clicking on manage consumer");
    }
}
