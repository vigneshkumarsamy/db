package mobile.utils;

import mobile.wrappers.MobileDriverInvoke;
import org.openqa.selenium.WebDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class MobileDriverClass {

    private MobileConfig config;

    public MobileDriverClass() {
        config = new MobileConfig();
    }

    /**
     * Initializes and sets up the mobile browser and driver.
     */
    public void setupBrowser() {
        // Retrieve configuration values using MobileConfig
        String browser = config.getProperty("BrowserName");
        String mobileDevice = config.getProperty("MobileDeviceName");
        String platform = config.getProperty("PlatformName");
        String platformVersion = config.getProperty("PlatformVersion");
        String phoneUdid = config.getProperty("PhoneUDID");
        String automationName = config.getProperty("AutomationName");
        String url = config.getProperty("Mobile_URL");
        String chromeDriverPath = config.getProperty("ChromeDriverPath");
        String ipAddress = config.getProperty("IpAddress");
        String port = config.getProperty("Port");
        String appiumJsPath = config.getProperty("AppiumJsPath");
        String appPath = config.getProperty("AppPath");
        String appPackage = config.getProperty("AppPackage");
        String appActivity = config.getProperty("AppActivity");

        // Initialize and invoke mobile driver
        MobileDriverInvoke mobileDriverInvoke = new MobileDriverInvoke();
        mobileDriverInvoke.invokemobile(
                mobileDevice, browser, platform, platformVersion, phoneUdid, automationName,
                url, chromeDriverPath, ipAddress, port, appiumJsPath, appPath, appPackage, appActivity
        );
    }
}
