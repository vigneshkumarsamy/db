package posmobile.resources.testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import posmobile.utils.PosBaseClass;

import static allurereportGeneration.allureReportGeneration.*;
import static posmobile.utils.PosBaseClass.genericWrapper;

@CucumberOptions(
        features = "src/test/java/posmobile/resources/features",
        glue = {"posmobile/stepdefinitions"},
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
public class RunPosTest extends AbstractTestNGCucumberTests{
        PosBaseClass posBase = new PosBaseClass();

        @BeforeClass
        public void noteStartexEcutiontime(){
                saveExecutionStartTime();
        }

        @BeforeMethod
        public void setup() {
                posBase.setupPos();
        }

        @AfterMethod
        public void close() {
                genericWrapper.closeAllBrowsers();
        }
        @AfterClass
        public void Generatereport() throws Exception {
                loadProperties();
                reportGeneration();
        }
}
