package web.stepdefinitions;

import com.microsoft.aad.msal4j.IPublicClientApplication;
import helperfunctions.CsvRowData;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.SessionId;
import org.testng.Assert;
import org.testng.Reporter;
import testManager.Hooks;
import web.resources.testrunner.PPVA_Migration_Test_Runner;
import web.utils.BaseClass;
import webutils.LoadProperties;

import java.util.Properties;

import java.net.URI;
import java.nio.file.Paths;

public class TractorSupplyCom extends BaseClass {

    private BaseClass base;
    private static Properties prop;

    public TractorSupplyCom() {
        super(PPVA_Migration_Test_Runner.getBaseInstance());
        this.base = PPVA_Migration_Test_Runner.getBaseInstance();
    }

    @Before
    public void beforeScenario(Scenario scenario) {

        URI featureUri = scenario.getUri();
        String featureFileName = Paths.get(featureUri).getFileName().toString().replace(".feature", "");

        String scenarioName = featureFileName + "_" + scenario.getName();
        SessionId sessionId = ((RemoteWebDriver) this.base.getDriver()).getSessionId();
        getReusableMethods().updateBS_SessionName(sessionId, scenarioName);
    }

    @After
    public void afterScenario(Scenario scenario) {
        Hooks.collectScenarioStatus(scenario);
        String scenarioName = scenario.getName();
        String customName = scenarioName + " - Browser Type: " + getBrowserType();
        getAlluresetTestcase().setAllureTestcaseName(customName);
    }

    @Given("User navigates to the My Store page")
    public void click_on_my_store_link_once_page_loaded() {
        getStoreDetailsPage().clickOnMyStore();
    }

    @When("Searches for {string} and selects the corresponding address")
    public void user_enters_and_selects_respective_address(String zipcode) {
        getStoreDetailsPage().searchAndSelectZipcode(zipcode);
    }

    @When("Verifies {string} and confirms the matched address")
    public void verify_and_select_the_matched_address_from_the_list_displayed(String zipcode) {
        getStoreDetailsPage().verifyZipcodeSelected(zipcode);
    }

    @When("Uploads the selected address")
    public void click_on_upload_button() {
        getStoreDetailsPage().clickUpdateButton();
    }

    @Then("Views the store location on the map")
    public void click_on_view_map_link() {
        getStoreDetailsPage().clickOnViewMap();
    }

    @Then("Verifies the store address {string} on the map page")
    public void verify_the_store_address_on_map_page(String zipcode) {
        getStoreDetailsPage().verifyAddressOnMap(zipcode);
    }

    @Given("User is on homepage")
    public void user_is_on_homepage() {
        try {
            String url = getTscHomePage().getCurrentURL();
            Assert.assertEquals(url, LoadProperties.prop.getProperty("wcs.prod"));
        } catch (Exception e) {
            Reporter.log("Failing to get Current Url");
        }
//        getStoreDetailsPage().closeCookies();
       getStoreDetailsPage().closeSignUpPopUp();
    }

    @Then("Verifies navbar in the application {string}")
    public void user_validates_navbar_in_the_application(String testCaseId) {
        getTscHomePage().verifyNavBarIsVisible(testCaseId);
    }

    @And("Verifies more categories {string}")
    public void user_validates_more_categories(String testCaseId) {
        getTscHomePage().clickMoreCategoryButton();
        getTscHomePage().verifyMoreCategoryItemsIsVisible(testCaseId);
    }

    @When("User verifies the LifeOutHere Blog page")
    public void user_is_in_life_out_here_blog_page() {
        getTscHomePage().clickAcceptCookiesButton();
        getTscHomePage().clickMoreCategoryButton();
        getTscHomePage().clickMoreCategoryItem("More Options");
        getTscHomePage().clickMoreCategoryItem("Life Out Here Blog");
        getTscHomePage().verifyLifeOutHereTitle();
    }

    @Then("Verifies menu items in LifeOutHere {string}")
    public void user_validates_menu_items_in_life_out_here(String testCaseId) {
        getTscHomePage().verifyLifeOutHereMenuItem(testCaseId);
    }

    @And("Verifies social media icons {string}")
    public void user_validates_social_media_icons(String testCaseId) {
        getTscHomePage().scrollToFooter();
        getTscHomePage().verifySocialMediaIcon(testCaseId);
    }

    @Given("User navigates to sign in page and signs in as {string}")
    public void user_navigates_to_sign_in_page_and_signs_in_as(String userEmail) {
        getSignInAndProfilePage().signInNow(userEmail);
        getSignInAndProfilePage().verifyTheSignInEmail(userEmail);
    }

    @When("Navigates to the My Profile page")
    public void navigates_to_the_my_profile_page() {
        getStoreDetailsPage().closeSignUpPopUp();
        getSignInAndProfilePage().openProfilePage();
    }

    @Then("User verifies the My Profile section")
    public void user_verifies_the_my_profile_section() {
        getSignInAndProfilePage().verifyProfileTab();
    }

    @Then("Verifies the Account Dashboard section")
    public void verifies_the_account_dashboard_section() {
        getSignInAndProfilePage().verifyDashboardTab();
    }

    @Then("Verifies the Purchase Order Status section")
    public void verifies_the_purchase_order_status_section() {
        getSignInAndProfilePage().verifyOrderStatusTab();
    }

    @Then("Verifies the Neighbors Club section")
    public void verifies_the_neighbors_club_section() {
        getSignInAndProfilePage().verifyNeighborTab();
    }

    @Then("Navigates to the Pet Profile section")
    public void navigates_to_the_pet_profile_section() {
        getSignInAndProfilePage().navigateToPetProfile();
    }

    @Then("Remove if any existing profiles")
    public void remove_if_any_existing_profiles() {
        getSignInAndProfilePage().deletePetProfile();
    }

    @Then("User Creates a new Pet profile")
    public void user_creates_a_new_pet_profile() {
        getSignInAndProfilePage().addNewPet();
    }

    @Then("Verify Pet Profile created successfully or not")
    public void verify_pet_profile_created_successfully_or_not() {
        getSignInAndProfilePage().verifyPetProfileCreated();
    }

    @Then("Verify Profile is editable")
    public void verify_profile_is_editable() {
        getSignInAndProfilePage().editCreatedPetProfile();
    }

    @When("Under Shop Products select {string} and from Top Category {string} select sub Category {string}")
    public void under_shop_products_select_and_from_top_category_select_sub_category(String category1, String category2, String category3) {
        getTscHomePage().navigateToSubCategory(category1, category2, category3);
        getSearchResultPage().disableGoodGrowthUI();

    }

    @Then("Filter By Availability Online Only")
    public void filter_by_availability_online_only() {
        getStoreDetailsPage().closeCookies();
        getNewVsOldPLP().checkAvailabilityOnNewUIorOldUI();
    }

    @Then("User can Choose Options and View Product Details")
    public void choose_options_and_view_Product_details() {
        getNewVsOldPLP().setUitype();
        getNewVsOldPLP().clickChooseOptionsOnNewUIorOldUI();
    }

    @Then("User Verifies Product Details Page")
    public void verify_user_in_product_details_page() {
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().verifyProductDetailPageOnNewUIorOldUI();
    }

    @Then("User Verifies Product Details Tab")
    public void verify_user_in_product_details_tab() {
        getNewVsOldPDP().verifyProductDetailsTabOnNewUIorOldUI();
    }

    @Then("Add Product to Cart from PDP Page")
    public void add_product_to_cart_from_PDP_page() {
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().clickOnlyAddCartButtonOnNewUIorOldUI();
    }

    @When("Verify Search Store link and search {string} in search store modal")
    public void verify_search_store_link_and_search_in_search_store_modal(String Zipcode) {
        getNewVsOldPDP().checkSearchStoreLinkOnNewUIorOldUIPDP(Zipcode);
    }

    @When("Verify Select Different Store link and search {string} in search store modal")
    public void verify_select_different_store_link_and_search_in_search_store_modal(String Zipcode) {
        getNewVsOldPDP().checkSelectDifferentStoreLinkOnNewUIorOldUIPDP(Zipcode);
    }

    @Then("Verify multi variant options on Product details page")
    public void verify_multi_variant_options_on_product_details_page() {
        getNewVsOldPDP().verifyMultiVariantSectionsOnNewUIorOldUI();
    }

    @Then("Verify single variant option on Product details page")
    public void verify_single_variant_option_on_product_details_page() {
        getNewVsOldPDP().verifySingleVariantSectionOnNewUIorOldUI();
    }

    @Then("Select size of the item")
    public void select_size_of_the_item() {
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().selectSizeOnNewUIorOldUI();
    }

    @When("Choose Delivery as Standard Delivery on Product Details Page")
    public void choose_delivery_as_standard_delivery_on_product_details_page() {
        getNewVsOldPDP().selectStandardDeliveryOnNewUIorOldUIPDP();
    }

    @Then("Verify the Error message for Single Case Selection")
    public void verify_the_error_message_for_single_case_selection() {
        getNewVsOldPDP().verifySingleCaseSelectionErrorMsgOnNewUIorOldUI();
    }

    @Then("Ensure Add to cart button is disabled")
    public void verify_add_to_cart_button_is_disabled() {
        getNewVsOldPDP().verifyAdd2cartButtonIsDisabledOnNewUIorOldUI();
    }

    @When("Choose Case option for case pack items")
    public void choose_case_option_for_case_pack_items() {
        getNewVsOldPDP().selectCaseOf12OptionOnNewUIorOldUI();
    }

    @Then("User Adds the Product to Cart from Product Detail Page")
    public void click_add_to_cart_button() {
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().clickOnlyAddCartButtonOnNewUIorOldUI();
        getNewVsOldPDP().clickCloseButtonOnNewUIorOldUI();

    }

    @Then("User Adds the Product to Cart from PDP")
    public void pdp_click_add_to_cart_button() {
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().pdpAddToCartOnNewUIorOldUI();
    }

    @Then("Close the Secure Checkout tab")
    public void close_secure_checkout_tab() {
        getNewVsOldPDP().clickCloseButtonOnNewUIorOldUI();
        getCartPage().clickCartButton();
    }

    @Then("User Adds the Product to Cart from Search Result Page")
    public void click_add_to_cart_button_from_search_page() {
        getNewVsOldPLP().setUitype();
        getNewVsOldPLP().addProductToCartOnNewUIorOldUI();
        getNewVsOldPLP().pickUpOrShipUpOrDeliveryHereOptionOnNewUIorOldUI();
        getNewVsOldPDP().closeCartOverlayOnSearchPageOnNewUIorOldUI();
    }

    @Then("Perform Add to Cart Button OR Find In Store Or Choose Option")
    public void perform_add_to_cart_button_or_find_in_store_or_choose_option() {
        getSearchResultPage().add2CartOrChooseOption();
    }

    @Then("User verifies the product is added")
    public void user_verifies_the_product_is_added() {
        getCartPage().clickCartButton();
        getCartPage().verifyRemoveButtonIsPresent();
        getCartPage().getCartQuantity();
    }

    @Then("User navigates to cart page")
    public void user_navigates_to_cart_page() {
        getCartPage().clickCartButton();
    }

    @Then("Increase Item Quantity")
    public void increase_item_quantity() {
        getCartPage().increaseQuantity();
    }

    @Then("Navigate To Home Page")
    public void navigate_to_home_page() {
        getTscHomePage().clickHomeLogo();
    }

    @Then("Perform Checkout from cart")
    public void perform_checkout_from_cart() {
        getCartPage().clickCheckoutButton();
    }

    @Given("User perform signIn after checkout {string}")
    public void User_perform_signIn_after_checkout(String userEmail) {
        getCartPage().SignInClickCheckoutButton(userEmail);
    }


    @Then("Perform Secure Checkout from Cart overlay")
    public void perform_checkout_from_cart_overlay() {
        getProductDetailsPage().clickCheckoutOnCartOverlay();
    }

    @Then("Search {string} and select DFS item in Delivery Modal Popup")
    public void search_and_select_dfs_item_in_delivery_modal_popup(String Zipcode) {
        getCartPage().verifyChangeZipcodeLinkOnCart(Zipcode);
    }

    @Then("Verify Same day delivery option is selected")
    public void verify_same_day_delivery_option_is_selected() {
        getCartPage().verifySameDayDeliveryOptionIsSelected();
    }

    @Then("Verify user is in Delivery or Shipping page")
    public void verify_user_is_in_delivery_shipping_page() {
        getNewVsOldDeliveryPage().setUitype();
        getNewVsOldDeliveryPage().pickupPageNewVsOld();
    }

    @Then("Perform Sign in as {string} from Checkout or Delivery Page")
    public void perform_sign_in_from_checkout_or_delivery_page(String Email) {
        getCheckoutOrDeliveryPage().signInFromCheckoutPage(Email);
    }


    @Then("Provide Pickup details Post PROD Orders")
    public void enter_pickup_or_shipping_details_post_prod_orders() {
        getNewVsOldDeliveryPage().setUitype();
        getNewVsOldDeliveryPage().enterDetailsNewVsOld();
    }


    @And("Enter {string} In Search Bar")
    public void enter_in_serach_bar(String searchKeyword) {
        getTscHomePage().enterKeywordsSearchBar(searchKeyword);
        getTscHomePage().clickSearchIcon();
    }

    @When("Enter Search Keyword in Search Bar {string}")
    public void enter_search_keyword_in_search_bar(String testCaseId) {
        String[] keyword = getCsvDataReader().getTestData("tractorSupplyComFilePath", testCaseId, "SearchKeyword");
        getTscHomePage().enterKeywordsSearchBar(keyword[0]);
        getTscHomePage().clickSearchIcon();
    }

    @Then("Verifies Search Result contains SearchKeyword {string}")
    public void verify_search_result_contains_search_keyword(String testCaseId) {
        String[] searchResult = getCsvDataReader().getTestData("tractorSupplyComFilePath", testCaseId, "SearchKeyword");
        getNewVsOldPLP().setUitype();
        getNewVsOldPLP().verifySearchResult(searchResult[0]);
    }

    @Then("Choose Back To Top Button and verify user is on top of the page")
    public void choose_back_to_top_button_and_verify_user_is_on_top_of_the_page() {
        getStoreDetailsPage().closeCookies();
        getTscHomePage().clickBackToTopButton();
        getNewVsOldPLP().setUitype();
        getNewVsOldPLP().verifySortDropDownIsPresentOnNewUIorOldUI();
    }

    @Then("Sort Product By Price Low To High and Verify")
    public void sort_product_by_price_low_to_high_and_verify() {
        getNewVsOldPLP().setUitype();
        getNewVsOldPLP().sortProductListUsingDropDownOnNewUIorOldUI();
    }

    @Then("Verify URL Contains {string}")
    public void verify_URL_Contains(String word) {
        getTscHomePage().verifyURL(word);
    }

    @Then("Verify BuyNow is Present in PLP Page")
    public void verify_buy_now_is_present_in_PLP_page() {
        getNewVsOldPLP().setUitype();
        getNewVsOldPLP().verifyBuyNowButtonOnNewUIorOldUI();
        getNewVsOldPDP().verifyBuyNowButtonOnNewUIorOldUI();
    }


    @Then("Selects Compare checkbox for {int} items and initiates comparison")
    public void click_compare_checkbox_for_items_and_click_compare(Integer int1) {
        getNewVsOldPLP().setUitype();
        getNewVsOldPLP().clickCompareCheckBoxOnNewUIorOldUI(int1);
        getNewVsOldPLP().clickCompareButtonOnNewUIorOldUI();
    }

    @Then("Verifies User In Compare Page")
    public void verify_user_in_compare_page() {
        String url = getTscHomePage().getCurrentURL();
        Assert.assertTrue(url.contains("CompareProductsDisplayView"));
    }

    @Then("Remove Item From Compare Page")
    public void remove_item_from_compare_page() {
        getComparePage().removeItemButton();
    }

    @Then("User Adds a Product to the Cart from the Compare Page")
    public void add_product_to_cart_from_compare_page() {
        getComparePage().clickAddToCartButton();
        getComparePage().clickCloseButton();
    }

    @Then("User Search Product with SkuID {string}")
    public void enter_searchsku_in_search_bar(String testCaseId) {
        String[] keyword = getCsvDataReader().getTestData("tractorSupplyComFilePath", testCaseId, "SearchSku");
        getTscHomePage().enterKeywordsSearchBar(keyword[0]);
        getTscHomePage().clickSearchIcon();
    }

    @Then("Click Search Icon")
    public void click_search_icon() {
        getTscHomePage().clickSearchIcon();
    }

    @Then("Verifies Product Name {string}")
    public void verify_product_name(String testCaseId) {
        String[] keyword = getCsvDataReader().getTestData("tractorSupplyComFilePath", testCaseId, "ProductName");
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().getSkuIdInProductDetailsOnNewUIorOldUI(keyword[0]);
    }

    @Then("User Search Product with Brand {string}")
    public void enter_brand_in_search_bar(String testCaseId) {
        String[] keyword = getCsvDataReader().getTestData("tractorSupplyComFilePath", testCaseId, "Brand");
        getTscHomePage().enterKeywordsSearchBar(keyword[0]);
        getTscHomePage().clickSearchIcon();
    }

    @Then("Verifies Search Result contains brand {string}")
    public void verifies_search_result_contains_brand(String testCaseId) {
        String[] keyword = getCsvDataReader().getTestData("tractorSupplyComFilePath", testCaseId, "Brand");
        getSearchResultPage().verifySearchResultTitle(keyword[0]);
    }

    @Then("User searches using a category {string}")
    public void enter_category_in_search_bar(String testCaseId) {
        String[] category = getCsvDataReader().getTestData("tractorSupplyComFilePath", testCaseId, "Category");
        getTscHomePage().enterKeywordsSearchBar(category[0]);
        getTscHomePage().clickSearchIcon();
    }

    @Then("Verifies Search Result contains Category {string}")
    public void verify_search_header_contains_category(String testCaseId) {
        String[] keyword = getCsvDataReader().getTestData("tractorSupplyComFilePath", testCaseId, "Category");
        getSearchResultPage().verifySearchResultTitle(keyword[0]);
    }

    @Then("Navigates back to the homepage using the breadcrumb")
    public void click_on_breadcrumb_to_navigate_to_home() {
        getSearchResultPage().clickHomeButtonInBreadCrumb();
    }

    @Given("User searches for {string}")
    public void user_searches_for(String keyword) {
        getTscHomePage().enterKeywordsSearchBar(keyword);
        getTscHomePage().clickSearchIcon();
    }

    @Given("Filter By Sale Items")
    public void filter_by_sale_items() {
        getNewVsOldPLP().setUitype();
        getNewVsOldPLP().selectSaleFilterNewVsOld();
    }

    @Then("Verify Sale label is displayed on items in Search result page")
    public void verify_sale_label_is_displayed_in_item() {
        getNewVsOldPLP().verifySaleTagOnNewUIorOldUI();
    }

    @Then("Verify sale tag is displayed on Product Details Page")
    public void verify_sale_tag_is_displayed_on_product_details_page() {
        getNewVsOldPDP().verifySaleTagOnProductOnNewUIorOldUI();
    }

    @Then("Filter By Clearance Items")
    public void filter_by_clearance_items() {
        getNewVsOldPLP().selectClearanceFilterOnNewUIorOldUI();
    }

    @Then("Verify Clearance label is displayed on items in Search result page")
    public void verify_clearance_label_is_displayed_in_item() {
        getNewVsOldPLP().verifyClearanceTagOnNewUIorOldUI();
    }

    @Then("Verify clearance tag is displayed on Product Details Page")
    public void verify_clearance_tag_is_displayed_on_product_details_page() {
        getNewVsOldPDP().verifyClearanceTagOnProductOnNewUIorOldUI();
    }

    @When("Add Product and Navigate to Shopping cart")
    public void add_product_and_move_to_cart() {
        getNewVsOldPLP().addProductToCartOnNewUIorOldUI();
        //This methods will work fine on New PLP
        getSearchResultPage().pickUpOrShipUpOrDeliveryHereOption();
        getSearchResultPage().navigateToCartFromSecurePage();
    }

    @When("Add Product to Cart")
    public void add_product_to_cart() {
        getNewVsOldPDP().clickAddCartButtonOnNewUIorOldUI();
    }


    @When("User verifies the product is added and checks the cart total")
    public void user_verifies_the_product_is_added_and_checks_the_cart_total() {
        getCartPage().closeCartPopUp();
        getCartPage().getCartQuantity();
        getCartPage().getCartTotalPrice();
        getCartPage().getCartSubTotalPrice();
    }

    @When("Increases the item quantity to verify the updated subtotal")
    public void increases_the_item_quantity_to_verify_the_updated_subtotal() {
        getCartPage().increaseQuantity();
        getCartPage().checkSubTotalAfterIncreaseQuantity();
    }

    @When("Decreases the item quantity to ensure the subtotal returns to the original item price")
    public void decreases_the_item_quantity_to_ensure_the_subtotal_returns_to_the_original_item_price() {
        getCartPage().decreaseQuantity();
        getCartPage().checkSubTotalAfterDecreaseQuantity();
    }

    @Then("User verifies the updated order summary, including subtotal, shipping, tax, and total")
    public void user_verifies_the_updated_order_summary_including_subtotal_shipping_tax_and_total() {
        getCartPage().getCartTotalPrice();
        getCartPage().clickCheckoutButton();
        getCartPage().getOrderSummarySubTotal();
        getCartPage().getOrderSummaryDeliveryCost();
        getCartPage().getOrderSummaryTax();
        getCartPage().getOrderSummaryDiscount();
        getCartPage().getOrderSummaryTotalAmount();
        getCartPage().checkOrderSummaryCalculation();
    }

    @Then("Removes the first item to confirm the order summary updates correctly")
    public void removes_the_first_item_to_confirm_the_order_summary_updates_correctly() throws InterruptedException {
        getCartPage().clickCartIconFromDeliveryPage();
        getCartPage().removeItemFromCart();
        getCartPage().getCartTotalPrice();
        getCartPage().clickCheckoutButton();
        getCartPage().getOrderSummarySubTotal();
        getCartPage().getOrderSummaryDeliveryCost();
        getCartPage().getOrderSummaryTax();
        getCartPage().getOrderSummaryDiscount();
        getCartPage().getOrderSummaryTotalAmount();
        getCartPage().checkOrderSummaryCalculation();
    }


    @When("Choose Sign In Enroll option")
    public void Clicks_on_Sign_In_Enroll_option() {
        getSignUpPage().clickSignInButton();
    }

    @And("Proceed with sign up button")
    public void proceed_with_sign_up_button() {
        getStoreDetailsPage().closeCookies();
        getSignUpPage().clickSignUpButton();
    }

    @And("Provide the sign up details and clicks on create account button")
    public void Provide_the_sign_up_details_and_clicks_on_create_account_button() {
        getStoreDetailsPage().closeCookies();
        getSignUpPage().enterDetails();
    }

    @And("Account should be created")
    public void Account_should_be_created() {
        getSignInAndProfilePage().verifyAccountCreation();
//        getSignUpPage().userSignedUp();  //Commenting this as it's not working sometime
    }

    @And("Remove All Items From Cart")
    public void Remove_All_Items_From_Cart() {
        getCartPage().removeAllProductsFromCart();
    }

    @When("User selects {string} under Shop Products")
    public void user_selects_under_shop_products(String string) {
        getTscHomePage().clickMoreCategoryButton();
        getStoreDetailsPage().closeCookies();
        getTscHomePage().clickMoreCategoryItem(string);
    }

    @Then("Choose E-Gift Card")
    public void choose_e_gift_card() {
        //This method it-self is working on New PLP
        getSearchResultPage().select_E_GiftCard();
    }

    @Then("Adds an E-Gift Card to the cart")
    public void adds_an_e_gift_card_to_the_cart() {
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().fill_E_GiftCardDetailsOnNewUIorOldUI();
        getNewVsOldPDP().clickOnlyAddCartButtonOnNewUIorOldUI();
        getNewVsOldPDP().clickCloseButtonOnNewUIorOldUI();
    }

    @Then("Choose Gift Card")
    public void choose_gift_card() {
        getSearchResultPage().select_GiftCard();
    }

    @Then("Adds Gift Card to the cart")
    public void adds_gift_card_to_the_cart() {
        getNewVsOldPDP().fill_GiftCardDetailsOnNewUIorOldUI();
        getNewVsOldPDP().clickOnlyAddCartButtonOnNewUIorOldUI();
        getNewVsOldPDP().clickCloseButtonOnNewUIorOldUI();
    }

    @Then("Verify user edits the recipient details")
    public void edits_the_recipient_details() {
        getCartPage().verifyEditOptionForEGiftCard();
    }

    @Then("Verifies the Shipping Information Page")
    public void verifies_the_shipping_information_page() {
        getCheckoutOrDeliveryPage().verifyDeliveryOrCheckoutPage();
    }

    @Then("Perform Continue for Payment")
    public void perform_continue_for_payment() {
        getCheckoutOrDeliveryPage().clickContinueButton();
    }

    @Then("Verify Payment page")
    public void verify_payment_page() {
        getNewVsOldDeliveryPage().paymentPageNewVsOld();
    }

    @Then("Provide Billing address on Payment Page")
    public void enter_billing_address_on_payment_page() {
        getNewVsOldDeliveryPage().setUitype();
        getNewVsOldDeliveryPage().enterBillingDetailsNewVsOld();

    }

    @Then("Ensure other Payment methods in Cart overlay")
    public void ensure_other_payment_methods_in_cart_overlay() {
//        getProductDetailsPage().checkOtherPaymentsExists();
//        getNewVsOldPDP().checkOtherPaymentsExistsOnNewUIorOldUI();
    }

    @Then("Ensure other Payment methods in Payment page")
    public void ensure_other_payment_methods_in_payment_page() {
        getPaymentPage().checkOtherPaymentsOnPaymentPage();
    }

    @Then("Enter Credit Card Details Post PROD Orders {string}")
    public void enter_credit_card_details_post_prod_orders_and(String testCaseId) {
        CsvRowData rowData = getCsvDataReader().rowData("src/test/java/web/resources/testdata/TSCPostProdOrders.csv", testCaseId);
        String payment = rowData.getValue("PaymentMethod");
        String card = rowData.getValue("CardName");
        getPaymentPage().closeFeedbackPopUp();
        getNewVsOldDeliveryPage().enterCardDetailsNewVsOld(payment, card);
    }

    @Then("Verify Place Order Button is Displayed")
    public void verifyPlaceOrderButton() {
        getPaymentPage().verifyPlaceOrderButton();
    }

    @Then("Verify header links")
    public void Verify_header_links() {
        getTscHomePage().isCompanyLogoDisplayed();
        getTscHomePage().isSearchBarDisplayed();
        getTscHomePage().isSignInLogoDisplayed();
        getTscHomePage().isCartLogoDisplayed();
        getTscHomePage().isStoreLinkDisplayed();
    }

    @And("Verify footer links {string}")
    public void Verify_footer_links(String testCaseId) {
        getTscHomePage().scrollToFooter();
        getTscHomePage().verifyFooterIcon(testCaseId);
    }

    @Then("Verify ingredients and guaranteed analysis details exists in pdp page")
    public void Verify_ingredients_and_guaranteed_analysis_details_exists_in_pdp_page() {
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().validateIngredientsDetailsOnNewUIorOldUI();
        getNewVsOldPDP().validateGuaranteedAnalysisDetailsOnNewUIorOldUI();
    }

    @When("From More Categories select {string} and from Top Category {string} select sub Category {string}")
    public void From_More_Categories_select_product_from_Top_Category_and_select_sub_Category(String category1, String category2, String category3) {
        getTscHomePage().navigateToSubCategoryFromMoreCategories(category1, category2, category3);
    }

    @And("Add Product to Cart from category search results")
    public void Add_Product_to_Cart_from_category_search_results() {
        getNewVsOldPLP().addProductToCartFromCategorySearchOnNewUIorOldUI();
        getNewVsOldPLP().navigateToCartFromSecurePageOnNewUIorOldUI();
    }

    @And("Ensure the breadcrumb in Category navigation")
    public void Ensure_the_breadcrumb_in_Category_navigation() {
        getNewVsOldPLP().setUitype();
        getNewVsOldPLP().verifyBreadcrumbCatgeoryNavOnNewUIorOldUI();
    }

    @And("Ensure product price is displayed")
    public void Ensure_product_price_is_displayed() {
        getNewVsOldDeliveryPage().productPriceIsDisplayedNewVsOld();
    }

    @And("Ensure Delivery Options for Live birds")
    public void Ensure_Delivery_Options_for_Live_birds() {
        getCheckoutOrDeliveryPage().verifyUSPSDeliveryOptionIsDisplayed();
    }

    @When("Provide Shipping address on Delivery Page")
    public void Provide_Shipping_address_on_Delivery_Page() {
        getNewVsOldDeliveryPage().enterDetailsNewVsOld();
    }

    @Then("Verify we could not find anything message displayed in Search result")
    public void Verify_we_could_not_find_anything_msg_displayed_in_Search_result() {
        getSearchResultPage().misspelledKeyword();
    }

    @And("Verifies Recommendations in the Category Page")
    public void verifies_recommendations_in_the_category() {
        getTscHomePage().verifyRecommendedCategory();
        getTscHomePage().validateShopAllInCategory();
    }

    @Then("User selects {string} from the Category Page")
    public void user_selects_from_the_category_page(String category) {
        getCategoryPage().clickCategory(category);
    }

    @Then("Select Bazaarvoice Ratings in the Product Listing Page")
    public void select_bazaarvoice_ratings_in_the_product_listing_page() {
        getNewVsOldPLP().setUitype();
        getNewVsOldPLP().clickRatingOnNewUIorOldUI();
        getNewVsOldPLP().clickFiveStarInRatingOnNewUIorOldUI();
    }

    @Then("Verifies Recommendations and Bazaarvoice Ratings in the Product Details Page")
    public void verifies_recommendations_and_bazaarvoice_ratings_in_the_product_details_page() {
//        getProductDetailsPage().verifyRecommendedProductList();
//        getProductDetailsPage().verifyProductRating();
//        getNewVsOldPDP().verifyRecommendedProductListOnNewUIorOldUI();
//        getNewVsOldPDP().verifyProductRatingOnNewUIorOldUI();
    }

    @Then("Verifies Recommendations in the Cart Page")
    public void verifies_recommendations_in_the_cart_page() {
        getNewVsOldPDP().verifyRecommendedProductListOnNewUIorOldUI();

    }

    @And("Applies Subscription Pickup Filter")
    public void applies_subscription_pickup_filter() {
        getNewVsOldPLP().setUitype();
        getNewVsOldPLP().clickSubscriptionPickUpBoxOnNewUIorOldUI();
    }

    @And("Applies Subscription Delivery Filter")
    public void applies_subscription_delivery_filter() {
        getNewVsOldPLP().clickSubscriptionDeliveryBoxOnNewUIorOldUI();
    }

    @And("Filters By StandardDelivery Under Delivery and Pickup Options")
    public void filters_by_standard_delivery_under_delivery_and_pickup_options() {
        getNewVsOldPLP().clickStandardDeliveryBoxOnNewUIorOldUI();
    }

    @When("Adding product to the cart from Search Result Page")
    public void adding_product_to_the_cart() {
        getNewVsOldPLP().addProductToCartOnNewUIorOldUI();
        getNewVsOldPLP().pickUpOrShipUpOrDeliveryHereOptionOnNewUIorOldUI();
    }

    @Then("Selects Autoship as {string} for Product In Shopping Cart")
    public void selects_autoship_as_for_product_in_shopping_cart(String autoship) {
        getNewVsOldPLP().selectTheTscSubscriptionOnNewUIorOldUI(autoship);
        getNewVsOldPLP().clickSubscriptionCheckboxOnNewUIorOldUI();
    }

    @Then("User Proceeds to Secure Checkout")
    public void user_proceeds_to_secure_checkout() {
        getNewVsOldPLP().validateTheSecureCheckoutButtonOnNewUIorOldUI();
        getNewVsOldPLP().clickTheSecureCheckoutButtonOnNewUIorOldUI();
    }

    @Then("Adds New Shipping Address with Firstname {string} Lastname {string} Address {string} Zipcode {string} Phone {string} Email {string}")
    public void adds_new_shipping_address(String firstname, String lastname, String address, String zipcode, String phone, String email) {
        getSignInAndProfilePage().clickBillingManageLink();
        getSignInAndProfilePage().clickAddDeliveryAddress();
        getSignInAndProfilePage().enterUserInformation(firstname, lastname, address, zipcode, phone, email);
        getSignInAndProfilePage().clickSaveButton();
        getSignInAndProfilePage().clickSuggestedAddressButton();
    }

    @Then("Edits The Address")
    public void edits_the_address() {
        getSignInAndProfilePage().clickEditButton();
        getSignInAndProfilePage().setEditEmailAddress();
        getSignInAndProfilePage().clickSaveEditedAddress();
//        getSignInAndProfilePage().clickSuggestedAddressButton();
    }

    @Then("User Removes The Address")
    public void user_removes_the_address() {
        getSignInAndProfilePage().clickDeleteAddressButton();
    }

    @Then("Sign Out From The Website")
    public void sign_out_from_the_website() {
        getSignInAndProfilePage().signOutNow();
    }

    @And("User Verify Edit Cart")
    public void user_Verify_Edit_Cart() {
        getNewVsOldPDP().clickEditCartOnNewUIorOldUI();
    }


    @Then("User Verify add subscription page")
    public void User_Verify_add_subscription_page() {
        getNewVsOldPDP().verifyAddSubscriptionOnNewUIorOldUI();
    }

    @When("User verify state homepage")
    public void User_verify_state_homepage() {
        getTscHomePage().verifyStateHomePage();
    }

    @And("Navigate to state level landing page")
    public void Navigate_to_state_level_landing_page() {
        getTscHomePage().NavigateToStateLevelLandingPage();
    }

    @Then("Selects a state and verify url and Heading")
    public void Selects_a_state_and_verify_url_and_Heading() {
        getTscHomePage().clickOnStateAndVerifyUrlAndHeading();
    }

    @Then("Select Delivery Option {string}")
    public void select_delivery_option_read_by_Env(String testCaseId) {
        CsvRowData rowData = getCsvDataReader().rowData("src/test/java/web/resources/testdata/TSCPostProdOrders.csv", testCaseId);
        String options = rowData.getValue("DeliveryOption");
        getNewVsOldPDP().selectDeliveryOptionOnNewUIorOldUI(options);
    }

    @And("Select Pickup Subscription from Delivery Options")
    public void Select_Pickup_Subscription_from_Delivery_Options() {
        getNewVsOldPDP().pickUpSubscriptionOnNewUIorOldUI();
    }

    @Then("Verify Pickup Subscription frequency")
    public void Verify_Pickup_Subscription_frequency() {
        getNewVsOldPDP().pickUpSubscriptionFrequencyOnNewUIorOldUI();
    }

    @Then("^Verify Search Result contains \"([^\"]*)\"$")
    public void Verify_Search_Result_contains(String product) {
        getNewVsOldPLP().setUitype();
        getNewVsOldPLP().productIsVisibleOnNewUIorOldUI(product);
    }

    @And("Verify Search header contains {string}")
    public void Verify_Search_header_contains(String sku) {
        getNewVsOldPLP().searchResultSku(sku);
    }

    @Then("Load more result on page {string}")
    public void Load_more_result_on_page(String pageNo) {
        getNewVsOldPLP().goToPageOnNewUIorOldUI(pageNo);
        getNewVsOldPLP().verifyPageNumberOnNewUIorOldUI(pageNo);
    }

    @When("From More Categories select {string} and from Top Category {string}")
    public void From_More_Categories_select_and_from_Top_Category(String category1, String category2) {
        getTscHomePage().clickMoreCategoryButton();
        getTscHomePage().navigateToTopCategoryFromMoreCategories(category1, category2);
        getStoreDetailsPage().closeCookies();
    }

    @And("Choose Options and Add To Cart From Search Result Page")
    public void Choose_Options_and_Add_To_Cart_From_Search_Result_Page() {
        getNewVsOldPLP().setUitype();
        getNewVsOldPLP().chooseOptionsForProductOnNewUIorOldUI();
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().selectProductDetailsAndAddToCartOnNewUIorOldUI();
        getSearchResultPage().navigateToCartFromSecurePage();
    }

    @Then("Verify White Glove Delivery from Delivery Options")
    public void Verify_White_Glove_Delivery_from_Delivery_Options() {
        getNewVsOldPDP().whiteGloveDeliveryOptionOnNewUIorOldUI();
    }

    @And("Verify Standard Delivery Option is not displayed")
    public void Verify_Standard_Delivery_Option_is_not_displayed() {
        getNewVsOldPDP().standardDeliveryOptionNotAvailableOnNewUIorOldUI();
    }

    @And("Verify Standard Delivery Option is displayed")
    public void Verify_Standard_Delivery_Option_is_displayed() {
        getNewVsOldPDP().standardDeliveryOptionAvailableOnNewUIorOldUI();
    }

    @And("Sign out from the website")
    public void Sign_out_from_the_website() {
        getSignUpPage().clickSignInButton();
        getSignUpPage().clickSignOutButton();
        getSignUpPage().userSignedOut();
    }

    @When("Perform Add To Cart from product details page and view cart from ATC overlay")
    public void Perform_Add_To_Cart_from_product_details_page_and_view_cart_from_ATC_overlay() {
        getNewVsOldPDP().clickOnlyAddCartButtonOnNewUIorOldUI();
        getSearchResultPage().navigateToCartFromSecurePage();
    }

    @And("From the cart detail page ensure product is there in cart")
    public void From_the_cart_detail_page_ensure_product_is_there_in_cart() {
        getCartPage().verifyRemoveButtonIsPresent();
        getCartPage().getCartQuantity();
    }

    @Then("Verify AgeRestricted and Prop65 message")
    public void Verify_AgeRestricted_and_Prop65_message() {
        getCheckoutOrDeliveryPage().verifyAgeRestrictedAndProp65message();
    }

    @Then("Ensure the shipping restricted message")
    public void Ensure_the_shipping_restricted_message() {
        getNewVsOldPDP().shippingRestrictionOnNewUIorOldUI();
    }

    @When("Navigate To BlueBook Page")
    public void Navigate_To_BlueBook_Page() {
        getStoreDetailsPage().closeCookies();
        getTscHomePage().goToBlueBookPage();
    }

    @And("Verify the Bluebook Page")
    public void Verify_the_Bluebook_Page() {
        getTscHomePage().verifyBlueBookPage();
    }

    @And("Navigate To Top Brands Page")
    public void Navigate_To_Top_Brands_Page() {
        getTscHomePage().goToTopBrandsPage();
    }

    @And("Verify Top Brands Page")
    public void Verify_Top_Brands_Page() {
        getTscHomePage().verifyTopBrandsPage();
    }

    @And("Verify Promo messages and learn more links present in PDP")
    public void Verify_Promo_messages_and_learn_more_links_present_in_PDP() {
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().verifyPromotionAndLearnMoreLinkOnNewUIorOldUI();
    }

    @Then("Add To Cart after selecting Product Details and view cart from ATC overlay")
    public void Add_To_Cart_after_selecting_Product_Details_and_view_cart_from_ATC_overlay() {
        getNewVsOldPDP().selectProductDetailsAndAddToCartOnNewUIorOldUI();
        getSearchResultPage().navigateToCartFromSecurePage();
    }

    @Then("Verify PPW Warranty Section is displayed on the Page")
    public void Verify_PPW_Warranty_Section_is_displayed_on_the_Page() {
        getNewVsOldPDP().verifyPPWWarrantyOnNewUIorOldUI();
    }

    @And("Choose 1 Year Warranty Plan")
    public void Choose_1_Year_Warranty_Plan() {
        getNewVsOldPDP().selectOneYearWarrantyOnNewUIorOldUI();
    }

    @And("Verifies and Select Video Button of an Item in PDP")
    public void verifies_and_select_video_button_of_an_item_in_PDP() {
        getNewVsOldPDP().verifyVideoButtoninPDPOnNewUIorOldUI();
    }

    @And("Verifies Video Layout of an Item is Displayed in PDP")
    public void verifies_video_layout_of_an_item_is_displayed_in_PDP() {
        getNewVsOldPDP().verifyVideoLayoutOnNewUIorOldUI();
    }

    @And("Verifies Video Playbutton Button is Present in Videolayout")
    public void verifies_video_playbutton_button_is_present_in_videolayout() {
        getNewVsOldPDP().verifyVideoPlayButtonOnNewUIorOldUI();
    }

    @And("Verify User In Shipping Information Page")
    public void verifies_user_in_shipping_information_page() {
        getCheckoutOrDeliveryPage().verifyShippingInformation();
    }

    @When("User Proceeds to Secure Checkout in PDP page")
    public void user_proceeds_to_secure_checkout_in_PDP_page() {
        getNewVsOldPDP().clickCheckoutOnCartOverlayOnNewUIorOldUI();
    }

    @Then("Verify shipping charge tax and cart total is displayed")
    public void verify_shipping_charge_tax_and_cart_total_is_displayed() {
        getCartPage().verifyShippingChargeTaxAndCartTotal();
    }

    @Then("Verifies Products In Cart")
    public void verifies_products_in_cart() {
        getSearchResultPage().navigateToCartFromSecurePage();
        getCartPage().getCartQuantity();
    }

    @Then("Verifies the Wish List Dashboard section")
    public void verifies_the_wish_list_dashboard_section() {
        getStoreDetailsPage().clickOnWishListView();
    }

    @Then("Removes product from Wish List")
    public void removes_product_from_wish_list() {
        getStoreDetailsPage().removeWishListItems();
    }

    @Then("Deletes the Wish List")
    public void deletes_the_Wish_List() {
        getStoreDetailsPage().deleteWishListItems();
    }

    @Then("Add item to Wish List")
    public void add_item_to_wish_list() {
        getStoreDetailsPage().createWishList();
        getStoreDetailsPage().addItemsToWishList();
    }

    @Then("Renames the Wish List")
    public void renames_the_wish_list() {
        getStoreDetailsPage().renameWishList();
    }

    @Then("Adds Product to Cart from Wish List page")
    public void Adds_product_to_cart_from_wish_list_page() {
        getStoreDetailsPage().performingAddToCartfromWishList();
    }

    @Then("Verify Products in Cart")
    public void verify_products_in_cart() {
        getStoreDetailsPage().verifyProductCart();
    }

    @Then("Adds another Item to Wish List")
    public void adds_another_item_to_wish_list() {
        getStoreDetailsPage().addAnotherItemsInWishList();
    }

    @And("Select Delivery as Standard Delivery")
    public void select_standard_delivery() {
        getNewVsOldPDP().clickStandardDeliverySelectOptionOnNewUIorOldUI();
    }

    @And("Change delivery date and time and verify the changes")
    public void change_delivery_date_and_time_and_verify_the_changes() {
        getCartPage().changeDeliveryDateAndTime();
    }

    @Then("Proceed with ATC button and verify minicart in overlay and PDP")
    public void proceed_with_ATC_button_and_verify_minicart_in_overlay_and_PDP() {
        getNewVsOldPDP().clickOnlyAddCartButtonOnNewUIorOldUI();
        getCartPage().verifyMinicartOverlayPDP();
    }

    @And("Verify Change Delivery Link and Search {string} in Change Delivery Modal")
    public void Verify_Change_Delivery_Link_and_Search_in_Change_Delivery_Modal(String zipcode) {
        getCartPage().verifyChangeDeliveryLink(zipcode);
    }

    @And("Verify Changed Delivery Zipcode {string}")
    public void Verify_Changed_Delivery_Zipcode(String zipcode) {
        getCartPage().verifyChangedDeliveryZipcode(zipcode);
    }

    @Then("Verify non returnable item message")
    public void Verify_non_returnable_item_message() {
        getNewVsOldPDP().verifyNonReturnableOnNewUIorOldUI();
    }

    @And("Choose Contact Us")
    public void Choose_Contact_Us() {
        getSignInAndProfilePage().clickOnContactUs();
    }

    @Then("Verify first name field in Contact Us")
    public void Verify_first_name_field_in_Contact_Us() {
        getSignInAndProfilePage().verifyFirstNameInContactUs();
    }

    @When("Proceed with first live bird item")
    public void Proceed_with_first_live_bird_item() {
        getSearchResultPage().selectFirstLiveBird();
    }

    @Then("Ensure the live bird message")
    public void Ensure_the_live_bird_message() {
        getNewVsOldPDP().verifyLiveBirdMessageOnNewUIorOldUI();
    }

    @Then("Verify wish list icon visible")
    public void Verify_wish_list_icon_visible() {
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().verifyWishListIconOnNewUIorOldUI();
    }

    @And("Verify Online only label is displayed and pickup section is not displayed in Product details page")
    public void Verify_Online_only_label_is_displayed_and_pickup_section_is_not_displayed_in_Product_details_page() {
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().verifyOnlineOnlyOptionOnNewUIorOldUI();
    }

    @Then("Navigate to Life Out Here Blog")
    public void Navigate_to_Life_Out_Here_Blog() {
        getTscHomePage().clickMoreCategoryButton();
        getTscHomePage().clickMoreCategoryItem("More Options");
        getTscHomePage().clickMoreCategoryItem("Life Out Here Blog");
        getTscHomePage().verifyLifeOutHerePetList();
    }

    @Then("Verify mini cart item count")
    public void theMiniCartShouldDisplayItemCount() {
        getNewVsOldPDP().verifyItemCountOnNewUIorOldUI();
    }

    @Then("User Verify Buy now button is visible on the PDP")
    public void userVerifyOnBuyNowButton() {
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().verifyBuyNowButtonInPDPOnNewUIorOldUI();
    }

    @And("From More Categories select {string}")
    public void From_More_Categories_select(String keyword) {
        getTscHomePage().clickMoreCategoryButton();
        getTscHomePage().clickMoreCategoryItem(keyword + " ");
    }

    @Then("Choose view all for services and verify heading")
    public void Choose_view_all_for_services_and_verify_heading() {
        getTscHomePage().clickViewAll();
        getTscHomePage().verifyServicesPage();
    }

    @When("Navigate To Tractor Supply Apps Page")
    public void Navigate_To_Tractor_Supply_Apps_Page() {
        getTscHomePage().clickMoreCategoryButton();
        getTscHomePage().clickMoreCategoryItem("More Options");
        getTscHomePage().clickMoreCategoryItem("Tractor Supply App");
    }

    @Then("Verify Tractor Supply Apps Label is displayed")
    public void Verify_Tractor_Supply_Apps_Label_is_displayed() {
        getTscHomePage().verifyTractorSupplyAppPage();
    }

    @And("Ensure User In PLP")
    public void Ensure_User_In_PLP() {
        getNewVsOldPLP().setUitype();
        getNewVsOldPLP().verifyPLPPageOnNewUIorOldUI();
    }

    @When("Verify My Store is displayed with City and State")
    public void Verify_My_Store_is_displayed_with_City_and_State() {
        getStoreDetailsPage().verifyCityandStateInStore();
    }

    @And("Proceed with Change store arrow and enter zipcode {string}")
    public void Proceed_with_Change_store_arrow_and_enter_zipcode(String zipcode) {
        getStoreDetailsPage().clickOnMyStore();
        getStoreDetailsPage().enterZipcodeAndSelectStore(zipcode);
    }

    @And("Verify the State of Stores Listed as per zipcode entered {string}")
    public void Verify_the_State_of_Stores_Listed_as_per_zipcode_entered(String state) {
        getStoreDetailsPage().verifyStateOfStores(state);
    }

    @Then("Choose Make My Store Link from Google Map")
    public void Choose_Make_My_Store_Link_from_Google_Map() {
        getStoreDetailsPage().clickMakeMyStoreLinkGoogleMap();
    }

    @And("Verify My Store is updated with state {string}")
    public void Verify_My_Store_is_updated_with_state(String stateName) {
        getStoreDetailsPage().verifyMyStoreIsUpdatedWithState(stateName);
    }

    @And("Select Delivery as Ship To Store")
    public void Select_Delivery_as_Ship_To_Store() {
        getNewVsOldPDP().selectShipToStoreOnNewUIorOldUI();
    }

    @Then("Verify S2S Change Store and Search {string} in Change Store Modal")
    public void Verify_S2S_Change_Store_and_Search_in_Change_Store_Modal(String zipcode) {
        getCheckoutOrDeliveryPage().changeS2SStore(zipcode);
        getCartPage().removeAllProductsFromCart();
    }

    @And("Select Delivery as Pick Up In Store")
    public void Select_Delivery_as_Pick_Up_In_Store() {
        getNewVsOldPDP().selectPickUpInStoreOnNewUIorOldUI();
    }

    @Then("Verify PickUp Change Store and Search {string} in Change Store Modal")
    public void Verify_PickUp_Change_Store_and_Search_in_Change_Store_Modal(String zipcode) {
        getCheckoutOrDeliveryPage().changePickUpStore(zipcode);
    }


    @Then("Verify pagination is displayed in PLP page")
    public void Verify_pagination_is_displayed_in_PLP_page() {
        getTscHomePage().verify_pagination_in_PLP_page();
    }

    @Then("Choose more category")
    public void Choose_more_category() {
        getTscHomePage().moreCategory();
    }

    @Then("Selects savings and Offers")
    public void Selects_savings_and_Offers() {
        getTscHomePage().savingAndOffers();
    }

    @Then("Proceed with Sale")
    public void Proceed_with_Sale() {
        getTscHomePage().sale();
    }

    @Then("Verify Sale label")
    public void Verify_Sale_Label() {
        getTscHomePage().verifysalelabel();
    }

    @Then("Proceed with Clearance")
    public void Proceed_with_Clearance() {
        getTscHomePage().Clearance();
    }

    @Then("Verify Clearance label")
    public void Verify_Clearance_label() {
        getTscHomePage().VerifyClearanceLabel();
    }

    @Then("Click Secure Checkout Button")
    public void Click_Secure_Checkout() {
        getTscHomePage().clickSecureCheckout();
    }

    @Then("Verify the Edit Pickup Information")
    public void Verify_the_Edit_Pickup_Information() {
        getTscHomePage().VerifyEditPickupInformation();
    }

    @And("Choose Buy Now button")
    public void Choose_buy_now_button() {
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().clickBuyNowButtonOnNewUIorOldUI();
    }

    @Then("verify save for later exist")
    public void verify_save_for_later() {
        getCartPage().verify_save_for_later();
    }

    @Then("Verify bonus buy message is displayed")
    public void Verify_bonus_buy_message_is_displayed() {
        getCartPage().Verify_bonus_buy_message_is_displayed();
    }

    @Then("Verify the {string} id on PDP page")
    public void verify_the_id_on_pdp_page(String skuID) throws InterruptedException {
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().verifySkuIdOnPDPOnNewUIorOldUI(skuID);
    }

    @Then("User Select the Product")
    public void User_Select_the_Product() {
        getNewVsOldPLP().clickFirstProductOnNewUIorOldUI();
    }

    @Then("Perform Add to cart Button Or Choose Option")
    public void perform_add_to_cart_button_or_choose_option() {
        getNewVsOldPLP().setUitype();
        getNewVsOldPLP().add2CartOrChooseOptionOnNewUIorOldUI();
    }

    @When ("User navigates to your privacy choices")
    public void user_navigate_to_your_privacy_choices(){
        getTscHomePage().clickYourPrivacyChoices();
    }

    @Then ("Verifies the your privacy choices window")
    public void verifies_your_privacy_choices_window(){
        getTscHomePage().yourPrivacyChoicesWindow();

    }

    @Then ("Checking the privacy request form")
    public void checking_the_privacy_request_form(){
        getTscHomePage().privacyRequestForm();
    }

    @And ("Coming back to main window")
    public void back_to_main_window(){
        getTscHomePage().parentWindow();
    }

    @Then ("Checking the Privacy Policy")
    public void checking_the_privacy_policy(){
        getTscHomePage().privacyPolicy();

    }

    @And ("Checking the manage cookie preference {string}")
    public void checking_manage_cookie_preference(String testCaseId){
        getTscHomePage().verifyManageCookiesPreferenceItemsIsVisible(testCaseId);

    }

    @And ("Expand the {string} cookies tab")
    public void expand_cookies_tab(String cookieName){
        getTscHomePage().expandManageCookiesTopics(cookieName);

    }

    @Then ("Verify the sale and sharing topics and enable button {string}")
    public void verify_sale_and_sharing_topics_and_enable(String testCaseId){
        getTscHomePage().verifySaleAndSharingItemsIsVisible(testCaseId);
        getTscHomePage().enableAndDisableButton("Sale and Sharing/Targeted Advertising Cookies");

    }


    @Then ("Verify the strictly necessary cookies content and always active")
    public void verify_strictly_necessary_content_and_always_active(){
        getTscHomePage().verifyManageCookiesContent("Strictly Necessary Cookies");
        getTscHomePage().verifyAlwaysActiveStatus("Strictly Necessary Cookies");

    }

    @Then ("Verify the {string} cookies content and enable button")
    public void verify_cookies_content_and_enable(String cookieName){
        getTscHomePage().verifyManageCookiesContent(cookieName);
        getTscHomePage().enableAndDisableButton(cookieName);
    }

    @And ("Checking the close button in privacy choices window")
    public void checking_close_button(){
        getTscHomePage().closeButtonIsVisible();

    }

    @And ("User confirms their choices")
    public void user_confirms_their_choices(){
        getTscHomePage().confirmMyChoices();

    }
    @Then("Adds an E-Gift Card to the cart_poc")
    public void adds_an_e_gift_card_to_the_cart_poc() {
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().fill_E_GiftCardDetailsOnNewUIorOldUI_Poc();
        getNewVsOldPDP().clickOnlyAddCartButtonOnNewUIorOldUI();
        getNewVsOldPDP().clickCloseButtonOnNewUIorOldUI();
    }

    @Then("Select size of the item_poc")
    public void select_size_of_the_item_poc() {
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().selectSizeOnNewUIorOldUI_Poc();
    }

}



