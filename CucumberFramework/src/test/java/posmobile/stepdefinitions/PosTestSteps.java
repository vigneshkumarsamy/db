package posmobile.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import mobileutils.PageObjectBaseClassMobile;
import posmobile.utils.PosBaseClass;

public class PosTestSteps extends PosBaseClass {


    // Background
    @Given("Fetching Mobile POS data {string} and {string}")
    public void posPayloadpath(String Workbook, String Worksheet) {
        PosTestSteps.Workbook = Workbook;
        PosTestSteps.Worksheet = Worksheet;
    }

    @Given("Loading pos testcase data: {string}")
    public void posTestCaseNumber(String Testcasenum) {
        this.datavalues = testdata.getExcelData(Testcasenum, PosTestSteps.Workbook, PosTestSteps.Worksheet);
        PageObjectBaseClassMobile.setDatavalue(this.datavalues);
        alluresetTestcase.setAllureTestcaseName(datavalues.get("Test_Case_Name"));
    }

    @When("Select table and number of guest for Dine in")
    public void selectTableAndGuestForDineIn() {
        posLoginPage.clickLogin();
        posLoginPage.clickConfirm();
        posOrderPage.selectTableFromUser();
        posOrderPage.selectGuestFromUser();
    }

    @Severity(SeverityLevel.BLOCKER)
    @Then("Make payment for the Ordered Items")
    public void makePayment() {
        posOrderPage.selectItemfromMenu();
        posOrderPage.clickOrder();
        posOrderPage.clickSendOrder();
        posOrderPage.selectTableFromUser();
        posOrderPage.clickPayment();
        posOrderPage.clickPay();
    }

    @Then("Order Items and check for unpaid table history")
    public void checkUnpaidTable() {
        posOrderPage.selectItemfromMenu();
        posOrderPage.clickOrder();
        posOrderPage.clickSendOrder();
        posOrderPage.clickUnPaid();
        posOrderPage.unPaidListCheck();
    }

    @Given("User should login with default password")
    public void loginWithDefaultPassword() {
        posLoginPage.clickLogin();
        posLoginPage.clickConfirm();
    }
    @Then("Verify Home page is displayed")
    public void verifyHomePage() {
        posLoginPage.verifyHomePage();
    }

    @Then("Verify Home page is not displayed")
    public void verifyWrongCredentials() {
        posLoginPage.verifyWrongCredential();
    }

    @Given("User should login with wrong password")
    public void loginWithWrongPassword() {
        posLoginPage.enterWrongPassword();
        posLoginPage.clickLogin();
    }


}





