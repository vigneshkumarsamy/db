package genericwrappers;

import allurereportGeneration.allureReportGeneration;
import io.qameta.allure.Allure;
import io.qameta.allure.model.Status;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;
import org.testng.log4testng.Logger;
import reports.ReportManager;
import webutils.LoadProperties;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;

import static database.DBC.getValueFromDatabase;

public class GenericWrapper extends ReportManager implements Wrapper {

    public static Properties prop;
    public static allureReportGeneration allure = new allureReportGeneration();

    private static final Logger log = Logger.getLogger(GenericWrapper.class);

    protected WebDriver driver;

    public GenericWrapper(WebDriver driver) {
        this.driver = driver;
    }

    SoftAssert softAssert = new SoftAssert();

    public void validationWithDatabase(Map<String, String> dataDictionary, String expectedValue) {

        String sqlQuery = getSqlQuery(dataDictionary);
        if (sqlQuery != null) {
            String valueFromDatabase = getValueFromDatabase(sqlQuery);

            System.out.println("Actual Value form database: " + valueFromDatabase); // Debugging print statement
            System.out.println("Actual and Expected Values are Not Matching: Expected  value to be " + expectedValue + ", and Actual value is " + valueFromDatabase);
            Allure.addAttachment("Resulttest: ", "Actual and Expected Values are Not Matching: Expected  value to be " + expectedValue + ", and Actual value is " + valueFromDatabase);
            assert valueFromDatabase.equals(expectedValue);
        } else {
            throw new RuntimeException("SQL query not found in data dictionary.");
        }
    }

    /*
     * Retrieves the SQL query from the data dictionary.
     * @param dataDictionary A map containing key-value pairs, including the SQL query.
     * @return The SQL query string, or null if not found.
     */
    public String getSqlQuery(Map<String, String> dataDictionary) {
        for (Map.Entry<String, String> entry : dataDictionary.entrySet()) {
            if (entry.getKey().toLowerCase().contains("sqlquery")) {
                return entry.getValue();
            }
        }
        return null;
    }

    /**
     * This method is to get text for the mentioned element
     *
     * @param element the web element for which we need to get the text
     */
    public String getText(WebElement element) {
        String text = "";
        try {
            text = element.getText();
            logReport("Successfully retrieved text from the element", "PASS");
        } catch (Exception e) {
            logReport("Failed to get text of the element: " + e.getMessage(), "FAIL");
            e.printStackTrace();
        }
        return text;
    }

    /**
     * This method is to get text for the mentioned element
     *
     * @param element the web element for which we need to get the text
     */
    public void scrollToElement(WebElement element) {
        String elementText = null;
        try {
            elementText = element.toString();
            Actions actions = new Actions(driver);
            // Scroll to the WebElement
            actions.moveToElement(element).perform();

            System.out.println("Scrolled to the element successfully: " + elementText);
        } catch (Exception e) {
            addScreenshotToAllureReport();
            System.out.println("Failed to scroll to the element: " + elementText);
            e.printStackTrace();
        }
    }

    /**
     * This method is to get text for the mentioned element
     *
     * @param element the web element for which we need to get the text
     */
    public void scrollIntoViewByElement(WebElement element) {
        String elementText = null;
        try {
            elementText = element.toString();
            JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
            jsExecutor.executeScript("arguments[0].scrollIntoView({ behavior: 'smooth', block: 'center' });", element);
            System.out.println("Scrolled to the element successfully: " + elementText);
        } catch (Exception e) {
            addScreenshotToAllureReport();
            System.out.println("Failed to scroll to the element: " + elementText);
            e.printStackTrace();
        }
    }

    /**
     * This method is to Scroll to specific element
     *
     * @param element the web element for which we need to scroll
     */
    public void scrollToElementUsingAction(WebElement element) {

        String elementText = null;
        try {
            elementText = element.toString();
            Actions actions = new Actions(driver);
            // Scroll to the WebElement
            actions.moveToElement(element).perform();
            System.out.println("Scrolled to the element successfully: " + elementText);
        } catch (Exception e) {
            addScreenshotToAllureReport();
            System.out.println("Failed to scroll to the element: " + elementText);
            e.printStackTrace();
        }
    }

    /**
     * This method is to Scroll to specific element
     *
     * @param element the web element for which we need to scroll
     */
    public void scrollToElementUsingJS(WebElement element) {

        String elementText = null;
        try {
            elementText = element.toString();
            JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
            jsExecutor.executeScript("arguments[0].scrollIntoView(true);", element);
            System.out.println("Scrolled to the element successfully: " + elementText);
        } catch (Exception e) {
            addScreenshotToAllureReport();
            System.out.println("Failed to scroll to the element: " + elementText);
            e.printStackTrace();
        }
    }

    /**
     * This method is to click on the web element
     *
     * @param element           the web element which need to be clicked on
     * @param CustomDescription short description about the element
     */
    public void clickByWebelement(WebElement element, String CustomDescription) {
        String elementText = element.toString();
        try {
            webdriverWaitElementToBeVisible(element);
            webdriverWaitElementToBeClickable(element);
            element.click();
            Allure.step(CustomDescription);
            logReport("The element with the name " + elementText + " is entered with successfully", "PASS");
        } catch (NoSuchElementException e) {
            addScreenshotToAllureReport();
            logAndFail("NoSuchElementException", e);
            allure.logFailure(CustomDescription, e);
            logReport("The element with the name " + elementText + " is entered is not available in DOM", "FAIL");
        } catch (ElementNotInteractableException e) {
            addScreenshotToAllureReport();
            logAndFail("ElementNotInteractableException", e);
            allure.logFailure(CustomDescription, e);
            logReport("The element with the name " + elementText + " is not intractable", "FAIL");
        } catch (StaleElementReferenceException e) {
            addScreenshotToAllureReport();
            logAndFail("StaleElementReferenceException", e);
            allure.logFailure(CustomDescription, e);
            logReport("The element with the name " + elementText + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            addScreenshotToAllureReport();
            logAndFail("WebDriverException", e);
            allure.logFailure(CustomDescription, e);
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }


    public void clickElementWithFluentWait(WebElement element, String CustomDescription) {
        String elementText = element.toString();
        int timeout = Integer.parseInt(LoadProperties.prop.getProperty("explicitTimeOut1"));
        FluentWait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeout))
                .pollingEvery(Duration.ofSeconds(2))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .ignoring(ElementClickInterceptedException.class);
        try {
            wait.until(new Function<WebDriver, Boolean>() {
                public Boolean apply(WebDriver driver) {
                    try {
                        // Re-fetch the element if it becomes stale
                        element.click();
                        return true;
                    } catch (StaleElementReferenceException e) {
                        System.out.println("Element became stale. Retrying...");
                        return false;
                    } catch (ElementClickInterceptedException e) {
                        System.out.println("Element click intercepted. Retrying...");
                        return false;
                    }
                }
            });
            Allure.step(CustomDescription);
            System.out.println("The element with name " + elementText + " is entered successfully");
            logReport("The element with the name " + elementText + " is entered with successfully", "PASS");
        } catch (NoSuchElementException e) {
            allure.logFailure(CustomDescription, e);
            logReport("The element with the name " + elementText + " is entered is not available in DOM", "FAIL");
            throw e;
        } catch (ElementNotInteractableException e) {
            allure.logFailure(CustomDescription, e);
            logReport("The element with the name " + elementText + " is not intractable", "FAIL");
            throw e;
        } catch (StaleElementReferenceException e) {
            allure.logFailure(CustomDescription, e);
            logReport("The element with the name " + elementText + " is not stable", "FAIL");
            throw e;
        } catch (WebDriverException e) {
            allure.logFailure(CustomDescription, e);
            logReport("The browser got closed due to unknown error", "FAIL");
            throw e;
        }

    }

    public void clickByJavascript(WebElement element, String customDescription) {
        String elementText = null;
        try {
            timeOut(2000);
            // Wait until element is visible and clickable
            webdriverWaitElementToBeVisible(element);
            webdriverWaitElementToBeClickable(element);
            elementText = element.toString();
            // Perform the click using JavaScript
            JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
            jsExecutor.executeScript("arguments[0].click();", element);

            // Log success
            Allure.step(customDescription);
            System.out.println("The element with name " + elementText + " was clicked successfully using JavaScript");
            logReport("The element with name " + elementText + " was clicked successfully using JavaScript", "PASS");

        } catch (NoSuchElementException e) {
            addScreenshotToAllureReport();
            allure.logFailure(customDescription, e);
            logReport("The element with the name " + elementText + " is not available in DOM", "FAIL");
            throw e;
        } catch (ElementNotInteractableException e) {
            addScreenshotToAllureReport();
            allure.logFailure(customDescription, e);
            logReport("The element with the name " + elementText + " is not interactable", "FAIL");
            throw e;
        } catch (StaleElementReferenceException e) {
            addScreenshotToAllureReport();
            allure.logFailure(customDescription, e);
            logReport("The element with the name " + elementText + " is not stable", "FAIL");
            throw e;

        } catch (WebDriverException e) {
            allure.logFailure(customDescription, e);
            logReport("The browser closed due to an unknown error", "FAIL");
            throw e;
        }
    }


    /**
     * This method is to click on the web element
     *
     * @param element           the web element where data need to be entered
     * @param data              data what need to be entered
     * @param CustomDescription short description about what data is being entered
     */
    public void enterByWebelement(WebElement element, String data, String CustomDescription) {
        timeOut(2000);
        String elementText = null;
        try {
            webdriverWaitElementToBeVisible(element);
            webdriverWaitElementToBeClickable(element);
            elementText = element.toString();
            element.clear();
            element.sendKeys(data);
            Allure.step(CustomDescription);
            logReport("The element with id " + elementText + " is entered with " + data + " successfully", "PASS");
        } catch (NoSuchElementException e) {
            addScreenshotToAllureReport();
            allure.logFailure(CustomDescription, e);
            logReport("The element with id " + elementText + " is entered is not available in DOM", "FAIL");
            throw e;
        } catch (ElementNotInteractableException e) {
            addScreenshotToAllureReport();
            allure.logFailure(CustomDescription, e);
            logReport("The element with id " + elementText + " is not intractable", "FAIL");
            throw e;
        } catch (StaleElementReferenceException e) {
            addScreenshotToAllureReport();
            allure.logFailure(CustomDescription, e);
            logReport("The element with id " + elementText + " is not stable", "FAIL");
            throw e;
        } catch (WebDriverException e) {
            addScreenshotToAllureReport();
            allure.logFailure(CustomDescription, e);
            logReport("The browser got closed due to unknown error", "FAIL");
            throw e;
        }
    }

    public void switchToIframeByWebElement(WebElement element) {
        String elementText = null;
        try {
//            webdriverWaitElementToBeVisible(element);
//            webdriverWaitElementToBeClickable(element);
            elementText = element.toString();
            driver.switchTo().frame(element);
        } catch (NoSuchFrameException e) {
            logReport("The element with id " + elementText + " is entered is not available in DOM", "FAIL");
        }
    }

    public void switchToMainWindow() {
        try {
            driver.switchTo().defaultContent();
        } catch (NoSuchFrameException e) {
            logReport("The control switched back to the main window", "FAIL");
        }
    }

    public void closePopupIfPresent(WebElement iFrameElement, WebElement insideIframeElement) {
        try {
            if (iFrameElement.isDisplayed() || iFrameElement.isEnabled()) {
                switchToIframeByWebElement(iFrameElement);
                clickElementWithFluentWait(insideIframeElement, "Closing the Iframe pop-up");
                switchToMainWindow();
            }
        } catch (NoSuchElementException e) {
            // Popup not present, do nothing
        }
    }

    public void waitForPopupAndCloseIfPresent(WebElement iFrameElement, WebElement element2) {
        try {
            timeOut(30000);
            closePopupIfPresent(iFrameElement, element2);
        } catch (TimeoutException e) {
            // Popup not present within timeout, do nothing
        }
    }

    public boolean checkIsDisplayed(WebElement element) {
        timeOut(5000);
        boolean status = false;
        String elementText = null;
        try {
            elementText = element.toString();
            element.isDisplayed();
            status = true;
        } catch (NoSuchElementException e) {
            logReport("The element " + elementText + " is entered is not available in DOM", "FAIL");
        } catch (TimeoutException e) {
            logReport("The element " + elementText + " is entered is not available in DOM", "FAIL");
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    public void enterById(String idValue, String data) {
        try {
            driver.findElement(By.xpath(idValue)).sendKeys(data);
//            driver.findElementById(idValue).sendKeys(data);
            logReport("The element with id " + idValue + " is entered with " + data + " successfully", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with id " + idValue + " is entered is not available in DOM", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element with id " + idValue + " is not intractable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element with id " + idValue + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }

    public void enterByName(String nameValue, String data) {
        try {
//            driver.findElement(By.xpath(idValue)).sendKeys(data);
            driver.findElement(By.name(nameValue)).sendKeys(data);
            //System.out.println("The element with name " + nameValue + " is entered with " + data + " successfully");
//            ReportManager.test.pass(message);

            logReport("The element with the name " + nameValue + " is entered with " + data + " successfully", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with the name " + nameValue + " is entered is not available in DOM", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element with the name " + nameValue + " is not intractable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element with the name " + nameValue + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }

    //  driver.findElement(By.xpath(prop.getProperty("HomePage.googlesearch.Xpath"))).sendKeys(keys.ENTER);

    public void sendEnter(String locator) {
        driver.findElement(By.xpath(prop.getProperty("HomePage.googlesearch.Xpath"))).sendKeys(Keys.ENTER);
    }

    public void enterByXpath(String xpathValue, String data) {

        try {
            driver.findElement((By.xpath(xpathValue))).clear();
            driver.findElement(By.xpath(xpathValue)).sendKeys(data);
//            logReport("The element with the xpath" + xpathValue + "entered the data" + data + " successfully", "PASS");
            logReport("PASS", "The element with the xpath" + xpathValue + "entered the data" + data + " successfully");
        } catch (NoSuchElementException e) {
            logReport("FAIL", "The element with the xpath " + xpathValue + " is not available in DOM");
        } catch (ElementNotInteractableException e) {
            logReport("FAIL", "The element with the xpath " + xpathValue + " is not intractable");
        } catch (StaleElementReferenceException e) {
            logReport("FAIL", "The element with the xpath " + xpathValue + " is not stable");
        } catch (WebDriverException e) {
            logReport("FAIL", "The browser got closed due to unknown error");

        }

    }

    // To Select values from drop down

    public void selectVisibileTextById(String id, String value) {

        try {
            WebElement visiblebytext = driver.findElement(By.id(id));
            Select drpdwn1 = new Select(visiblebytext);
            drpdwn1.selectByVisibleText(value);
            logReport("The element selected by " + id + " with the value of visible text " + value + " successfully.", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element selected by " + id + " with the value of visible text " + value + "is not available in DOM", "FAIL");
        } catch (ElementClickInterceptedException e) {
            logReport("The element selected by " + id + " with the value of visible text" + value + " is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element selected by " + id + " with the value of visible text" + value + " is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element selected by " + id + " with the value of visible text " + value + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
    }

    public void clickElementsByXpath(String xpathVal) {
        try {
            Thread.sleep(5000);
            List<WebElement> elementName = driver.findElements(By.xpath(xpathVal));
            for (int i = 0; i < elementName.size(); i++) {
                elementName.get(i).click();
                logReport("PASS", "The element is clicked by " + xpathVal + " successfully ");
            }
        } catch (NoSuchElementException e) {
            logReport("FAIL", "The element with " + xpathVal + " is not available in DOM");
        } catch (StaleElementReferenceException e) {
            logReport("FAIL", "The element with " + xpathVal + " is not stable");
        } catch (WebDriverException e) {
            logReport("FAIL", "The browser got closed due to unknown error");

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void selectVisibileTextByName(String name, String value) {

        try {
            WebElement visiblebytext = driver.findElement(By.name(name));
            Select drpdwn1 = new Select(visiblebytext);
            drpdwn1.selectByVisibleText(value);
            logReport("The element selected by " + name + " with the value of visible text " + value + " successfully.", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element selected by " + name + " with the value of visible text " + value + "is not available in DOM", "FAIL");
        } catch (ElementClickInterceptedException e) {
            logReport("The element selected by " + name + " with the value of visible text" + value + " is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element selected by " + name + " with the value of visible text" + value + " is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element selected by " + name + " with the value of visible text " + value + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }

    public void selectVisibileTextByXPath(String xpathVal, String value) {
        try {
            WebElement visiblebytext = driver.findElement(By.xpath(xpathVal));
            Select drpdwn1 = new Select(visiblebytext);
            drpdwn1.selectByVisibleText(value);
            //System.out.println("The element selected by " + xpathVal + " with the value of visible text " + value + " successfully.");
            logReport("The element selected by " + xpathVal + " with the value of visible text " + value + " successfully.", "PASS");

        } catch (NoSuchElementException e) {
            logReport("The element selected by " + xpathVal + " with the value of visible text " + value + "is not available in DOM", "FAIL");
        } catch (ElementClickInterceptedException e) {
            logReport("The element selected by " + xpathVal + " with the value of visible text" + value + " is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element selected by " + xpathVal + " with the value of visible text" + value + " is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element selected by " + xpathVal + " with the value of visible text " + value + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }


    public void selectVisibileTextByWebElement(WebElement element, String value) {

        String elementText = null;
        try {
            webdriverWaitElementToBeVisible(element);
            elementText = element.toString();
            Select drpdwn1 = new Select(element);
            drpdwn1.selectByVisibleText(value);
            logReport("The element selected by " + elementText + " with the value of visible text " + value + " successfully.", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element selected by " + elementText + " with the value of visible text " + value + "is not available in DOM", "FAIL");
        } catch (ElementClickInterceptedException e) {
            logReport("The element selected by " + elementText + " with the value of visible text" + value + " is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element selected by " + elementText + " with the value of visible text" + value + " is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element selected by " + elementText + " with the value of visible text " + value + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }

    public void selectByValueByWebElement(WebElement element, String value) {

        String elementText = null;
        try {
            webdriverWaitElementToBeVisible(element);
            elementText = element.toString();
            Select drpdwn1 = new Select(element);
            drpdwn1.selectByValue(value);
            //System.out.println("The element selected by " + xpathVal + " with the value of visible text " + value + " successfully.");
            logReport("The element selected by " + elementText + " with the value of visible text " + value + " successfully.", "PASS");

        } catch (NoSuchElementException e) {
            logReport("The element selected by " + elementText + " with the value of visible text " + value + "is not available in DOM", "FAIL");
        } catch (ElementClickInterceptedException e) {
            logReport("The element selected by " + elementText + " with the value of visible text" + value + " is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element selected by " + elementText + " with the value of visible text" + value + " is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element selected by " + elementText + " with the value of visible text " + value + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }

    public void selectIndexById(String id, int value) {

        try {
            WebElement selectbyindex = driver.findElement(By.id(id));
            Select drpdwn = new Select(selectbyindex);
            drpdwn.selectByIndex(value);
            logReport("The element is selected by " + id + " with the " + value + " successfully.", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with " + value + " is not available in DOM", "FAIL");
        } catch (ElementClickInterceptedException e) {
            logReport("The element with " + value + " is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element with " + value + " is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element with " + value + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }

    public void selectIndexByName(String name, int value) {

        try {
            WebElement selectbyindex = driver.findElement(By.name(name));
            Select drpdwn = new Select(selectbyindex);
            drpdwn.selectByIndex(value);
            logReport("The element is selected by " + name + " with the " + value + " successfully.", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with " + value + " is not available in DOM", "FAIL");
        } catch (ElementClickInterceptedException e) {
            logReport("The element with " + value + " is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element with " + value + " is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element with " + value + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }

    public void selectIndexByXPath(String xpathVal, int value) {

        try {
            WebElement selectbyindex = driver.findElement(By.xpath(xpathVal));
            Select drpdwn = new Select(selectbyindex);
            drpdwn.selectByIndex(value);
            logReport("The element is selected by " + xpathVal + " with the " + value + " successfully.", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with " + value + " is not available in DOM", "FAIL");
        } catch (ElementClickInterceptedException e) {
            logReport("The element with " + value + " is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element with " + value + " is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element with " + value + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }

    public void selectValueById(String id, int value) {

        try {
            WebElement selectbyvalue = driver.findElement(By.id(id));
            Select drpdwn = new Select(selectbyvalue);
            drpdwn.selectByIndex(value);
            logReport("The element is selected by " + id + " with the " + value + " successfully.", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with " + value + " is not available in DOM", "FAIL");
        } catch (ElementClickInterceptedException e) {
            logReport("The element with " + value + " is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element with " + value + " is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element with " + value + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }

    public void selectValueByName(String name, int value) {

        try {
            WebElement selectbyvalue = driver.findElement(By.name(name));
            Select drpdwn = new Select(selectbyvalue);
            drpdwn.selectByIndex(value);
            logReport("The element is selected by " + name + " with the " + value + " successfully.", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with " + value + " is not available in DOM", "FAIL");
        } catch (ElementClickInterceptedException e) {
            logReport("The element with " + value + " is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element with " + value + " is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element with " + value + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }

    public void selectValueByXPath(String xpathVal, int value) {
        try {
            WebElement selectbyvalue = driver.findElement(By.xpath(xpathVal));
            Select drpdwn = new Select(selectbyvalue);
            drpdwn.selectByIndex(value);
            logReport("The element is selected by " + xpathVal + " with the " + value + " successfully.", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with " + value + " is not available in DOM", "FAIL");
        } catch (ElementClickInterceptedException e) {
            logReport("The element with " + value + " is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element with " + value + " is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element with " + value + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }

    public String takeSnapshot() {
        // Convert driver to TakesScreenshot
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        long snapNumber = (long) (Math.floor(Math.random() * 100000000) + 100000);

        // Capture screenshot as file
        File srcFile = screenshot.getScreenshotAs(OutputType.FILE);

        // Define destination file path
        String destFilePath = "D:\\framework\\QE_CoreAutomationFramework\\src\\test\\resources\\snapshots\\snap" + snapNumber + ".PNG";

        try {
            // Copy source file to destination file
            FileUtils.copyFile(srcFile, new File(destFilePath));
            System.out.println("Screenshot saved at: " + destFilePath);
            return destFilePath; // Return file path of saved screenshot
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Failed to capture screenshot: " + e.getMessage());
            return null; // Return null in case of failure
        }
    }

    // To Close browsers
    public void closeBrowser() {

        try {
            driver.close();
            //driver.remove();
            logReport("PASS", "Browser closed successfully");
        } catch (WebDriverException e) {
            logReport("FAIL", "The browser got closed due to unknown error");
        }
    }

    public void closeAllBrowsers() {

        try {
            driver.quit();
            logReport("All Browser closed successfully", "PASS");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }

    // To Click the elements

    public void clickById(String id) {

        try {
            driver.findElement(By.id(id)).click();
            logReport("The element is clicked by " + id + " successfully", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with " + id + " is not available in DOM", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element with " + id + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }

    public void clickByClassName(String classVal) {

        try {
            driver.findElement(By.className(classVal)).click();
            logReport("The element is clicked by " + classVal + " successfully", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with " + classVal + " is not available in DOM", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element with " + classVal + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
    }

    public void clickByName(String name) {

        try {
            driver.findElement(By.name(name)).click();
            logReport("The element is clicked by " + name + " successfully", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with " + name + " is not available in DOM", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element with " + name + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
    }

    public void clickByLink(String name) {

        try {
            driver.findElement(By.linkText(name)).click();
            logReport("The element is clicked by " + name + " successfully ", "PASS");
        } catch (NoSuchElementException e) {

            logReport("The element with " + name + " is not available in DOM", "FAIL");
        } catch (StaleElementReferenceException e) {

            logReport("The element with " + name + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }

    }

    public void clickByLinkNoSnap(String name) {

        try {
            driver.findElement(By.linkText(name)).click();
            logReport("The element is clicked by " + name + " successfully ", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with " + name + " is not available in DOM", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element with " + name + " is  is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
    }


    public void clickByXpath(WebDriver driver, String xpathVal) {
        try {
            driver.findElement(By.xpath(xpathVal)).click();
            logReport("PASS", "The element is clicked by " + xpathVal + " successfully ");
        } catch (NoSuchElementException e) {
            logReport("FAIL", "The element with " + xpathVal + " is not available in DOM");
        } catch (StaleElementReferenceException e) {
            logReport("FAIL", "The element with " + xpathVal + " is not stable");
        } catch (WebDriverException e) {
            logReport("FAIL", "The browser got closed due to unknown error");

        }
    }

    public void clickByXpath(String xpathVal) {
        try {
            driver.findElement(By.xpath(xpathVal)).click();
            logReport("PASS", "The element is clicked by " + xpathVal + " successfully ");
        } catch (NoSuchElementException e) {
            logReport("FAIL", "The element with " + xpathVal + " is not available in DOM");
        } catch (StaleElementReferenceException e) {
            logReport("FAIL", "The element with " + xpathVal + " is not stable");
        } catch (WebDriverException e) {
            logReport("FAIL", "The browser got closed due to unknown error");

        }
    }

    public void clickByXpathNoSnap(String xpathVal) {

        try {
            driver.findElement(By.xpath(xpathVal)).click();
            logReport("The element is clicked by " + xpathVal + " successfully ", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with " + xpathVal + " is not available in DOM", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element with " + xpathVal + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
    }

    // To getText form the browser
    public String getTextByWebElement(WebElement element) {

        String elementText = null;
        try {
            elementText = element.toString();
            String text = element.getText();
            System.out.println(text);
            logReport("The element with the " + elementText + " is taken and printed in console successfully", "PASS");
            return text;
        } catch (NoSuchElementException e) {
            addScreenshotToAllureReport();
            logReport("The element with " + elementText + " is not available in DOM", "FAIL");
        } catch (ElementNotInteractableException e) {
            addScreenshotToAllureReport();
            logReport("The element with " + elementText + " is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            addScreenshotToAllureReport();
            logReport("The element with " + elementText + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
        return null;
    }

    public String getTextById(String idVal) {

        try {
            String txtbyid = driver.findElement(By.id(idVal)).getText();
            System.out.println(txtbyid);
            logReport("The element with the " + idVal + " is taken and printed in console successfully", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with " + idVal + " is not available in DOM", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element with " + idVal + " is not interactable", "FAIL");

        } catch (StaleElementReferenceException e) {
            logReport("The element with " + idVal + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
        return null;
    }

    public String getTextByName(String name) {

        try {
            String textbyname = driver.findElement(By.name(name)).getText();
            System.out.println(textbyname);
            logReport("The element with the " + name + " is taken and printed in console successfully", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with " + name + " is not available in DOM", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element with " + name + " is not interactable", "FAIL");

        } catch (StaleElementReferenceException e) {
            logReport("The element with " + name + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
        return null;
    }

    public String getTextByClassName(String name) {

        try {
            String textbyclassname = driver.findElement(By.className(name)).getText();
            System.out.println(textbyclassname);
            logReport("The element with the " + name + " is taken and printed in console successfully", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with " + name + " is not available in DOM", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element with " + name + " is not interactable", "FAIL");

        } catch (StaleElementReferenceException e) {
            logReport("The element with " + name + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
        return null;
    }

    public String getTextByXpath(String xpathVal) {
        String txtbyxpath = null;
        try {
            txtbyxpath = driver.findElement(By.xpath(xpathVal)).getText();
            System.out.println(txtbyxpath);
            logReport("PASS", "The element with the " + xpathVal + "is taken and printed in console successfully");
        } catch (NoSuchElementException e) {
            logReport("FAIL", "The element with " + xpathVal + " is not available in DOM");
        } catch (ElementNotInteractableException e) {
            logReport("FAIL", "The element with " + xpathVal + " is not interactable");

        } catch (StaleElementReferenceException e) {
            logReport("FAIL", "The element with " + xpathVal + " is not stable");
        } catch (WebDriverException e) {
            logReport("FAIL", "The browser got closed due to unknown error");

        }
        return txtbyxpath;
    }

    // To Alert functionalites

    public void acceptAlert() {

        try {
            driver.switchTo().alert().accept();
            logReport("Alert Accepted successfully", "PASS");
        } catch (NoSuchElementException e) {
            logReport("There is no such alert not available in DOM", "FAIL");
        } catch (ElementClickInterceptedException e) {
            logReport("There is no such alert is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("There is no such alert is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The alert is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }

    }

    public void enterAlert(String text) {

        try {
            driver.switchTo().alert().sendKeys(text);
            logReport("Text" + text + " entered into the alert successfully", "PASS");
        } catch (NoSuchElementException e) {
            logReport("There is no such alert not available in DOM", "FAIL");
        } catch (ElementClickInterceptedException e) {
            logReport("There is no such alert is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("There is no such alert is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The alert is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }

    }

    public void dismissAlert() {

        try {
            driver.switchTo().alert().dismiss();
            logReport("Alert dismissed successfully", "PASS");
        } catch (NoSuchElementException e) {
            logReport("There is no such alert not available in DOM", "FAIL");
        } catch (ElementClickInterceptedException e) {
            logReport("There is no such alert is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("There is no such alert is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The alert is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
    }

    public String getAlertText() {

        try {
            String text = driver.switchTo().alert().getText();
            System.out.println(text);
            logReport("Alert text is" + text + ".", "PASS");
        } catch (NoSuchElementException e) {
            logReport("There is no alert  text  available in DOM", "FAIL");
        } catch (ElementClickInterceptedException e) {
            logReport("There is no such alert text is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("There is no such alert text is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The alert text is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
        return null;

    }

    // To wait for some time to find the element

    public void timeOut(long sleep) {
        try {
            Thread.sleep(sleep);
            logReport("JVM Slept peacefully for " + sleep + "s. ", "PASS");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


    public void webdriverWaitElementToBeClickable(WebElement element) {
        try {
            String elementText = element.toString();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(LoadProperties.prop.getProperty("explicitTimeOut1"))));
            ExpectedCondition<WebElement> expectedCondition = ExpectedConditions.elementToBeClickable(element);
            wait.until(expectedCondition);
            logReport("System waited successfully till the element is clickable", "PASS");
        } catch (TimeoutException e) {
            addScreenshotToAllureReport();
            logReport("Element not clickable after " + Integer.parseInt(LoadProperties.prop.getProperty("explicitTimeOut1")) + " seconds: " + e.getMessage(), "FAIL");
            e.printStackTrace();
            // Fail the test immediately
            Assert.fail("Element not clickable after " + Integer.parseInt(LoadProperties.prop.getProperty("explicitTimeOut1")) + " seconds: " + e.getMessage());
        } catch (Exception e) {
            addScreenshotToAllureReport();
            logReport("An error occurred while waiting for the element to be clickable: " + e.getMessage(), "FAIL");
            e.printStackTrace();
            // Fail the test for any other exceptions
            Assert.fail("An error occurred while waiting for the element to be clickable: " + e.getMessage());
        }
    }

    public void webdriverWaitElementToBeVisible(WebElement element) {
        int time = Integer.parseInt(LoadProperties.prop.getProperty("explicitTimeOut1"));
        try {
            timeOut(5000);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
            ExpectedCondition<WebElement> expectedCondition = ExpectedConditions.visibilityOf(element);
            wait.until(expectedCondition);
            logReport("System waited successfully till the element is visible", "PASS");
        } catch (TimeoutException e) {
            addScreenshotToAllureReport();
            logReport("Element not visible after " + time + " seconds: " + e.getMessage(), "FAIL");
            e.printStackTrace();
            // Fail the test immediately after logging the screenshot
            Assert.fail("Element not visible after " + time + " seconds: " + e.getMessage());
        } catch (Exception e) {
            addScreenshotToAllureReport();
            logReport("An error occurred while waiting for the element to be visible: " + e.getMessage(), "FAIL");
            e.printStackTrace();
            // Fail the test for any other exceptions
            Assert.fail("An error occurred while waiting for the element to be visible: " + e.getMessage());
        }
    }

    public void webdriverWaitElementNotToBeVisible(WebElement element) {
        try {
            String elementText = element.toString();
            // Initialize WebDriverWait with 60 seconds timeout
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(LoadProperties.prop.getProperty("explicitTimeOut2"))));

            // Wait until the element is not visible using the locator
            wait.until(ExpectedConditions.invisibilityOf(element));

            // Log success if the element becomes invisible within the time frame
            logReport("System waited successfully till the element is not visible", "PASS");
        } catch (TimeoutException e) {
            // Capture screenshot and log the failure
            addScreenshotToAllureReport();
            logReport("Element still visible after " + Integer.parseInt(LoadProperties.prop.getProperty("explicitTimeOut2")) + " seconds: " + e.getMessage(), "FAIL");

            // Print stack trace for debugging
            e.printStackTrace();

            // Fail the test immediately after logging
            Assert.fail("Element still visible after " + Integer.parseInt(LoadProperties.prop.getProperty("explicitTimeOut2")) + " seconds: " + e.getMessage());
        } catch (Exception e) {
            // Capture screenshot and log for any other exceptions
            addScreenshotToAllureReport();
            logReport("An error occurred while waiting for the element to be invisible: " + e.getMessage(), "FAIL");

            // Print stack trace for debugging
            e.printStackTrace();

            // Fail the test for any unexpected exceptions
            Assert.fail("An error occurred while waiting for the element to be invisible: " + e.getMessage());
        }
    }


    public static byte[] takeScreenshot(WebDriver driver) {
        try {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        } catch (WebDriverException e) {
            System.out.println("Error taking screenshot: " + e.getMessage());
            return null;
        }
    }

    public void addScreenshotToAllureReport() {
        // Take screenshot upon timeout
        byte[] screenshot = takeScreenshot(driver);

        if (screenshot != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
            String timestamp = LocalDateTime.now().format(formatter);
            String fileName = "timeout_" + timestamp + ".png";

            // Attach screenshot to Allure report
            Allure.addAttachment(fileName, new ByteArrayInputStream(screenshot));
        }
    }


    public void webdriverWaitElementToBeEnabled(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(LoadProperties.prop.getProperty("explicitTimeOut1"))));
            ExpectedCondition<Boolean> expectedCondition = new ExpectedCondition<Boolean>() {
                @Override
                public Boolean apply(WebDriver driver) {
                    return element.isEnabled();
                }
            };
            wait.until(expectedCondition);
            logReport("System waited successfully till the element is enabled", "PASS");

        } catch (Exception e) {
            logReport("An error occurred while waiting for the element to be enabled: " + e.getMessage(), "FAIL");
            e.printStackTrace();
        }
    }

    public void switchToParentWindow() {

        try {
            Set<String> windowhandles = driver.getWindowHandles();

            for (String eachid : windowhandles) {

                System.out.println(eachid);

                driver.switchTo().window(eachid);
                break;
            }
            //System.out.println("Swithced to parent window successfully");
            logReport("Swithced to parent window successfully", "PASS");
        } catch (NoSuchWindowException e) {
            logReport("No such parent window is available", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }

    }

    public void switchToLastWindow() {

        try {
            Set<String> windowhandles = driver.getWindowHandles();

            for (String eachid : windowhandles) {
                System.out.println(eachid);

                driver.switchTo().window(eachid);

            }
            //System.out.println("Swithced to parent window successfully");
            logReport("Swithced to parent window successfully", "PASS");
        } catch (NoSuchWindowException e) {
            logReport("No such parent window is available", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }

    public void switchToWindowWithConditions(String text) {

        try {
            Set<String> newwindow2 = driver.getWindowHandles();
            System.out.println(newwindow2);
            for (String eachid2 : newwindow2) {
                System.out.println(eachid2);
                driver.switchTo().window(eachid2);
                String TitleOfPage = driver.getTitle();
                System.out.println(TitleOfPage);
                if (TitleOfPage.equalsIgnoreCase("NVSP Service Portal")) {
                    System.out.println("Title matching successfully");
                } else {
                    System.out.println("Title Mismatching");
                    driver.close();
                }

            }
            logReport("Swithced to parent window successfully", "PASS");
        } catch (NoSuchWindowException e) {
            logReport("No such parent window is available", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
    }

    // To Verify the Text

    public void verifyTextById(String id, String text) {

        try {
            driver.findElement(By.id(id)).sendKeys(text);
            String giventext = driver.findElement(By.id(id)).getText();
            if (giventext.contentEquals(text)) {
                System.out.println("Is Displayed");
            } else {
                System.out.println("Not Displayed");
            }
            logReport("The given text is verified by " + id + "with the " + text + " successfully.", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The given" + text + "with the" + id + " is not available in DOM", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The given " + text + "with the" + id + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }

    public void verifyTextByName(String name, String text) {

        try {
            driver.findElement(By.name(name)).sendKeys(text);
            String giventext = driver.findElement(By.name(name)).getText();
            if (giventext.contentEquals(text)) {
                System.out.println("Is Displayed");
            } else {
                System.out.println("Not Displayed");
            }
            //System.out.println("The given text is verified by " + name + "with the " + text + " successfully.");
            logReport("The given text is verified by " + name + "with the " + text + " successfully.", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The given" + text + "with the" + name + " is not available in DOM", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The given " + text + "with the" + name + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }

    public void verifyTextByXpath(String xpath, String text) {

        try {
            //driver.findElement(By.xpath(xpath)).sendKeys(text);
            String txt = driver.findElement(By.xpath(xpath)).getText();
            if (txt.contentEquals(text)) {
                System.out.println("Is Displayed");
            } else {
                System.out.println("Not Displayed");
            }
            //System.out.println("The given text is verified by " + xpath + " with the " + text + " successfully.");
            logReport("The given text is verified by " + xpath + " with the " + text + " successfully.", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The given " + text + "with the" + xpath + " is not available in DOM", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The given " + text + "with the" + xpath + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
    }

    public void verifyTextContainsByXpath(String xpath, String text) {

        try {
            driver.findElement(By.xpath(xpath)).sendKeys(text);
            String partialtext = driver.findElement(By.xpath(xpath)).getText();
            if (partialtext.contains(text)) {
                System.out.println("Is Displayed partially");
            } else {
                System.out.println("Is not even displayed partially");
            }
            //System.out.println("The given text is verified by " + xpath + " with the " + text + " partially successfully.");
            logReport("The given text is verified by " + xpath + " with the " + text + " partially successfully.", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The given " + text + "with the" + xpath + " is not even available partially in DOM", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The given " + text + "with the" + xpath + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
    }

    // To Verify the Title

    public void verifyTitle(String title) {

        try {
            String titlename = driver.getTitle();
            System.out.println(titlename);
            if (titlename.equalsIgnoreCase(title)) {
                System.out.println("Title verified successfully");
            } else {
                System.out.println("Title mismatching");
            }
            logReport("Title displayed" + title + " verified successfully ", "PASS");
        } catch (NoSuchElementException e) {
            logReport("The element with name " + title + " is not available in DOM", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element with name " + title + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
    }

    // To Click on tab key

    public void clickOnTabById(String id) {

        try {
            driver.findElement(By.id(id)).click();
            logReport("The element clicked by" + id + "is tabbed  successfully.", "PASS");
        } catch (ElementClickInterceptedException e) {
            logReport("The element clicked by" + id + " is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element clicked by" + id + "is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element selected by" + id + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }

    }


    public void clickOnTabByXpath(String xpathVal) {

        try {
            driver.findElement(By.xpath(xpathVal)).click();
            logReport("The element clicked by" + xpathVal + "is tabbed  successfully.", "PASS");
        } catch (ElementClickInterceptedException e) {
            logReport("The element clicked by" + xpathVal + " is not clickable.", "FAIL");
        } catch (ElementNotInteractableException e) {
            logReport("The element clicked by" + xpathVal + "is not interactable", "FAIL");
        } catch (StaleElementReferenceException e) {
            logReport("The element selected by" + xpathVal + " is not stable", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");
        }

    }

    public void pagedown() {
        // TODO Auto-generated method stub
        try {
            driver.findElement(By.xpath("/html/body")).sendKeys(Keys.PAGE_DOWN);
            logReport("The page is scrolled down successfully", "Pass");
        } catch (WebDriverException e) {
            logReport("Issue in page scroll down", "Fail");
        }
    }

    @Override
    public void webDriverWaitForAlertIsPresent() {

    }

    @Override
    public void webdriverWaitPresenceOfElementByXpath(String xpathval) {

    }

    @Override
    public void webdriverWaitElementToBeClickable(String xpathval) {

    }

    @Override
    public void webdriverWaitSwitchToFrame(String xpathval) {

    }

    public void scrollUpByPixel() {
        scrollByPixcel("-4000");
    }

    public void scrolldownByPixcel() {
        scrollByPixcel("2000");
    }

    public void scrollByPixcel(String pixels) {
        // TODO Auto-generated method stub

        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0," + pixels + ")");
            logReport("Page scroll downed succesfully by pixcel", "FAIL");
        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
    }

    public void scrolldownByElementId(String id, String element) {

        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement Element = driver.findElement(By.id(id));
            js.executeScript("arguments[0].scrollIntoView();", Element);
            logReport("Scroll downed successfully by element", "FAIL");

        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
    }

    public void scrolldownTillEnd() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
            logReport("Scroll downed successfully till end", "FAIL");

        } catch (WebDriverException e) {
            logReport("The browser got closed due to unknown error", "FAIL");

        }
    }

    public void fileUpload(String xpathval, String filepath) {

        try {
            driver.findElement(By.xpath(xpathval)).click();
            timeOut(3000);
            Clipboard obj = Toolkit.getDefaultToolkit().getSystemClipboard();
            StringSelection str = new StringSelection(filepath);
            obj.setContents(str, null);
            Robot rbt = new Robot();
            rbt.keyPress(KeyEvent.VK_CONTROL);
            rbt.keyPress(KeyEvent.VK_V);
            rbt.keyRelease(KeyEvent.VK_V);
            rbt.keyRelease(KeyEvent.VK_CONTROL);
            rbt.keyPress(KeyEvent.VK_ENTER);
            rbt.keyRelease(KeyEvent.VK_ENTER);

            //System.out.println("File uploaded successfully");
            logReport("File uploaded successfully", "PASS");
        } catch (HeadlessException e) {
            logReport("File dint uploaded due to AWTException", "FAIL");
        } catch (AWTException e) {
            logReport("File dint uploaded due to AWTException", "FAIL");

        } catch (WebDriverException e) {
            System.err.println("The browser got closed due to unknown error");
            logReport("The browser got closed due to unknown error", "FAIL");
        }
    }


    //Mousehover methods

    public void mouseHover(String xpathval) {

        try {
            Actions action = new Actions(driver);
            WebElement mousehoveringObj = driver.findElement(By.xpath(xpathval));
            action.moveToElement(mousehoveringObj).perform();
            System.out.println("Mousehovered the object successfully");
        } catch (ElementNotInteractableException e) {

            System.err.println("Element is not intractable");
        } catch (WebDriverException e) {

            System.err.println("Browser closed due to unknown error");
        }

    }

//Calender Date

    public void selectDayOfMonth(String xpathval) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate todayDate = LocalDate.now();
        LocalDate date = todayDate.plusDays(1);
        System.out.println(date.getYear()); // 2019
        System.out.println(date.getMonth()); // April
        System.out.println(date.getDayOfMonth()); // 24

        int da = date.getDayOfMonth();
        System.out.println("the date is:" + da);
        driver.findElement(By.xpath(xpathval)).click();
        driver.findElement(By.xpath(xpathval)).click();

        System.out.println("The element is clicked by " + xpathval + " successfully ");
        //FTRPublicUserRegistrationPage.Date.Xpath=//a[text()='12']

    }

    //Web Element is displayed or not

    public boolean elementIsDisplayed(WebElement element, String CustomDescription) {
        if (element.isDisplayed() == true) {
            return true;
        } else {
            return false;
        }
    }

    public boolean elementExists(String element) {
        boolean present;
        try {
            driver.findElement(By.xpath(element));
            present = true;
        } catch (NoSuchElementException e) {
            present = false;
        }
        return present;
    }

    public WebElement waitForElementToBeAvailable(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        return wait.until(new ExpectedCondition<WebElement>() {
            @Override
            public WebElement apply(WebDriver driver) {
                try {
                    if (element.isDisplayed() && element.getSize().getWidth() > 0 && element.getSize().getHeight() > 0) {
                        return element;
                    }
                    return null;
                } catch (StaleElementReferenceException | NoSuchElementException e) {
                    return null;
                }
            }
        });
    }

    /**
     * If the element exists but some time may not be interactable because of pop up or other dialog box
     * So we are trying to get the size of the element from the screen. If it really exists it returns the real size of the element on the screen
     * This function helps in a situation where isDisaplyed or other selenium based function fails to work
     *
     * @param element element
     * @return WebElement
     */
    public WebElement waitForElementToBeInteractable(WebElement element) {
        if (waitUntil(() -> (element.getSize().getWidth() > 0 && element.getSize().getHeight() > 0), 10)) {
            return element;
        } else {
            throw new org.openqa.selenium.NoSuchElementException("Either element not available or interactable. Please Check!\n" + element);
        }
    }

    /*This function will wait until the given condition is met. Default, it waits for 1 min*/
    public boolean waitUntil(Supplier<Boolean> condition) {
        return waitUntil(condition, 60);
    }

    /**
     * This function will help us to wait for any given condition to met
     * Wait time can be provided in seconds which will be added to the current system time to calculate overall wait time
     * Every time before checking the condition, function will wait for 0.5s
     * Whenever the condition is met -> loop ends and returns true
     * Whenever given time is reached -> loop ends and returns false
     * Exceptions can be ignored as we are not using this function to perform anything else other than waiting
     *
     * @param condition        any if condition that returns either true or false
     * @param timeoutInSeconds in seconds
     * @return boolean
     */
    public boolean waitUntil(Supplier<Boolean> condition, int timeoutInSeconds) {
        try {
            long startTime = System.currentTimeMillis();
            long endTime = startTime + (timeoutInSeconds * 1000L);
            timeOut(500);
            while (System.currentTimeMillis() < endTime) {
                try {
                    if (condition.get()) {
                        return true;
                    }
                    try {
                        System.out.println("Wait for the condition to be met...");
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        addScreenshotToAllureReport();
                        Thread.currentThread().interrupt();
                        break;
                    }
                } catch (Exception e) {
                    //ignore
                }
            }
        } catch (Exception e) {
            //ignore any exception
        }
        addScreenshotToAllureReport();
        return false;
    }

    /**
     * This function helps to log steps with status of that in allure report based on the string comparisons
     *
     * @param actual
     * @param expected
     * @param step
     * @return boolean
     */
    public boolean verifyExpectedAndActualString(String actual, String expected, String step) {
        if (actual.equals(expected)) {
            Allure.step(step + " is verified successfully", Status.PASSED);
            return true;
        } else {
            addScreenshotToAllureReport();
            Allure.step(step + " -> verification failed!", Status.FAILED);
            return false;
        }
    }

    /**
     * This function helps to log steps with status of that in allure report based on the text from the element and the given expected value
     *
     * @param ele
     * @param expectedTxt
     * @param step
     * @return boolean
     */
    public boolean verifyExpectedAndActualTextOfElement(WebElement ele, String expectedTxt, String step) {
        return verifyExpectedAndActualString(getText(waitForElementToBeInteractable(ele)).trim(), expectedTxt, step);
    }

    /**
     * This function helps to wait until application completes loading
     */
    public void waitTillLoadingCompletesOnCOM() {
        try {
            waitForElementToDisappear(driver.findElement(By.xpath("//div[@class='scLoadingIcon']")));
        } catch (Exception e) {
            //ignore
        }
    }

    /**
     * This function can be used to wait for the element to be disappeared completely from the page
     * Intention is to wait, hence exceptions are not required to be handled
     *
     * @param element web
     */
    public void waitForElementToDisappear(WebElement element) {
        try {
            waitUntil(() -> !element.isDisplayed() || element.getSize().getHeight() == 0 && element.getSize().getWidth() == 0, 10);
        } catch (NoSuchElementException | StaleElementReferenceException ex) {
            // ignore
        }
    }

    private void logAndFail(String exceptionType, Exception e) {
        // Attach the exception details to Allure
        Allure.addAttachment("Exception", exceptionType + ": " + e.getMessage());
        // Fail the test and log the error message
        throw new AssertionError(exceptionType + " occurred", e);

    }

    public boolean waitForElementByXpath(String xpath) {

        boolean flag = false;
        while (!flag) {
            WebElement element = driver.findElement(By.xpath(xpath));
            flag = element.isDisplayed();
        }
        return flag;
    }
}