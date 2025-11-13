
package web.utils;

import allurereportGeneration.allureReportGeneration;
import genericwrappers.GenericWrapper;
import helperfunctions.*;
import listeners.AllureTestNgListener;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.testng.asserts.SoftAssert;
import web.pageobjects.sompages.*;
import pojo.WebContext;
import web.pageobjects.compages.*;
import web.pageobjects.tscpages.*;
import web.stepdefinitions.*;
import webutils.LoadProperties;
import webutils.WebExcelDatafetcher;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import static azurevault.vaultdata.vaultconnect;

public class BaseClass {

    //    public static WebDriver driver;
    private ThreadLocal<DriverCall> driverCall = ThreadLocal.withInitial(DriverCall::new);
    private ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private GenericWrapper genericWrapper;
    private SoftAssert softAssert;
    private ReusableMethods reusableMethods;
    public AllureTestNgListener AullureTestValidation = new AllureTestNgListener();
    public static String Workbook;
    public static String Worksheet;
    public Map<String, String> datavalues = new HashMap<>();
    public static WebExcelDatafetcher testdata = new WebExcelDatafetcher();
    private allureReportGeneration alluresetTestcase;
    private WebContext testContext;

    private String browserType;
    private static final String WEB_PROPERTY_PATH = "src/test/java/web/resources/WebParams.properties";
    private static Properties prop;
    byte[] snapshot;

    //TSC PROD Pages
    private HomePage homePage;
    private StoreDetailsPage storeDetailsPage;
    private SignInAndProfilePage signInAndProfilePage;
    private CsvRowData csvRowData;
    private CsvDataReader csvDataReader;
    private SearchResultPage searchResultPage;
    private ProductDetailsPage productDetailsPage;
    private CartPage cartPage;
    private SignUpPage signUpPage;
    private CheckoutOrDeliveryPage checkoutOrDeliveryPage;
    private ComparePage comparePage;
    private PaymentPage paymentPage;
    private CategoryPage categoryPage;
    private NewPLPPage newPLPPage;
    private NewVsOldPLP newVsOldPLP;
    private NewDeliveryPage newDeliveryPage;
    private NewVsOldDeliveryPage newVsOldDeliveryPage;
    private NewPDPPage newPDPPage;
    private NewVsOldPDP newVsOldPDP;

    //COM Pages
    private ComApplication comApplication;
    private ComLogInPage comLoginPage;
    private ComHomePage comHomePage;
    private ComCustomerSearchPage comCustomerSearchPage;
    private ComCustomerDetailsPage comCustomerDetailsPage;
    private ComCreateCustomerPage comCreateCustomerPage;
    private ComOrderSearchPage comOrderSearchPage;
    private ComOrderSummaryPage comOrderSummaryPage;
    private ComManageConsumerPage comManageConsumerPage;
    private ComCreateOrderPage comCreateOrderPage;

    //SOM Pages
    private SOMLoginPage somLoginPage;
    private SOMHomePage somHomePage;
    private SOMOrderSearchPage somOrderSearchPage;
    private SOMOrderResultsPage somOrderResultsPage;
    private SOMOrderDetailPage somOrderDetailPage;

    static {
        prop = new Properties();
        try {
            prop.load(new FileInputStream(WEB_PROPERTY_PATH));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Default constructor
    public BaseClass() {

    }

    // Constructor accepting another BaseClass instance
    public BaseClass(BaseClass base) {
        if (base != null) {
            vaultconnect();
            this.browserType = base.getBrowserType();  // Shares WebDriver instance
            this.alluresetTestcase = base.getAlluresetTestcase(); // Shares allureReportGeneration instance
            this.reusableMethods = base.getReusableMethods();

            // Initialize page objects with the shared driver instance
            //TSC PROD Pages
            this.homePage = base.getTscHomePage();
            this.storeDetailsPage = base.getStoreDetailsPage();
            this.csvRowData = base.getCsvRowData();
            this.csvDataReader = base.getCsvDataReader();
            this.signInAndProfilePage = base.getSignInAndProfilePage();
            this.searchResultPage=base.getSearchResultPage();
            this.productDetailsPage=base.getProductDetailsPage();
            this.cartPage=base.getCartPage();
            this.signUpPage=base.getSignUpPage();
            this.checkoutOrDeliveryPage=base.getCheckoutOrDeliveryPage();
            this.comparePage=base.getComparePage();
            this.paymentPage=base.getPaymentPage();
            this.categoryPage=base.getCategoryPage();
            this.newPLPPage=base.getNewPLPPage();
            this.newVsOldPLP=base.getNewVsOldPLP();
            this.newVsOldDeliveryPage=base.getNewVsOldDeliveryPage();
            this.newDeliveryPage=base.getNewDeliveryPage();
            this.newPDPPage=base.getNewPDPPage();
            this.newVsOldPDP=base.getNewVsOldPDP();


            //COM Pages
            this.comApplication = base.getComApplication();
            this.comLoginPage = base.getLoginPage();
            this.comHomePage = base.getHomePage();
            this.comCustomerSearchPage = base.getCustomerSearchPage();
            this.comCustomerDetailsPage = base.getCustomerDetailsPage();
            this.comCreateCustomerPage = base.getCreateCustomerPage();
            this.comOrderSearchPage = base.getOrderSearchPage();
            this.comOrderSummaryPage = base.getComOrderSummaryPage();
            this.comManageConsumerPage = base.getManageConsumerPage();
            this.testContext = base.getTestContext();
            this.comCreateOrderPage = base.getCreateOrderPage();

            //SOM Pages
            this.somLoginPage = base.getSomLoginPage();
            this.somHomePage = base.getSomHomePage();
            this.somOrderSearchPage = base.getSomOrderSearchPage();
            this.somOrderResultsPage = base.getSomOrderResultsPage();
            this.somOrderDetailPage = base.getSomOrderDetailPage();

        }
    }

    public void initialSetup(String browser, String mode, String os, String osVersion, String browserVersion, String appUnderTest) {
        this.browserType = browser;
        driverCall.get().setupBrowser(browser, mode, os, osVersion, browserVersion);
        driver.set(driverCall.get().callDriver());
        alluresetTestcase = new allureReportGeneration();
        reusableMethods = new ReusableMethods();
        genericWrapper = new GenericWrapper(getDriver());
        softAssert = new SoftAssert();

        // Initialize page objects with the driver instance
        //TSC PROD Pages
        homePage = new HomePage(getDriver());
        storeDetailsPage = new StoreDetailsPage(getDriver());
        csvRowData = new CsvRowData();
        csvDataReader = new CsvDataReader();
        signInAndProfilePage = new SignInAndProfilePage(getDriver());
        searchResultPage = new SearchResultPage(getDriver());
        productDetailsPage = new ProductDetailsPage(getDriver());
        cartPage = new CartPage(getDriver());
        signUpPage = new SignUpPage(getDriver());
        checkoutOrDeliveryPage = new CheckoutOrDeliveryPage(getDriver());
        comparePage = new ComparePage(getDriver());
        paymentPage = new PaymentPage(getDriver());
        newPLPPage = new NewPLPPage(getDriver());
        categoryPage = new CategoryPage(getDriver());
        newVsOldPLP = new NewVsOldPLP(getDriver());
        newDeliveryPage = new NewDeliveryPage(getDriver());
        newVsOldDeliveryPage = new NewVsOldDeliveryPage(getDriver());
        newPDPPage = new NewPDPPage(getDriver());
        newVsOldPDP = new NewVsOldPDP(getDriver());

//      COM Pages
        comApplication = new ComApplication();
        comLoginPage = new ComLogInPage(getDriver());
        comHomePage = new ComHomePage(getDriver());
        comCustomerSearchPage = new ComCustomerSearchPage(getDriver());
        comCustomerDetailsPage = new ComCustomerDetailsPage(getDriver());
        comCreateCustomerPage = new ComCreateCustomerPage(getDriver());
        comOrderSearchPage = new ComOrderSearchPage(getDriver());
        comOrderSummaryPage = new ComOrderSummaryPage(getDriver());
        testContext = new WebContext();
        comManageConsumerPage = new ComManageConsumerPage(getDriver());
        comCreateOrderPage = new ComCreateOrderPage(getDriver());

        //SOM Pages
        somLoginPage = new SOMLoginPage(getDriver());
        somHomePage = new SOMHomePage(getDriver());
        somOrderSearchPage = new SOMOrderSearchPage(getDriver());
        somOrderResultsPage = new SOMOrderResultsPage(getDriver());
        somOrderDetailPage = new SOMOrderDetailPage(getDriver());


        getDriver().get(LoadProperties.prop.getProperty(appUnderTest));

    }

    public void closeBrowser() {
        try {
            if (driver.get() != null) {
                driver.get().quit();
                driver.remove();
                System.out.println("PASS: Browser closed successfully");
            }
        } catch (WebDriverException e) {

            System.out.println("FAIL: The browser got closed due to an unknown error");
        }
    }

    //Default Values no changes required
    public synchronized String getBrowserType() {
        return browserType;
    }

    public allureReportGeneration getAlluresetTestcase() {
        return alluresetTestcase;
    }

    public WebDriver getDriver() {
        return driver.get();
    }

    public GenericWrapper getGenericWrapper() {
        return genericWrapper;
    }

    public SoftAssert getSoftAssert() {
        return softAssert;
    }

    public ReusableMethods getReusableMethods() {
        return reusableMethods;
    }

    //Pages instance methods starts from here:----
    //TSC PROD Pages methods
    public StoreDetailsPage getStoreDetailsPage() {
        return storeDetailsPage;
    }

    public HomePage getTscHomePage() {
        return homePage;
    }

    public CsvRowData getCsvRowData() {
        return csvRowData;
    }

    public CsvDataReader getCsvDataReader() {
        return csvDataReader;
    }

    public SignInAndProfilePage getSignInAndProfilePage() {
        return signInAndProfilePage;
    }

    public SearchResultPage getSearchResultPage() {
        return searchResultPage;
    }

    public ProductDetailsPage getProductDetailsPage() {
        return productDetailsPage;
    }

    public CartPage getCartPage() {
        return cartPage;
    }

    public SignUpPage getSignUpPage() {
        return signUpPage;
    }

    public CheckoutOrDeliveryPage getCheckoutOrDeliveryPage() {
        return checkoutOrDeliveryPage;
    }

    public ComparePage getComparePage() {
        return comparePage;
    }

    public PaymentPage getPaymentPage() {
        return paymentPage;
    }

    public CategoryPage getCategoryPage() {
        return categoryPage;
    }

    public NewPLPPage getNewPLPPage(){return newPLPPage;}

    public NewVsOldPLP getNewVsOldPLP(){
        return newVsOldPLP;}

    public NewVsOldDeliveryPage getNewVsOldDeliveryPage(){
        return newVsOldDeliveryPage;}

    public NewDeliveryPage getNewDeliveryPage(){
        return newDeliveryPage;}

    public NewPDPPage getNewPDPPage(){return newPDPPage;}

    public NewVsOldPDP getNewVsOldPDP(){
        return newVsOldPDP;}


    //SOM Pages methods
    public SOMLoginPage getSomLoginPage() {
        return somLoginPage;
    }

    public SOMHomePage getSomHomePage() {
        return somHomePage;
    }

    public ComApplication getComApplication(){
        return comApplication;
    }

    public ComCustomerSearchPage getCustomerSearchPage() {
        return comCustomerSearchPage;
    }

    public ComCustomerDetailsPage getCustomerDetailsPage() {
        return comCustomerDetailsPage;
    }

    public ComCreateCustomerPage getCreateCustomerPage() {
        return comCreateCustomerPage;
    }

    public ComHomePage getHomePage() {
        return comHomePage;
    }

    public ComLogInPage getLoginPage() {
        return comLoginPage;
    }

    public ComOrderSearchPage getOrderSearchPage() {
        return comOrderSearchPage;
    }

    public ComOrderSummaryPage getComOrderSummaryPage() {
        return comOrderSummaryPage;
    }

    public WebContext getTestContext() {
        return testContext;
    }

    public ComManageConsumerPage getManageConsumerPage() {
        return comManageConsumerPage;
    }

    public ComCreateOrderPage getCreateOrderPage() {
        return comCreateOrderPage;
    }

    public SOMOrderSearchPage getSomOrderSearchPage() {
        return somOrderSearchPage;
    }

    public SOMOrderResultsPage getSomOrderResultsPage() {
        return somOrderResultsPage;
    }

    public SOMOrderDetailPage getSomOrderDetailPage() {
        return somOrderDetailPage;
    }

}

