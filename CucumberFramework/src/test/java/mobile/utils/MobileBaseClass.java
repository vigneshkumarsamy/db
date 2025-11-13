package mobile.utils;

import allurereportGeneration.allureReportGeneration;
import genericwrappers.GenericWrapper;
import io.cucumber.java.hu.De;
import mobile.mobilepageobjects.*;
import mobile.wrappers.MobileDriverInvoke;
import mobileutils.MobileExcelDatafetcher;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.Map;

public class MobileBaseClass {
    public static final String MOBILE_PROPERTIES_FILE_PATH = "src/test/java/mobile/resources/MobileParams.properties";
    public MobileDriverClass driverCall = new MobileDriverClass();
    public allureReportGeneration alluresetTestcase = new allureReportGeneration();
    public Map<String, String> datavalues = new HashMap<>();
    public static MobileExcelDatafetcher testdata = new MobileExcelDatafetcher();
    public static String Workbook;
    public static String Worksheet;
    public static WebDriver driver;
    public static GenericWrapper genericWrapper;

    //Pages
    public static HomePage homePage;
    public static ProductSearchBarPage productSearchPage;
    public static LoginPage loginPage;
    public static DemoPage sauce;
    public static DemoPOSPage demoPOS;


    public void setupMobile() {
        driverCall.setupBrowser();
        driver = MobileDriverInvoke.callDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        productSearchPage = new ProductSearchBarPage(driver);
        genericWrapper = new GenericWrapper(driver);
        sauce = new DemoPage(driver);
        demoPOS = new DemoPOSPage(driver);
    }


}
