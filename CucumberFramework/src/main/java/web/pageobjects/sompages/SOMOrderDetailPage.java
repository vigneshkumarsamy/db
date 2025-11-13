package web.pageobjects.sompages;

import genericwrappers.GenericWrapper;
import io.qameta.allure.Allure;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.Iterator;
import java.util.Set;

public class SOMOrderDetailPage extends GenericWrapper {
    SoftAssert softAssert = new SoftAssert();

    public SOMOrderDetailPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "(//span[text()='Pick All'])[1]")
    WebElement PICK_ALL_BUTTON;

    @FindBy(xpath = "(//span[text()='Yes'])[1]")
    WebElement YES_BUTTON;

    @FindBy(xpath = "(//span[text()='Finish Pick'])[1]")
    WebElement FINISH_PICK;

    @FindBy(xpath = "(//div[@id='wsc_components_shipment_summary_ShipmentRT_0']//a[text()='Cancel Entire Order'])[1]")
    WebElement CANCEL_ENTIRE_ORDER;

    @FindBy(xpath = "//div[@uid='cancellationReasonCode']//input[@class='dijitReset dijitInputInner']")
    WebElement CANCEL_INPUT;

    @FindBy(xpath = "//span[text()='Inventory Not Found']")
    WebElement INVENTORY_NOT_FOUND;

    @FindBy(xpath = "//span[text()='Ok']")
    WebElement CANCELLATION_OK_BUTTON;

    @FindBy(xpath = "//span[@uid='extn_shipmentDesc_L' and text()='Cancelled']")
    WebElement CANCELLATION_VERIFICATION;

    @FindBy(xpath = "//a[text()='Record Shortage']")
    WebElement RECORD_SHORTAGE;

    @FindBy(xpath = "(//div[@class='dijitDialogPaneContent dijitDialogSingleChild']//input[contains(@id,'idx_form_FilteringSelect')])[2]")
    WebElement CANCELLATION_REASON;

    @FindBy(xpath = "(//span[@uid='Popup_btnNext']//span[text()='Apply'])[2]")
    WebElement APPLY_BUTTON;

    @FindBy(xpath = "//span[text()='OK']")
    WebElement OK_BUTTON;

    @FindBy(xpath = "(//a[text()='Reprint Acknowledgement'])[2]")
    WebElement PRINT_ACKNOWLEDGEMENT_LINK;

    public void clickPickAll() {
        timeOut(2000);
        webdriverWaitElementToBeVisible(PICK_ALL_BUTTON);
        clickByWebelement(PICK_ALL_BUTTON, "Clicking on Pick All button on order details page");
    }

    public void clickYesButton() {
        webdriverWaitElementToBeVisible(YES_BUTTON);
        clickByWebelement(YES_BUTTON, "Clicking on Yes");
    }

    public void clickFinishPick() {
        webdriverWaitElementToBeVisible(FINISH_PICK);
        clickByWebelement(FINISH_PICK, "Clicking on Finish Pick button");
    }

   /* public void selectCustomerPickUp(){
        webdriverWaitElementToBeVisible(START_CUSTOMER_PICKUP);
        clickByWebelement(START_CUSTOMER_PICKUP,"Clicking on Start Customer PickUp button");
    }*/

    public void clickOnCancelEntireOrder() {
        timeOut(5000);
        webdriverWaitElementToBeVisible(CANCEL_ENTIRE_ORDER);
        clickByWebelement(CANCEL_ENTIRE_ORDER, "Clicking on Start Customer PickUp button");
    }

    public void enterCancelReason() {
        webdriverWaitElementToBeVisible(CANCEL_INPUT);
        enterByWebelement(CANCEL_INPUT, "Customer Called to Cancel", "Cancel massege");
        CANCEL_INPUT.sendKeys(Keys.ENTER);
    }

    public void clickInventoryNotFoundOption() {
        timeOut(2000);
        webdriverWaitElementToBeVisible(INVENTORY_NOT_FOUND);
        clickByWebelement(INVENTORY_NOT_FOUND, "Clicking on Inventory Not Found Option");
    }

    public void clickOKOnCancellationConfirmation() {
        timeOut(2000);
        webdriverWaitElementToBeVisible(CANCELLATION_OK_BUTTON);
        clickByWebelement(CANCELLATION_OK_BUTTON, "Clicking on cancellation OK button");
    }

    public void cancellationVerification() {
        try {
            webdriverWaitElementToBeVisible(CANCELLATION_VERIFICATION);
            Assert.assertTrue(checkIsDisplayed(CANCELLATION_VERIFICATION));
            Allure.addAttachment("cancellationVerification", "Cancellation message is there");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("cancellationVerification - Failure", "Assertion failed: Cancellation message is not available, " + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void clickRecordShortage() {
        timeOut(3000);
        webdriverWaitElementToBeVisible(RECORD_SHORTAGE);
        clickByWebelement(RECORD_SHORTAGE, "Clicking on Record Shortage button button");
    }

    public void enterCancellationReason() {
        webdriverWaitElementToBeVisible(CANCELLATION_REASON);
        enterByWebelement(CANCELLATION_REASON, "Customer Called to Cancel", "");
        clickByWebelement(APPLY_BUTTON, "Clicked on Apply button");
        webdriverWaitElementToBeVisible(OK_BUTTON);
        clickByWebelement(OK_BUTTON, "Clicked on OK button");
    }

    public void verifyPrintWindow() {
        timeOut(10000);
        int numberOfWindows = driver.getWindowHandles().size();
        if (numberOfWindows == 2) {
            Reporter.log("PrintWindow is display as expected");
            Allure.addAttachment("verifyPrintWindow", "PrintWindow is display as expected after clicking on Print link");
        } else {
            Reporter.log("PrintWindow is NOT display as expected");
            Allure.addAttachment("verifyPrintWindow", "PrintWindow is NOT display as expected after clicking on Print link");
            throw new NoSuchWindowException("No Such window present as expected");
        }
    }

    public void clickOnPrintAcknowledgement() {
        webdriverWaitElementToBeVisible(PRINT_ACKNOWLEDGEMENT_LINK);
        clickByWebelement(PRINT_ACKNOWLEDGEMENT_LINK, "Clicking on Print Acknowledgement link on the UI");
    }

    public void closePrintWindow() throws AWTException {
        timeOut(5000);
        try {
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_TAB);
            robot.keyRelease(KeyEvent.VK_TAB);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        } catch (AWTException e) {
            String parentWindow = driver.getWindowHandle();
            timeOut(8000);
            Set<String> windowHandles = driver.getWindowHandles();
            if (!windowHandles.isEmpty()) {
                Iterator<String> I1 = windowHandles.iterator();
                while (I1.hasNext()) {
                    String child_window = I1.next();
                    if (!parentWindow.equals(child_window)) {
                        driver.switchTo().window(child_window);
                    }
                }
                WebElement element = driver.findElement(By.xpath("//print-preview-app")).getShadowRoot().
                        findElement(By.cssSelector("print-preview-sidebar#sidebar")).getShadowRoot().
                        findElement(By.cssSelector("print-preview-button-strip")).getShadowRoot().
                        findElement(By.cssSelector("cr-button.cancel-button"));
                element.click();
                driver.switchTo().window(parentWindow);
                Allure.step("Print window is closed");

            }
        }
    }
}

