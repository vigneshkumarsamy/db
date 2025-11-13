package mobilepos.pospageobjects;


import genericwrappers.GenericWrapper;
import io.qameta.allure.Step;
import mobileutils.PageObjectBaseClassMobile;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

public class PosOrderPage extends GenericWrapper {

    public PageObjectBaseClassMobile getData = new PageObjectBaseClassMobile();
    public SoftAssert softAssert = new SoftAssert();

    public PosOrderPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.aadhk.restpos:id/valName\" and @text=\"106\"]")
    WebElement SELECT_TABLE;

    @FindBy(xpath = "//android.widget.Button[@resource-id=\"com.aadhk.restpos:id/btnItem\" and @text=\"4\"]")
    WebElement SELECT_GUEST;

    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.aadhk.restpos:id/tv_name\" and @text=\"Arugula\"]")
    WebElement ITEM_FROM_MENU;

    @FindBy(xpath = "//android.widget.Button[@resource-id=\"com.aadhk.restpos:id/btnTakeOrder\"]")
    WebElement ORDER_BUTTON;

    @FindBy(xpath = "//android.widget.Button[@resource-id=\"com.aadhk.restpos:id/btnSend\"]")
    WebElement SEND_BUTTON;

    @FindBy(xpath = "//android.widget.Button[@resource-id=\"com.aadhk.restpos:id/btnPayment\"]")
    WebElement PAYMENT_BUTTON;

    @FindBy(xpath = "//android.widget.Button[@resource-id=\"com.aadhk.restpos:id/btnPay\"]")
    WebElement PAY_BUTTON;

    @FindBy(xpath = "//android.widget.Button[@resource-id=\"com.aadhk.restpos:id/menu_order\"]")
    WebElement UNPAID_TAB;

    @FindBy(xpath = "//android.widget.LinearLayout[@resource-id=\"com.aadhk.restpos:id/linearOrder\"]")
    WebElement UNPAID_LIST;


    public void selectTableFromUser() {
        String tablenum = getData.getDatavalue("Dine_In");
        String dynamicXpath = String.format("//android.widget.TextView[@resource-id='com.aadhk.restpos:id/valName' and @text='%s']", tablenum);
        clickByXpath(driver,dynamicXpath);
    }

    public void selectGuestFromUser() {
        String guestCount = getData.getDatavalue("GuestCount");
        String dynamicXpath = String.format("//android.widget.Button[@resource-id=\"com.aadhk.restpos:id/btnItem\" and @text='%s']", guestCount);
        clickByXpath(driver,dynamicXpath);
    }

    @Step("Select The Table in Restaurant")
    public void selectTable() {
        clickByWebelement(SELECT_TABLE, "Select the Table");
    }

    @Step("Select number of Guest")
    public void selectGuest() {
        clickByWebelement(SELECT_GUEST, "Select the Table");
    }

    @Step("Select The Items from the Menu displayed")
    public void selectItemfromMenu() {
        clickByWebelement(ITEM_FROM_MENU, "Select Items from Menu");
        clickByWebelement(ITEM_FROM_MENU, "Select Items from menu");
    }

    @Step("Click on the Order button to ordered the selected Items")
    public void clickOrder() {
        clickByWebelement(ORDER_BUTTON, "Click on Order Now");
    }

    @Step("Send the Ordered Items")
    public void clickSendOrder() {
        clickByWebelement(SEND_BUTTON, "Order sent");
    }

    @Step("Select The Table again for payment checkout")
    public void selectSameTableAgainForPayment() {
        clickByWebelement(SELECT_TABLE, "Select Table for Pending Payment");
    }

    @Step("Select Payment option")
    public void clickPayment() {
        clickByWebelement(PAYMENT_BUTTON, "Payment process");
    }

    @Step("Payment Successfully done! Thank You")
    public void clickPay() {
        clickByWebelement(PAY_BUTTON, "Payment Done");

    }

    @Step("Checking for the UnPaid Table ")
    public void clickUnPaid() {
        String text = getTextByWebElement(UNPAID_TAB);
        validationWithDatabase(getData.returnDataMap(),text);
        clickByWebelement(UNPAID_TAB, "checking for unpaid table");
    }


    public void unPaidListCheck() {
        softAssert.assertTrue(UNPAID_LIST.isDisplayed());
    }


}




