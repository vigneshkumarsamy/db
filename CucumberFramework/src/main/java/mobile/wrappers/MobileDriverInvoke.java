package mobile.wrappers;


import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.remote.MobileCapabilityType;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.openqa.selenium.SessionNotCreatedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import reports.ReportManager;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class MobileDriverInvoke extends ReportManager {

    public AppiumDriverLocalService service;
    private static AppiumDriver driver;


    public void invokemobile(String mobile, String browser, String platform, String platformVersion, String udid,
                             String automatorname, String url, String chromeDriverPath, String ipAddress, String port,
                             String appiumJsPath, String appPath, String appPackage, String appActivity) {

        try {
//            startAppiumServer(appiumJsPath, ipAddress, Integer.parseInt(port));

            String cloudStatus = System.getProperty("cloud","Yes");
            if (cloudStatus != null && cloudStatus.equalsIgnoreCase("yes")) {
                appPath = "appID";

                UiAutomator2Options options = new UiAutomator2Options();
                options.setDeviceName(mobile);  // Check mobile device name is correct
                options.setCapability(MobileCapabilityType.PLATFORM_NAME, platform);  // Platform should be "Android"
                options.setCapability(MobileCapabilityType.PLATFORM_VERSION, platformVersion);  // Ensure correct version
                options.setCapability(MobileCapabilityType.AUTOMATION_NAME, automatorname);  // Ensure correct automation name, usually "UiAutomator2"
                options.setCapability(MobileCapabilityType.APP, appPath);  // App path to the uploaded app on BrowserStack

                String browserStackURL = "https://Un:Pwd@hub.browserstack.com/wd/hub";
                try {
                    driver = new AndroidDriver(new URL(browserStackURL), options);
                    this.logReport("pass", "The native app with package " + appPackage + " and activity " + appActivity
                            + " is launched successfully");
                } catch (Exception e) {
                    System.out.println("Failed to create session: " + e.getMessage());
                    e.printStackTrace();
                }
            }

            if (platform.equalsIgnoreCase("android") && cloudStatus == null) {
                UiAutomator2Options options = new UiAutomator2Options();
                options.setDeviceName(mobile);
                options.setCapability(MobileCapabilityType.PLATFORM_NAME, platform);
                options.setCapability(MobileCapabilityType.PLATFORM_VERSION, platformVersion);
                options.setCapability(MobileCapabilityType.UDID, udid); // Set your device's UDID
                options.setCapability(MobileCapabilityType.AUTOMATION_NAME, automatorname);

                if (appPackage != null && appActivity != null && cloudStatus == null) {
                    // Native app capabilities
                    options.setCapability("appPackage", appPackage);
                    options.setCapability("appActivity", appActivity);
                    options.setCapability("app", appPath);
                    options.setCapability("autoGrantPermissions", true);
                    driver = new AndroidDriver(new URL("http://" + ipAddress + ":" + port), options);
                    this.logReport("pass", "The native app with package " + appPackage + " and activity " + appActivity
                            + " is launched successfully");
                }
            }
            this.logReport("FAIL", "Platform " + platform + " is not supported.");
        }
        // Handle iOS or other platforms her
        catch (SessionNotCreatedException e) {
            System.out.println(e);
            logReport("FAIL", "The session could not be created: " + e.getMessage());

        } catch (
                WebDriverException e) {
            logReport("FAIL", "The driver encountered an error: " + e.getMessage());

        } catch (
                MalformedURLException e) {
            throw new RuntimeException("Malformed URL: " + e.getMessage(), e);
        }
    }

    public static WebDriver callDriver() {
        return driver;
    }

    public void startAppiumServer(String appiumJsPath, String ipAddress, int port) {
        service = new AppiumServiceBuilder()
                .withAppiumJS(new File(appiumJsPath))
                .withIPAddress(ipAddress)
                .usingPort(port)
                .build();
        service.start();
    }

    public void stopService(String ipAddress, int port) {
        try {
            service.stop();
            logReport("PASS", "Appium Service closed successfully");
        } catch (WebDriverException e) {
            logReport("FAIL", "The Appium service got closed due to unknown error");
        }
    }


}
