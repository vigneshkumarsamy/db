package web.pageobjects.tscpages;

import genericwrappers.GenericWrapper;
import helperfunctions.CsvDataReader;
import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;
import webutils.LoadProperties;

import java.util.List;
import java.util.Map;

public class HomePage extends GenericWrapper {

    public SoftAssert softAssert = new SoftAssert();

    SearchResultPage searchResultPage = new SearchResultPage(driver);
    ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);

    public HomePage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    StoreDetailsPage storedetails = new StoreDetailsPage(driver);
    CsvDataReader csvDataReader = new CsvDataReader();

    @FindBy(xpath = "//div//label[contains(@class,'MuiFormLabel-root MuiFormLabel')]")
    WebElement NAV_BAR_INNER_TEXT;

    @FindBy(xpath = "//div//label[contains(@class,'MuiFormLabel-root MuiFormLabel')]//following-sibling::a")
    WebElement SHOP_ALL_TEXT;

    private WebElement getNavBarButton(String navbarLink) {
        String xpath = "//button[@data-analytics-link='" + navbarLink + "']";
        return driver.findElement(By.xpath(xpath));
    }

    @FindBy(xpath = "//div[@id='store-locator__my-store']/..")
    WebElement STATE_HOME;

    @FindBy(xpath = "(//a[@data-analytics-link='store locator|view map'])[1]")
    WebElement STATE_LEVEL_LANDING;

    @FindBy(xpath = "//*[@id='onetrust-close-btn-container']/button")
    WebElement CLOSE_COOKIES_POP_UP;

    @FindBy(xpath = "//span[text()='2176 hillsboro rd ste 122']")
    WebElement CLICK_ON_STATE_VERIFY_URL;

    @FindBy(xpath = "//button[@data-testid=\"moreCategoriesButton\"]")
    WebElement MORE_CATEGORY_BUTTON;

    @FindBy(xpath = "//div[@data-title=\"Life Out Here\"]")
    WebElement LIFE_OUT_HERE_TITLE;

    @FindBy(xpath = "//footer[@id=\"footer\"]")
    WebElement FOOTER;

    @FindBy(xpath = "(//input[@aria-label='search'])[1]")
    WebElement SEARCH_FIELD_WEB;

    @FindBy(xpath = "(//input[@aria-label='search'])[3]")
    WebElement SEARCH_FIELD_MOBILE;

    @FindBy(xpath = "(//button[@aria-label='Search']//div[@data-testid='svg-image'])[1]")
    WebElement SEARCH_BUTTON;

    @FindBy(xpath = "(//div[text()='Boots & Shoes'])/..//following::ul//following-sibling::li//a")
    WebElement SHOES_CATEGORY;

    @FindBy(xpath = "//a[.='Shop All']")
    WebElement CATEGORY_SHOP_ALL;

    @FindBy(xpath = "//h3[contains(text(),'Packed Full of Helpful Features and Benefits')]")
    WebElement TRACTOR_SUPPLY_APP_PAGE;


    private WebElement moreCategoryItems(String item) {
        String xpath = "//ul//li//div[text()='" + item + "']";
        return driver.findElement(By.xpath(xpath));
    }

    private WebElement socialMediaIcons(String item) {
        String xpath = "(//ul//li//a[@aria-label='" + item + "'])[1]";
        return driver.findElement(By.xpath(xpath));
    }

    private WebElement lifeOutHereMenuItems(String item) {
        String xpath = "//span[text()='" + item + "']";
        return driver.findElement((By.xpath(xpath)));
    }

    private WebElement manageCookiesTopics(String item) {
        String xpath = "//div/h4[text()='"+item+"']";
        return driver.findElement(By.xpath(xpath));
    }

    private WebElement expandManageCookies(String item) {
        String xpath = "//div/h4[text()='"+item+"']/ancestor::div/button";
        return driver.findElement(By.xpath(xpath));
    }

    private WebElement collapseManageCookies(String item) {
        String xpath = "//h4[text()='"+item+"']/parent::div";
        return driver.findElement(By.xpath(xpath));
    }

    private WebElement manageCookiesContent(String item) {
        String xpath = "(//h4[contains(text(),'" + item + "')]/following::div/p)[1]";
        return driver.findElement(By.xpath(xpath));
    }

    private WebElement saleAndSharingTopics(String item) {
        String xpath = "//ul/li/h5[contains(text(),'" + item + "')]";
        return driver.findElement(By.xpath(xpath));
    }

    private WebElement enableButton(String item) {
        String xpath = "//h4[contains(text(),'" + item + "')]/following-sibling::div/label/span[@class='ot-switch-nob']";
        return driver.findElement(By.xpath(xpath));
    }

    @FindBy(xpath = "//button[@id=\"onetrust-accept-btn-handler\"]")
    WebElement ACCEPT_COOKIES_BUTTON;

    @FindBy(xpath = "//button[@aria-label='Scroll to top']")
    WebElement BACK_TO_TOP_BUTTON;

    private WebElement topCategory(String category) {
        String xpath = "(//a[contains(text(),'" + category + "')])[1]";
        return driver.findElement(By.xpath(xpath));
    }

    private WebElement subCategory(String category) {
        String xpath = "//h3[contains(text(),'" + category + "')]";
        return driver.findElement(By.xpath(xpath));
    }

    private WebElement getShopCategoryUnderMoreCategories(String category) {
        String xpath = "(//div[text()='" + category + "'])";
        return driver.findElement(By.xpath(xpath));
    }

    private WebElement topCategoryUnderMoreCategories(String category) {
        String xpath = "//*[text()='" + category + "']";
        return driver.findElement(By.xpath(xpath));
    }

    private WebElement subCategoryUnderMoreCategories(String category) {
        String xpath = "//*[text()='" + category + "']";
        return driver.findElement(By.xpath(xpath));
    }

    @FindBy(xpath = "//a[@aria-label=\"Tractor Supply Company\"]")
    WebElement HOME_LOGO;

    @FindBy(xpath = "//div[@class='MuiBox-root css-19s7gcj'] | //div[@class='MuiBox-root my-cache-19s7gcj']")
    WebElement MY_STORE_LINK;

    @FindBy(xpath = "(//button[@aria-label=\"Search\"])[1]")
    WebElement SEARCH_ICON;

    @FindBy(xpath = "//input[@placeholder='What can we help you find?']")
    WebElement SEARCH_BAR;

    @FindBy(xpath = "(//button[@aria-label=\"Search by Voice\"])[1]")
    WebElement SEARCH_BY_VOICE;

    @FindBy(xpath = "//button[@id='userButton']")
    WebElement SIGN_IN_LOGO;

    @FindBy(xpath = "//a[contains(@aria-label,' item in cart')]")
    WebElement CART_LOGO;

    private WebElement footerLinksName(String item) {
        String xpath = "(//a[@data-analytics-link='" + item + "'])[1]";
        return driver.findElement(By.xpath(xpath));
    }

    @FindBy(xpath = "//h1[contains(text(),'bluebook')]")
    WebElement BLUE_BOOK_LABEL;

    @FindBy(xpath = "//h2[contains(text(),'Featured Brands')]")
    WebElement TOP_BRANDS_LABEL;

    @FindBy(xpath = "//span[@class='nav-list__heading' and contains(text(),'Pets')]")
    WebElement EXPLORE_LIFE_OUT_HERE_LIST_PET;

    @FindBy(xpath = "//div[text()='Services ']/following-sibling::a")
    WebElement VIEW_ALL_SERVICES;

    @FindBy(xpath = "//section[contains(@class,'header')]")
    WebElement SERVICES_PAGE;

    @FindBy(xpath = "//span[contains(text(),'Purina Moist & Meaty')]")
    WebElement VERIFY_SEARCH;

    @FindBy(xpath = "//div[@class='goto-page']")
    WebElement GO_TO_PAGE;

    @FindBy(xpath = "//a[@aria-current='true']")
    WebElement PAGE_LINK_1;

    @FindBy(xpath = "//a[@aria-label='Page 2']")
    WebElement PAGE_LINK_2 ;

    @FindBy(xpath = "//button[@data-testid='moreCategoriesButton']")
    WebElement MORE_CATEGORY ;

    @FindBy(xpath = "//div[text()='Savings and Offers']|//h3[text()='Savings and Offers']")
    WebElement SAVINGS_AND_OFFERS ;

    @FindBy(xpath = "//div[text()='Sale']")
    WebElement SALE ;

    @FindBy(xpath = "//h1[@class='h1-md col-12 text-center text-capitalize']")
    WebElement SALE_LABEL ;

    @FindBy(xpath = "//div[text()='Clearance']")
    WebElement CLEARANCE ;

    @FindBy(xpath = "//p[contains(@aria-label,'clearance')]")
    WebElement CLEARANCE_LABEL ;

    @FindBy(id = "secure_checkout")
    WebElement SECURE_CHECKOUT ;

    @FindBy(xpath = "//a[@title='Back to fulfillment information']")
    WebElement EDIT_INFORMATION ;

    @FindBy(xpath = "//li/a[text()='Your Privacy Choices']")
    WebElement YOUR_PRIVACY_CHOICES_OPTION ;

    @FindBy(xpath = "//h2[text()='Your Privacy Choices']")
    WebElement YOUR_PRIVACY_CHOICES_TITLE ;

    @FindBy(xpath = "//a[text()='Privacy Request Form']")
    WebElement PRIVACY_REQUEST_FORM_LINK ;

    @FindBy(xpath = "//a[text()='Privacy Policy']")
    WebElement PRIVACY_POLICY_LINK ;

    @FindBy(xpath = "//h4[contains(text(),'Sale and Sharing/Targeted Advertising Cookies')]")
    WebElement SALE_AND_SHARING_TAB ;

    @FindBy(xpath = "//div[text()='Always Active']")
    WebElement ALWAYS_ACTIVE_STATUS ;

    @FindBy(xpath = "//button[text()='Confirm my choices']")
    WebElement CONFIRM_MY_CHOICES_BUTTON ;

    @FindBy(xpath = "//button[@aria-label='Close']")
    WebElement PRIVACY_CHOICES_CLOSE_BUTTON ;


    public String getCurrentURL() {
        timeOut(20000);
        return driver.getCurrentUrl();
    }

    public void verifyURL(String word) {
        String url = getCurrentURL();
        Assert.assertTrue(url.contains(word), "Verify Url in a Product");
        if (url.contains(word)) {
            Reporter.log(word + " is displayed in the url");
        } else {
            Reporter.log(word + " is not displayed in the url");
        }
    }

    public void verifyNavBarIsVisible(String testCaseId) {
        String[] navbarItems = csvDataReader.getTestData("tractorSupplyComFilePath",testCaseId,"NavBarName");
        for (int i = 0; i < navbarItems.length; i++) {
            webdriverWaitElementToBeVisible(getNavBarButton(navbarItems[i]));
            clickByWebelement(getNavBarButton(navbarItems[i]), "NavBarName");
            Assert.assertEquals(getTextByWebElement(NAV_BAR_INNER_TEXT), navbarItems[i]);
            Assert.assertEquals(getTextByWebElement(SHOP_ALL_TEXT), "Shop All");
        }
    }

    public void clickMoreCategoryButton() {
        clickByWebelement(MORE_CATEGORY_BUTTON, "MoreCategoryButton");
    }

    public void verifyMoreCategoryItemsIsVisible(String testCaseId) {
        String[] categories = csvDataReader.getTestData("tractorSupplyComFilePath",testCaseId,"MoreCategory");
        for (int i = 0; i < categories.length; i++) {
            Assert.assertEquals(getTextByWebElement(moreCategoryItems(categories[i])), categories[i]);
        }
    }

    public void verifyLifeOutHereTitle() {
        webdriverWaitElementToBeVisible(LIFE_OUT_HERE_TITLE);
    }

    public void verifyLifeOutHereMenuItem(String testCaseId) {
       String[] menuItems = csvDataReader.getTestData("tractorSupplyComFilePath",testCaseId,"LifeOutMenu");
        for (int i = 0; i < menuItems.length; i++) {
            Assert.assertEquals(getTextByWebElement(lifeOutHereMenuItems(menuItems[i])), menuItems[i]);
        }
    }

    public void verifySocialMediaIcon(String testCaseId) {
        String[] mediaIcons = csvDataReader.getTestData("tractorSupplyComFilePath",testCaseId,"SocialMediaIcon");
        for (int i = 0; i < mediaIcons.length; i++) {
            webdriverWaitElementToBeVisible(socialMediaIcons(mediaIcons[i]));
        }
    }

    public void clickMoreCategoryItem(String item) {
        timeOut(3000);
        scrollToElement(moreCategoryItems(item));
        clickByWebelement(moreCategoryItems(item), "Click More Options");
    }

    public void scrollToFooter() {
        scrolldownTillEnd();
        timeOut(3000);
    }

    public void clickAcceptCookiesButton(){
        try{
            if(checkIsDisplayed(ACCEPT_COOKIES_BUTTON)) {
                clickElementWithFluentWait(ACCEPT_COOKIES_BUTTON, "Accept Cookies Button");
            }
        }catch (Exception e){
            Reporter.log("Cookies Is Not Present ");
        }
    }

    public void navigateToSubCategory(String category1, String category2, String category3) {
        clickAcceptCookiesButton();
        clickByWebelement(getNavBarButton(category1), "Click " + category1);
        clickByWebelement(topCategory(category2), "Click " + category2 + " under " + category1);
        scrollToElement(subCategory(category3));
        clickByWebelement(subCategory(category3), "Click " + category3 + " under " + category2);
    }

    public void clickHomeLogo() {
        scrollToElement(HOME_LOGO);
        clickByWebelement(HOME_LOGO, "Clicking home logo icon");

    }

    public void enterKeywordsSearchBar(String searchData) {
        timeOut(2000);
        if (SEARCH_FIELD_WEB.isDisplayed()) {
            clickByWebelement(SEARCH_FIELD_WEB, "Click On Home Page Search Bar");
            enterByWebelement(SEARCH_FIELD_WEB, searchData, "Entering the Data in Search Bar");
        } else {
            clickByWebelement(SEARCH_FIELD_MOBILE,"");
            enterByWebelement(SEARCH_FIELD_MOBILE, searchData, "Entering the Data in Search Bar");
        }
    }

    public void clickSearchIcon() {
        clickByWebelement(SEARCH_ICON, "Click search icon");
    }

    public void clickBackToTopButton() {
        scrolldownTillEnd();
        clickByWebelement(BACK_TO_TOP_BUTTON, "Clicked Back to top button");
    }

    public void isCompanyLogoDisplayed() {
        elementIsDisplayed(HOME_LOGO, "Company logo is displayed");
    }

    public void isStoreLinkDisplayed() {
        elementIsDisplayed(MY_STORE_LINK, "My store link is available");
    }

    public void isSearchBarDisplayed() {
        elementIsDisplayed(SEARCH_ICON, "Search icon link is available");
        elementIsDisplayed(SEARCH_BAR, "Search bar is available");
        elementIsDisplayed(SEARCH_BY_VOICE, "Search by voice is available");
    }

    public void isSignInLogoDisplayed() {
        elementIsDisplayed(SIGN_IN_LOGO, "Sign in link is available");
    }

    public void isCartLogoDisplayed() {
        elementIsDisplayed(CART_LOGO, "Cart link is available");
    }

    public void verifyFooterIcon(String testCaseId) {
        String[] footerName = csvDataReader.getTestData("tractorSupplyComFilePath",testCaseId,"FooterLinksName");
        for (int i = 0; i < footerName.length; i++) {
            webdriverWaitElementToBeVisible(footerLinksName(footerName[i]));
        }
    }

    public void verifyRecommendedCategory() {
        softAssert.assertTrue(SHOES_CATEGORY.isDisplayed());
    }

    public void validateShopAllInCategory() {

        if (CATEGORY_SHOP_ALL.isDisplayed()) {
            clickByWebelement(CATEGORY_SHOP_ALL, "Clicked Shop All Options inCategory");
        } else {
            Reporter.log("Shop All Option in not Present");
        }
    }

    public void navigateToSubCategoryFromMoreCategories(String category1, String category2, String category3) {
        try {
            webdriverWaitElementToBeClickable(getShopCategoryUnderMoreCategories(category1));
            clickByWebelement(getShopCategoryUnderMoreCategories(category1), "Click " + category1);
            clickByWebelement(subCategoryUnderMoreCategories(category3), "Click " + category3 + " under " + category2);
        } catch (Exception e) {
            clickMoreCategoryButton();
            clickAcceptCookiesButton();
            clickByWebelement(getShopCategoryUnderMoreCategories(category1), "Click " + category1);
            clickByWebelement(topCategoryUnderMoreCategories(category2), "Click " + category2 + " under " + category1);
            scrollToElement(subCategoryUnderMoreCategories(category3));
            clickByWebelement(subCategoryUnderMoreCategories(category3), "Click " + category3 + " under " + category2);
        }
    }

    public void navigateToTopCategoryFromMoreCategories(String category1, String category2) {
        clickAcceptCookiesButton();
        clickByWebelement(getShopCategoryUnderMoreCategories(category1), "Click " + category1);
        clickByWebelement(topCategoryUnderMoreCategories(category2), "Click " + category2 + " under " + category1);
    }

    public void goToBlueBookPage() {
        clickMoreCategoryButton();
        clickMoreCategoryItem("More Options");
        clickMoreCategoryItem("Blue Book");
    }

    public void verifyBlueBookPage() {
        try{
            timeOut(3000);
            Assert.assertTrue(checkIsDisplayed(BLUE_BOOK_LABEL));
            Allure.addAttachment("verifyBlueBookPage", "Blue book page is opened");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyBlueBookPage - Failure", "Assertion failed: Blue book page is NOT opened " + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void goToTopBrandsPage() {
        clickMoreCategoryButton();
        clickMoreCategoryItem("More Options");
        clickMoreCategoryItem("Top Brands");
    }

    public void verifyTopBrandsPage() {
        try{
            Assert.assertTrue(checkIsDisplayed(TOP_BRANDS_LABEL));
            Allure.addAttachment("verifyTopBrandsPage", "Top brands page is displayed");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyTopBrandsPage - Failure", "Assertion failed: Top brands page is NOT displayed " + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifyLifeOutHerePetList() {
        try{
            Assert.assertTrue(checkIsDisplayed(EXPLORE_LIFE_OUT_HERE_LIST_PET));
            Allure.addAttachment("verifyLifeOutHerePetList", "Pet list dropdown is displayed.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyLifeOutHerePetList - Failure", "Assertion failed: Pet list dropdown is NOT displayed " + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void clickViewAll() {
        clickByWebelement(VIEW_ALL_SERVICES, "Clicked the view all element successfully");
    }

    public void verifyServicesPage() {
        try{
            Assert.assertTrue(checkIsDisplayed(SERVICES_PAGE));
            Allure.addAttachment("verifyServicesPage", "Services page is displayed.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyServicesPage - Failure", "Assertion failed: Services page is NOT displayed " + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void verifyTractorSupplyAppPage() {
        try{
            Assert.assertTrue(checkIsDisplayed(TRACTOR_SUPPLY_APP_PAGE));
            Allure.addAttachment("verifyTractorSupplyAppPage", "Tractor Supply App page is displayed.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyTractorSupplyAppPage - Failure", "Assertion failed: Tractor Supply App page is NOT displayed " + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }
    public void verifyStateHomePage() {
        clickByWebelement(STATE_HOME, "State Home");
    }

    public void NavigateToStateLevelLandingPage() {
        clickByWebelement(STATE_LEVEL_LANDING, "State Level Landing");
    }

    public void searchBarCsvDataReader() throws Exception {
        String path = LoadProperties.prop.getProperty(("postProdOrderFilePath"));
        List<Map<String, String>> data = csvDataReader.readCSVWithHeader(path);
        for (Map<String, String> row : data) {
            String item = row.get("SearchItem");
            String multiItem = row.get("MultiItem");
            String delOption = row.get("DeliveryOption");
            String payMethod = row.get("PaymentMethod");
            String cardName = row.get("cardName");
            String AddQty = row.get("AddQty");
            enterKeywordsSearchBar(item);
            searchResultPage.clickChooseOptions();
            searchResultPage.clickOnProductToAddCart();
        }
    }
    public void clickOnStateAndVerifyUrlAndHeading() {
        webdriverWaitElementToBeVisible(CLICK_ON_STATE_VERIFY_URL);
        try {
            if (CLICK_ON_STATE_VERIFY_URL.isDisplayed()) {
                Assert.assertTrue(CLICK_ON_STATE_VERIFY_URL.isDisplayed());
                clickByWebelement(CLICK_ON_STATE_VERIFY_URL, "Verify Url");
                Allure.addAttachment("verify State Level Landing Page", "State Level Landing Page is Exist");
            }
        } catch (AssertionError e) {
            Allure.addAttachment("verifyStateLevelLanding - Failure", "Assertion failed: " + e.getMessage());
            throw e;
        }
    }
    public void searchProduct(String search_item){
        enterByWebelement(SEARCH_BAR, search_item, "Entering the item that needs to be searched");
        clickByWebelement(SEARCH_ICON,"Click on the search Icon");
    }
    public void verifyProduct() {
        elementIsDisplayed(VERIFY_SEARCH, "Verify Search web element is displayed");
    }

    public void verify_pagination_in_PLP_page() {
        try {
            scrollToElement(GO_TO_PAGE);
            webdriverWaitElementToBeVisible(GO_TO_PAGE);
            if (elementIsDisplayed(PAGE_LINK_1, "Verify PAGE_LINK_1 web element is displayed")) {
                org.junit.Assert.assertTrue(elementIsDisplayed(PAGE_LINK_1, "Verify PAGE_LINK_1 web element is displayed"));
                Allure.addAttachment("PAGE_LINK_1-Success", "PAGE_LINK_1 is displayed");
                Reporter.log("Pagination is displayed 1 ");
            } else {
                Allure.addAttachment("PAGE_LINK_1-Failure", "PAGE_LINK_1 is not displayed");
                Reporter.log("Pagination 1 does not Exist");
            }

            if (elementIsDisplayed(PAGE_LINK_2, "Verify PAGE_LINK_2 is displayed")) {
                org.junit.Assert.assertTrue(elementIsDisplayed(PAGE_LINK_2, "Verify PAGE_LINK_2 is displayed"));
                Allure.addAttachment("PAGE_LINK_2-Success", "PAGE_LINK_2 is displayed");
                Reporter.log("Pagination 2 is displayed ");
            } else {
                Allure.addAttachment("PAGE_LINK_2-Failure", "PAGE_LINK_2 is not displayed");
                Reporter.log("Pagination 2 does not Exist");
            }
        } catch (AssertionError e) {
            Allure.addAttachment("PAGE_LINKS-Exception", "Failed to read the pages" +e.getMessage());
            throw e;
        }
    }

    public void moreCategory() {
        clickByWebelement(MORE_CATEGORY, "Click on the More Category");
    }

    public void savingAndOffers() {
        webdriverWaitElementToBeVisible(SAVINGS_AND_OFFERS);
        clickByWebelement(SAVINGS_AND_OFFERS, "Click on the Savings and Offers");
    }

    public void sale() {
        webdriverWaitElementToBeVisible(SALE);
        clickByWebelement(SALE, "Click on the Sale");
    }

    public void verifysalelabel() {
        try {
            webdriverWaitElementToBeVisible(SALE_LABEL);
            org.junit.Assert.assertTrue(elementIsDisplayed(SALE_LABEL, "Verify SALE_LABEL web element is displayed"));
            Allure.addAttachment("SALE_LABEL", "Verifying SALE_LABEL web element in the page");
        } catch (AssertionError e) {
            Allure.addAttachment("SALE_LABEL-Exception", "Failed to validate SALE_LABEL web element" +e.getMessage());
            throw e;
        }
    }

    public void Clearance() {
        webdriverWaitElementToBeVisible(CLEARANCE);
        clickByWebelement(CLEARANCE, "Click on the Clearance");
    }

    public void VerifyClearanceLabel() {
        webdriverWaitElementToBeVisible(CLEARANCE_LABEL);
        clickByWebelement(CLEARANCE_LABEL, "Verify the Clearance label");
    }

    public void clickSecureCheckout() {
        webdriverWaitElementToBeVisible(SECURE_CHECKOUT);
        clickByWebelement(SECURE_CHECKOUT, "Click on Secure Checkout");
    }

    public void VerifyEditPickupInformation() {
        try {
            if(elementIsDisplayed(EDIT_INFORMATION, "Verify EDIT_INFORMATION web element is displayed")){
                org.junit.Assert.assertTrue(elementIsDisplayed(EDIT_INFORMATION, "Verify EDIT_INFORMATION web element is displayed"));
                Allure.addAttachment("EDIT_INFORMATION-Success", "EDIT_INFORMATION web element is displayed");
                Reporter.log("Edit Pickup Information link is displayed");
            } else {
                org.junit.Assert.assertTrue(elementIsDisplayed(EDIT_INFORMATION, "Verify EDIT_INFORMATION web element is displayed"));
                Allure.addAttachment("EDIT_INFORMATION-Failure", "EDIT_INFORMATION web element is not displayed");
                Reporter.log("Edit Pickup Information link does not Exist");
            }
        } catch (AssertionError e) {
            Allure.addAttachment("EDIT_INFORMATION-Exception", "EDIT_INFORMATION exception occurred - " +e.getMessage());
            throw e;
        }
    }

    public void EditPickupInformation() {


    }

    public void clickYourPrivacyChoices() {
        timeOut(15000);
        scrolldownTillEnd();
//        scrollToElement(YOUR_PRIVACY_CHOICES_OPTION);
        timeOut(15000);
        clickByJavascript(YOUR_PRIVACY_CHOICES_OPTION, "Click Your Privacy Choices");

    }

    public void yourPrivacyChoicesWindow() {
        timeOut(3000);
        try {
            webdriverWaitElementToBeVisible(YOUR_PRIVACY_CHOICES_TITLE);
            org.junit.Assert.assertTrue(elementIsDisplayed(YOUR_PRIVACY_CHOICES_TITLE, "Verify Your Privacy Choices web element is displayed"));
            org.junit.Assert.assertEquals(getText(YOUR_PRIVACY_CHOICES_TITLE),"Your Privacy Choices");
            Allure.addAttachment("Your Privacy Choices", "Verifying Your Privacy Choices title in the window");
        } catch (AssertionError e) {
            Allure.addAttachment("Your Privacy Choices-Exception", "Failed to validate Your Privacy Choices web element" +e.getMessage());
            throw e;
        }
    }

    public void privacyRequestForm(){
        scrollToElement(PRIVACY_REQUEST_FORM_LINK);
        clickByWebelement(PRIVACY_REQUEST_FORM_LINK, "Click Privacy Request Form");
        switchToLastWindow();
        timeOut(3000);
        verifyURL("privacyportal");
        closeBrowser();
    }

    public void privacyPolicy(){
        scrollToElement(PRIVACY_POLICY_LINK);
        clickByWebelement(PRIVACY_POLICY_LINK, "Click Privacy Policy hyperlink");
        switchToLastWindow();
        timeOut(5000);
        verifyURL("privacy+policy");
        closeBrowser();
    }

    public void parentWindow(){
        switchToParentWindow();
    }

    public void verifyManageCookiesPreferenceItemsIsVisible(String testCaseId) {
        String[] categories = csvDataReader.getTestData("tractorSupplyComFilePath",testCaseId,"ManageCookiesTopics");
        for (int i = 0; i < categories.length; i++) {
            Assert.assertEquals(getTextByWebElement(manageCookiesTopics(categories[i])), categories[i]);
        }
    }


    public void verifySaleAndSharingItemsIsVisible(String testCaseId) {
        timeOut(3000);
        String[] categories = csvDataReader.getTestData("tractorSupplyComFilePath",testCaseId,"SaleAndSharingTopics");
        for (int i = 0; i < categories.length; i++) {
            Assert.assertEquals(getTextByWebElement(saleAndSharingTopics(categories[i])), categories[i]);
        }
    }

    public void enableAndDisableButton(String item){
        WebElement button_xpath=enableButton(item);
        scrollToElement(button_xpath);
        clickByWebelement(button_xpath,"Click to Disable the "+item);
        timeOut(2000);
        clickByWebelement(button_xpath,"Click to Enable the "+item);
        timeOut(3000);

    }

    public void expandManageCookiesTopics(String item){
        scrollToElement(expandManageCookies(item));
        clickByWebelement(expandManageCookies(item), "Click to expand the "+item);

    }

    public void verifyManageCookiesContent(String item){
        timeOut(3000);
        scrollToElement(manageCookiesContent(item));
        try {
            webdriverWaitElementToBeVisible(manageCookiesContent(item));
            org.junit.Assert.assertTrue(elementIsDisplayed(manageCookiesContent(item), "Verify "+item+" web element is displayed"));
            if(item.contains("Strictly Necessary Cookies")) {
                org.junit.Assert.assertEquals(getText(manageCookiesContent(item)), "These cookies are required for the operation of Tractor Supply Sites and Services (as defined in the Privacy Policy). These cookies do not gather information about you for marketing purposes.");
            } else if (item.contains("Functional Cookies")) {
                org.junit.Assert.assertEquals(getText(manageCookiesContent(item)), "These cookies are used to recognize you when you return to Tractor Supply Sites and Services (as defined in the Privacy Policy). They remember the choices you make (such as your username, or the region you are in) and the changes you make to text size, fonts and other features you can customize. While these cookies can be disabled, this may result in less functionality during your use of our Sites and Services.");
            } else {
                org.junit.Assert.assertEquals(getText(manageCookiesContent(item)), "These cookies allow us and our analytics service providers/processors to count visits and traffic sources, or test new features, so that we can measure and improve the performance of our Sites and Services (as defined in the Privacy Policy), including as part of our analytics practices to improve the content offered. They help us understand how visitors use our Sites and Services, which site or page the user came from, the number of each user’s visits and how long a user stays on the Sites and Services.");
            }
            Allure.addAttachment(item, "Verifying "+item+" content in the window");
        } catch (AssertionError e) {
            Allure.addAttachment(item+"-Exception", "Failed to validate "+item+" web element" +e.getMessage());
            throw e;
        }
    }

    public void verifyAlwaysActiveStatus(String item) {
        try {
            webdriverWaitElementToBeVisible(ALWAYS_ACTIVE_STATUS);
            org.junit.Assert.assertTrue(elementIsDisplayed(ALWAYS_ACTIVE_STATUS, "Verify Always Active Status web element is displayed"));
            org.junit.Assert.assertEquals(getText(ALWAYS_ACTIVE_STATUS),"Always Active");
            Allure.addAttachment("Always Active", "Verifying Strictly necessary Cookies status is Always Active in the window");
        } catch (AssertionError e) {
            Allure.addAttachment("Always Active-Exception", "Failed to validate Always Active status web element" +e.getMessage());
            throw e;
        }

    }

    public void closeButtonIsVisible(){
        try {
            if(elementIsDisplayed(PRIVACY_CHOICES_CLOSE_BUTTON, "Verify CLOSE Button web element is displayed")){
                org.junit.Assert.assertTrue(elementIsDisplayed(PRIVACY_CHOICES_CLOSE_BUTTON, "Verify CLOSE button web element is displayed"));
                Allure.addAttachment("CLOSE_BUTTON-Success", "CLOSE Button web element is displayed in Your Privacy Choices window");
                Reporter.log("CLOSE Button is displayed in Your Privacy Choices window");
            } else {
                org.junit.Assert.assertTrue(elementIsDisplayed(PRIVACY_CHOICES_CLOSE_BUTTON, "Verify CLOSE button web element is displayed"));
                Allure.addAttachment("CLOSE_BUTTON-Failure", "CLOSE Button web element is Not displayed in Your Privacy Choices window");
                Reporter.log("CLOSE Button does not Exist");
            }
        } catch (AssertionError e) {
            Allure.addAttachment("CLOSE_BUTTON-Exception", "CLOSE_BUTTON exception occurred - " +e.getMessage());
            throw e;
        }

    }

    public void confirmMyChoices() {
        timeOut(2000);
        scrollToElement(CONFIRM_MY_CHOICES_BUTTON);
        clickByWebelement(CONFIRM_MY_CHOICES_BUTTON, "Click Confirm My Choices button to save the Privacy Choices");
    }
}
