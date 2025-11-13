package web.pageobjects.sompages;

import genericwrappers.GenericWrapper;
import io.qameta.allure.Allure;
import org.aspectj.bridge.ISourceLocation;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SOMHomePage extends GenericWrapper {

    SoftAssert softAssert = new SoftAssert();

    public SOMHomePage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    @FindBy(xpath = "//span[contains(text(),'Customer Pickup Status Banners')]")
    WebElement HOME_DASHBOARD_ELEMENT;

    @FindBy(xpath = "//span[text()='Customer Pickup Status Banners']/ parent::div// a[text()='Advanced Search']")
    WebElement ADVANCE_SEARCH_LINK;

    @FindBy(xpath = "//div[@class='dijitReset dijitInline idxRadioButtonSetItem']//label[text()='All']")
    WebElement ALL_RADIOBUTTON;

    @FindBy(xpath = "//div[@class='scLoadingIcon']")
    WebElement PAGE_LOADING_SYMBOL;

    private WebElement BANNER_NAME(String orderStatus) {
        String xpath = "(//div[contains(text(),'" + orderStatus + "')])|(//span[contains(text(),'" + orderStatus + "')])";
        return driver.findElement(By.xpath(xpath));
    }

    private WebElement BANNER_NAME1(String orderStatus) {
        String xpath = "(//span[contains(text(),'" + orderStatus + "')])[2]";
        return driver.findElement(By.xpath(xpath));
    }

    @FindBy(xpath = "(//span[@uid='extn_ShipToStore']//span[@data-dojo-attach-point='titleNode,focusNode'])[2]")
    WebElement SHIP_TO_STORE;

    @FindBy(xpath = "//span[text()='Close']")
    WebElement CLOSE_BUTTON;


    public void verifyHomeDashboard() {
        verifyPageLoad();
        try {
            webdriverWaitElementToBeVisible(HOME_DASHBOARD_ELEMENT);
            Assert.assertTrue(checkIsDisplayed(HOME_DASHBOARD_ELEMENT));
            Allure.addAttachment("verifyHomeDashboard", "User is on Home Page as expected");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyHomeDashboard - Failure", "Assertion failed: User is NOT on Home Page as expected" + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifyPageLoad() {
        webdriverWaitElementNotToBeVisible(PAGE_LOADING_SYMBOL);
    }

    public void clickOnAdvanceSearch() {
        verifyPageLoad();
        clickByWebelement(ADVANCE_SEARCH_LINK, "Navigating to advance search page");
        timeOut(5000);
    }

    public int bannerOrderStatus(String orderStatus) {
        int orderCount = 0;
        String text;
        try {
            timeOut(5000);
            verifyPageLoad();
            text = getText(BANNER_NAME(orderStatus));
            Pattern pattern = Pattern.compile("\\((\\d+)\\)");
            Matcher matcher = pattern.matcher(text);

            if (matcher.find()) {
                String orderNo = matcher.group(1);
                 orderCount = Integer.parseInt(orderNo);
            } else {
                Reporter.log("No number found within brackets.");
            }
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyHomeDashboard - Failure", "Assertion failed: User is NOT on Home Page as expected" + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
        return orderCount;
    }

    public int bannerOrderStatusIndex(String orderStatus) {
        int orderCount = 0;
        String text;
        try {
            verifyPageLoad();
            text = getText(BANNER_NAME1(orderStatus));
            Pattern pattern = Pattern.compile("\\((\\d+)\\)");
            Matcher matcher = pattern.matcher(text);

            if (matcher.find()) {
                String orderNo = matcher.group(1);
                orderCount = Integer.parseInt(orderNo);
            } else {
                Reporter.log("No number found within brackets.");
            }
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyHomeDashboard - Failure", "Assertion failed: User is NOT on Home Page as expected" + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
        return orderCount;
    }

    public void clickBannerOrderStatus(String orderStatus) {
        try {
            verifyPageLoad();
            clickByWebelement(BANNER_NAME(orderStatus), "Navigating to OrderStatus");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyHomeDashboard - Failure", "Assertion failed: User is NOT on Home Page as expected" + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void clickBannerOrderStatusIndex(String orderStatus) {
        try {
            verifyPageLoad();
            clickByWebelement(BANNER_NAME1(orderStatus), "Navigating to OrderStatus");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyHomeDashboard - Failure", "Assertion failed: User is NOT on Home Page as expected" + e.getMessage());
            addScreenshotToAllureReport();
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public int ShipToStoreCount() {
        verifyPageLoad();
        String text1 = getText(SHIP_TO_STORE);
        int orderCount =0;
        String[] words = text1.split(" ");
        String lastShipped = "";
        String lastDelivered = "";
        for (String word : words) {
            if (word.contains("Delivered")) {
                lastDelivered = word;
            }
        }
        for (String word : words) {
            if (word.startsWith("Shipped")) {
                lastShipped = word;
            }
        }
        Pattern pattern = Pattern.compile("\\((\\d+)\\)");
        Matcher matcher = pattern.matcher(lastShipped);
        Pattern pattern1 = Pattern.compile("\\((\\d+)\\)");
        Matcher matcher1 = pattern1.matcher(lastDelivered);
        int ShippedCount = 0;
        if (matcher.find()) {
            String orderNo = matcher.group(1);
            ShippedCount = Integer.parseInt(orderNo);
        } else {
            Reporter.log("No Shipped number found within brackets.");
        }
        int orderDeliveredCount = 0;
        if (matcher1.find()) {
            String orderDeliveredNo = matcher1.group(1);
            orderDeliveredCount = Integer.parseInt(orderDeliveredNo);
            orderCount = ShippedCount + orderDeliveredCount;
        } else {
            Reporter.log("No Delivered number found within brackets.");
        }
        return orderCount;
    }

    public void clickShipToStore() {
        clickByWebelement(SHIP_TO_STORE, "click the Ship to store banner");
    }

    public void clickCloseButton() {
        timeOut(5000);
        scrollToElement(CLOSE_BUTTON);
        clickByWebelement(CLOSE_BUTTON, "click the Close Button");
    }

}
