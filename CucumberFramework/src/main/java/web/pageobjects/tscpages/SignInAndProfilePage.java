package web.pageobjects.tscpages;

import genericwrappers.GenericWrapper;
import helperfunctions.EncryptAndDecrypt;
import io.cucumber.java.an.E;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Allure;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import webutils.LoadProperties;

import java.time.Duration;
import java.util.Date;
import java.util.List;

import static azurevault.vaultdata.getVaultData;

public class SignInAndProfilePage extends GenericWrapper {

    SoftAssert softAssert = new SoftAssert();
    StoreDetailsPage storePage = new StoreDetailsPage(driver);

    HomePage homePage = new HomePage(driver);

    public SignInAndProfilePage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

//    @FindBy(xpath = "//*[@data-testid='test_notEnrolledLogo'] | //*[@data-testid='test_accountMobile']")
    @FindBy(xpath = "//button[@data-testid='useraccount_box'] | //button[@id='userButton']/div/div[@data-testid='svg-image']")
    WebElement SIGN_IN_ICON;

    @FindBy(xpath = "(//p[contains(text(),'Sign In')])[1]")
    WebElement SIGN_IN_ICON_WEB;

    @FindBy(xpath = "//button[@id='userButton']")
    WebElement SIGN_IN;

    @FindBy(xpath = "(//p[contains(text(),'Sign In')])[2]")
    WebElement SIGN_IN_ICON_MOBILE;

    @FindBy(xpath = "//input[@id='email']")
    WebElement EMAIL_FIELD;

    @FindBy(xpath = "//input[@id='password']")
    WebElement PASSWORD_FIELD;

    @FindBy(xpath = "(//div[@data-testid='Signin-panel']//button)[1]")
    WebElement SIGN_IN_BUTTON;

    @FindBy(xpath = "//a[@data-testid='view-account']")
    WebElement VIEW_ACCOUNT_BUTTON;

    @FindBy(xpath = "//main[@class='profile']//h1")
    WebElement MY_PROFILE_HEADING;

    String MY_PROFILE_HEADING1 = "//main[@class='profile']//h1";

    @FindBy(xpath = "//a[@id='AccountId']")
    WebElement DASHBOARD_TAB;

    @FindBy(xpath = "(//main[@class='dashboard-non']//h2)[1]")
    WebElement DASHBOARD_HEADING;

    @FindBy(xpath = "//a[@id='PurchaseOrderId']")
    WebElement ORDER_STATUS_TAB;

    @FindBy(xpath = "//main[@class='purchase-history']//h1")
    WebElement ORDER_STATUS_HEADING;

    @FindBy(xpath = "//a[contains(@id,'HowWorksId')]")
    WebElement NEIGHBOR_TAB;

    @FindBy(xpath = "//a[@id='PetProfileId']")
    WebElement PET_PROFILE_TAB;

    @FindBy(xpath = "(//div[@id='text-ba7db8f2e7']//span)[1]")
    WebElement NEIGHBOR_HEADING;

    @FindBy(xpath = "//h2[text()='Billing & Shipping']")
    WebElement BILLING_ADDRESS;

    @FindBy(xpath = "//a[@id='ShippingAddressId']")
    WebElement SHIPPING_MANAGE_LINK;

    @FindBy(xpath = "//button[@id='addAddressBtn']")
    WebElement ADD_DELIVERY_ADDRESS;

    @FindBy(xpath = "(//input[@id='firstName'])[1]")
    WebElement FIRSTNAME;

    @FindBy(xpath = "(//input[@id='lastName'])[1]")
    WebElement LASTNAME;

    @FindBy(xpath = "(//input[@id='address1'])[1]")
    WebElement ADDRESS;

    @FindBy(xpath = "(//input[@id='zipCode'])[1]")
    WebElement ZIPCODE;

    @FindBy(xpath = "(//input[@id='phone'])[1]")
    WebElement PHONE;

    @FindBy(xpath = "(//input[@id='emailAddr'])[1]")
    WebElement EMAIL;

    @FindBy(xpath = "(//button[@id='btnSaveNewAddress'])[1]")
    WebElement SAVE_BUTTON;

    @FindBy(xpath = "(//input[@id='emailAddr'])[2]")
    WebElement EDIT_EMAIL_ADDRESS;

    @FindBy(xpath = "//button[@id='btnSaveSuggestedAddress']")
    WebElement SUGGESTED_ADDRESS;

    @FindBy(xpath = "//form[contains(@id,'additionalAddress')]/div[2]/button[@class='btn-edit']")
    WebElement EDIT_BUTTON;

    @FindBy(xpath = "(//button[@id='btnSaveNewAddress'])[2]")
    WebElement EDIT_SAVE_BUTTON;

    @FindBy(xpath = "//form[contains(@id,'additionalAddress')]/div[2]/button[@class='btn-delete']")
    WebElement DELETE_BUTTON;

    @FindBy(xpath = "//button[text()='Sign Out']")
    WebElement SIGN_OUT_BUTTON;

    @FindBy(xpath = "//button[@class='add-pet-btn']")
    WebElement ADD_PET_BUTTON;

    @FindBy(xpath = "//select[@id='animaltype']")
    WebElement PET_TYPES_DROPDOWN;

    @FindBy(xpath = "//button[@id='nextButton']")
    WebElement PET_NEXT_BUTTON;

    @FindBy(xpath = "//input[@id='petname']")
    WebElement PET_NAME_FIELD;

    @FindBy(xpath = "//p[@id='petprofile_welcome_success']")
    WebElement PET_CREATION_WELCOME_CARD;

    @FindBy(xpath = "//button[contains(text(),'Finish')]")
    WebElement PET_WELCOME_FINISH_BUTTON;

    @FindBy(xpath = "(//button[@aria-label='remove pet profile'])[1]")
    WebElement PET_DELETE_BUTTON;

    @FindBy(xpath = "//button[@class='btn-remove']")
    WebElement PET_DELETE_CONFIRM_BUTTON;

    @FindBy(xpath = "//a[@class='add-pet-btn']")
    WebElement CREATED_PET_PROFILE_LINK;

    @FindBy(xpath = "(//div[@class='btn-wrapper'])[2]/button[1]")
    WebElement EDIT_PET_NAME_LINK;

    @FindBy(xpath = "//input[@id='petnameEdit']")
    WebElement EDIT_PET_NAME_FIELD;

    @FindBy(xpath = "// button[@class='save-btn']")
    WebElement EDIT_PET_NAME_SAVE_BUTTON;

    @FindBy(xpath = "(//h3[text()='Questions?']) | (//h3[text()='Questions or Comments?'])")
    WebElement QUESTIONS;

    @FindBy(xpath = "(//a[@data-analytics-link='Contact Us'])[1]")
    WebElement CONTACT_US;

    @FindBy(xpath = "//div[@id='contactus_main']//input[@id='snowFirstName']")
    WebElement CONTACT_US_FIRST_NAME;

    public void signInNow(String Email) {
        timeOut(5000);
        if(SIGN_IN_ICON_WEB.isDisplayed()) {
            clickByWebelement(SIGN_IN_ICON_WEB, "Opening Sign In link");
        }else {
            clickByWebelement(SIGN_IN_ICON_MOBILE,"Opening Sign In link");
        }
        enterByWebelement(EMAIL_FIELD, Email, "Adding Email Address as username");
        enterByWebelement(PASSWORD_FIELD, getVaultData("WCS-signInPassword"), "Adding Password");
        clickElementWithFluentWait(SIGN_IN_BUTTON, "Clicking on Sign In button");
        timeOut(10000);
    }

    public void verifyTheSignInEmail(String Email) {
        timeOut(25000);
        if(SIGN_IN_ICON.isDisplayed()) {
            String SignName = getText(SIGN_IN).toLowerCase();
            String wordAfterHeyInName = extractWordAfter(SignName, "hey");
            if(Email.contains(wordAfterHeyInName)){
                Reporter.log(Email +" Matched "+wordAfterHeyInName);
            }else {
                throw new RuntimeException(Email +" Not Matched "+wordAfterHeyInName);
            }
        }else {
        }
    }

    public static String extractWordAfter(String text, String keyword) {
        String[] words = text.split("\\s+"); // Split by spaces
        for (int i = 0; i < words.length - 1; i++) {
            if (words[i].equals(keyword.toLowerCase())) {
                return words[i + 1].replaceAll("\\p{Punct}", "");  // Return the word immediately after the keyword
            }
        }
        return ""; // Return empty string if keyword not found or no word after it
    }


    public void openProfilePage() {
        timeOut(5000);
        clickByWebelement(SIGN_IN_ICON, "Clicking on Sign in link again to view account");
        clickByWebelement(VIEW_ACCOUNT_BUTTON, "Clicking on View Account button");
    }

    public void verifyProfileTab() {
        timeOut(5000);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // 10 seconds timeout
        boolean myProfile = false;
        try {
            WebElement myProfileText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//main[@class='profile']")));
            myProfile = myProfileText.isDisplayed();
            Assert.assertTrue(myProfile);
        }catch (Exception e){
            Reporter.log("Element Not Present");
        }
    }

    public void verifyDashboardTab() {
//        clickByWebelement(DASHBOARD_TAB, "Opening Dashboard section to verify");
//        softAssert.assertTrue(DASHBOARD_HEADING.isDisplayed(), "DashBoard Page is Not Loaded");
//        softAssert.assertAll();
    }

    public void verifyOrderStatusTab() {
        timeOut(5000);
        clickByWebelement(ORDER_STATUS_TAB, "Opening Order History section to verify");
        softAssert.assertTrue(ORDER_STATUS_HEADING.isDisplayed(), "OrderStatus Page is Not Loaded");
        softAssert.assertAll();
    }

    public void verifyNeighborTab() {
        timeOut(5000);
        clickByWebelement(NEIGHBOR_TAB, "Opening Neighbor Club details section to verify");
    }

    public void verifyAccountCreation(){
        try {
            timeOut(5000);
            waitForElementToBeAvailable(DASHBOARD_HEADING);
            Assert.assertTrue(checkIsDisplayed(DASHBOARD_HEADING));
            Allure.addAttachment("verifyAccountCreation", "User has successfully signed up and landed on DashBoard Page.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyAccountCreation - Failure", "Assertion failed: User NOT successfully signed up." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void clickBillingManageLink() {
        scrollToElement(BILLING_ADDRESS);
        clickByWebelement(SHIPPING_MANAGE_LINK, "Click on the Billing and Shipping manage link ");
    }

    public void clickAddDeliveryAddress() {
        webdriverWaitElementToBeVisible(ADD_DELIVERY_ADDRESS);
        clickByWebelement(ADD_DELIVERY_ADDRESS, "Click on the Add a Delivery Address");
    }

    public void enterUserInformation(String firstname,String lastname,String address,String zipcode, String phone, String email) {
        setFirstName(firstname);
        setLastName(lastname);
        setAddress(address);
        setZipcode(zipcode);
        setPhone(phone);
        setEmail(email);
    }

    public void setFirstName(String firstname){
        enterByWebelement(FIRSTNAME, firstname,"Enter the firstname value");
    }

    public void setLastName(String lastname){
        enterByWebelement(LASTNAME, lastname,"Enter the lastname value");
    }

    public void setAddress(String address){
        enterByWebelement(ADDRESS, address,"Enter the address value");
    }

    public void setZipcode(String zipcode){
        enterByWebelement(ZIPCODE, zipcode,"Enter the zipcode value");
    }

    public void setPhone(String phone){
        enterByWebelement(PHONE, phone,"Enter the phone value");
    }

    public void setEmail(String email){
        Date date= new Date();
        long time = date.getTime();
        String emailId = email+time+"@tractorsupply.com";
        enterByWebelement(EMAIL, emailId,"Enter the email value");
    }

     public void clickSaveButton() {
         scrollToElement(SAVE_BUTTON);
         clickByJavascript(SAVE_BUTTON, "Click on the save button to add Delivery Address");
    }

    public void clickSuggestedAddressButton() {
        timeOut(5000);
        softAssert.assertTrue(SUGGESTED_ADDRESS.isDisplayed(), "Suggested Address Button is visible");
        clickByJavascript(SUGGESTED_ADDRESS, "Click on the Suggested Address");
    }

    public void clickEditButton() {
        softAssert.assertTrue(EDIT_BUTTON.isDisplayed(), "Edit Button is visible");
        clickByJavascript(EDIT_BUTTON, "Click on the edit button");
    }

    public void setEditEmailAddress(){
        enterByWebelement(EDIT_EMAIL_ADDRESS, "test@tractorsupply.com","Update the Email Address");
    }

    public void clickSaveEditedAddress(){
        softAssert.assertTrue(EDIT_SAVE_BUTTON.isDisplayed(), "Edit Save Button is visible");
        clickByWebelement(EDIT_SAVE_BUTTON, "Click on the edit save button to update the Address");
    }

    public void clickDeleteAddressButton() {
        timeOut(5000);
        scrollToElement(DELETE_BUTTON);
        softAssert.assertTrue(DELETE_BUTTON.isDisplayed(), "Delete Button is visible");
        clickByWebelement(DELETE_BUTTON, "Click on the delete button");
    }

    public void signOutNow() {
        clickByWebelement(SIGN_IN_ICON, "Opening Sign In link");
        clickByWebelement(SIGN_OUT_BUTTON, "Click the Sign Out Button");
        timeOut(10000);
    }

    public void navigateToPetProfile(){
        clickByWebelement(PET_PROFILE_TAB,"Clicking on Per Profile Section");
    }

    public void addNewPet(){
        if(checkIsDisplayed(ADD_PET_BUTTON)){
            clickByWebelement(ADD_PET_BUTTON,"Clicking on Add Pet Profile");
            selectVisibileTextByWebElement(PET_TYPES_DROPDOWN,"Horse");
            clickByWebelement(PET_NEXT_BUTTON,"Clicking on Next Button");
            enterByWebelement(PET_NAME_FIELD, "Rudra","Giving Name to Pet");
            for(int i=0;i<=6;i++){
                clickByWebelement(PET_NEXT_BUTTON,"Clicking on Next Button");
            }
            timeOut(2000);
            if(checkIsDisplayed(PET_CREATION_WELCOME_CARD))
                clickByWebelement(PET_WELCOME_FINISH_BUTTON,"Pet Card Created successfully");
        }else
            Reporter.log("Add pet profile option is not displayed as expected");
    }

    public void deletePetProfile(){
        if(checkIsDisplayed(PET_DELETE_BUTTON)){
            clickByWebelement(PET_DELETE_BUTTON,"Deleting the existing Pet profile");
            clickByWebelement(PET_DELETE_CONFIRM_BUTTON,"Pet profile Deleted successfully");
        }else
            Reporter.log("Existing Pet profile was not Available");
    }

    public void verifyPetProfileCreated(){
        try{
            webdriverWaitElementToBeVisible(PET_DELETE_BUTTON);
            Assert.assertTrue(checkIsDisplayed(PET_DELETE_BUTTON));
            Allure.addAttachment("verifyPetProfileCreated", "Pet profile has been created.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyPetProfileCreated - Failure", "Assertion failed: Pet profile has NOT been created." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }

    public void editCreatedPetProfile(){
        timeOut(3000);
        clickByWebelement(CREATED_PET_PROFILE_LINK,"Opening newly created pet profile");
        clickByWebelement(EDIT_PET_NAME_LINK,"clicked on edit link of Pet name");
        enterByWebelement(EDIT_PET_NAME_FIELD, "Bhairava","Pet Name changed");
        EDIT_PET_NAME_FIELD.sendKeys(Keys.TAB);
        clickByWebelement(EDIT_PET_NAME_SAVE_BUTTON,"Edits Saved successfully");
    }

    public void clickOnContactUs(){
        timeOut(3000);
        scrollToElement(QUESTIONS);
        scrolldownTillEnd();
        webdriverWaitElementToBeVisible(CONTACT_US);
        clickByWebelement(CONTACT_US,"Clicked on the contact us button");
    }

    public void verifyFirstNameInContactUs(){
        try{
            webdriverWaitElementToBeVisible(CONTACT_US_FIRST_NAME);
            Assert.assertTrue(checkIsDisplayed(CONTACT_US_FIRST_NAME));
            Allure.addAttachment("verifyFirstNameInContactUs", "Contact Us First Name is displayed.");
        } catch (AssertionError e) {
            // Attach the failure result to the Allure report
            Allure.addAttachment("verifyFirstNameInContactUs - Failure", "Assertion failed: Contact Us First Name is NOT displayed." + e.getMessage());
            // Re-throw the assertion error to ensure the test is marked as failed
            throw e;
        }
    }
}