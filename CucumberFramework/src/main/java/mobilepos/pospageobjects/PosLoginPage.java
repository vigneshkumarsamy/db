package mobilepos.pospageobjects;

import genericwrappers.GenericWrapper;
import mobileutils.PageObjectBaseClassMobile;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

public class PosLoginPage extends GenericWrapper {

    public PageObjectBaseClassMobile getData = new PageObjectBaseClassMobile();
    public SoftAssert softAssert = new SoftAssert();


    public PosLoginPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//android.widget.Button[@resource-id='com.aadhk.restpos:id/btnLogin']")
    WebElement LOGIN_BUTTON;

    @FindBy(xpath = "//android.widget.Button[@resource-id='com.aadhk.restpos:id/btnConfirm']")
    WebElement CONFIRM_BUTTON;

    @FindBy(xpath = "//android.widget.ImageButton[@resource-id=\"com.aadhk.restpos:id/btnBack\"]")
    WebElement PASSWORD_CLEAR_BUTTON;

    @FindBy(xpath = "//android.widget.Button[@resource-id=\"com.aadhk.restpos:id/number_1\"]")
    WebElement WRONG_PASSWORD;

    @FindBy(xpath = "//android.widget.Button[@resource-id=\"com.aadhk.restpos:id/menu_tab\"]")
    WebElement POS_HOME_PAGE;


    public void clickLogin() {
        clickByWebelement(LOGIN_BUTTON, "Logging into the Application");
    }

    public void clickConfirm() {
        clickByWebelement(CONFIRM_BUTTON, "Confirmation of Login");
    }

    public void enterWrongPassword(){
        clickByWebelement(PASSWORD_CLEAR_BUTTON,"Removing the default password");
        clickByWebelement(WRONG_PASSWORD, "Entering wrong password");
        clickByWebelement(WRONG_PASSWORD, "Entering wrong password");
        clickByWebelement(WRONG_PASSWORD, "Entering wrong password");

    }
    public void verifyWrongCredential(){
        try{
            POS_HOME_PAGE.isDisplayed();
        }catch(WebDriverException e){
            System.out.println("Home page is not displayed");
        }
    }

    public void verifyHomePage(){
        softAssert.assertTrue(POS_HOME_PAGE.isDisplayed(),"Home Page is Not Displayed as expected");
        softAssert.assertAll();
    }
}
