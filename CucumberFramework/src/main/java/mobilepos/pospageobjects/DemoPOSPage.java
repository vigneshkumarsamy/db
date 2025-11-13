package mobilepos.pospageobjects;

import genericwrappers.GenericWrapper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemoPOSPage extends GenericWrapper {

    public DemoPOSPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//android.widget.Button[@resource-id=\"com.aadhk.restpos:id/btnLogin\"]")
    WebElement LOGIN_BUTTON;

    @FindBy(xpath = "//android.widget.Button[@resource-id=\"com.aadhk.restpos:id/btnConfirm\"]")
    WebElement CONFIRM_BUTTON;

    @FindBy(xpath = "//android.widget.Button[@resource-id=\"com.aadhk.restpos:id/menu_takeout\"]")
    WebElement TAKEOUT_TAB;

    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.aadhk.restpos:id/tv_name\" and @text=\"Arugula\"]")
    WebElement FOOD;

    @FindBy(xpath = "//android.widget.Button[@resource-id=\"com.aadhk.restpos:id/btnTakeOrder\"]")
    WebElement ORDER_BUTTON;

    @FindBy(xpath = "//android.widget.Button[@resource-id=\"com.aadhk.restpos:id/btnPayment\"]")
    WebElement PAYMENT_BUTTON;

    @FindBy(xpath = "//android.widget.Button[@resource-id=\"com.aadhk.restpos:id/btnPay\"]")
    WebElement PAY_BUTTON;

    public void doLogin(){
        clickByWebelement(LOGIN_BUTTON,"Click on Login Button");
        clickByWebelement(CONFIRM_BUTTON,"Click on Confirm Button");
    }

    public void takeoutTab(){
        clickByWebelement(TAKEOUT_TAB,"Click on Takeout tab to order foods");
    }

    public void orderFromMenu(){
        clickByWebelement(FOOD,"Select items from Menu");
    }

    public void payment(){
        clickByWebelement(ORDER_BUTTON,"Order the items");
        clickByWebelement(PAYMENT_BUTTON,"Do Payment");
        clickByWebelement(PAY_BUTTON,"Clcik on PAY button to pay");
    }

}
