package mobile.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import mobile.utils.MobileBaseClass;

public class DemoPosTest extends MobileBaseClass {

    @Given("Login into POS Application")
    public void login_into_application() {
        demoPOS.doLogin();
    }

    @When("Select Items from POS Menu")
    public void select_items_from_menu() {
        demoPOS.takeoutTab();
        demoPOS.orderFromMenu();
    }
    @Then("Make POS Payment")
    public void make_payment() {
        demoPOS.payment();
    }
}
