package web.pageobjects.tscpages;

import genericwrappers.GenericWrapper;
import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;

import java.time.Duration;

public class StoreDetailsPage extends GenericWrapper {

    public StoreDetailsPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//button[@data-testid='store-location']")
    WebElement MY_STORE_LINK;

    @FindBy(xpath = "//input[@placeholder='Search by Zip, City or State']")
    WebElement ZIP_CODE_FIELD;

    @FindBy(xpath = "(//div[@id='store-list']/div[1]//div)[4]")
    WebElement LIST_OF_FIRST_STORE_ADDRESS;

    @FindBy(xpath = "(//div[@id='store-list']/div[1]//div)[1]")
    WebElement SELECT_FIRST_STORE_ADDRESS;

    @FindBy(xpath = "(//div[@id='store-locator-footer']//button)[1]")
    WebElement ZIP_CODE_UPDATE_BUTTON;

    @FindBy(xpath = "//div[@data-testid='store-select']//a")
    WebElement VIEW_MAP_LINK;

    @FindBy(xpath = "//div[@class='store-address']//span[5]")
    WebElement STORE_ADDRESS_ZIPCODE_ON_MAP;

    @FindBy(xpath = "//*[@aria-label='Search']/following-sibling::div/div/div[2]")
    WebElement ZIP_CODE_FIELD_FIRST_VALUE;

    // Cookies pop up or iFrame locator's
    @FindBy(xpath = "//*[@id='onetrust-close-btn-container']/button")
    WebElement CLOSE_COOKIES_POP_UP;

    @FindBy(xpath = " //*[@id='attentive_creative']")
    WebElement SIGN_UP_POP_UP_IFRAME;

    @FindBy(xpath = "//button[@id='closeIconContainer']")
    WebElement CLOSE_SIGN_UP_IFRAME;

    @FindBy(xpath = "//div[@class='store-address']")
    WebElement STORE_ADDRESS;

    private WebElement getStoreList(int id) {
        String xpath = "(//div[@id='store-list']/div/label//span[contains(text(), \" \")])[" + id + "]";
        return driver.findElement(By.xpath(xpath));
    }

    @FindBy(xpath = "(//a[contains(text(),'Make My')])[2]")
    WebElement MAKE_MY_STORE_LINK_GOOGLE_MAP;

    @FindBy(xpath = "//div[@id='makeMyStoreOverlay-label']")
    WebElement MAKE_MY_STORE_POP_UP;

    @FindBy(xpath = "//div[@id='makeMyStoreOverlay']//button[text()='Yes']")
    WebElement MAKE_MY_STORE_POP_UP_YES_BUTTON;

    @FindBy(xpath = "//*[@id=\"tsc-react-header\"]/div[1]/div[2]/button/div[2]/p[1]")
    WebElement STORE_STATE_NAME;

    @FindBy(xpath = "(//div[@id='store-list']/div/label//span/div/div/following-sibling::div/a)[1]")
    WebElement STORE_DETAIL_PAGE;

    @FindBy(xpath = "//span[text()='Wish Lists']/following-sibling::a[text()='View']")
    WebElement WISH_LIST_VIEW;

    @FindBy(xpath = "//a[@class='deleteLink hover_underline'] | //a[contains(@class,'remove-link')]")
    WebElement REMOVE_WISH_LIST;

    @FindBy(xpath = "//a[@id='multipleWishlistController_link_delete']")
    WebElement DELETE_WISH_LIST;

    @FindBy(xpath = "(//button[@id='WishList_outerDivId'] | //a[text()='Add to list']|//span[text()='SAVE TO LIST']|//button[@id='save-to-list-btn' and contains(@class,'no-active')])")
    WebElement WISHLIST_ICON;

    @FindBy(xpath = "//div[@id='ShoppingListLink_0'] | //a[contains(text(),'Create New List')]|//a[contains(text(),'Create New Wish List')]")
    WebElement CREATE_NEW_WISHLIST;

    @FindBy(xpath = "//input[@id='newListName']")
    WebElement NEW_WISHLIST_NAME;

    @FindBy(xpath = "//a[contains(text(),'Save New Wish List')]")
    WebElement SAVE_NEW_WISHLIST_BUTTON;

    @FindBy(xpath = "(//div[@class='saved-list']/div/a)[1]")
    WebElement ADD_WISHLIST;

    @FindBy(xpath = "(//a[contains(text(),'Cancel')])[1]")
    WebElement CANCEL_BUTTON;

    @FindBy(xpath = "//button[text()='REMOVE']")
    WebElement WISH_LIST_REMOVE_BUTTON;

    @FindBy(xpath = "//input[@id='newListName']")
    WebElement WISH_LIST_NAME;

    @FindBy(xpath = "//*[@id='createShoppingListPopup_save'] | //a[text()='Save New List']|//a[contains(text(),'Save New Wish List')]")
    WebElement SAVE_BUTTON_FOR_WISH_LIST;

    @FindBy(xpath = "//div[@id='ShoppingListLink_0'] | //a[contains(text(),'Create New List')]|//a[contains(text(),'Add To List')]")
    WebElement ADD_TO_WISHLIST;

    @FindBy(xpath = "(//div[contains(@id,'WC_WishListResultDisplay_div')])[1]")
    WebElement WISH_LIST_HEADING;

    @FindBy(xpath = "//a[@id='multipleWishlistController_link_edit']")
    WebElement RENAME_WISH_LIST;

    @FindBy(xpath = "//input[@name='editListName']")
    WebElement EDIT_LIST_NAME;

    @FindBy(xpath = "//*[@id='editShoppingListPopup_div_edit_save'] | //button[@id='list-update']")
    WebElement EDIT_SAVE_BUTTON;

    @FindBy(xpath = "//button[contains(text(),'Add to Cart')]")
    WebElement ADD_TO_CART_BUTTON;

    @FindBy(xpath = "//div/a[contains(text(),'View Cart')]")
    WebElement VIEW_CART;

    @FindBy(xpath = "//div[@class='cart-items']")
    WebElement NO_OF_ITEMS_IN_CART;

    @FindBy(xpath = "//h5[@class='modal-title' and contains(text(),'THIS ITEM HAS BEEN SUCCESSFULLY ADDED')] | //span[contains(text(),'Added to:')] | //div[text()='Item Added to Wish List Successfully']")
    WebElement ITEM_ADDED_MESSAGE;

    @FindBy(xpath = "//button[@id='wishlist-closebtn1']")
    WebElement WISHLIST_CLOSE;

    public void clickOnMyStore() {
        timeOut(4000);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // 10 seconds timeout
        try {
            WebElement MyStoreButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@data-testid='store-location']")));
            MyStoreButton.click();
        }catch (Exception e){
            Reporter.log("Element Not Present");
        }
    }

    public void enterZipcodeAndSelectStore(String ZipCode) {
        enterByWebelement(ZIP_CODE_FIELD, ZipCode, "Entering the Zip Code");
        timeOut(3000);
        clickElementWithFluentWait(ZIP_CODE_FIELD_FIRST_VALUE, "Selecting 1st option address from dropdown");
        timeOut(3000);
    }

    public void searchAndSelectZipcode(String Zipcode) {
        enterByWebelement(ZIP_CODE_FIELD, Zipcode, "Entering the Zip Code");
        Actions action = new Actions(driver);
        action.sendKeys(ZIP_CODE_FIELD, Keys.BACK_SPACE).perform();
        char lastNum = Zipcode.charAt(Zipcode.length() - 1);
        timeOut(2000);
        action.sendKeys(ZIP_CODE_FIELD, Character.toString(lastNum)).perform();
        timeOut(3000);
        clickElementWithFluentWait(ZIP_CODE_FIELD_FIRST_VALUE, "Selecting the first value which matches the Zip code");
        timeOut(1000);
        clickElementWithFluentWait(SELECT_FIRST_STORE_ADDRESS, "Address matched, Hence selecting the same ");
    }

    public void verifyZipcodeSelected(String ZipCode) {
        String storeAddress = getText(LIST_OF_FIRST_STORE_ADDRESS);
        if (storeAddress.contains(ZipCode)) {
            Reporter.log("ZipCode Matched");
        } else {
            searchAndSelectZipcode(ZipCode);
        }
    }


    public void verifyZipcodeOnListedStores(String ZipCode) {
        String storeAddress = getText(LIST_OF_FIRST_STORE_ADDRESS);
        if (storeAddress.contains(ZipCode)) {
            closeSignUpPopUp();
            clickByWebelement(SELECT_FIRST_STORE_ADDRESS, "Address matched, Hence selecting the same ");
            SELECT_FIRST_STORE_ADDRESS.isSelected();
        } else {
            closeSignUpPopUp();
            Actions action = new Actions(driver);
            action.sendKeys(ZIP_CODE_FIELD, Keys.BACK_SPACE).perform();
            char lastNum = ZipCode.charAt(ZipCode.length() - 1);
            action.sendKeys(ZIP_CODE_FIELD, Character.toString(lastNum)).perform();
            timeOut(3000);
            clickElementWithFluentWait(ZIP_CODE_FIELD_FIRST_VALUE, "Selecting the first value which matches the Zip code");
            timeOut(3000);
            clickElementWithFluentWait(SELECT_FIRST_STORE_ADDRESS, "Address matched, Hence selecting the same ");
            SELECT_FIRST_STORE_ADDRESS.isSelected();
        }
    }

    public void clickUpdateButton() {
        closeCookies();
        clickByWebelement(ZIP_CODE_UPDATE_BUTTON, "Updating the selected address");
        timeOut(10000);
    }

    public void closeSignUpPopUp() {
        try {
            timeOut(5000);
            waitForPopupAndCloseIfPresent(SIGN_UP_POP_UP_IFRAME, CLOSE_SIGN_UP_IFRAME);
        } catch (Exception e) {
            Reporter.log("iFrame Pop-up is Not displayed");
        }
    }

    public void closeCookies() {
        try {
            timeOut(5000);
            if (CLOSE_COOKIES_POP_UP.isDisplayed() || CLOSE_COOKIES_POP_UP.isEnabled()) {
                clickElementWithFluentWait(CLOSE_COOKIES_POP_UP, "Closing the Cookies Pop-Up");
            }
        } catch (Exception e) {
            Reporter.log("Cookies pop-up not populated");
        }
    }

    public void clickOnViewMap() {
        timeOut(10);
        if (!checkIsDisplayed(VIEW_MAP_LINK)) {
            clickElementWithFluentWait(MY_STORE_LINK, "Opening My Store again");
            clickElementWithFluentWait(VIEW_MAP_LINK, "Clicking on View Map to view store on map");
        } else {
            clickElementWithFluentWait(VIEW_MAP_LINK, "Clicking on View Map to view store on map");
        }
    }

    public void verifyAddressOnMap(String ZipCode) {
        try {
            String address = getText(STORE_ADDRESS_ZIPCODE_ON_MAP);
            Assert.assertEquals(address, ZipCode, "Failed as its not Matched");
            Allure.addAttachment("verifyAddressOnMap", "Zipcode and Address are Matched as Expected");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyAddressOnMap - Failure", "Assertion failed: Zipcode and Address are NOT Matched as Expected" + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void clickOnWishListView() {
        timeOut(10);
        webdriverWaitElementToBeVisible(WISH_LIST_VIEW);
        clickElementWithFluentWait(WISH_LIST_VIEW, "Clicking on WishLists View  ");
    }

    public void removeWishListItems() {
        timeOut(15);
        if (REMOVE_WISH_LIST.isDisplayed()) {
            webdriverWaitElementToBeVisible(REMOVE_WISH_LIST);
            scrollToElement(REMOVE_WISH_LIST);
            clickElementWithFluentWait(REMOVE_WISH_LIST, "Clicking on WishLists View  ");
        } else {
            Reporter.log("No product to remove from wishlist");
        }
    }

    public void deleteWishListItems() {
        if (checkIsDisplayed(DELETE_WISH_LIST)) {
            webdriverWaitElementToBeVisible(DELETE_WISH_LIST);
            scrollToElement(DELETE_WISH_LIST);
            clickElementWithFluentWait(DELETE_WISH_LIST, "Clicking on WishLists View  ");
            timeOut(5000);
            clickElementWithFluentWait(WISH_LIST_REMOVE_BUTTON, "click Wish list Remove Button");
        } else {
            Reporter.log("No Wish_List");
        }
    }

    public void addItemsToWishList() {
        timeOut(5000);
        webdriverWaitElementToBeVisible(ADD_WISHLIST);
        clickByJavascript(ADD_WISHLIST, "CLick WishList button");
        timeOut(5000);
        clickByJavascript(CANCEL_BUTTON, "Wish Create a WishList Name");
    }

    public void createWishList() {
        timeOut(5000);
        webdriverWaitElementToBeVisible(WISHLIST_ICON);
        scrollToElement(WISHLIST_ICON);
        clickByJavascript(WISHLIST_ICON, "CLick WishList button");
        if (!checkIsDisplayed(ADD_WISHLIST)) {
            clickByJavascript(CREATE_NEW_WISHLIST, "click the Create new Wish List");
            timeOut(3000);
            enterByWebelement(NEW_WISHLIST_NAME, "WishList1", "enter New Wishlist Name");
            clickByJavascript(SAVE_BUTTON_FOR_WISH_LIST, "click the Save New List Button");
        }
    }

    public void renameWishList() {
        webdriverWaitElementToBeVisible(WISH_LIST_HEADING);
        Assert.assertTrue(WISH_LIST_HEADING.isDisplayed());
        webdriverWaitElementToBeVisible(RENAME_WISH_LIST);
        clickByWebelement(RENAME_WISH_LIST, "CLick Rename WishList button");
        webdriverWaitElementToBeVisible(EDIT_LIST_NAME);
        EDIT_LIST_NAME.clear();
        enterByWebelement(EDIT_LIST_NAME, "Wish Test", "Rename a WishList Name");
        webdriverWaitElementToBeVisible(EDIT_SAVE_BUTTON);
        clickByWebelement(EDIT_SAVE_BUTTON, "CLick Edit Save button");
    }

    public void performingAddToCartfromWishList() {
        webdriverWaitElementToBeVisible(ADD_TO_CART_BUTTON);
        scrollToElement(ADD_TO_CART_BUTTON);
        clickElementWithFluentWait(ADD_TO_CART_BUTTON, "Clicking on Add to Cart button in WishLists");
        webdriverWaitElementToBeVisible(VIEW_CART);
        scrollToElement(VIEW_CART);
        clickElementWithFluentWait(VIEW_CART, "Clicking on View cart in WishLists View  ");
    }

    public void verifyProductCart() {
        try {
            webdriverWaitElementToBeVisible(NO_OF_ITEMS_IN_CART);
            Assert.assertTrue(NO_OF_ITEMS_IN_CART.isDisplayed());
            Allure.addAttachment("verifyProductCart", "Product is available in cart.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyProductCart - Failure", "Assertion failed: Product is NOT available in cart." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void addAnotherItemsInWishList() {
        timeOut(5000);
        scrollToElement(WISHLIST_ICON);
        webdriverWaitElementToBeVisible(WISHLIST_ICON);
        Assert.assertTrue(WISHLIST_ICON.isDisplayed());
        clickByWebelement(WISHLIST_ICON, "CLick WishList button");
        webdriverWaitElementToBeVisible(ADD_TO_WISHLIST);
        Assert.assertTrue(ADD_TO_WISHLIST.isDisplayed());
        clickByWebelement(ADD_TO_WISHLIST, "CLick New WishList button");
        webdriverWaitElementToBeVisible(ITEM_ADDED_MESSAGE);
        Assert.assertTrue(ITEM_ADDED_MESSAGE.isDisplayed());
        webdriverWaitElementToBeVisible(WISHLIST_CLOSE);
        Assert.assertTrue(WISHLIST_CLOSE.isDisplayed());
        clickByWebelement(WISHLIST_CLOSE, "CLick Close WishList button");
    }

    public void verifyCityandStateInStore() {
        clickOnViewMap();
        Assert.assertTrue(elementIsDisplayed(STORE_ADDRESS, "Store address is displayed"));
    }

    public void verifyStateOfStores(String state) {
        for (int i = 1; i <= 10; i++) {
            String getStoreState = getStoreList(i).getText();
            boolean stateName;
            if (getStoreState.contains(state)){
                stateName = true;
                Reporter.log("State name is available in the store name");
            } else{
                stateName = false;
                Reporter.log("State name is not available in the store name");
            }
        }
    }

    public void clickMakeMyStoreLinkGoogleMap() {
        webdriverWaitElementToBeVisible(STORE_DETAIL_PAGE);
        clickByWebelement(STORE_DETAIL_PAGE, "Clicked on the Store Details option");
        webdriverWaitElementToBeVisible(MAKE_MY_STORE_LINK_GOOGLE_MAP);
        clickByWebelement(MAKE_MY_STORE_LINK_GOOGLE_MAP, "Clicked the make my store link");
        webdriverWaitElementToBeVisible(MAKE_MY_STORE_POP_UP);
        webdriverWaitElementToBeVisible(MAKE_MY_STORE_POP_UP_YES_BUTTON);
        clickByWebelement(MAKE_MY_STORE_POP_UP_YES_BUTTON, "Clicked the Yes button on make my store pop up");
    }

    public void verifyMyStoreIsUpdatedWithState(String state) {
        timeOut(3000);
        webdriverWaitElementToBeVisible(MY_STORE_LINK);
        String myStoreState = getText(STORE_STATE_NAME);
        String storeState = myStoreState.substring(myStoreState.length() - 2);
        Assert.assertEquals(storeState, state, "State name matches with the selected state");
    }

}