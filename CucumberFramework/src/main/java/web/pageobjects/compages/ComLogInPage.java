package web.pageobjects.compages;

import genericwrappers.GenericWrapper;
import helperfunctions.EncryptAndDecrypt;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import webutils.LoadProperties;

import java.awt.*;
import java.awt.event.KeyEvent;

import static azurevault.vaultdata.getVaultData;

public class ComLogInPage extends GenericWrapper {

    public ComLogInPage(WebDriver driver){
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "idx_form_TextBox_0")
    WebElement USERNAME ;

    @FindBy(id = "loginPassword")
    WebElement PASSWORD ;

    @FindBy(id = "dijit_form_Button_0_label")
    WebElement LOGIN ;

    @FindBy(xpath = "//button[@id='details-button']")
    WebElement ADVANCE_BUTTON;

    @FindBy(xpath = "//a[@id='proceed-link']")
    WebElement PROCEED_UNSAFE_LINK;

    /*_______________________________ FUNCTIONS _______________________________________________*/

    /**
     * This function helps to launch COM app and closes the cert popup using multiple threads
     */
    public void launch_com_application() {
        Thread genericThread = new Thread(() -> {
            try {
                Thread.sleep(3000);
                Robot robot = new Robot();
                robot.keyPress(KeyEvent.VK_ENTER);
                robot.keyRelease(KeyEvent.VK_ENTER);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        Thread driverThread = new Thread(() -> driver.get(LoadProperties.prop.getProperty("web.com.url")));
        driverThread.start();
        genericThread.start();

        try {
            driverThread.join();
            genericThread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void enterUserName(){
        enterByWebelement(USERNAME, getVaultData("COM-userName"), "Entering the user name");
    }

    public void enterUserPassword(){
        enterByWebelement(PASSWORD, getVaultData("COM-password"), "Entering the password");
    }

    public void clickLoginButton(){
        clickByWebelement(LOGIN, "Clicking login button");
    }

    public void proceedUnsafeLink(){
        timeOut(5000);
        if(checkIsDisplayed(ADVANCE_BUTTON)){
            clickByJavascript(ADVANCE_BUTTON,"Clicking on Advance Link to Proceed unsafe URL");
            clickByJavascript(PROCEED_UNSAFE_LINK,"Click on Continue link for further step");
        }
    }
}

