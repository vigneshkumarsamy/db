package web.pageobjects.tscpages;

import genericwrappers.GenericWrapper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class NewVsOldPLP extends GenericWrapper {

    SearchResultPage oldUI = new SearchResultPage(driver);
    NewPLPPage newUI = new NewPLPPage(driver);
    private String uitype = null;

    public NewVsOldPLP(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getUitype(){
        return uitype;
    }

    public void setUitype() {
        timeOut(5000);
        if (checkIsDisplayed(newUI.NEW_PLP_MENU_BAR)) {
            uitype = "NEW_UI";
        } else if (checkIsDisplayed(oldUI.OLD_PLP_MENU_BAR)) {
            uitype = "OLD_UI";
        } else {
            throw new RuntimeException("Unrecognized UI detected on PLP");
        }
    }

    public void selectSaleFilterNewVsOld() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickAllFilters();
                newUI.selectSaleFilter();
                break;
            case "OLD_UI":
                oldUI.clickAllFilters();
                oldUI.selectSaleFilter();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifySaleTagOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifySaleTagOnItems();
                break;
            case "OLD_UI":
                oldUI.verifySaleTagOnItems();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void selectClearanceFilterOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickAllFilters();
                newUI.selectClearanceFilter();
                break;
            case "OLD_UI":
                oldUI.clickAllFilters();
                oldUI.selectClearanceFilter();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyClearanceTagOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyClearanceTagOnItems();
                break;
            case "OLD_UI":
                oldUI.verifyClearanceTagOnItems();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void checkAvailabilityOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickAllFilters();
                newUI.checkAvailability();
                break;
            case "OLD_UI":
                oldUI.checkAvailability();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void selectSKUidOnNewPLP() {
        boolean value = checkIsDisplayed(newUI.NEW_PLP_MENU_BAR);
        ProductDetailsPage pdp = new ProductDetailsPage(driver);
        if (value) {
            newUI.clickSKU_Product();
            pdp.verifyProductDetailsPage();
        } else {
            pdp.verifyProductDetailsPage();
        }
    }

    public void chooseOptionsForProductOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.chooseOptionsForProduct();
                break;
            case "OLD_UI":
                oldUI.chooseOptionsForProduct();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickSubscriptionPickUpBoxOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickAllFilters();
                newUI.clickSubscriptionPickUpBox();
                newUI.clickViewResultsButtonOnFilter();
                break;
            case "OLD_UI":
                oldUI.clickAllFilters();
                oldUI.clickSubscriptionPickUpBox();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickSubscriptionDeliveryBoxOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickSubscriptionDeliveryBox();
                break;
            case "OLD_UI":
                oldUI.clickSubscriptionDeliveryBox();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickStandardDeliveryBoxOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickStandardDeliveryBox();
                break;
            case "OLD_UI":
                oldUI.clickStandardDeliveryBox();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void addProductToCartOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.addProductToCart();
                break;
            case "OLD_UI":
                oldUI.addProductToCart();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void add2CartOrChooseOptionOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.add2CartOrChooseOption();
                break;
            case "OLD_UI":
                oldUI.add2CartOrChooseOption();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void pickUpOrShipUpOrDeliveryHereOptionOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.pickUpOrShipUpOrDeliveryHereOption();
                break;
            case "OLD_UI":
                oldUI.pickUpOrShipUpOrDeliveryHereOption();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void selectTheTscSubscriptionOnNewUIorOldUI(String autoship) {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.selectTheTscSubscription(autoship);
                break;
            case "OLD_UI":
                oldUI.selectTheTscSubscription(autoship);
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickSubscriptionCheckboxOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickSubscriptionCheckbox();
                break;
            case "OLD_UI":
                oldUI.clickSubscriptionCheckbox();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void validateTheSecureCheckoutButtonOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.validateTheSecureCheckoutButton();
                break;
            case "OLD_UI":
                oldUI.validateTheSecureCheckoutButton();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickTheSecureCheckoutButtonOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickTheSecureCheckoutButton();
                break;
            case "OLD_UI":
                oldUI.clickTheSecureCheckoutButton();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickFirstProductOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.selectTheProduct();
                break;
            case "OLD_UI":
                oldUI.selectTheProduct();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickRatingOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickAllFilters();
                newUI.clickRating();
                break;
            case "OLD_UI":
                oldUI.clickAllFilters();
                oldUI.clickRating();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickFiveStarInRatingOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickFiveStarInRating();
                break;
            case "OLD_UI":
                oldUI.clickFiveStarInRating();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickChooseOptionsOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickChooseOptions();
                break;
            case "OLD_UI":
                oldUI.clickChooseOptions();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void sortProductListUsingDropDownOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.sortProductListUsingDropDown();
                break;
            case "OLD_UI":
                oldUI.sortProductListUsingDropDown();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void navigateToCartFromSecurePageOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.navigateToCartFromSecurePage();
                break;
            case "OLD_UI":
                oldUI.navigateToCartFromSecurePage();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifySearchResult(String searchKey) {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifySearchResult(searchKey);
                break;
            case "OLD_UI":
                oldUI.verifySearchResult(searchKey);
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifySortDropDownIsPresentOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifySortDropDownIsPresent();
                break;
            case "OLD_UI":
                oldUI.verifySortDropDownIsPresent();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifySearchResultTitle(String title) {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifySearchResultTitle(title);
                break;
            case "OLD_UI":
                oldUI.verifySearchResultTitle(title);
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void select_E_GiftCardOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.select_E_GiftCard();
                break;
            case "OLD_UI":
                oldUI.select_E_GiftCard();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void select_GiftCardOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.select_GiftCard();
                break;
            case "OLD_UI":
                oldUI.select_GiftCard();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void addProductToCartFromCategorySearchOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.addProductToCartFromCategorySearch();
                break;
            case "OLD_UI":
                oldUI.addProductToCartFromCategorySearch();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyBreadcrumbCatgeoryNavOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyBreadcrumbCatgeoryNav();
                break;
            case "OLD_UI":
                oldUI.verifyBreadcrumbCatgeoryNav();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickCompareButtonOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickCompareButton();
                break;
            case "OLD_UI":
                oldUI.clickCompareButton();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickCompareCheckBoxOnNewUIorOldUI(int index) {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickCompareCheckBox(index);
                break;
            case "OLD_UI":
                oldUI.clickCompareCheckBox(index);
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void productIsVisibleOnNewUIorOldUI(String product) {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.productIsVisible(product);
                break;
            case "OLD_UI":
                oldUI.productIsVisible(product);
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyPLPPageOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyPLPPage();
                break;
            case "OLD_UI":
                oldUI.verifyPLPPage();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void goToPageOnNewUIorOldUI(String pageNo) {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.goToPage(pageNo);
                break;
            case "OLD_UI":
                oldUI.goToPage(pageNo);
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyPageNumberOnNewUIorOldUI(String pageNo) {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyPageNumber(pageNo);
                break;
            case "OLD_UI":
                oldUI.verifyPageNumber(pageNo);
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyBuyNowButtonOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyBuyNowButton();
                break;
            case "OLD_UI":
                oldUI.verifyBuyNowButton();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void searchResultSku(String sku) {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.searchResultSku(sku);
                break;
            case "OLD_UI":
                oldUI.searchResultSku(sku);
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

}





