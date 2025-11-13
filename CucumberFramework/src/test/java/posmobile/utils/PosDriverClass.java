package posmobile.utils;


import mobilepos.poswrapper.PosDriverInvoke;
import org.openqa.selenium.WebDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PosDriverClass{
    public static WebDriver driver;

    public void setupDriver(){

        String mobileDevice = System.getProperty("mobileDevice", getMobileParams("MobileDeviceName"));
        String platform = System.getProperty("platform", getMobileParams("PlatformName"));
        String platformVersion = System.getProperty("platformVersion", getMobileParams("PlatformVersion"));
        String phoneUdid = System.getProperty("phoneUdid", getMobileParams("PhoneUDID"));
        String automationName = System.getProperty("automationName", getMobileParams("AutomationName"));
        String appiumServerUrl = System.getProperty("appiumServerUrl", getMobileParams("AppiumServerPort"));
        String appPath = System.getProperty("appPath", getMobileParams("AppPath"));

        PosDriverInvoke posInvoke = new PosDriverInvoke();
        posInvoke.invokePos(mobileDevice,platform,platformVersion,phoneUdid,automationName,appPath,appiumServerUrl);


    }

    public static String getMobileParams(String key) {
        Properties properties = new Properties();
        try {
            // Load the properties file
            FileInputStream inputStream = new FileInputStream(PosBaseClass.POS_PROPERTIES_FILE_PATH);
            properties.load(inputStream);

            // Get the property values
            String data = properties.getProperty(key);

            // Close the input stream
            inputStream.close();
            return data;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
