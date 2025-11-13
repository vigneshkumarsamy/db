package mobilepos.poswrapper;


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


public class PosDriverInvoke extends ReportManager {

    public AppiumDriverLocalService service;
    private static AppiumDriver driver;

    public void invokePos(String mobile, String platform, String platformVersion, String udid, String automatorname, String appPath, String AppiumServer) {
        try {

            UiAutomator2Options options = new UiAutomator2Options();
            options.setDeviceName(mobile);

            if (platform.equalsIgnoreCase("android")) {
                options.setCapability(MobileCapabilityType.PLATFORM_NAME, platform);
                options.setCapability(MobileCapabilityType.PLATFORM_VERSION, platformVersion);
                options.setCapability(MobileCapabilityType.UDID, udid); // Set your device's UDID
                options.setCapability(MobileCapabilityType.AUTOMATION_NAME, automatorname);
                options.setCapability(MobileCapabilityType.APP, appPath);

                driver = new AndroidDriver(new URL(AppiumServer), options);

            }
        } catch (SessionNotCreatedException e) {
            System.out.println(e);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public static WebDriver callDriver() {
        return driver;
    }

    public AppiumDriverLocalService startAppiumServer(String appiumJsPath, String ipAddress, int port) {
        service = new AppiumServiceBuilder()
                .withAppiumJS(new File(appiumJsPath))
                .withIPAddress(ipAddress)
                .usingPort(port)
                .build();
        service.start();
        return service;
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
