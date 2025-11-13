package web.pageobjects.compages;

import genericwrappers.GenericWrapper;
import io.qameta.allure.Allure;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ComOrderSummaryPage extends GenericWrapper {
    public ComOrderSummaryPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    static String orderNumber;

    @FindBy(xpath = "//span[contains(text(),'Order Summary')]")
    WebElement ORDER_SUMMARY_TITLE;

    @FindBy(xpath = "//span[@uid='lblOrderNo']")
    WebElement ORDER_NUMBER;

    @FindBy(xpath = "(//span[@uid='lblDayPhone'])[1]")
    WebElement PHONE_NUMBER;

    public void verifyOrderSummaryPageIsDisplayed() {
        if (!waitUntil(() -> getText(ORDER_SUMMARY_TITLE).trim().equalsIgnoreCase("Order Summary"))) {
            addScreenshotToAllureReport();
            Assert.fail("ORDER SUMMARY page is not displayed!");
        }
    }

    public void captureOrderNumber() {
        webdriverWaitElementToBeVisible(ORDER_NUMBER);
        orderNumber = getText(ORDER_NUMBER);
    }

    public void verifyOrderNumber() {
        webdriverWaitElementToBeVisible(ORDER_NUMBER);
        String number = getText(ORDER_NUMBER);
        try {
            Assert.assertEquals(orderNumber, number);
            Allure.addAttachment("verifyOrderNumber", "Order Number is Matched as expected");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyOrderNumber - FAILURE", "Order Number is NOT Matched as expected");
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifyPhoneNumber(String phone) {
        webdriverWaitElementToBeVisible(PHONE_NUMBER);
        String number = getText(PHONE_NUMBER);
        try {
            Assert.assertEquals(phone, number);
            Allure.addAttachment("verifyPhoneNumber", "Phone Number is Matched as expected");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyPhoneNumber - FAILURE", "Phone Number is NOT Matched as expected");
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }
}
