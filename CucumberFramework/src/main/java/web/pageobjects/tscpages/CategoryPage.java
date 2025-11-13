package web.pageobjects.tscpages;

import genericwrappers.GenericWrapper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class CategoryPage extends GenericWrapper {
    public CategoryPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    private WebElement categoryLink(String category){
        String xpath="//div[contains(text(),\""+category+"\")]";
        return driver.findElement(By.xpath(xpath));
    }

    public void clickCategory(String category){
        scrollToElement(categoryLink(category));
        clickByWebelement(categoryLink(category),"Click "+category);
    }

}
