package web.pageobjects.compages;

import genericwrappers.GenericWrapper;
import io.qameta.allure.Allure;
import io.qameta.allure.model.Status;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.Reporter;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ComCreateOrderPage extends GenericWrapper {
    public ComCreateOrderPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public static String DraftOrderNo;

    String discountPrice;

    @FindBy(linkText = "Create Order")
    WebElement CREATE_ORDER;

    @FindBy(xpath = "(//div[@uid='txt_customerEmailAdvanced']//input)[1]")
    WebElement COMMUNICATION_EMAIL;

    @FindBy(xpath = "(//span[text()='Search'])[2]")
    WebElement SEARCH_BUTTON_IN_CREATE_ORDER_PAGE;

    @FindBy(xpath = "(//span[@uid='nextBttn']//span[contains(text(),'Next')])")
    WebElement NEXT_BUTTON_IN_CREATE_ORDER_PAGE;

    @FindBy(xpath = "(//span[text()='Confirm'])")
    WebElement CONFIRM_BUTTON_IN_CREATE_ORDER_PAGE;

    @FindBy(xpath = "//div[@class='gridxRowHeaderHeader']")
    WebElement SELECT_ORDER_LINES;

    @FindBy(xpath = "//div[@uid='OLST_listGrid']//div[@class='gridxMain']//span[@role='checkbox']")
    WebElement FIRST_CHECK_BOX;

    @FindBy(xpath = "//label[text()='Product ID:']//parent::div//following-sibling::div//child::input[@class='dijitReset dijitInputInner']")
    WebElement PRODUCT_ID_FIELD;

    @FindBy(xpath = "//span[@uid='add_item']/span")
    WebElement ADD_BUTTON_IN_PRODUCT_ID_PAGE;

    @FindBy(xpath = "//span[contains(text(),'Payment')]")
    WebElement VERIFY_PAYMENT_CONFIRMATION;

    @FindBy(id = "dijit_form_Button_302_label")
    WebElement ADD_PAYMENT;

    @FindBy(linkText = "Manage Adjustments")
    WebElement MANAGE_ADJUSTMENTS;

    @FindBy(linkText = "Add/Modify")
    List<WebElement> ADD_MODIFY;

    @FindBy(xpath = "//span[text()='Add Charges']")
    WebElement ADD_CHARGES;

    @FindBy(xpath = "(//div[@uid='cmbChargeCategory']//input[@role='textbox'])[1]")
    WebElement CHARGE_CATEGORY;

    @FindBy(xpath = "(//div[@uid='cmbChargeName']//input[@role='textbox'])[1]")
    WebElement CHARGE_NAME;

    @FindBy(xpath = "(//div[@uid='txt_chargeAmount']//input[@type='hidden'])[1]")
    WebElement CHARGE_AMOUNT;

    @FindBy(xpath = "(//div[@uid='cmbApplyTo']//input[@role='textbox'])[1]")
    WebElement APPLY_TO;

    @FindBy(xpath = "(//div[@uid='extn_Discount_txt']//input[@type='text'])[1]")
    WebElement DISCOUNT_FIELD;

    @FindBy(xpath = "(//div[@uid='extn_Adj_ReasonCodes_fs']//input[@role='textbox'])[1]")
    WebElement ADJUSTMENT_REASON;

    @FindBy(xpath = "(//div[@uid='txtNoteText']//textarea)[1]")
    WebElement NOTE_FIELD;

    @FindBy(xpath = "(//div[@uid='AddModifyChargesPopup']//span[@uid='Popup_btnNext'])[2]")
    WebElement APPLY_BUTTON;

    @FindBy(xpath = "//span[@class='messageAction']//span[@style='user-select: none;']")
    WebElement YES_BUTTON;

    @FindBy(xpath = "//span[text()='Close']")
    WebElement CLOSE_BUTTON;

    @FindBy(xpath = "(//span[@class='scDataValue' and contains(text(),'($')])[2]")
    WebElement VERIFY_ADJUSTMENT;

    @FindBy(xpath = "//span[@uid='lblDescription' and contains(text(),'Discount')]/following-sibling::span")
    WebElement DISCOUNT_PRICE;

    @FindBy(xpath = "//span[@uid='lblDescription' and contains(text(),'Discount')]")
    WebElement DISCOUNT_LABEL;

    @FindBy(xpath = "(//span[@class='scDataValue' and contains(text(),'($')])[2]")
    WebElement VERIFY_ADJUSTMENTS ;

    @FindBy(xpath = "(//div[@uid='txtCouponPromoCode']//input)[1]")
    WebElement PROMOTION_CODE;

    @FindBy(xpath = "//span[text()='Apply']")
    WebElement APPLY_BUTTON_IN_PAYMENT_PAGE;

    @FindBy(xpath = "//span[text()='Invalid Promotions']")
    WebElement INVALID_PROMOTION_CODE;

    @FindBy(xpath = "(//div[@aria-label='Delivery Method']//div/input[@type='radio'])[2]")
    WebElement CLICK_ON_PICKUP_OPTION;

    @FindBy(xpath = "(//div[@aria-label='Delivery Method']//div/input[@type='radio'])[4]")
    WebElement SHIP_TO_STORE;

    @FindBy(xpath = "(//div[@aria-label='Delivery Method']//div/input[@type='radio'])[3]")
    WebElement SHIP_TO_HOME;

    @FindBy(xpath = "(//div[@aria-label='Delivery Method']//div/input[@type='radio'])[1]")
    WebElement DELIVER_FROM_STORE;

    @FindBy(xpath = "//span[contains(text(),'Choose Service Options')]")
    WebElement CHOOSE_SERVICE_OPTION;

    @FindBy(xpath = "(//div[@uid='extn_gridx_chooseWarranty']//span[@role='checkbox'])[1]")
    WebElement CHOOSE_PROTECTION_PLAN;

    @FindBy(xpath = "//span[contains(text(),'OK')]")
    WebElement OK_BUTTON;

    @FindBy(xpath = "//span[contains(text(),'Ok')]")
    WebElement DRAFT_ORDER_CONFIRMATION;

    @FindBy(xpath = "//span[text()='Yes']")
    WebElement DELETE_YES_BUTTON;

    @FindBy(xpath = "//table[@class='gridxRowTable']//a[@aria-label='Click to delete the order line ']")
    WebElement DRAFT_DELETE_BUTTON;

    @FindBy(xpath = "//span[text()='Find Order']")
    WebElement FIND_BUTTON;

    @FindBy(xpath = "//input[@id='idx_form_TextBox_0']")
    WebElement ORDER_NUMBER_TEXTBOX;

    @FindBy(xpath = "//label[contains(text(),'Retain the changes')]")
    WebElement SAVE_DRAFT_ORDER;

    @FindBy(xpath = "//span[contains(text(),'Draft Order')]/following-sibling::span[@data-dojo-attach-point='closeNode']")
    WebElement CLOSE_DRAFT_ORDER_BUTTON;

    @FindBy(css = "input[id='idx_form_CurrencyTextBox_0']")
    WebElement GIFT_CARD_AMOUNT;

    @FindBy(xpath = "(//td[text()='1 Each'])[2]")
    WebElement CLICK_ON_STORE_ITEM;

    @FindBy(linkText = "Select Store")
    List<WebElement> SELECT_STORE;

    @FindBy(xpath = "(//div[@uid='Popup_navigationPanel']//span[@role='button'])[1]")
    WebElement CLICK_ON_APPLY_BUTTON;

    @FindBy(xpath = "//td[@sc_platform_celluid='listStore_clmStoreNode_0']")
    WebElement FIRST_STORE_FROM_LIST;

    @FindBy(xpath = "//span[contains(text(),'Draft Order')]")
    WebElement DRAFT_ORDER;

    @FindBy(xpath = "//div[@uid='extn_ZipCode_tb']//div[@role='presentation']//input[@aria-required='true']")
    WebElement ENTER_ZIP_CODE;

    @FindBy(xpath = "//span[@uid='Popup_btnNext']//span[@role='presentation']/span")
    WebElement APPLY_BUTTON_ZIP_CODE_POP_UP;

    @FindBy(xpath = "//span[text()='Fulfillment Summary']")
    WebElement VERIFY_FULFILLMENT_PAGE;

    @FindBy(xpath = "//div[@aria-label='Organizations']//div[@uid='extn_ZipCode_tb']//input")
    WebElement ZIP_CODE;

    @FindBy(xpath = "//div[@aria-label='Organizations']//span[@uid='Popup_btnNext']//span[@role='button']")
    WebElement APPLY_ZIP_CODE;

    @FindBy(xpath = "//span[text()='Add Address']")
    WebElement ADD_ADDRESS;

    @FindBy(xpath = "//div[@uid='orderlinestitlepane']//table[@class='gridxRowTable']//div[@class='productImageDesc']/span")
    WebElement FIRST_PRODUCT;

    @FindBy(linkText = "Continue With Unregistered Customer")
    WebElement UNREGISTERED_USER;

    @FindBy(xpath = "//div[label[text()='Ship To Home']]/div/input")
    WebElement SELECT_SHIP_TO_HOME;

    @FindBy(xpath = "//span[@class='dijitReset dijitInline dijitButtonText' and contains(text(),'Change Level Of Service')]")
    WebElement LEVEL_OF_SERVICE_BUTTON;

    @FindBy(xpath = "//div[@aria-label='Change Level Of Service']/div/div[contains(.,'Level of service:')]/div/div[@role='combobox']/div[@class='dijitReset dijitInputField dijitInputContainer']/input[@type='text' and not(@aria-disabled='true')]")
    WebElement CHANGE_LEVEL_OF_SERVICE_TEXT;

    @FindBy(xpath = "//span[contains(text(),'Apply')]")
    WebElement CLICK_APPLY_IN_LOS;

    @FindBy(xpath = "//div[@role='dialog']//span[contains(text(),'Select Level of Service')]")
    WebElement SELECT_OF_SERVICE_DIALOG;

    @FindBy(xpath = "//*[@id=\"gridx_Grid_7\"]/div[2]/div/div[2]/table/tbody/tr/td/span")
    WebElement SELECT_ORDER_LINE_IN_PICKUP;

    @FindBy(xpath = "//div[@uid='txtZipCode']//input[contains(@id,'idx_form_TextBox_')]")
    WebElement ENTER_POSTAL_CODE;

    @FindBy(xpath = "(//div[@uid='listStore']//tr)[2]")
    WebElement FIRST_STORE_FROM_THE_LIST;

    @FindBy(xpath = "//span[contains(text(),'Find Store')]")
    WebElement FIND_STORE_BUTTON;

    @FindBy(xpath = "//div[@aria-label='Store Selection']//div[@uid='Popup_navigationPanel']//span[contains(text(),'Apply')]")
    WebElement CLICK_APPLY_IN_STORE;

    @FindBy(xpath = "//span[@id='dijit_form_Button_5']")
    WebElement CLICK_PREVIOUS_BUTTON;

    @FindBy(xpath = "//span[contains(text(),'Add Products')]")
    WebElement VERIFY_ADD_PRODUCT_PAGE;

    @FindBy(xpath = "//span[@class='dijitReset dijitInline dijitButtonText' and contains(text(),'Change LTL Attributes')]")
    WebElement CHANGE_LTL_ATTRIBUTES;

    @FindBy(xpath = "//div[@aria-label='Change Level Of Service']//div[contains(.,'Delivery Date')]/div[@class='dijitInline']/div/div[@dojoattachpoint='_buttonNode']")
    WebElement LTL_CHANGE_DATE_DROP_DOWN;

    @FindBy(xpath = "(//div/div[contains(@class,'dijitReset dijitMenuItem') and @role='option'])")
    WebElement FIRST_DATE;

    @FindBy(xpath = "//div[@aria-label='Change Level Of Service']//div[contains(.,'Delivery Slot')]/div[@class='dijitInline']/div//input[@class='dijitReset dijitInputInner']")
    WebElement LTL_DELIVERY_SLOT;

    @FindBy(xpath = "//span[text()='Apply']")
    WebElement APPLY_LTL_SERVICE;

    @FindBy(xpath = "//span[contains(text(),'Change to Pick Up')]")
    WebElement CHANGE_TO_PICK_UP_BUTTON;

    public void clickCreateOrder() {
        timeOut(3000);
        clickElementWithFluentWait(CREATE_ORDER, "Click on create order link");
    }

    public void enterCommunicationEmailID(String emailID) {
        enterByWebelement(COMMUNICATION_EMAIL, emailID, "Enter Communication Email");
    }

    public void clickOnSearchButton() {
        clickElementWithFluentWait(SEARCH_BUTTON_IN_CREATE_ORDER_PAGE, "Click on Search Button");
        waitTillLoadingCompletesOnCOM();
    }

    public void clickOnCheckBox() {
        clickByWebelement(waitForElementToBeInteractable(FIRST_CHECK_BOX), "Click on the product checkbox");
    }

    public void clickOnNextButton() {
        waitUntil(() -> NEXT_BUTTON_IN_CREATE_ORDER_PAGE.isDisplayed());
        scrollToElement(NEXT_BUTTON_IN_CREATE_ORDER_PAGE);
        clickByJavascript(NEXT_BUTTON_IN_CREATE_ORDER_PAGE, "Click on next button with registered user");
        waitTillLoadingCompletesOnCOM();

    }

    public void paymentConfirmation() {
        if (waitForElementToBeInteractable(VERIFY_PAYMENT_CONFIRMATION).getText().contains("Payment")) {
            Allure.step("Payment Confirmation page is displayed successfully");
        } else {
            Allure.step("Payment Confirmation page is not displayed", Status.FAILED);
            addScreenshotToAllureReport();
            Assert.fail("Payment Confirmation page is not displayed");
        }
    }

    public void enterProductID(String productId) {
        scrollUpByPixel();
        enterByWebelement(PRODUCT_ID_FIELD, productId, "Enter Product Id");
        clickElementWithFluentWait(ADD_BUTTON_IN_PRODUCT_ID_PAGE, "Click on Add Button");
        waitTillLoadingCompletesOnCOM();
    }

    public void addPCIPalPayment() {
        clickElementWithFluentWait(ADD_PAYMENT, "Click on Payment Button");
    }

    public void manageAdjustments() {
        webdriverWaitElementToBeVisible(MANAGE_ADJUSTMENTS);
        clickByWebelement(MANAGE_ADJUSTMENTS, "Click On Manage Adjustment");
        waitForElementToBeInteractable(ADD_MODIFY.getLast());
        clickByJavascript(ADD_MODIFY.getLast(), "Click on Add Modify Button");
        waitTillLoadingCompletesOnCOM();
        clickByWebelement(ADD_CHARGES, "Click On Add Charges");
        waitTillLoadingCompletesOnCOM();
        enterByWebelement(CHARGE_CATEGORY, "Discount", "Enter Charge Category");
        enterByWebelement(CHARGE_NAME, "Discount", "Enter Charge Name");
        enterByWebelement(DISCOUNT_FIELD, "10", "Enter Discount");
        enterByWebelement(ADJUSTMENT_REASON, "Competitor Price Match", "Enter Adjustment Reason");
        enterByWebelement(NOTE_FIELD, "Added Charges", "Enter Discount");
        waitUntil(() -> !CHARGE_AMOUNT.getAttribute("value").isEmpty());
        discountPrice = CHARGE_AMOUNT.getAttribute("value");
        clickByWebelement(APPLY_BUTTON, "Click On Apply Button");
        clickByWebelement(YES_BUTTON, "Click On Yes Button");
        timeOut(10000);
        clickByWebelement(CLOSE_BUTTON, "Click On Close Button");
        waitTillLoadingCompletesOnCOM();
    }

    public void verifyAdjustments() {
        waitForElementToBeInteractable(VERIFY_ADJUSTMENTS);
    }

    public void enterPromotionCodeAndApply(String PromotionCode) {
        enterByWebelement(PROMOTION_CODE, PromotionCode, "Enter Promotion Code");
        clickByWebelement(APPLY_BUTTON_IN_PAYMENT_PAGE, "Click On Close Button");
    }

    public void invalidPromotionCodeMessage() {
        try {
            if (waitForElementToBeInteractable(INVALID_PROMOTION_CODE).getText().contains("Invalid Promotions")) {
                Assert.assertTrue(INVALID_PROMOTION_CODE.isDisplayed());
                Allure.addAttachment("Verify Invalid Promotion Code Message", "Invalid Promotion Code Message From Payment Confirmation Page");
            }
        } catch (AssertionError e) {
            Allure.addAttachment("Invalid Promotion Code Message - Failure", "Assertion failed: " + e.getMessage());
        }
    }

    public void enterPickupItemAndSelectPickupOption(String pickupItem) {
        scrollToElementUsingAction(VERIFY_ADD_PRODUCT_PAGE);
        enterByWebelement(waitForElementToBeAvailable(PRODUCT_ID_FIELD), pickupItem, "Enter Pickup Item");
        clickByWebelement(ADD_BUTTON_IN_PRODUCT_ID_PAGE, "Adding given item");
        waitTillLoadingCompletesOnCOM();
        scrollToElement(CLICK_ON_PICKUP_OPTION);
        clickElementWithFluentWait(CLICK_ON_PICKUP_OPTION, "Click On Pickup Option");
        waitTillLoadingCompletesOnCOM();
        selectFirstStore(SELECT_STORE.getFirst());
        waitTillLoadingCompletesOnCOM();
    }

    public void enterS2SItemAndSelectShipToStoreOption(String S2SItem) {
        scrollUpByPixel();
        enterByWebelement(waitForElementToBeAvailable(PRODUCT_ID_FIELD), S2SItem, "Enter S2S Item");
        clickByWebelement(ADD_BUTTON_IN_PRODUCT_ID_PAGE, "Adding given item");
        waitTillLoadingCompletesOnCOM();
        clickByWebelement(waitForElementToBeAvailable(SHIP_TO_STORE), "Click On S2S Option");
        waitTillLoadingCompletesOnCOM();
        selectFirstStore(SELECT_STORE.getFirst());
        waitTillLoadingCompletesOnCOM();
    }

    public void enterD2SItemAndSelectDeliverFromStoreOption(String D2SItem) {
        scrollUpByPixel();
        enterByWebelement(PRODUCT_ID_FIELD, D2SItem, "Enter S2S Item");
        clickByWebelement(ADD_BUTTON_IN_PRODUCT_ID_PAGE, "Adding given item");
        waitTillLoadingCompletesOnCOM();
        clickByWebelement(waitForElementToBeAvailable(DELIVER_FROM_STORE), "Click On Deliver From Store Option");
        waitTillLoadingCompletesOnCOM();
    }

    public void enterPPWItemAndAddIt(String PPWItem) {
        scrollUpByPixel();
        enterByWebelement(PRODUCT_ID_FIELD, PPWItem, "Enter PPW Item");
        clickByWebelement(ADD_BUTTON_IN_PRODUCT_ID_PAGE, "Click on Add Button");
        waitTillLoadingCompletesOnCOM();
        clickByWebelement(CHOOSE_SERVICE_OPTION, "Click on Choose Service Option");
        clickByWebelement(CHOOSE_PROTECTION_PLAN, "Click on Choose Protection Plan");
        clickByWebelement(OK_BUTTON, "Click Ok Button");
        clickByWebelement(waitForElementToBeInteractable(CLICK_ON_STORE_ITEM), "Click on Store Item");
        selectFirstStore(SELECT_STORE.getLast());
        waitTillLoadingCompletesOnCOM();
    }

    public void enterGiftCardItemAndAddIt(String GCItem) {
        scrollUpByPixel();
        enterByWebelement(PRODUCT_ID_FIELD, GCItem, "Enter Gift Card Item Item");
        clickByWebelement(ADD_BUTTON_IN_PRODUCT_ID_PAGE, "Click on Add Button");
        enterByWebelement(GIFT_CARD_AMOUNT, "10", "Enter Gift Card Amount");
    }

    public void verifyFulfillmentSummaryPage() {
        if (waitForElementToBeInteractable(VERIFY_FULFILLMENT_PAGE).getText().contains("Fulfillment Summary")) {
            Allure.step("Fulfillment Summary page is displayed", Status.PASSED);
        } else {
            addScreenshotToAllureReport();
            Allure.step("Fulfillment Summary page is not displayed", Status.FAILED);
            Assert.fail("Fulfillment Summary page is not displayed");
        }
    }

    public void enter_zipcode_press_apply(String zipcode) {
        enterByWebelement(waitForElementToBeInteractable(ZIP_CODE), zipcode, "entering the Zip Code");
        clickByJavascript(APPLY_ZIP_CODE, "Applying zip code");
    }

    public void verify_add_address_page() {
        if (waitForElementToBeInteractable(ADD_ADDRESS).getText().equalsIgnoreCase("Add Address")) {
            Allure.step("Add Address page id displayed successfully", Status.PASSED);
        } else {
            Allure.step("Add address page is not displayed", Status.FAILED);
            addScreenshotToAllureReport();
            Assert.fail("Add address page is not displayed");
        }
    }

    public void verify_order_lines(String productName) {
        if (waitForElementToBeInteractable(FIRST_PRODUCT).getText().equalsIgnoreCase(productName)) {
            Allure.step("Order has been added successfully on the fulfillment summary", Status.PASSED);
        } else {
            Allure.step("Order has not found on the fulfillment summary", Status.FAILED);
            addScreenshotToAllureReport();
            Assert.fail("Order has not found on the fulfillment summary");
        }
    }

    public void verify_order_lines() {
        if (waitForElementToBeInteractable(FIRST_PRODUCT).isDisplayed()) {
            Allure.step("Product exists on the fulfillment summary page", Status.PASSED);
        } else {
            Allure.step("Failed to see an order on the fulfillment summary", Status.FAILED);
            addScreenshotToAllureReport();
            Assert.fail("Failed to see an order on the fulfillment summary");
        }
    }

    public void click_unregistered_user() {
        clickByJavascript(waitForElementToBeInteractable(UNREGISTERED_USER), "Clicking on unregistered user link");
    }

    public void select_ship_to_home() {
        timeOut(3000);
        clickByJavascript(waitForElementToBeInteractable(SELECT_SHIP_TO_HOME), "click on select ship to home button");
    }

    public void change_level_of_service(String levelofservice) {
        clickElementWithFluentWait(LEVEL_OF_SERVICE_BUTTON, "click on change level of service button");
        timeOut(5000);
        clickElementWithFluentWait(CHANGE_LEVEL_OF_SERVICE_TEXT, "click on change level of service button");
        enterByWebelement(CHANGE_LEVEL_OF_SERVICE_TEXT, levelofservice, "entering the level of service");
        CHANGE_LEVEL_OF_SERVICE_TEXT.sendKeys(Keys.ENTER);
        timeOut(5000);
        clickElementWithFluentWait(CLICK_APPLY_IN_LOS, "click on apply button in los");
        if(checkIsDisplayed(CLICK_APPLY_IN_LOS)){
            clickElementWithFluentWait(CLICK_APPLY_IN_LOS,"click on apply button in los");
        }
    }

    public void select_order_lines() {
        timeOut(5000);
        scrollToElementUsingJS(FIRST_CHECK_BOX);
        clickElementWithFluentWait(FIRST_CHECK_BOX,"click on order lines button");
    }
    public void choose_order_lines() {
        timeOut(10000);
        scrollToElementUsingJS(FIRST_CHECK_BOX);
        clickOnCheckBox();
    }

    public void change_to_pickup(String postalcode) {
        timeOut(5000);
        clickElementWithFluentWait(waitForElementToBeInteractable(CHANGE_TO_PICK_UP_BUTTON), "click on change to pickup button");
        enterByWebelement(waitForElementToBeInteractable(ENTER_POSTAL_CODE), postalcode, "Entering postal code");
        clickByJavascript(FIND_STORE_BUTTON, "Clicking on find nearest store");
        clickByJavascript(FIRST_STORE_FROM_THE_LIST, "Select first store");
        timeOut(5000);
        clickElementWithFluentWait(CLICK_APPLY_IN_STORE, "Selecting the newest store from the list");
    }

    public void click_previous_button() {
        timeOut(15000);
        clickElementWithFluentWait(CLICK_PREVIOUS_BUTTON, "click on previous button");
    }

    public void verify_add_product_page() {
        if (waitForElementToBeInteractable(VERIFY_ADD_PRODUCT_PAGE).getText().equalsIgnoreCase("Add Products")) {
            Allure.step("Successfully returned to Add Products Page", Status.PASSED);
        } else {
            Allure.step("Failed to display Add Products page", Status.FAILED);
            addScreenshotToAllureReport();
            Assert.fail("Failed to display Add Products page");
        }
    }

    public void selectFirstStore(WebElement LinkToSelectStore) {
        waitForElementToBeInteractable(LinkToSelectStore);
        clickByWebelement(LinkToSelectStore, "Click on Select Store");
        clickByWebelement(waitForElementToBeInteractable(FIND_STORE_BUTTON), "CLicking on find store");
        clickByWebelement(waitForElementToBeInteractable(FIRST_STORE_FROM_LIST), "selecting first store");
        scrollToElement(waitForElementToBeInteractable(CLICK_ON_APPLY_BUTTON));
        clickByWebelement(CLICK_ON_APPLY_BUTTON, "Click on Apply Button");
    }

    public void enterZipAndApply() {
        timeOut(5000);
        if (waitUntil(() -> ENTER_ZIP_CODE.isDisplayed(), 5)) {
            enterByWebelement(ENTER_ZIP_CODE, "37027", "Entering zip code");
            timeOut(5000);
            clickByWebelement(APPLY_BUTTON_ZIP_CODE_POP_UP, "");
        }
    }

    public void addProductPage() {
        timeOut(3000);
        scrollToElement(NEXT_BUTTON_IN_CREATE_ORDER_PAGE);
        clickByJavascript(NEXT_BUTTON_IN_CREATE_ORDER_PAGE, "click add button");
        if (waitUntil(() -> checkIsDisplayed(NEXT_BUTTON_IN_CREATE_ORDER_PAGE))) {
            clickByJavascript(NEXT_BUTTON_IN_CREATE_ORDER_PAGE, "click add button");
        }
        if (waitUntil(() -> checkIsDisplayed(NEXT_BUTTON_IN_CREATE_ORDER_PAGE))) {
            clickByJavascript(NEXT_BUTTON_IN_CREATE_ORDER_PAGE, "click add button");
        }
    }

    public void clickNextButton(int times){
        for(int i=1;i<=times;i++){
            if (waitUntil(() -> checkIsDisplayed(NEXT_BUTTON_IN_CREATE_ORDER_PAGE))) {
                timeOut(3000);
                scrollToElement(NEXT_BUTTON_IN_CREATE_ORDER_PAGE);
                clickByJavascript(NEXT_BUTTON_IN_CREATE_ORDER_PAGE, "click add button");
            }
        }
        if (waitUntil(() -> !checkIsDisplayed(CONFIRM_BUTTON_IN_CREATE_ORDER_PAGE))) {
            timeOut(3000);
            clickByJavascript(CONFIRM_BUTTON_IN_CREATE_ORDER_PAGE, "click add button");
        }
    }

    public void selectOrderLine() {
        timeOut(5000);
        scrollToElement(SELECT_ORDER_LINES);
        clickElementWithFluentWait(SELECT_ORDER_LINES, "click the Order Line button");
        timeOut(3000);
    }

    public void clickChangeLTLAttributes() {
        timeOut(3000);
        clickByWebelement(CHANGE_LTL_ATTRIBUTES, "click the Order Line button");
        timeOut(3000);
        clickByWebelement(LTL_CHANGE_DATE_DROP_DOWN, "");
        timeOut(2000);
        clickByWebelement(FIRST_DATE, "");
    }

    public void selectLTLDeliverySlot(String DeliverySlot) {
        timeOut(3000);
        enterByWebelement(LTL_DELIVERY_SLOT, DeliverySlot, "");
        clickByWebelement(APPLY_LTL_SERVICE, "");
    }

    public void click_next_button() {
        timeOut(3000);
        if (waitUntil(() -> checkIsDisplayed(NEXT_BUTTON_IN_CREATE_ORDER_PAGE))) {
            timeOut(3000);
            clickByJavascript(NEXT_BUTTON_IN_CREATE_ORDER_PAGE, "click add button");
        }
    }

    public void draft_order_number() {
        String text = getText(DRAFT_ORDER);
        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            DraftOrderNo = matcher.group();
        } else {
            Reporter.log("No Order Number Found");
        }
    }

    public void close_draft_order() {
        timeOut(5000);
        clickByJavascript(CLOSE_DRAFT_ORDER_BUTTON, "click Close button");
    }

    public void save_draft_order() {
        timeOut(3000);
        clickByWebelement(SAVE_DRAFT_ORDER, "click Save Draft Button");
        timeOut(3000);
        clickByWebelement(DRAFT_ORDER_CONFIRMATION, "click Ok button");
    }

    public void enter_order_No() {
        timeOut(3000);
        scrollToElement(ORDER_NUMBER_TEXTBOX);
        enterByWebelement(ORDER_NUMBER_TEXTBOX, DraftOrderNo, "");
        timeOut(3000);
        clickByJavascript(FIND_BUTTON, "click Find button");
    }

    public void delete_button() {
        timeOut(3000);
        webdriverWaitElementToBeVisible(DRAFT_DELETE_BUTTON);
        clickByWebelement(DRAFT_DELETE_BUTTON, "Click Delete button");
        clickByJavascript(DELETE_YES_BUTTON, "");

    }
}
