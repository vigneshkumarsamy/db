package web.resources.testrunner;

import io.cucumber.java.After;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.qameta.allure.Allure;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;
import testManager.testUpdater;
import web.utils.BaseClass;
import static allurereportGeneration.allureReportGeneration.*;

@CucumberOptions(
        features = "src/test/java/web/resources/features",
        glue = "web.stepdefinitions",
        tags = "@Priority1",
        plugin = {
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
                "pretty",
                "html:target/Reports/Web_html_report.html",
                "json:target/Reports/Web_json_report.json",
                "junit:target/Reports/Web_xml_report.xml"
        }
)

//@Listeners({AllureTestNg.class})
public class PPVA_Migration_Test_Runner extends AbstractTestNGCucumberTests {
    private static ThreadLocal<BaseClass> base = new ThreadLocal<>();
    private static final String WEB_HTML_REPORT_PATH = "target/Reports/Web_html_report.html";
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }

    @BeforeClass
    public void generateReportStartTime() {
        CleanAllureReport();
        saveExecutionStartTime();
    }

    @Parameters({"browserType","runMode", "os", "osVersion", "browserVersion", "appUnderTest"})
    @BeforeMethod
    public void getBrowserName(@Optional("chrome")String browser, @Optional("remote")String runmode,@Optional("windows")String os,@Optional("11")String osVersion,@Optional("latest")String browserVersion, ITestContext context,@Optional("wcs.prod") String appUnderTest) {
        // Get values from system properties first, if available
        browser = System.getProperty("browser", browser); // Get from system property or default to passed parameter
        runmode = System.getProperty("runMode", runmode);
        os = System.getProperty("os", os);
        osVersion = System.getProperty("osVersion", osVersion);
        browserVersion = System.getProperty("browserVersion", browserVersion);
        appUnderTest = System.getProperty("aut", appUnderTest);

        BaseClass baseClass = new BaseClass();
        baseClass.initialSetup(browser, runmode, os, osVersion, browserVersion, appUnderTest);
        base.set(baseClass);

        // Add the driver to the test context so listeners can use it
        context.setAttribute("WebDriver", baseClass.getDriver());

        Allure.addAttachment("Browser Type: ", browser);
        System.out.println("Browser setup completed for: " + browser);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (base.get() != null) {
            base.get().closeBrowser();
            base.remove();
        }
    }

    @After
    public void tearDownafter() {
        try {
            Allure.getLifecycle().stopTestCase("your-test-uuid");
            Allure.getLifecycle().writeTestCase("your-test-uuid");
        } catch (Exception e) {
            // Handle exceptions if any
        }
    }

    @AfterClass
    public void generateReport() throws Exception {
        String updateStatus = System.getProperty("updateStatus", "No");
        if (updateStatus.equalsIgnoreCase("Yes")) {
            testUpdater.updateQTestStatus();
        }
        loadProperties();
        reportGeneration();
    }

    @AfterSuite
    public void uploadReportAfterSuite() {
        String updateStatus = System.getProperty("updateStatus", "No");
        if (updateStatus.equalsIgnoreCase("Yes")) {
            testUpdater.uploadReportToQtest(WEB_HTML_REPORT_PATH);
        }
    }

    public static BaseClass getBaseInstance() {
        return base.get();
    }

}
