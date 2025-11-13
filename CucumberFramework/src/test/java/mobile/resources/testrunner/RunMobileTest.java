package mobile.resources.testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import mobile.utils.MobileBaseClass;
import mobile.wrappers.MobileDriverInvoke;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import static allurereportGeneration.allureReportGeneration.*;
import static mobile.utils.MobileBaseClass.genericWrapper;

@CucumberOptions(
        features = "src/test/java/mobile/resources/features",
        glue = {"mobile/stepdefinitions"},
        tags = "@demo",
//        dryRun = true,
        plugin = {
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
                "pretty",
                "html:target/Reports/report_mobile.html",
                "json:target/Reports/report_mobile.json",
                "junit:target/Reports/report_mobile.xml"
        }
)

public class RunMobileTest extends AbstractTestNGCucumberTests {


    private final MobileBaseClass base = new MobileBaseClass();
    private final MobileDriverInvoke mobileDriverInvoke = new MobileDriverInvoke();

    @BeforeClass
    public void noteStartExecutionTime() {
        saveExecutionStartTime();
    }

    @BeforeMethod
    public void setup() {
        base.setupMobile();
    }

    @AfterMethod
    public void close() {
        try {
//            mobileDriverInvoke.stopService();
            if (genericWrapper != null) {
                genericWrapper.closeAllBrowsers();
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error during cleanup", e);
        }
    }

    @AfterClass
    public void generateReport() throws Exception {
        loadProperties();
        reportGeneration();
    }
}
