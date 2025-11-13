package posmobile.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import posmobile.utils.PosBaseClass;

public class DemoPosTestSteps extends PosBaseClass {

    @Given("Login into Application")
    public void login_into_application() {
        demoPOSPage.doLogin();
    }
    @When("Select Items from Menu")
    public void select_items_from_menu() {
        demoPOSPage.takeoutTab();
        demoPOSPage.orderFromMenu();
    }
    @Then("Make Payment")
    public void make_payment() {
        demoPOSPage.payment();
    }
}
