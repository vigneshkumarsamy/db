package web.pageobjects.tscpages;

import genericwrappers.GenericWrapper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import io.qameta.allure.Allure;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.sql.Timestamp;

import static azurevault.vaultdata.getVaultData;

public class SignUpPage extends GenericWrapper {

    public SignUpPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    @FindBy(xpath = "//*[@id='userButton']/div[2]/p[1]")
    WebElement SIGN_IN_CLICK;

    @FindBy(xpath = "//*[@id='userAccount']/div[3]/div/div/a")
    WebElement SIGN_UP_CLICK;

    @FindBy(xpath = "//input[@name='logonId']")
    WebElement ENTER_EMAIL;

    @FindBy(xpath = "//input[@name='logonPassword']")
    WebElement ENTER_PASSWORD;

    @FindBy(xpath = "//input[@name='phone1']")
    WebElement ENTER_PHONE;

    @FindBy(xpath = "//*[@id='Register']/div/div[2]/div/div[2]/div[1]/div/label/span")
    WebElement UNCHECK_NC_CHECKBOX;

    @FindBy(xpath = "//*[@id=\"btnRegNewSubmit\"]")
    WebElement CREATE_ACCOUNT_BUTTON;

    @FindBy(xpath = "//*[@id=\"userButton\"]/div[2]/p[1]")
    WebElement USER_CREATED;

    @FindBy(xpath = "//button[@data-testid='sign-out-button']")
    WebElement SIGN_OUT_BUTTON;


    public void clickSignInButton() {
        webdriverWaitElementToBeVisible(SIGN_IN_CLICK);
        clickByWebelement(SIGN_IN_CLICK, "Click Sign In/Enroll button");
    }

    public void clickSignUpButton() {
        scrollToElement(SIGN_UP_CLICK);
        clickByWebelement(SIGN_UP_CLICK, "Click Sign Up and Join button");
    }

    public void enterDetails() {
        String email = "tsc_user";
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        email = email + timestamp.getTime() + "@TractorSupply.com";
        webdriverWaitElementToBeClickable(ENTER_EMAIL);
        enterByWebelement(ENTER_EMAIL, email, "Entering the New E-Mail address");
        clickByWebelement(ENTER_PASSWORD, "Clicking on Password field");
        timeOut(3000);
        webdriverWaitElementToBeClickable(ENTER_PASSWORD);
        enterByWebelement(ENTER_PASSWORD, getVaultData("WCS-signInPassword"), "Providing New Password"); //Considering the vault data as a new password for account creation.
        clickByWebelement(ENTER_PHONE, "Clicking on Phone field");
        timeOut(3000);
        webdriverWaitElementToBeClickable(ENTER_PHONE);
        enterByWebelement(ENTER_PHONE, "6567890987", "Providing Phone details");

        webdriverWaitElementToBeClickable(UNCHECK_NC_CHECKBOX);
        clickByWebelement(UNCHECK_NC_CHECKBOX, "Unchecking NC checkbox");

        scrollToElement(CREATE_ACCOUNT_BUTTON);
        webdriverWaitElementToBeClickable(CREATE_ACCOUNT_BUTTON);
        clickByWebelement(CREATE_ACCOUNT_BUTTON, "Clicking on create account button");
        timeOut(3000);
    }

    public void userSignedUp() {
        try {
            timeOut(5000);
            webdriverWaitElementToBeClickable(USER_CREATED);
            String signedIn = getText(USER_CREATED);
            Assert.assertEquals(signedIn, "Hey!");
            Allure.addAttachment("userSignedUp", "User has successfully signed up.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("userSignedUp - Failure", "Assertion failed: User NOT successfully signed up." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void clickSignOutButton() {
        webdriverWaitElementToBeVisible(SIGN_OUT_BUTTON);
        timeOut(2000);
        clickByWebelement(SIGN_OUT_BUTTON, "Clicked Sign Out button");
    }

    public void userSignedOut() {
        try {
            timeOut(5000);
            String signedOut = getText(USER_CREATED);
            Assert.assertEquals(signedOut, "Sign In / Enroll");
            Allure.addAttachment("userSignedOut", "User is signed out.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("userSignedOut - Failure", "Assertion failed: User is NOT signed out." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }
}


