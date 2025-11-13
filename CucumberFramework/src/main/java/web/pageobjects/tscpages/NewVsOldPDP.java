package web.pageobjects.tscpages;

import genericwrappers.GenericWrapper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class NewVsOldPDP extends GenericWrapper {

    ProductDetailsPage oldUI = new ProductDetailsPage(driver);
    NewPDPPage newUI = new NewPDPPage(driver);
    private String uitype = null;

    public NewVsOldPDP(WebDriver driver) {
        super(driver); // Pass the WebDriver instance to the GenericWrapper constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getUitype(){
        return uitype;
    }

    public void setUitype() {
        timeOut(15000);
        if (checkIsDisplayed(newUI.PDP_PRODUCT_TITLE)) {
            uitype = "NEW_UI";
        } else if (checkIsDisplayed(oldUI.PDP_PRODUCT_TITLE)) {
            uitype = "OLD_UI";
        }else {
            uitype = "NO_PDP";
            Reporter.log("Unrecognized UI detected on PDP Page");
        }
    }

    public void verifyProductDetailPageOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyProductDetailsPage();
                break;
            case "OLD_UI":
                oldUI.verifyProductDetailsPage();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyProductDetailsTabOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyProductDetailsTab();
                break;
            case "OLD_UI":
                oldUI.verifyProductDetailsTab();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickOnlyAddCartButtonOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickOnlyAddCartButton();
                break;
            case "OLD_UI":
                oldUI.clickOnlyAddCartButton();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void checkSearchStoreLinkOnNewUIorOldUIPDP(String Zipcode) {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.checkSearchStoreLinkOnPDP(Zipcode);
                break;
            case "OLD_UI":
                oldUI.checkSearchStoreLinkOnPDP(Zipcode);
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void checkSelectDifferentStoreLinkOnNewUIorOldUIPDP(String Zipcode) {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.checkSelectDifferentStoreLinkOnPDP(Zipcode);
                break;
            case "OLD_UI":
                oldUI.checkSelectDifferentStoreLinkOnPDP(Zipcode);
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyMultiVariantSectionsOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyMultiVariantSections();
                break;
            case "OLD_UI":
                oldUI.verifyMultiVariantSections();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifySingleVariantSectionOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifySingleVariantSection();
                break;
            case "OLD_UI":
                oldUI.verifySingleVariantSection();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void selectSizeOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.selectSize();
                break;
            case "OLD_UI":
                oldUI.selectSize();
                break;
            case "NO_PDP":
               Reporter.log("NO_PDP");
            default:
               Reporter.log("Unrecognized UI type: " + getUitype());
        }
    }

    public void selectStandardDeliveryOnNewUIorOldUIPDP() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.selectStandardDeliveryOnPDP();
                break;
            case "OLD_UI":
                oldUI.selectStandardDeliveryOnPDP();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifySingleCaseSelectionErrorMsgOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifySingleCaseSelectionErrorMsg();
                break;
            case "OLD_UI":
                oldUI.verifySingleCaseSelectionErrorMsg();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyAdd2cartButtonIsDisabledOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyAdd2cartButtonIsDisabled();
                break;
            case "OLD_UI":
                oldUI.verifyAdd2cartButtonIsDisabled();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void selectCaseOf12OptionOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.selectCaseOf12Option();
                break;
            case "OLD_UI":
                oldUI.selectCaseOf12Option();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void validateIngredientsDetailsOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.validateIngredientsDetails();
                break;
            case "OLD_UI":
                oldUI.validateIngredientsDetails();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void validateGuaranteedAnalysisDetailsOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.validateGuaranteedAnalysisDetails();
                break;
            case "OLD_UI":
                oldUI.validateGuaranteedAnalysisDetails();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyRecommendedProductListOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyRecommendedProductList();
                break;
            case "OLD_UI":
                oldUI.verifyRecommendedProductList();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyProductRatingOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyProductRating();
                break;
            case "OLD_UI":
                oldUI.verifyProductRating();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickEditCartOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickEditCart();
                break;
            case "OLD_UI":
                oldUI.clickEditCart();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyAddSubscriptionOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyAddSubscription();
                break;
            case "OLD_UI":
                oldUI.verifyAddSubscription();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void selectDeliveryOptionOnNewUIorOldUI(String deliveryOption) {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.selectDeliveryOption(deliveryOption);
                break;
            case "OLD_UI":
                oldUI.selectDeliveryOption(deliveryOption);
                break;
            case "NO_PDP":
                Reporter.log("NO_PDP");
            default:
                Reporter.log("Unrecognized UI type: " + getUitype());
        }
    }

    public void pickUpSubscriptionOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.pickUpSubscription();
                break;
            case "OLD_UI":
                oldUI.pickUpSubscription();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void pickUpSubscriptionFrequencyOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.pickUpSubscriptionFrequency();
                break;
            case "OLD_UI":
                oldUI.pickUpSubscriptionFrequency();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void selectProductDetailsAndAddToCartOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.selectProductDetailsAndAddToCart();
                break;
            case "OLD_UI":
                oldUI.selectProductDetailsAndAddToCart();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void whiteGloveDeliveryOptionOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.whiteGloveDeliveryOption();
                break;
            case "OLD_UI":
                oldUI.whiteGloveDeliveryOption();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void standardDeliveryOptionNotAvailableOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.standardDeliveryOptionNotAvailable();
                break;
            case "OLD_UI":
                oldUI.standardDeliveryOptionNotAvailable();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void standardDeliveryOptionAvailableOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.standardDeliveryOptionAvailable();
                break;
            case "OLD_UI":
                oldUI.standardDeliveryOptionAvailable();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void shippingRestrictionOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.shippingRestriction();
                break;
            case "OLD_UI":
                oldUI.shippingRestriction();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyPromotionAndLearnMoreLinkOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyPromotionAndLearnMoreLink();
                break;
            case "OLD_UI":
                oldUI.verifyPromotionAndLearnMoreLink();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyPPWWarrantyOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyPPWWarranty();
                break;
            case "OLD_UI":
                oldUI.verifyPPWWarranty();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void selectOneYearWarrantyOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.selectOneYearWarranty();
                break;
            case "OLD_UI":
                oldUI.selectOneYearWarranty();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyVideoButtoninPDPOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyVideoButtoninPDP();
                break;
            case "OLD_UI":
                oldUI.verifyVideoButtoninPDP();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyVideoLayoutOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyVideoLayout();
                break;
            case "OLD_UI":
                oldUI.verifyVideoLayout();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyVideoPlayButtonOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyVideoPlayButton();
                break;
            case "OLD_UI":
                oldUI.verifyVideoPlayButton();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickCheckoutOnCartOverlayOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickCheckoutOnCartOverlay();
                break;
            case "OLD_UI":
                oldUI.clickCheckoutOnCartOverlay();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickStandardDeliverySelectOptionOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickStandardDeliverySelectOption();
                break;
            case "OLD_UI":
                oldUI.clickStandardDeliverySelectOption();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyNonReturnableOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyNonReturnable();
                break;
            case "OLD_UI":
                oldUI.verifyNonReturnable();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyLiveBirdMessageOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyLiveBirdMessage();
                break;
            case "OLD_UI":
                oldUI.verifyLiveBirdMessage();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyWishListIconOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyWishListIcon();
                break;
            case "OLD_UI":
                oldUI.verifyWishListIcon();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyOnlineOnlyOptionOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyOnlineOnlyOption();
                break;
            case "OLD_UI":
                oldUI.verifyOnlineOnlyOption();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyItemCountOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyItemCount();
                break;
            case "OLD_UI":
                oldUI.verifyItemCount();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyBuyNowButtonInPDPOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyBuyNowButtonInPDP();
                break;
            case "OLD_UI":
                oldUI.verifyBuyNowButtonInPDP();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void selectShipToStoreOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.selectShipToStore();
                break;
            case "OLD_UI":
                oldUI.selectShipToStore();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void selectPickUpInStoreOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.selectPickUpInStore();
                break;
            case "OLD_UI":
                oldUI.selectPickUpInStore();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickBuyNowButtonOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickBuyNowButton();
                break;
            case "OLD_UI":
                oldUI.clickBuyNowButton();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifySkuIdOnPDPOnNewUIorOldUI(String skuId) throws InterruptedException {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifySkuIdOnPDP(skuId);
                break;
            case "OLD_UI":
                oldUI.verifySkuIdOnPDP(skuId);
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickCloseButtonOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickCloseButton();
                break;
            case "OLD_UI":
                oldUI.clickCloseButton();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void pdpAddToCartOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.pdpAddToCart();
                break;
            case "OLD_UI":
                oldUI.pdpAddToCart();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void closeCartOverlayOnSearchPageOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.closeCartOverlayOnSearchPage();
                break;
            case "OLD_UI":
                oldUI.closeCartOverlayOnSearchPage();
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

    public void getSkuIdInProductDetailsOnNewUIorOldUI(String keyword) {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.getSkuIdInProductDetails(keyword);
                break;
            case "OLD_UI":
                oldUI.getSkuIdInProductDetails(keyword);
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifySaleTagOnProductOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifySaleTagOnProduct();
                break;
            case "OLD_UI":
                oldUI.verifySaleTagOnProduct();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void verifyClearanceTagOnProductOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.verifyClearanceTagOnProduct();
                break;
            case "OLD_UI":
                oldUI.verifyClearanceTagOnProduct();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void clickAddCartButtonOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.clickAddCartButton();
                break;
            case "OLD_UI":
                oldUI.clickAddCartButton();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void fill_E_GiftCardDetailsOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.fill_E_GiftCardDetails();
                break;
            case "OLD_UI":
                oldUI.fill_E_GiftCardDetails();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void fill_GiftCardDetailsOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.fill_GiftCardDetails();
                break;
            case "OLD_UI":
                oldUI.fill_GiftCardDetails();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void checkOtherPaymentsExistsOnNewUIorOldUI() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.checkOtherPaymentsExists();
                break;
            case "OLD_UI":
                oldUI.checkOtherPaymentsExists();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void selectDeliveryOption(String deliveryOption) {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.selectDeliveryOption(deliveryOption);
                break;
            case "OLD_UI":
                oldUI.selectDeliveryOption(deliveryOption);
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }
    public void fill_E_GiftCardDetailsOnNewUIorOldUI_Poc() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.fill_E_GiftCardDetails_poc();
                break;
            case "OLD_UI":
                oldUI.fill_E_GiftCardDetails();
                break;
            default:
                throw new RuntimeException("Unrecognized UI type: " + getUitype());
        }
    }

    public void selectSizeOnNewUIorOldUI_Poc() {
        switch (getUitype()) {
            case "NEW_UI":
                newUI.selectSize_Poc();
                break;
            case "OLD_UI":
                oldUI.selectSize();
                break;
            case "NO_PDP":
                Reporter.log("NO_PDP");
            default:
                Reporter.log("Unrecognized UI type: " + getUitype());
        }
    }


}
