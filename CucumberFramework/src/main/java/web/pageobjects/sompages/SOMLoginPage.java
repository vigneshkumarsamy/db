package web.pageobjects.sompages;

import genericwrappers.GenericWrapper;
import helperfunctions.EncryptAndDecrypt;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import webutils.LoadProperties;

import static azurevault.vaultdata.getVaultData;

public class SOMLoginPage extends GenericWrapper {

    SoftAssert softAssert = new SoftAssert();

    public SOMLoginPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "username")
    WebElement USER_NAME_FIELD;

    @FindBy(name = "password")
    WebElement PASSWORD_FIELD;

    @FindBy(xpath = "//span[@id='dijit_form_Button_0'] | //span[@id='loginBtn']")
    WebElement LOGIN_BUTTON;

    @FindBy(xpath = "//button[@id='details-button']")
    WebElement ADVANCE_BUTTON;

    @FindBy(xpath = "//a[@id='proceed-link']")
    WebElement PROCEED_UNSAFE_LINK;

    public void doLogin(){
        timeOut(15000);
        enterByWebelement(USER_NAME_FIELD, getVaultData("SOM-PROD-storeId"),"Entering Login User name");
        enterByWebelement(PASSWORD_FIELD,getVaultData("SOM-PROD-storePassword"),"Entering Login Password");
        clickByWebelement(LOGIN_BUTTON,"Clicking on Login button");
    }

    public void proceedUnsafeLink(){
        timeOut(5000);
        if(checkIsDisplayed(ADVANCE_BUTTON)){
            clickByJavascript(ADVANCE_BUTTON,"Clicking on Advance Link to Proceed unsafe URL");
            clickByJavascript(PROCEED_UNSAFE_LINK,"Click on Continue link for further step");
        }
    }


}
