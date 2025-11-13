package web.pageobjects.tscpages;

import genericwrappers.GenericWrapper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ComparePage extends GenericWrapper {
    public ComparePage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "(//button[@title='Add to Cart'])[1]")
    WebElement ADD_TO_CART_BUTTON;

    @FindBy(xpath = "//a[@class='compare-remove anchor_compare_remove_1']")
    WebElement REMOVE_ITEM_BUTTON;


    @FindBy(xpath="//h5[@id=\"dialog-title\"]//following-sibling::button[@class=\"close\"]")
    WebElement CLOSE_BUTTON;

    public void clickAddToCartButton(){
        clickByWebelement(ADD_TO_CART_BUTTON,"Click Add to Cart Button");
    }

    public void clickCloseButton(){
        webdriverWaitElementToBeVisible(CLOSE_BUTTON);
        clickByWebelement(CLOSE_BUTTON,"Click close button");
    }

    public void removeItemButton(){
        webdriverWaitElementToBeVisible(REMOVE_ITEM_BUTTON);
        clickByWebelement(REMOVE_ITEM_BUTTON,"Click RemoveItems button");
    }
}
