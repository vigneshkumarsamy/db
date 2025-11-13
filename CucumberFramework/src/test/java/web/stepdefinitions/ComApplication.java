package web.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Reporter;
import web.resources.testrunner.PPVA_Migration_Test_Runner;
import web.utils.BaseClass;
import io.cucumber.datatable.DataTable;

import java.util.List;
import java.util.Map;
import java.util.Properties;


public class ComApplication extends BaseClass {

    private BaseClass base;
    private static Properties prop;

    public ComApplication() {
        super(PPVA_Migration_Test_Runner.getBaseInstance());
        this.base = PPVA_Migration_Test_Runner.getBaseInstance();
    }

    @When("User opens COM application")
    public void click_on_home_link() {
        getLoginPage().launch_com_application();
    }

    @Then("Authenticate With Username And Password From COM")
    public void enterUsernameAndPasswordFromCOM() {
        getLoginPage().proceedUnsafeLink();
        Reporter.log("Entering username and the password on COM app");
        getLoginPage().enterUserName();
        getLoginPage().enterUserPassword();
    }

    @And("Perform Login From COM")
    public void click_on_login_button_from_com() {
        getLoginPage().clickLoginButton();
    }

    @And("Verify Customer Details Page")
    public void verifyCustomerDetailsPage() {
        getCustomerDetailsPage().verifyCustomerDetailsPageTitle();
    }

    @Then("Navigate To Customer Search Page")
    public void click_on_customer_search_link() {
        getHomePage().clickOnCustomerSearchLink();
        getCustomerSearchPage().verifyCustomerSearchTabTitle();
    }

    @Then("Provide Communication Email In Search Field {string}")
    public void enter_the_search_box_field_with_communication_email(String email) {
        getCustomerSearchPage().enterCommunicationEmail(email);
    }

    @Then("Verify Error Message {string} for invalid Search Criteria")
    public void verify_error_message_for_invalid_search_criteria(String errorMessage) {
        getCustomerSearchPage().verifyErrorMessage(errorMessage);

    }

    @Then("Clear All Fields")
    public void clear_fields() {
        getCustomerSearchPage().clearInputFields();
    }

    @Then("Provide First Name {string} And Last Name {string} In Search Field")
    public void enter_the_search_box_field_with_first_and_last_name_and(String firstName, String lastName) {
        getCustomerSearchPage().enterFirstName(firstName);
        getCustomerSearchPage().enterLastName(lastName);
    }

    @Then("Provide Telephone Number {string} In Search Field")
    public void enter_the_search_box_field_with_telephone_number(String phoneNumber) {
        getCustomerSearchPage().enterPhoneNumber(phoneNumber);
    }

    @And("Verify Tax Exempt Tab Is Displayed")
    public void verify_tax_exempt_tab() {
        getCustomerDetailsPage().selectTaxExemptTab();
        getCustomerDetailsPage().verifyTaxExemptTabIsSelected();
    }

    @Then("Create Consumer")
    public void click_on_create_consumer() {
        getHomePage().clickOnCreateCustomerLink();
    }

    @And("Provide Contact Information")
    public void enter_contact_information() {
        String emailId = "testAutomation" + RandomStringUtils.random(10, true, false) + "@tscauto.com";
        getTestContext().setCommunicationEmail(emailId);
        getCreateCustomerPage().enterContactInformation(emailId);
    }

    @Then("Provide Address Details And Apply Changes")
    public void click_on_create_modify_address_link() {
        getCreateCustomerPage().clickOnCreateModifyAddressLink();
    }

    @And("Provide Address Details and click on Apply button Line1 Line2 City State Zipcode")
    public void provideAddressDetailsAndClickOnApplyButton(DataTable dataTable) {
            getCreateCustomerPage().enterAddressDetails(dataTable);
            getCreateCustomerPage().clickOnApplyCustomerAddress();
            getCreateCustomerPage().clickOnOverrideAddressFailureCheckBox();
            getCreateCustomerPage().clickOnApplyCustomerAddressAfterSelection();
    }

    @Then("Open Select Store Link")
    public void click_on_select_store_link() {
        getCreateCustomerPage().clickOnSelectStoreLink();
    }

    @And("Provide Store Details and click on Apply button {string}")
    public void enter_store_details_and_click_on_apply_button(String postalCode) {
        getCreateCustomerPage().enterPostalCodeAndFindNearestStore(postalCode);
        getHomePage().waitToCompleteLoading();
        getCreateCustomerPage().clickOnApplySelectStore();
    }

    @Then("Confirm The Information")
    public void click_on_confirm_button() {
        getCreateCustomerPage().clickOnConfirmButton();
    }

    @And("Verify Default Store {string} is correct")
    public void verify_default_store_is_correct(String defaultStore) {
        getCustomerDetailsPage().verifyDefaultAddress(defaultStore);
    }

    @And("Verify Address {string} is correct")
    public void verify_address_is_correct(String address) {
        getCustomerDetailsPage().verifyShipToAddress(List.of(address.split("_")));
    }

    @Then("Navigate To Home Page of Com Application")
    public void click_on_homelink() {
        getCustomerDetailsPage().clickOnHomeTab();
    }

    @Then("Enter Communication EmailID")
    public void enter_communication_emailID() {
        getCustomerSearchPage().enterCommunicationEmail(getTestContext().getCommunicationEmail());
    }

    @And("Open Manage Consumer link on Customer Details Page")
    public void click_on_manage_consumer_link_on_customer_details_page() {
        getCustomerDetailsPage().clickOnMangeConsumer();
    }

    @And("Provide Updated Address Details and click on Apply Changes Line City State Zipcode")
    public void enter_updated_address_details_and_click_on_apply_button(DataTable dataTable) {
        getCreateCustomerPage().updateAddressDetails(dataTable);
        getCreateCustomerPage().clickOnApplyCustomerAddress();
        getCreateCustomerPage().clickOnOverrideAddressFailureCheckBox();
        getCreateCustomerPage().clickOnApplyCustomerAddressAfterSelection();
    }

    @And("Provide Updated Store Details and click on Apply Changes {string}")
    public void enter_updated_store_details_and_click_on_apply_button(String postalCode1) {
        getCreateCustomerPage().enterPostalCodeAndFindNearestStore(postalCode1);
        getCreateCustomerPage().clickOnApplySelectStore();
    }

    @Then("Perform Search On Customer Search Page")
    public void click_on_search_button_on_customer_search_page() {
        getCustomerSearchPage().clickOnSearchButton();
    }

    @Then("Select Customer ID From The Search List")
    public void click_on_the_customerId_from_the_searchList() {
        getCustomerSearchPage().clickOnFirstCustomerFromTheList();
    }

    @And("Verify Search results Page")
    public void verify_search_results_page() {
        getCustomerSearchPage().verifySearchResultsGridExists();
    }

    @And("Verify Customer ID {string} on Search Table")
    public void verify_customerID_on_search_table(String customerId) {
        getCustomerSearchPage().verifyCustomerId(customerId);
    }

    @And("Provide {string} as Email")
    public void enter_as_email(String arg0) {
        getOrderSearchPage().enterCommunicationEmailId(arg0);
    }

    @Then("Perform Search Using Find Button")
    public void click_on_find_button() {
        getOrderSearchPage().clickOnSearchButton();
    }

    @And("Verify whether user navigates to Order Summary page")
    public void verify_whether_user_navigates_to_order_summary_page() {
        getComOrderSummaryPage().verifyOrderSummaryPageIsDisplayed();
    }

    @And("Select Order Search From Home Page")
    public void click_on_order_search_from_home_page() {
        getHomePage().clickOnOrderSearchLink();
    }

    @Then("Provide Communication EmailID <{string}>")
    public void enter_communication_emailID(String arg0) {
        getCustomerSearchPage().enterCommunicationEmail(getTestContext().getCommunicationEmail());
    }

    @Then("Open Create Order Link")
    public void click_On_Create_Order_Link() {
        getCreateOrderPage().clickCreateOrder();
    }

    @And("Provide Communication Email ID {string} in Create Order Customer Search Page")
    public void enter_communication_emailID_create_order_customer_search_page(String emailID) {
        getCreateOrderPage().enterCommunicationEmailID(emailID);
    }

    @Then("Perform Search in Create Order Customer Search Page")
    public void click_On_Search_Button_In_Create_Order() {
        getCreateOrderPage().clickOnSearchButton();
    }

    @Then("Provide the Product ID {string} and Add it in Create Order Add Products Page and Proceed to Next Step")
    public void enter_The_Product_ID_Go_next(String productId) {
        getCreateOrderPage().enterProductID(productId);
        getCreateOrderPage().clickOnNextButton();
    }

    @And("Provide the Product ID {string} and Add it in Create Order Add Products Page")
    public void enter_The_Product_ID_And_Add_It(String productId) {
        getCreateOrderPage().enterProductID(productId);
    }

    @Then("Click on Next button in Create Order page")
    public void click_on_Next_button_in_create_order_page() {
        getCreateOrderPage().clickOnNextButton();
    }

    @Then("Proceed To Next Step In Create Order Fulfillment Summary Page")
    public void click_on_Next_button_In_Fulfillment_Summary_page() {
        getCreateOrderPage().clickOnCheckBox();
        getCreateOrderPage().clickOnNextButton();
    }

    @And("Verify Payment Confirmation Page")
    public void verify_Payment_Confirmation() {
        getCreateOrderPage().paymentConfirmation();
    }

    @Then("User Navigate to the Payment Confirmation page and Add a New Payment Method")
    public void click_On_Add_Payment_Method_button() {
        getCreateOrderPage().addPCIPalPayment();
    }

    @Then("Perform Adjustments")
    public void manage_Adjustments() {
        getCreateOrderPage().manageAdjustments();
    }

    @And("Verify Adjustments are reflecting on Order Summary")
    public void verify_adjustments_are_reflecting_on_order_Summary() {
        getCreateOrderPage().verifyAdjustments();
    }

    @Then("Provide Promotion Code {string} and Apply it")
    public void enter_promotion_code_and_applyIt(String PromotionCode) {
        getCreateOrderPage().enterPromotionCodeAndApply(PromotionCode);
    }

    @Then("Verify Invalid promotion code messages")
    public void verify_Invalid_Promotion_Code_Messages() {
        getCreateOrderPage().invalidPromotionCodeMessage();
    }

    @Then("User Searches for {string} and Applies")
    public void searches_for_and_press_apply(String zipcode) {
        getCreateOrderPage().enter_zipcode_press_apply(zipcode);
    }

    @And("Verify User is on Add Address Page")
    public void verify_user_is_on_add_address_page() {
        getCreateOrderPage().verify_add_address_page();
    }

    @And("Verify User is on Fulfillment Summary Page {string}")
    public void verify_user_is_on_fulfillment_summary_page(String productName) {
        getCreateOrderPage().verify_order_lines(productName);
    }

    @And("Verify User is on Fulfillment Summary Page")
    public void verify_user_is_on_fulfillment_summary_page() {
        getCreateOrderPage().verify_order_lines();
    }

    @And("Proceed With Unregistered Customer")
    public void click_on_continue_with_unregistered_customer() {
        getCreateOrderPage().click_unregistered_user();

    }

    @And("Proceed to Next Step in Create Order Page")
    public void click_on_next_button_in_create_order_page() {
        getCreateOrderPage().clickOnNextButton();
    }

    @And("Select Option Ship To Home")
    public void select_option_ship_to_home() {
        getCreateOrderPage().select_ship_to_home();
    }

    @Then("Proceed to Next Step from Add Products Page")
    public void click_on_next_button_from_add_products_page() {
        getCreateOrderPage().click_next_button();
    }

    @And("Select order lines in Fulfillment Summary page")
    public void select_order_lines_in_fulfillment_summary_page() {
        getCreateOrderPage().select_order_lines();
    }
    @And("Select order lines in Fulfillment")
    public void select_order_lines_in_fulfillment() {
        getCreateOrderPage().choose_order_lines();
    }

    @Then("Change Level of Service delivery {string}")
    public void change_level_Of_service_delivery(String levelofservice) {
        getCreateOrderPage().change_level_of_service(levelofservice);
    }

    @And("Change to Pickup {string}")
    public void change_to_pickup(String postalcode) {
        getCreateOrderPage().change_to_pickup(postalcode);
    }

    @Then("Navigate Back to Previous Step")
    public void click_on_previous_button() {
        getCreateOrderPage().click_previous_button();
    }

    @And("Verify User is on Add products Page")
    public void verify_user_is_on_add_products_page() {
        getCreateOrderPage().verify_add_product_page();
    }

    @Then("Provide pickup Item {string} and Select Pickup Option")
    public void enter_pickup_item_and_select_pickup_option(String pickupItem) {
        getCreateOrderPage().enterPickupItemAndSelectPickupOption(pickupItem);
    }

    @Then("Provide ShipToHome Item {string} and Ship to Store Option")
    public void enter_SS_item_and_ship_to_store_option(String S2SItem) {
        getCreateOrderPage().enterS2SItemAndSelectShipToStoreOption(S2SItem);
    }

    @Then("Provide DeliverFromStore Item {string} and select Deliver From Store Option")
    public void enter_deliver_from_store_item_and_select_deliver_from_store_option(String D2SItem) {
        getCreateOrderPage().enterD2SItemAndSelectDeliverFromStoreOption(D2SItem);
    }

    @Then("Provide PPW Item {string} and Add it")
    public void enter_PPW_Item_and_add_it(String PPWItem) {
        getCreateOrderPage().enterPPWItemAndAddIt(PPWItem);
    }

    @Then("Provide Gift Card Item {string} and Add it")
    public void enter_gift_card_item_and_addIt(String GCItem) {
        getCreateOrderPage().enterGiftCardItemAndAddIt(GCItem);
    }

    @Then("Verify Fulfillment Summary Page")
    public void verify_Fulfillment_Summary_Page() {
        getCreateOrderPage().verifyFulfillmentSummaryPage();
    }

    @And("Provide Zip Code And Apply on the Pop-Up")
    public void enter_the_zipcode_and_click_apply_on_the_popup() {
        getCreateOrderPage().enterZipAndApply();
    }

    @Then("Capture the Order Number")
    public void capture_the_order_number() {
        getComOrderSummaryPage().captureOrderNumber();
    }

    @Then("Enter captured value as Order Number")
    public void enter_captured_value_as_order_number() {
        getHomePage().enterCapturedOrderNumber();
        getOrderSearchPage().clickOnSearchButton();
    }

    @Then("Provide {string} as Email on Home Page")
    public void provide_as_email_on_home_page(String email) {
        getHomePage().enterOrderEmailId(email);
    }

    @Then("Find Order on Home Page")
    public void find_order_on_home_page() {
        getHomePage().clickOnFindOrder();
    }

    @Then("Verify Order Number")
    public void verify_order_number() {
        getComOrderSummaryPage().verifyOrderNumber();
    }

    @Then("Enter {string} on Order Telephone field")
    public void enter_on_order_telephone_field(String phNumber) {
        getHomePage().enterOrderTelephone(phNumber);
    }

    @Then("Select the first Order Number")
    public void select_the_first_order_number() {
        getOrderSearchPage().clickFirstOrderNumber();
    }

    @Then("Verify Phone Number {string} is correct")
    public void verify_phone_number_is_correct(String Phone) {
        getComOrderSummaryPage().verifyPhoneNumber(Phone);
    }

    @And("User is on the Add LTL Products page for {string}")
    public void user_add_LTL_products_page_for_product_ID(String Product_ID) {
        getCreateOrderPage().enterProductID(Product_ID);
    }

    @And("Proceed from the Add Products page")
    public void proceed_add_products_page() {
        getCreateOrderPage().addProductPage();
    }

    @And("select the order lines on the Fulfillment Summary page")
    public void select_order_lines_fulfillment_summary_page() {
        getCreateOrderPage().selectOrderLine();
    }

    @And("choose the first available delivery date")
    public void choose_first_available_delivery_date() {
        getCreateOrderPage().clickChangeLTLAttributes();
    }

    @And("update the LTL delivery slot to {string}")
    public void update_LTL_delivery_slot(String DeliverySlot) {
        getCreateOrderPage().selectLTLDeliverySlot(DeliverySlot);
    }

    @And("proceed from the Fulfillment Summary page")
    public void proceed_fulfillment_summary_page() {
        getCreateOrderPage().click_next_button();
    }

    @Then("Capture the Draft Order")
    public void capture_draft_order() {
        getCreateOrderPage().draft_order_number();
    }

    @And("Choose Next button")
    public void click_next_button() {
        getCreateOrderPage().click_next_button();
    }

    @And("Save the Draft Order and Confirm")
    public void save_draft_order_and_confirm() {
        getCreateOrderPage().save_draft_order();
    }

    @And("Enter the Order Number from the Saved Draft")
    public void enter_order_number_from_saved_draft() {
        getCreateOrderPage().enter_order_No();
    }

    @And("Continue Through the Steps")
    public void continue_through_steps() {
        getCreateOrderPage().addProductPage();
    }

    @Then("Perform next button {int} times")
    public void perform_next_button_times(Integer int1) {
        getCreateOrderPage().clickNextButton(int1);
    }

    @And("Close the Draft Order")
    public void close_draft_order() {
        getCreateOrderPage().close_draft_order();
    }

    @And("Delete first item and click yes button")
    public void delete_first_item_and_click_yes_button() {
        getCreateOrderPage().delete_button();
    }

    @And("Open Customer Search Link")
    public void open_customer_search_link() {
        getHomePage().clickCustomerSearchLink();
    }

    @And("Choose the Customer Id from the Search List")
    public void choose_the_customer_Id_from_the_search_list() {
        getCustomerSearchPage().clickCustomerID();
    }

}