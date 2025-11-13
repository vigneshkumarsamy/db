package web.pageobjects.compages;

import genericwrappers.GenericWrapper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ComManageConsumerPage extends GenericWrapper {
    public ComManageConsumerPage(WebDriver driver){
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "Create/Modify Address")
    WebElement CREATE_MODIFY_ADDRESS ;

    public void clickOnCreateModifyAddressLink(){
        clickByWebelement(CREATE_MODIFY_ADDRESS, "Clicking  on create/modify address link");
    }

}
