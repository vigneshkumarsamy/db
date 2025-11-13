package web.stepdefinitions;

import io.cucumber.java.en.*;
import web.resources.testrunner.PPVA_Migration_Test_Runner;
import web.utils.BaseClass;

import java.awt.*;

public class SOM_Regression_TestSteps extends BaseClass {

    private BaseClass base;

    public SOM_Regression_TestSteps() {
        super(PPVA_Migration_Test_Runner.getBaseInstance());
        this.base = PPVA_Migration_Test_Runner.getBaseInstance();
    }

    @Given("Login with Username and Password from SOM")
    public void login_with_username_and_password_from_som() {
        getSomLoginPage().proceedUnsafeLink();
        getSomLoginPage().doLogin();
    }

    @Given("Verify Home Dashboard appears after Login")
    public void verify_home_dashboard_appears_after_login() {
        getSomHomePage().verifyHomeDashboard();
    }

    @When("User Navigates to Advance Search page")
    public void user_navigates_to_advance_search_page() {
        getSomHomePage().clickOnAdvanceSearch();
    }


    @When("Select Ship to Store fulfillment type")
    public void select_ship_to_store_fulfillment_type() {
        getSomOrderSearchPage().selectShipToStoreFulfillment();
    }

    @When("Select Customer Pickup fulfillment type")
    public void select_customer_pickup_fulfillment_type() {
        getSomOrderSearchPage().selectCustomerPickupFulfillment();
    }

    @When("Apply Search Button")
    public void apply_search_button() {
        getSomOrderSearchPage().clickSearchButton();
    }

    @Then("Verify the Error message when user search's without providing required fields data")
    public void verify_the_error_message_when_user_search_s_without_providing_required_fields_data() {
        getSomOrderSearchPage().verifyErrorMessage();
    }

    @When("Search Order Using Order Number {string}")
    public void search_order_using_order_number(String OrderNum) {
        getSomOrderSearchPage().enterOrderNumber(OrderNum);
        getSomOrderSearchPage().clickSearchButton();
    }

    @Then("Verify the error message while searching with Incorrect Order Number")
    public void verify_the_error_message_while_searching_with_incorrect_order_number() {
        getSomOrderSearchPage().verifyNoOrderFoundMessage();
    }

    @When("Search Order Using First Name {string} and Last Name {string}")
    public void search_order_using_first_name_and_last_name(String firstName, String lastName) {
        getSomOrderSearchPage().enterFirstNameLastName(firstName, lastName);
        getSomOrderSearchPage().clickSearchButton();
    }

    @Then("Verify Order Search Results for {string} and {string}")
    public void verify_order_search_results_for_and(String firstName, String lastName) {
        getSomOrderResultsPage().verifyNameIsMatched(firstName, lastName);
    }

    @When("Verify Order Search Results for Order Number {string}")
    public void verify_order_search_results_for_order_number(String orderNumber) {
        getSomOrderResultsPage().verifyOrderIdIsMatched(orderNumber);
    }

    @When("Search Order Using First Name {string}, Last Name {string} and Phone {string}")
    public void search_order_using_first_name_last_name_and_phone(String firstName, String lastName, String phoneNum) {
        getSomOrderSearchPage().enterFirstNameLastName(firstName, lastName);
        getSomOrderSearchPage().enterPhoneNumber(phoneNum);
        getSomOrderSearchPage().clickSearchButton();
    }

    @When("Verify Order Search Results for First Name {string}, Last Name {string} and Phone {string}")
    public void verify_order_search_results_for_first_name_last_name_and_phone(String firstName, String lastName, String phoneNum) {
        getSomOrderResultsPage().verifyNameIsMatched(firstName, lastName);
        getSomOrderResultsPage().verifyPhoneNumberIsMatched(phoneNum);
    }

    @When("Search Order on Fulfillment Using First Name {string} and Last Name {string}")
    public void search_order_on_fulfillment_using_first_name_last_name_and_phone(String firstName, String lastName) {
        getSomOrderSearchPage().selectShipToStoreFulfillment();
        getSomOrderSearchPage().enterFirstNameLastName(firstName, lastName);
        getSomOrderSearchPage().clickSearchButton();
    }

    @When("Search Order Using First Name {string} and Last Name {string} with Order Status")
    public void search_order_using_first_name_and_last_name_with_order_status(String firstName, String lastName) {
        getSomOrderSearchPage().enterFirstNameLastName(firstName, lastName);
        getSomOrderSearchPage().selectReadyForPickupStatus();
        getSomOrderSearchPage().clickSearchButton();
    }

    @When("Verify Order Search Results for First Name {string} and Last Name {string} with Order Status")
    public void verify_order_search_results_for_first_name_and_last_name_with_order_status(String firstName, String lastName) {
        getSomOrderResultsPage().verifyNameIsMatched(firstName, lastName);
        getSomOrderResultsPage().verifyOrderStatusIsDisplayed();
    }

    @Then("Verify Search Results tab label")
    public void verify_search_results_tab_label() {
        getSomOrderResultsPage().verifySearchResultLabelIsDisplayed();
    }

    @Then("Close the Search page")
    public void close_search_page() {
        getSomOrderSearchPage().clickCloseButton();
    }


    @When("Search Order Using Order Number {string} and Order Status")
    public void search_order_using_order_number_and_order_status(String OrderNum) {
        getSomOrderSearchPage().enterOrderNumber(OrderNum);
        getSomOrderSearchPage().clickSearchButton();
    }

    @When("Verify Order Search Results for Order Number and Status {string}")
    public void verify_order_search_results_for_order_number_and_status(String orderNumber) {
        getSomOrderResultsPage().verifyOrderIdIsMatched(orderNumber);
        getSomOrderResultsPage().verifyOrderStatusIsDisplayed();

    }


    @Then("Selects Status Banner And Verifies Total Number Of Orders For Order Status {string}")
    public void capture_the_total_number_of_orders_based_on_the_selected_order_status(String orderStatus) {
        getSomHomePage().clickBannerOrderStatus(orderStatus);
    }

    @Then("Selects Status Banner Based on BOPIS or Delivery Status And Verifies Total Number Of Orders For Order Status {string}")
    public void capture_the_total_number_of_orders_based_on_bopis_or_delivery_status(String orderStatus) {
        int count= getSomHomePage().bannerOrderStatusIndex(orderStatus);
        getSomHomePage().clickBannerOrderStatusIndex(orderStatus);
        getSomOrderResultsPage().verifiesOrderSearchResultsCount(count);
    }

    @Then("Selects Status Banner for BOPIS or Delivery {string}")
    public void selects_status_banner_for_bopis_or_delivery(String orderStatus) {
        getSomHomePage().clickBannerOrderStatusIndex(orderStatus);
    }


    @Then("Selects Ship To Store Banner And Verifies Total Number Of Orders For Order Status")
    public void capture_number_of_ship_to_store_orders() {
        int count= getSomHomePage().ShipToStoreCount();
        getSomHomePage().clickShipToStore();
        getSomOrderResultsPage().verifiesOrderSearchResultsCount(count);
    }

    @Then("Selects Ship to Store banner")
    public void selects_ship_to_store_banner() {
        getSomHomePage().clickShipToStore();
    }

    @Then("Close the Status Banner")
    public void close_the_status_banner() {
        getSomHomePage().clickCloseButton();
    }

    @Then("Perform click action on Order Number")
    public void perform_click_action_on_order_number() {
        getSomOrderResultsPage().clickOnOrderNumber();
    }

    @Then("Perform click action on Reprint Acknowledgement")
    public void perform_click_action_on_reprint_acknowledgement() {
        getSomHomePage().verifyPageLoad();
        getSomOrderDetailPage().clickOnPrintAcknowledgement();
    }

    @Then("Verify print window is displayed")
    public void verify_print_window_is_displayed() {
        getSomOrderDetailPage().verifyPrintWindow();
    }

    @Then("Selects Order Fulfillment View")
    public void select_order_fulfillment_view() {
        getSomOrderResultsPage().clickOrderFulfillmentView();
    }

    @Then("Verify Home Dashboard appears")
    public void verify_home_dashboard_appears() {
        getSomHomePage().verifyHomeDashboard();
    }

    @Then("Search using SKU Number {string}")
    public void search_using_SKU_number(String SKU_No) {
        getSomOrderResultsPage().searchSKUNo(SKU_No);
    }

    @Then("Provide Customer Information")
    public void Provide_customer_information() {
        getSomOrderResultsPage().clickCustomerInformation();
    }

    @Then("Provide Delivery Service Information")
    public void Provide_delivery_service_information() {
        getSomOrderResultsPage().clickDeliveryService();
    }

    @Then("Provide POS Ticket Number")
    public void provide_POS_ticket_number() {
        getSomOrderResultsPage().clickPOSTicketNumber();
    }

    @Then("Confirms the Order")
    public void confirms_the_order() {
        getSomOrderResultsPage().clickConfirmButton();
    }

    @Then("Focus Browser Window")
    public void focus_browser_window() {

    }

    @Then("Open COM Application")
    public void open_COM_application() {

    }
    @And("Selects Ready for backroom pick checkbox")
    public void selects_ready_for_backroom_pick_checkbox(){
        getSomOrderSearchPage().selectReadyForBackroomPick();
    }

    @When("Selects Start Backroom Pick")
    public void selects_start_backroom_pick(){
        getSomOrderResultsPage().clickStartBackroomPickup();
    }

    @And("Close print window")
    public void close_print_window() throws AWTException {
        getSomOrderDetailPage().closePrintWindow();
    }

    @And("Click on Pick All button")
    public void click_on_pick_all_button(){
        getSomOrderDetailPage().clickPickAll();
    }

    @Then("Perform click on Yes button")
    public void perform_click_on_yes_button(){
        getSomOrderDetailPage().clickYesButton();
    }

    @And("Selects Finish Pick button")
    public void selects_finish_pick_button(){
        getSomOrderDetailPage().clickFinishPick();
    }

    @When("Perform click on Cancel Entire Order option")
    public void perform_click_on_cancel_entire_order_option(){
        getSomOrderDetailPage().clickOnCancelEntireOrder();
    }

    @And("Select cancel reason and choose Inventory Not Found option")
    public void select_cancel_reason_and_choose_inventory_not_found_option(){
        getSomOrderDetailPage().enterCancelReason();
        getSomOrderDetailPage().clickInventoryNotFoundOption();
    }

    @And("Perform click on OK button on Cancellation Confirmation pop up")
    public void perform_click_on_ok_button_on_cancellation_confirmation_pop_up(){
        getSomOrderDetailPage().clickOKOnCancellationConfirmation();
    }

    @Then("Verify order is cancelled")
    public void verify_order_is_cancelled(){
        getSomOrderDetailPage().cancellationVerification();
    }

    @Then("Selects Status Banner for {string}")
    public void selects_status_banner(String orderStatus) {
        getSomHomePage().clickBannerOrderStatus(orderStatus);
    }

    @Then("Select Record Shortage and enter cancel reason")
    public void select_record_shortage_and_enter_cancel_reason(){
        getSomOrderDetailPage().clickRecordShortage();
        getSomOrderDetailPage().enterCancellationReason();
    }
}
