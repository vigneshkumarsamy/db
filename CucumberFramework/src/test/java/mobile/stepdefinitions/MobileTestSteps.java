package mobile.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import mobile.utils.MobileBaseClass;
import mobileutils.PageObjectBaseClassMobile;

public class MobileTestSteps extends MobileBaseClass {


    // Background
    @Given("Fetching Mobile data {string} and {string}")
    public void loadpayloadpath(String Workbook, String Worksheet) {
        MobileTestSteps.Workbook = Workbook;
        MobileTestSteps.Worksheet = Worksheet;
    }


    @Given("Loading testcase data: {string}")
    public void testCaseNumber(String Testcasenum) {
        this.datavalues = testdata.getExcelData(Testcasenum, MobileTestSteps.Workbook, MobileTestSteps.Worksheet);
        PageObjectBaseClassMobile.setDatavalue(this.datavalues);
        alluresetTestcase.setAllureTestcaseName(datavalues.get("Test_Case_Name"));
    }

    @When("Check order status with order number and name")
    public void enterOrderDetails() {
        homePage.clickMoreButton();
        homePage.clickOrderStatus();
        homePage.enterOrderInfo();
        homePage.clickOrderButton();
    }

    @Then("Verify the order details status")
    public void verifyOrderDetailsStatus() {
        homePage.verifyOrderDetailsPage();
    }

    @When("Product is searched in the search bar")
    public void productSearchBar() {
        productSearchPage.searchProduct();
    }

    @Then("Verify product is displayed")
    public void isProductDisplayed() {
        productSearchPage.verifyProduct();
    }

    @When("User tries to login with email and password")
    public void loginDetails() throws Exception {
        loginPage.loginAction();
        loginPage.loginDetails();
    }


    @Then("Verify Sign in error message")
    public void verifyLoginError() throws InterruptedException {
        loginPage.verifySigninErrorMsg();
    }

    @Given("On login page user navigates to the Forgot your password page")
    public void clickForgotPassword() {
        loginPage.loginAction();
        loginPage.clickForgotLink();
    }

    @Then("The Change password page should be displayed")
    public void verifyChangePasswordPage() {
        loginPage.verifyChangePwdPage();
    }


    @When("User selects a product category from the menu")
    public void chooseProductCategory() {
        productSearchPage.clickHamburgerMenu();
        productSearchPage.chooseProduct();
    }

    @Then("The respective product category page should be displayed")
    public void verifyProductCategoryPage() {
        productSearchPage.verifyCategoryPageHeader();
    }

    @When("Login to Saucedemo site")
    public void loginSauceDemo() {
        sauce.loginDetails();
        sauce.clickLogin();
    }
    @Then("Select product and add to cart")
    public void selectProduct() {
        sauce.selectProduct();
        sauce.cartPage();

    }
    }





