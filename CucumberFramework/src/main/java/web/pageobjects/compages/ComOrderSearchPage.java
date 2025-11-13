package web.pageobjects.compages;

import com.jayway.jsonpath.internal.function.sequence.First;
import genericwrappers.GenericWrapper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.Reporter;

public class ComOrderSearchPage extends GenericWrapper {
    public ComOrderSearchPage(WebDriver driver){
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[@uid='extn_custEmailId_txt']//input[contains(@id,'idx_form_TextBox_')]")
    WebElement COMMUNICATION_EMAIL_ID;

    @FindBy(xpath = "(//span[@uid='SST_SearchButton']//span[contains(@id,'dijit_form_Button')])[1]")
    WebElement SEARCH_BUTTON;

    @FindBy(xpath = "(// div[@uid='listGrid']// a)[1]")
    WebElement FIRST_ORDER_NUMBER;

    public void enterCommunicationEmailId(String communicationEmail){
        enterByWebelement(COMMUNICATION_EMAIL_ID, communicationEmail, "Entering communication email");
    }

    public void clickOnSearchButton(){
        clickByJavascript(SEARCH_BUTTON, "Clicking on search Button");
    }

    public void clickFirstOrderNumber(){
        scrollToElement(FIRST_ORDER_NUMBER);
        clickByWebelement(FIRST_ORDER_NUMBER,"Selecting the first order number");
    }
}
