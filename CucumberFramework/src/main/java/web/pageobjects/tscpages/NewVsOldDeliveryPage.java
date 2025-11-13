package web.pageobjects.tscpages;

import genericwrappers.GenericWrapper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class NewVsOldDeliveryPage extends GenericWrapper {

    CheckoutOrDeliveryPage oldUI = new CheckoutOrDeliveryPage(driver);
    NewDeliveryPage newUI = new NewDeliveryPage(driver);
    PaymentPage oldPaymentUI = new PaymentPage(driver);
    private String uitype = null;

    public NewVsOldDeliveryPage(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getUitype(){
        return uitype;
    }

    public void setUitype() {
        timeOut(30000);
        if (checkIsDisplayed(newUI.MY_ORDER_TEXT)) {
            uitype = "NEW_UI";
        } else if (checkIsDisplayed(oldUI.ORDER_SUMMARY_TEXT)) {
            uitype = "OLD_UI_Billing_UI";
        }else {
            throw new RuntimeException("Unrecognized UI detected on Delivery Page");
        }
    }

    public void enterDetailsNewVsOld() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.enterNewPickupPersonDetails();
                newUI.enterNewShippingDetails();
                break;
            case "OLD_UI_Billing_UI":
                oldUI.enterPickupPersonDetails();
                oldUI.enterPickupPersonDetails();
                oldUI.enterSecondPickupPersonDetails();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void enterBillingDetailsNewVsOld() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.enterNewBillingDetails();
                break;
            case "OLD_UI_Billing_UI":
                oldPaymentUI.enterBillingDetails();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void enterCardDetailsNewVsOld(String payment,String card) {
        switch (getUitype()) {
            case "NEW_UI":
                oldPaymentUI.enterNewCardDetailsForProdOrders(payment,card);
                break;
            case "OLD_UI_Billing_UI":
                oldPaymentUI.enterCardDetailsForProdOrders(payment,card);
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void pickupPageNewVsOld() {
        timeOut(5000);
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyDeliveryOrCheckoutPage();
                break;
            case "OLD_UI_Billing_UI":
                oldUI.verifyDeliveryOrCheckoutPage();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void productPriceIsDisplayedNewVsOld() {
        timeOut(5000);
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyProductPriceIsDisplayed();
                break;
            case "OLD_UI_Billing_UI":
                oldUI.verifyProductPriceIsDisplayed();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void paymentPageNewVsOld() {
        timeOut(5000);
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyPaymentPage();
                break;
            case "OLD_UI_Billing_UI":
                oldPaymentUI.verifyPaymentPage();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }
}
