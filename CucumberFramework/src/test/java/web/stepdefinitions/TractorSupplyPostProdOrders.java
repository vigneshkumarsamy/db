package web.stepdefinitions;

import helperfunctions.CsvDataReader;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Reporter;
import web.resources.testrunner.PPVA_Migration_Test_Runner;
import web.utils.BaseClass;

import java.util.Properties;

public class TractorSupplyPostProdOrders extends BaseClass {

    private BaseClass base;
    private static Properties prop;
    CsvDataReader csvDataReader = new CsvDataReader();

    public TractorSupplyPostProdOrders() {
        super(PPVA_Migration_Test_Runner.getBaseInstance());
        this.base = PPVA_Migration_Test_Runner.getBaseInstance();
    }

    @Given("User Enters Search Item in Search Bar from {string}")
    public void User_enters_in_search_bar(String testCaseId) {
        String[] searchItem = csvDataReader.getTestData("tractorSupplyComPostProdOrdersFilePath",testCaseId,"SearchItem");
        getTscHomePage().enterKeywordsSearchBar(searchItem[0]);
        getTscHomePage().clickSearchIcon();
//        getSearchResultPage().disableGoodGrowthUI();
    }

    @Then("Perform Add to Cart Button Or Choose Option")
    public void perform_add_to_cart_button_or_choose_option() {
        getNewVsOldPLP().setUitype();
        getNewVsOldPLP().add2CartOrChooseOptionOnNewUIorOldUI();
    }

    @Then("Select Delivery Option from {string}")
    public void select_delivery_option(String testCaseId) {
        String[] options = csvDataReader.getTestData("tractorSupplyComPostProdOrdersFilePath",testCaseId,"DeliveryOption");
//        getProductDetailsPage().selectDeliveryOption(options[0]);
        getNewVsOldPDP().setUitype();
        getNewVsOldPDP().selectDeliveryOptionOnNewUIorOldUI(options[0]);

    }

    @Then("User Selects AddQty from {string}")
    public void user_selects_addQty(String testCaseId) {
        String[] quantity = csvDataReader.getTestData("tractorSupplyComPostProdOrdersFilePath",testCaseId,"AddQty");
        getCartPage().addQuantityNumber(quantity[0]);
        getProductDetailsPage().addToCartAction();
        getProductDetailsPage().closeCartOverlayOnSearchPage();
    }

    @Given("User search for {string} and Perform Add to Cart Action")
    public void user_search_for_item_and_perform_add_to_cart_action(String testCaseId) {
        String[] multiProduct = csvDataReader.getTestData("tractorSupplyComPostProdOrdersFilePath",testCaseId,"MultiItem");
        String multiItem = String.join(",", multiProduct);
        if (!multiItem.isEmpty()) {
            getTscHomePage().enterKeywordsSearchBar(multiItem);
            getTscHomePage().clickSearchIcon();
            getNewVsOldPLP().setUitype();
            getNewVsOldPLP().add2CartOrChooseOptionOnNewUIorOldUI();
            getProductDetailsPage().selectSize();
//            getNewVsOldPDP().selectSizeOnNewUIorOldUI();
            getProductDetailsPage().addToCartAction();
            getProductDetailsPage().closeCartOverlayOnSearchPage();
            getCartPage().clickCartButton();

        } else {
            Reporter.log("This test doesn't have Multi Item");
        }
    }
}
