package posmobile.utils;


import allurereportGeneration.allureReportGeneration;
import genericwrappers.GenericWrapper;
import mobilepos.pospageobjects.DemoPOSPage;
import mobilepos.pospageobjects.PosLoginPage;
import mobilepos.pospageobjects.PosOrderPage;
import mobilepos.poswrapper.PosDriverInvoke;
import mobileutils.PosExcelDatafetcher;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

import java.util.HashMap;
import java.util.Map;

public class PosBaseClass {
    public static final String POS_PROPERTIES_FILE_PATH = "src/test/java/posmobile/resources/POS_Params.properties";
    public static PosDriverClass driverCall = new PosDriverClass();
    public allureReportGeneration alluresetTestcase = new allureReportGeneration();
    public SoftAssert softAssert = new SoftAssert();
    public static PosExcelDatafetcher testdata = new PosExcelDatafetcher();
    public Map<String, String> datavalues = new HashMap<>();
    public static String Workbook;
    public static String Worksheet;
    public static WebDriver driver;
    public static GenericWrapper genericWrapper;

    //Pages
    public static PosLoginPage posLoginPage;
    public static PosOrderPage posOrderPage;
    public static DemoPOSPage demoPOSPage;





    public static void setupPos(){
        driverCall.setupDriver();
        driver = PosDriverInvoke.callDriver();
        posLoginPage = new PosLoginPage(driver);
        posOrderPage = new PosOrderPage(driver);
        genericWrapper = new GenericWrapper(driver);
        demoPOSPage = new DemoPOSPage(driver);

    }


}
